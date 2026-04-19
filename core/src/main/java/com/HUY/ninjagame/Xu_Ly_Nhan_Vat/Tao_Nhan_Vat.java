package com.HUY.ninjagame.Xu_Ly_Nhan_Vat;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.Item.Item;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
import com.HUY.ninjagame.Xu_Ly_Outfit.*;
import com.HUY.ninjagame.network.DTO.NhanVatTraVe;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Tao_Nhan_Vat {
    private Di_Chuyen diChuyen;
    private Trang_Phuc trangPhuc;

    private int frame = 0;
    private float timeDoiFrame = 0;

    private float timeDoiHoatAnh = 0;
    private float hoatAnhDungIm = -1;
    private float hoatAnhThat;

    private int dauFrame = 0;
    private float timeNhun = 0f;
    private float[] dauOffset = {0f, 2f, 0f, -2f, 0f};

    private Item aoDangMac;
    private Item quanDangMac;

    private Thu_Cuoi thuCuoi;

    public Tao_Nhan_Vat(Di_Chuyen diChuyen){
        this.diChuyen = diChuyen;

        this.trangPhuc = new Trang_Phuc();

        String aoId = DuLieuHeThong.getUserTraVe().aoId;
        String quanId = DuLieuHeThong.getUserTraVe().quanId;

        Item ao = Item_Test.getItem(aoId);
        Item quan = Item_Test.getItem(quanId);

        if (ao == null) {
            ao = Item_Test.getItem("ao_0x");
        }
        if (quan == null) {
            quan = Item_Test.getItem("quan_0x");
        }

        equipItemWithoutSaving(ao);
        equipItemWithoutSaving(quan);

        String itemId = DuLieuHeThong.getUserTraVe().thuCuoiId;
        Item item = Item_Test.getItem(itemId);

        if(item != null){
            cuoiThu(item.getId());
        }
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

        if(item.getLoaiTrangBi() == LoaiTrangBi.AO){

            if(aoDangMac == item) return;

            aoDangMac = item;
            trangPhuc.thayAo(item.getPathTrangPhuc());
        }

        if(item.getLoaiTrangBi() == LoaiTrangBi.QUAN){

            if(quanDangMac == item) return;

            quanDangMac = item;
            trangPhuc.thayQuan(item.getPathTrangPhuc());
        }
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

        if(item.getLoaiTrangBi() == LoaiTrangBi.AO){

            if(aoDangMac == item) return;

            aoDangMac = item;
            trangPhuc.thayAo(item.getPathTrangPhuc());
            DuLieuHeThong.getDuLieuNguoiChoi().setAoId(item.getId());
        }

        if(item.getLoaiTrangBi() == LoaiTrangBi.QUAN){

            if(quanDangMac == item) return;

            quanDangMac = item;
            trangPhuc.thayQuan(item.getPathTrangPhuc());
            DuLieuHeThong.getDuLieuNguoiChoi().setQuanId(item.getId());
        }

        if(item.getLoaiTrangBi() == LoaiTrangBi.THU_CUOI){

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

        if (aoDangMac != null)
            offsetAo = aoDangMac.getOffset(trangthai);

        if (quanDangMac != null)
            offsetQuan = quanDangMac.getOffset(trangthai);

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

        float dauX = flip ? -1f : 2f;
        float dauY = 42f;
        float dauDiChuyen = 0f;
        if (trangthai == TRANGTHAI.DI_CHUYEN) {
            dauDiChuyen = dauOffset[dauFrame];
            dauX = flip ? -6f : 5f;
            dauY = 40f;
        }

        if (dangCuoiThu()) {

            float thuX = x + chanX;
            float thuY = y + chanY + thuCuoi.getThuY(trangthai);

            veNhanVat(batch, veChan, thuX, thuY, chanScale, flip);

            float baseX = thuX - thuCuoi.getMountX();
            float baseY = thuY - thuCuoi.getMountY();

            float finalThanX = thanX + thuCuoi.getThanX(trangthai);
            float finalThanY = thanY + thuCuoi.getThanY(trangthai);

            float finalDauX = dauX + thuCuoi.getDauX(trangthai);
            float finalDauY = dauY + thuCuoi.getDauY(trangthai);

            veNhanVat(batch, veThan, baseX + finalThanX, baseY + finalThanY + hoatAnhThat, thanScale, flip);

            veNhanVat(batch, veDau, baseX + finalDauX, baseY + finalDauY + dauDiChuyen + hoatAnhThat, 1, flip);
        } else {

            veNhanVat(batch, veChan, x + chanX, y + chanY, chanScale, flip);
            veNhanVat(batch, veThan, x + thanX, y + thanY + hoatAnhThat, thanScale, flip);
            veNhanVat(batch, veDau, x + dauX, y + hoatAnhThat + dauY + dauDiChuyen,1, flip);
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

    public void setFromPreview(NhanVatTraVe nv) {

        if (nv == null) return;

        // reset item cũ
        aoDangMac = null;
        quanDangMac = null;

        // áo
        Item ao = Item_Test.getItem(nv.aoId);
        if (ao == null) ao = Item_Test.getItem("ao_0x");

        equipItemWithoutSaving(ao);

        // quần
        Item quan = Item_Test.getItem(nv.quanId);
        if (quan == null) quan = Item_Test.getItem("quan_0x");

        equipItemWithoutSaving(quan);

        // thú cưỡi
        if (nv.thuCuoiId != null) {
            Item item = Item_Test.getItem(nv.thuCuoiId);
            if (item != null) {
                cuoiThu(item.getId());
            }
        } else {
            xuongThu();
        }

        // reset animation
        frame = 0;
        timeDoiFrame = 0;
        timeDoiHoatAnh = 0;
    }

    public void vePreview(Batch batch, float x, float y, float scaleUI) {

        boolean flip = false;

        Texture veDau = trangPhuc.dauDungIm;
        Texture veThan = trangPhuc.thanDungIm;
        Texture veChan = trangPhuc.chanDungIm;

        Offset_Trang_Phuc offsetAo = null;
        Offset_Trang_Phuc offsetQuan = null;

        if (aoDangMac != null)
            offsetAo = aoDangMac.getOffset(TRANGTHAI.DUNG_YEN);

        if (quanDangMac != null)
            offsetQuan = quanDangMac.getOffset(TRANGTHAI.DUNG_YEN);

        float chanX = 0;
        float chanY = 0;
        float chanScale = 1;

        float thanX = 0;
        float thanY = 0;
        float thanScale = 1;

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

        float dauX = 2f;
        float dauY = 42f;

        veNhanVatUI(batch, veChan, x + chanX, y + chanY, chanScale, flip);
        veNhanVatUI(batch, veThan, x + thanX, y + thanY + hoatAnhThat, thanScale, flip);
        veNhanVatUI(batch, veDau, x + dauX, y + hoatAnhThat + dauY, scaleUI, flip);
    }
}
