package com.HUY.ninjagame.Xu_Ly_Nhan_Vat;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.Item.Item;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.Item.Loai_Item;
import com.HUY.ninjagame.NPC.UI_STATE;
import com.HUY.ninjagame.Xu_Ly_Outfit.*;
import com.HUY.ninjagame.network.DTO.NhanVatTraVe;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

public class Tao_Nhan_Vat {
    private Di_Chuyen diChuyen;
    private Trang_Phuc trangPhuc;

    private int frame = 0;
    private float timeDoiFrame = 0;

    private float timeDoiHoatAnh = 0;
    private float hoatAnhDungIm = -1;
    private float hoatAnhThat;

    private String gioiTinh;
    private int level;
    private int kieuToc;

    private String tenNhanVat;
    private BitmapFont font;
    private GlyphLayout layout;

    // NAM
    private final float[][] dauBaseNam = {
        {3f, 42f},
        {-1f, 42f},
        {1f, 42f},
        {0f, 42f}
    };

    private final float[][] dauRunOffsetNam = {
        {4f, -3f},
        {3f, -2f},
        {4f, -2f},
        {3f, -3f}
    };

    private final float[][][] dauMountOffsetNam = {
        // tóc 0
        {
            {0f, 0f},   // DUNG_YEN
            {-4f, 1f},   // DI_CHUYEN
            {0f, -1f},  // NHAY
            {-4f, 2f}   // ROI
        },
        // tóc 1
        {
            {-2f, 0f},
            {-4f, 1f},
            {-2f, -1f},
            {-4f, 2f}
        },
        // tóc 2
        {
            {-2f, -2f},
            {-4f, 1f},
            {-3f, 0f},
            {-4f, 2f}
        },
        // tóc 3
        {
            {0f, 0f},
            {-2f, 1f},
            {-2f, -1f},
            {-3f, 2f}
        }
    };


    // NU
    private final float[][] dauBaseNu = {
        {1f, 42f},
        {-3f, 40f},
        {0f, 40f},
        {1f, 41f}
    };

    private final float[][] dauRunOffsetNu = {
        {2f, -3f},
        {3f, -3f},
        {3f, -4f},
        {1f, -5f}
    };

    private final float[][][] dauMountOffsetNu = {
        // tóc 0
        {
            {-4f, -1f},   // DUNG_YEN
            {-5f, 1f},   // DI_CHUYEN
            {-5f, -1f},  // NHAY
            {-7f, 1f}   // ROI
        },
        // tóc 1
        {
            {-3f, -2f},
            {-5f, 1f},
            {-3f, -2f},
            {-7f, 0f}
        },
        // tóc 2
        {
            {-4f, -3f},
            {-6f, 2f},
            {-4f, -2f},
            {-6f, 1f}
        },
        // tóc 3
        {
            {-5f, -3f},
            {-6f, 1f},
            {-6f, -3f},
            {-8f, -1f}
        }
    };

    private int dauFrame = 0;
    private float timeNhun = 0f;
    private float[] dauOffset = {0f, 1f, 0f, -1f, 0f};

    private Item aoDangMac;
    private Item quanDangMac;

    private Item matNaDangMac;
    private Cai_Trang caiTrang;

    private Thu_Cuoi thuCuoi;

    public Tao_Nhan_Vat(Di_Chuyen diChuyen) {
        this.diChuyen = diChuyen;

        NhanVatTraVe user = DuLieuHeThong.getUserTraVe();

        this.gioiTinh = (user.gioiTinh != null) ? user.gioiTinh : "nam";
        this.level = user.level;
        this.kieuToc = user.kieuToc;
        this.tenNhanVat = user.name;

        layout = new GlyphLayout();

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 15;
        parameter.color = Color.WHITE;
        parameter.borderWidth = 1f;
        parameter.borderColor = Color.BLACK;
        parameter.shadowOffsetX = 1;
        parameter.shadowOffsetY = 1;
        parameter.shadowColor = Color.BLACK;
        parameter.characters = "1234567890qwertyuiopasdfghjklzxcvbnm_!@#$%^&*())";
        font = generator.generateFont(parameter);

        this.trangPhuc = new Trang_Phuc(gioiTinh, kieuToc);

        // phần equip áo quần
        String aoId = user.aoId;
        String quanId = user.quanId;
        Item ao = Item_Test.getItem(aoId);
        Item quan = Item_Test.getItem(quanId);
        if (ao == null) ao = Item_Test.getItem("ao_0x_" + gioiTinh);
        if (quan == null) quan = Item_Test.getItem("quan_0x_" + gioiTinh);

        equipItemWithoutSaving(ao);
        equipItemWithoutSaving(quan);

        // phần cải trang
        Item matNa = Item_Test.getItem(user.matNaId);
        if (matNa != null) equipItemWithoutSaving(matNa);

        // phần thu cưỡi
        String itemId = user.thuCuoiId;
        Item item = Item_Test.getItem(itemId);
        if (item != null) {
            cuoiThu(item.getId());
        }
    }

    public Tao_Nhan_Vat(Di_Chuyen diChuyen, NhanVatTraVe data) {
        this.diChuyen = diChuyen;

        this.gioiTinh = (data.gioiTinh != null) ? data.gioiTinh : "nam";
        this.kieuToc = data.kieuToc;

        this.trangPhuc = new Trang_Phuc(gioiTinh, kieuToc);

        Item ao = Item_Test.getItem(data.aoId);
        Item quan = Item_Test.getItem(data.quanId);
        if (ao == null) ao = Item_Test.getItem("ao_0x_" + gioiTinh);
        if (quan == null) quan = Item_Test.getItem("quan_0x_" + gioiTinh);

        equipItemWithoutSaving(ao);
        equipItemWithoutSaving(quan);
    }

    public void setDiChuyen(Di_Chuyen diChuyen) {
        this.diChuyen = diChuyen;

        if (thuCuoi != null) {
            diChuyen.setTocDoDiChuyen(400f);
        } else {
            diChuyen.setTocDoDiChuyen(320f);
        }
    }

    private void equipItemWithoutSaving(Item item){
        if (item == null) return;

        if(item.getLoaiTrangBi() == Loai_Item.AO){

            if(aoDangMac == item) return;

            aoDangMac = item;
            trangPhuc.thayAo(item.getPathTrangPhuc());
        }

        if(item.getLoaiTrangBi() == Loai_Item.QUAN){

            if(quanDangMac == item) return;

            quanDangMac = item;
            trangPhuc.thayQuan(item.getPathTrangPhuc());
        }

        if (item.getLoaiTrangBi() == Loai_Item.MAT_NA) {
            matNaDangMac = item;
            caiTrang = Xu_Ly_Cai_Trang.get(item.getId());
        }
    }

    public boolean dangCaiTrang() {
        return caiTrang != null;
    }

    public void capNhat(float delta){
        timeDoiFrame += delta;
        timeDoiHoatAnh += delta;
        timeNhun += delta;

        if (timeDoiFrame >= 0.1f){
            frame++;
            timeDoiFrame = 0;
            if (frame >= 5) frame = 0;
        }

        if (timeDoiHoatAnh >= 0.5f){
            timeDoiHoatAnh = 0;
            if (hoatAnhDungIm == -1) hoatAnhDungIm = 1;
            else hoatAnhDungIm = -1;
        }

        if(timeNhun >= 0.1f){
            timeNhun = 0;
            dauFrame++;

            if(dauFrame >= dauOffset.length)
                dauFrame = 0;
        }
    }

    public void macItem(Item item){
        if (item == null) return;

        if(item.getLoaiTrangBi() == Loai_Item.AO){

            if(aoDangMac == item) return;

            aoDangMac = item;
            trangPhuc.thayAo(item.getPathTrangPhuc());
            DuLieuHeThong.getDuLieuNguoiChoi().setAoId(item.getId());
        }

        if(item.getLoaiTrangBi() == Loai_Item.QUAN){

            if(quanDangMac == item) return;

            quanDangMac = item;
            trangPhuc.thayQuan(item.getPathTrangPhuc());
            DuLieuHeThong.getDuLieuNguoiChoi().setQuanId(item.getId());
        }

        if (item.getLoaiTrangBi() == Loai_Item.MAT_NA) {
            if (matNaDangMac == item) return;

            matNaDangMac = item;
            caiTrang = Xu_Ly_Cai_Trang.get(item.getId());
            DuLieuHeThong.getDuLieuNguoiChoi().setMatNaId(item.getId());
        }

        if(item.getLoaiTrangBi() == Loai_Item.THU_CUOI){

            if(thuCuoi != null && thuCuoi.getId().equals(item.getId())){
                xuongThu();
            } else {
                cuoiThu(item.getId());
            }
            DuLieuHeThong.getDuLieuNguoiChoi().setThuCuoiId(thuCuoi != null ? thuCuoi.getId() : null);
        }
    }

    public boolean dangCuoiThu() {
        return thuCuoi != null;
    }

    public void cuoiThu(String id){
        Thu_Cuoi thu = Xu_Ly_Thu_Cuoi.get(id);
        if (thu != null) {
            this.thuCuoi = thu;
            diChuyen.setTocDoDiChuyen(400f);
        }
    }

    public void xuongThu(){
        this.thuCuoi = null;
        frame = 0;
        diChuyen.setTocDoDiChuyen(320f);
    }

    public void thaoMatNa() {
        matNaDangMac = null;
        caiTrang = null;
    }

    private int getStateIndex(TRANGTHAI tt){
        switch (tt){
            case DUNG_YEN: return 0;
            case DI_CHUYEN: return 1;
            case NHAY: return 2;
            case ROI: return 3;
            default: return 0;
        }
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public int getLevel() {
        return level;
    }

    public void ve(Batch batch){
        TRANGTHAI trangthai = diChuyen.getTrangthai();
        if (dangCuoiThu() && trangthai == TRANGTHAI.LON_NGUOI) {
            trangthai = TRANGTHAI.NHAY;
        }
        boolean flip = diChuyen.getDangLat();

        float x = diChuyen.getX();
        float y = diChuyen.getY();

        Texture veDau = null;
        Texture veThan = null;
        Texture veChan = null;

        switch (trangthai){
            case DUNG_YEN:
                veDau = trangPhuc.dauDungIm;
                veThan = trangPhuc.thanDungIm;
                if (dangCuoiThu()) {
                    veDau = trangPhuc.dauDiChuyen;
                    veThan = trangPhuc.thanDiChuyen[2];
                    veChan = thuCuoi.getFrame(trangthai, Gdx.graphics.getDeltaTime());
                } else {
                    veChan = trangPhuc.chanDungIm;
                }
                hoatAnhThat = hoatAnhDungIm;
                break;
            case DI_CHUYEN:
                veDau = trangPhuc.dauDiChuyen;
                veThan = trangPhuc.thanDiChuyen[frame];
                if (dangCuoiThu()) {
                    veDau = trangPhuc.dauDiChuyen;
                    veThan = trangPhuc.thanDiChuyen[2];
                    veChan = thuCuoi.getFrame(trangthai, Gdx.graphics.getDeltaTime());
                } else {
                    veChan = trangPhuc.chanDiChuyen[frame];
                }
                hoatAnhThat = 0;
                break;
            case NHAY:
                veDau = trangPhuc.dauDungIm;
                veThan = trangPhuc.thanNhay;
                if (dangCuoiThu()) {
                    veDau = trangPhuc.dauDiChuyen;
                    veThan = trangPhuc.thanDiChuyen[2];
                    veChan = thuCuoi.getFrame(trangthai, Gdx.graphics.getDeltaTime());
                } else {
                    veChan = trangPhuc.chanNhay;
                }
                hoatAnhThat = 0;
                break;
            case LON_NGUOI:
                veDau = trangPhuc.trongSuat;
                veThan = trangPhuc.lonNguoi[frame % 4];
                veChan = trangPhuc.trongSuat;
                hoatAnhThat = 0;
                break;
            case ROI:
                veDau = trangPhuc.dauDungIm;
                veThan = trangPhuc.thanRoi;
                if (dangCuoiThu()) {
                    veDau = trangPhuc.dauDiChuyen;
                    veThan = trangPhuc.thanDiChuyen[2];
                    veChan = thuCuoi.getFrame(trangthai, Gdx.graphics.getDeltaTime());
                } else {
                    veChan = trangPhuc.chanRoi;
                }
                hoatAnhThat = 0;
                break;
        }

        Offset_Trang_Phuc offsetAo = null;
        Offset_Trang_Phuc offsetQuan = null;

        if (matNaDangMac == null) caiTrang = null;

        if (caiTrang != null) {
            // Luôn đè đầu
            if (trangthai != TRANGTHAI.LON_NGUOI) {
                if (dangCuoiThu()) veDau = caiTrang.dauDiChuyen;
                else {
                    veDau = (trangthai == TRANGTHAI.DI_CHUYEN)
                        ? caiTrang.dauDiChuyen
                        : caiTrang.dauDungIm;
                }
            }

            // Đè thân nếu có
            if (caiTrang.thanDungIm != null) {
                switch (trangthai) {
                    case DUNG_YEN:
                        if (dangCuoiThu()) {
                            veThan = caiTrang.thanDiChuyen[2];
                        }else veThan = caiTrang.thanDungIm;
                        break;
                    case DI_CHUYEN:
                        if (dangCuoiThu()) {
                            veThan = caiTrang.thanDiChuyen[2];
                        }else veThan = caiTrang.thanDiChuyen[frame];
                        break;
                    case NHAY:
                        if (dangCuoiThu()) {
                            veThan = caiTrang.thanDiChuyen[2];
                        }else veThan = caiTrang.thanNhay;
                        break;
                    case ROI:
                        if (dangCuoiThu()) {
                            veThan = caiTrang.thanDiChuyen[2];
                        }else veThan = caiTrang.thanRoi;
                        break;
                }
            }

            // Đè chân nếu có
            if (caiTrang.chanDungIm != null) {
                switch (trangthai) {
                    case DUNG_YEN:
                        if (dangCuoiThu()) {
                            veChan = thuCuoi.getFrame(trangthai, Gdx.graphics.getDeltaTime() * 0.01f);
                        } else veChan = caiTrang.chanDungIm;
                        break;
                    case DI_CHUYEN:
                        if (dangCuoiThu()) {
                            veChan = thuCuoi.getFrame(trangthai, Gdx.graphics.getDeltaTime() * 0.01f);
                        } else veChan = caiTrang.chanDiChuyen[frame];
                        break;
                    case NHAY:
                        if (dangCuoiThu()) {
                            veChan = thuCuoi.getFrame(trangthai, Gdx.graphics.getDeltaTime());
                        } else veChan = caiTrang.chanNhay;
                        break;
                    case ROI:
                        if (dangCuoiThu()) {
                            veChan = thuCuoi.getFrame(trangthai, Gdx.graphics.getDeltaTime());
                        } else veChan = caiTrang.chanRoi;
                        break;
                }
            }

            // Override offset nếu có
            Offset_Cai_Trang offsetCaiTrang = Xu_Ly_Cai_Trang.getOffset(matNaDangMac.getId());
            if (offsetCaiTrang != null) {
                Offset_Trang_Phuc odThan = offsetCaiTrang.getThan(trangthai);
                Offset_Trang_Phuc odChan = offsetCaiTrang.getChan(trangthai);
                if (odThan != null) offsetAo   = odThan;
                if (odChan != null) offsetQuan = odChan;
            }
        }

        if (aoDangMac != null && (caiTrang == null || caiTrang.thanDungIm == null)) {
            Offset_Quan_Ao offsetQuanAo = Xu_Ly_Quan_Ao.getQuanAo(aoDangMac.getId());
            if (offsetQuanAo != null) offsetAo = offsetQuanAo.getOffset(trangthai);
        }

        if (quanDangMac != null && (caiTrang == null || caiTrang.chanDungIm == null)) {
            Offset_Quan_Ao offsetQuanAo = Xu_Ly_Quan_Ao.getQuanAo(quanDangMac.getId());
            if (offsetQuanAo != null) offsetQuan = offsetQuanAo.getOffset(trangthai);
        }

        float chanX = 0;
        float chanY = 0;
        float chanScale = 1;

        float thanX = 0;
        float thanY = 0;
        float thanScale = 1;

        if(offsetQuan != null){
            chanX = flip ? -offsetQuan.offsetX : offsetQuan.offsetX;
            chanY = offsetQuan.offsetY;
            chanScale = offsetQuan.scale;
        }

        if(offsetAo != null){
            thanX = flip ? -offsetAo.offsetX : offsetAo.offsetX;
            thanY = offsetAo.offsetY;
            thanScale = offsetAo.scale;
        }

        // Tính dauBase trước (dùng chung)
        float[] dauBase = gioiTinh.equals("nam") ? dauBaseNam[kieuToc] : dauBaseNu[kieuToc];
        float rawDauX = flip ? -dauBase[0] : dauBase[0];  // chưa cộng cải trang offset
        float rawDauY = dauBase[1];
        // dauX/dauY dùng cho trường hợp không cưỡi
        float dauX = rawDauX;
        float dauY = rawDauY;
        float dauDiChuyen = 0f;
        if (trangthai == TRANGTHAI.DI_CHUYEN) {
            dauDiChuyen = dauOffset[dauFrame];

            float[] runOffset = gioiTinh.equals("nam") ? dauRunOffsetNam[kieuToc] : dauRunOffsetNu[kieuToc];
            dauX += flip ? -runOffset[0] : runOffset[0];
            dauY += runOffset[1];
        }

        if (caiTrang != null) {
            Offset_Cai_Trang offsetCaiTrang = Xu_Ly_Cai_Trang.getOffset(matNaDangMac.getId());
            if (offsetCaiTrang != null) {
                Offset_Trang_Phuc offsetCaiTrangDau = offsetCaiTrang.getDau(trangthai);
                if (offsetCaiTrangDau != null) {
                    dauX += flip ? -offsetCaiTrangDau.offsetX : offsetCaiTrangDau.offsetX;
                    dauY += offsetCaiTrangDau.offsetY;
                }
            }
        }

        float dauScale = 1f;
        if (caiTrang != null) {
            Offset_Cai_Trang offsetCaiTrang = Xu_Ly_Cai_Trang.getOffset(matNaDangMac.getId());
            if (offsetCaiTrang != null && offsetCaiTrang.getDau(trangthai) != null)
                dauScale = offsetCaiTrang.getDau(trangthai).scale;
        }

        if (dangCuoiThu()) {

            float thuX = x + chanX;
            float thuY = y + chanY + thuCuoi.getThuY(trangthai);

            veNhanVat(batch, veChan, thuX, thuY, chanScale, flip);

            float baseX = thuX - thuCuoi.getMountX();
            float baseY = thuY - thuCuoi.getMountY();

            float finalThanX = thanX + thuCuoi.getThanX(trangthai);
            float finalThanY = thanY + thuCuoi.getThanY(trangthai);

            int stateIndex = getStateIndex(trangthai);

            float[][][] mountOffset = gioiTinh.equals("nam") ? dauMountOffsetNam : dauMountOffsetNu;

            float mountDX = mountOffset[kieuToc][stateIndex][0];
            float mountDY = mountOffset[kieuToc][stateIndex][1];

            if (flip) mountDX = -mountDX;

            float finalDauX = dauX + thuCuoi.getDauX(trangthai) + mountDX;
            float finalDauY = dauY + thuCuoi.getDauY(trangthai) + mountDY;

            if (caiTrang != null && matNaDangMac != null) {
                Offset_Cai_Trang offsetCT = Xu_Ly_Cai_Trang.getOffset(matNaDangMac.getId());
                if (offsetCT != null) {
                    Offset_Trang_Phuc cuoiOff = offsetCT.getDauCuoiThu(trangthai);
                    if (cuoiOff != null) {
                        float dx = flip ? -cuoiOff.offsetX : cuoiOff.offsetX;
                        // Reset về rawDauX để tránh double-offset
                        finalDauX = rawDauX + thuCuoi.getDauX(trangthai) + dx;
                        finalDauY = rawDauY + thuCuoi.getDauY(trangthai) + cuoiOff.offsetY;
                        dauScale  = cuoiOff.scale;
                    }
                }
            }

            veNhanVat(batch, veThan, baseX + finalThanX, baseY + finalThanY + hoatAnhThat, thanScale, flip);

            veNhanVat(batch, veDau, baseX + finalDauX, baseY + finalDauY + dauDiChuyen + hoatAnhThat, dauScale, flip);

            layout.setText(font, tenNhanVat);

            float textX = baseX;
            float textY = baseY + finalDauY + 50f;

            if (!UI_STATE.dangFocus_NPC) {
                font.draw(batch, tenNhanVat, textX - layout.width / 2f, textY);
            }

        } else {
            layout.setText(font, tenNhanVat);

            float textX = x;
            float textY = y + dauY + 50f;

            if (!UI_STATE.dangFocus_NPC) {
                font.draw(batch, tenNhanVat, textX - layout.width / 2f, textY);
            }

            veNhanVat(batch, veChan, x + chanX, y + chanY, chanScale, flip);
            veNhanVat(batch, veThan, x + thanX, y + thanY + hoatAnhThat, thanScale, flip);
            veNhanVat(batch, veDau, x + dauX, y + hoatAnhThat + dauY + dauDiChuyen, dauScale, flip);
        }
    }

    public void veNhanVat(Batch batch, Texture texture, float x, float y, float scale, boolean flip){
        if (texture == null) return;

        float w = texture.getWidth() * scale * 0.5f;
        float h = texture.getHeight() * scale * 0.5f;

        float pivotX = w / 2f;
        float pivotY = h / 2f;

        float drawX = x - pivotX;
        float drawY = y - pivotY;

        batch.draw(texture, drawX, drawY, pivotX, pivotY, w, h, 1, 1, 0, 0, 0, texture.getWidth(), texture.getHeight(), flip, false);
    }

    private void veNhanVatUI(Batch batch, Texture texture, float x, float y, float scale, boolean flip){

        if (texture == null) return;

        float w = texture.getWidth() * scale * 0.5f;
        float h = texture.getHeight() * scale * 0.5f;

        float pivotX = w / 2f;
        float pivotY = h / 2f;

        float drawX = x - pivotX;
        float drawY = y - pivotY;

        batch.draw(texture, drawX, drawY, pivotX, pivotY, w, h, 1, 1, 0, 0, 0, texture.getWidth(), texture.getHeight(), flip, false);
    }

    public void vePreview(Batch batch, float x, float y, float scaleUI) {

        boolean flip = false;

        Texture veDau = trangPhuc.dauDungIm;
        Texture veThan = trangPhuc.thanDungIm;
        Texture veChan = trangPhuc.chanDungIm;

        Offset_Trang_Phuc offsetAo = null;
        Offset_Trang_Phuc offsetQuan = null;

        if (matNaDangMac == null) caiTrang = null;

        if (caiTrang != null) {

            veDau = caiTrang.dauDungIm;

            if (caiTrang.thanDungIm != null) {
                veThan = caiTrang.thanDungIm;
            }

            if (caiTrang.chanDungIm != null) {
                veChan = caiTrang.chanDungIm;
            }

            Offset_Cai_Trang offsetCaiTrang = Xu_Ly_Cai_Trang.getOffset(matNaDangMac.getId());
            if (offsetCaiTrang != null) {

                Offset_Trang_Phuc odThan = offsetCaiTrang.getThan(TRANGTHAI.DUNG_YEN);
                Offset_Trang_Phuc odChan = offsetCaiTrang.getChan(TRANGTHAI.DUNG_YEN);

                if (odThan != null) offsetAo = odThan;
                if (odChan != null) offsetQuan = odChan;
            }
        }

        if (aoDangMac != null && (caiTrang == null || caiTrang.thanDungIm == null)) {
            Offset_Quan_Ao offsetQuanAo = Xu_Ly_Quan_Ao.getQuanAo(aoDangMac.getId());
            if (offsetQuanAo != null) offsetAo = offsetQuanAo.getOffset(TRANGTHAI.DUNG_YEN);
        }

        if (quanDangMac != null && (caiTrang == null || caiTrang.chanDungIm == null)) {
            Offset_Quan_Ao offsetQuanAo = Xu_Ly_Quan_Ao.getQuanAo(quanDangMac.getId());
            if (offsetQuanAo != null) offsetQuan = offsetQuanAo.getOffset(TRANGTHAI.DUNG_YEN);
        }

        float chanX = 0;
        float chanY = 0;
        float chanScale = scaleUI;

        float thanX = 0;
        float thanY = 0;
        float thanScale = scaleUI;

        if(offsetQuan != null){
            chanX = offsetQuan.offsetX * scaleUI;
            chanY = offsetQuan.offsetY * scaleUI;
            chanScale = offsetQuan.scale * scaleUI;
        }

        if(offsetAo != null){
            thanX = offsetAo.offsetX * scaleUI;
            thanY = offsetAo.offsetY * scaleUI;
            thanScale = offsetAo.scale * scaleUI;
        }

        float[] dauBase = gioiTinh.equals("nam") ? dauBaseNam[kieuToc] : dauBaseNu[kieuToc];
        float dauX = dauBase[0] * scaleUI;
        float dauY = dauBase[1] * scaleUI;
        float dauScale = scaleUI;

        if (caiTrang != null && matNaDangMac != null) {
            Offset_Cai_Trang offsetCaiTrang = Xu_Ly_Cai_Trang.getOffset(matNaDangMac.getId());
            if (offsetCaiTrang != null) {
                Offset_Trang_Phuc offsetCaiTrangDau = offsetCaiTrang.getDau(TRANGTHAI.DUNG_YEN);
                if (offsetCaiTrangDau != null) {
                    dauX += offsetCaiTrangDau.offsetX * scaleUI;
                    dauY += offsetCaiTrangDau.offsetY * scaleUI;
                    dauScale = offsetCaiTrangDau.scale * scaleUI;
                }
            }
        }

        veNhanVatUI(batch, veChan, x + chanX, y + chanY, chanScale, flip);
        veNhanVatUI(batch, veThan, x + thanX, y + thanY + hoatAnhThat, thanScale, flip);
        veNhanVatUI(batch, veDau, x + dauX, y + hoatAnhThat + dauY, dauScale, flip);
    }
}
