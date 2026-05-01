package com.HUY.ninjagame.Ban_Than;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.He_thong.Button_Vuong;
import com.HUY.ninjagame.Item.*;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;

public class Trang_Bi {
    private Texture trangBi;
    private Texture oThuong;
    private Texture oDuocChon;

    private Texture nutThoatTruoc, nutThoatSau;
    private Rectangle nutThoat;
    private BitmapFont font;
    private GlyphLayout layout;

    private int thoat = -1;
    private boolean bamThoat = false;
    private boolean daThoat = false;

    private static final int ROWS = 5;
    private static final int COLS = 2;
    private static final int phuKien = 6;
    private static final float SLOT_SIZE = 50;
    private static final float SLOT_PADDING_X = 235;
    private static final float phuKien_PADDING_X = 7;
    private static final float SLOT_PADDING_Y = 5;

    private Rectangle[][] slots;
    private Rectangle[] slotPhuKien;
    private int selectedRow = -1;
    private int selectedCol = -1;

    private BitmapFont fontTrangBi;

    private Loai_Item[][] trangBiTypes;
    private Loai_Item[] phuKienTypes;

    private Item[][] items;
    private Item[] itemsPhuKien;

    private Ve_Thong_Tin_Item veThongTinItem;
    private Chi_So_Item chiSoItem;
    private Rectangle rectThongTin;

    private BitmapFont fontTenItem;
    private BitmapFont fontThongTinItem;

    private Item itemDangChon = null;

    private Button_Vuong hudItem;
    private Ve_Hanh_Trang hanhTrang;

    private Tao_Nhan_Vat nhanVat;

    public Trang_Bi(Tao_Nhan_Vat nhanVat, Ve_Hanh_Trang hanhTrang) {

        this.nhanVat = nhanVat;
        this.hanhTrang = hanhTrang;

        trangBi = new Texture("tinhnang/trangbi.png");
        oThuong = new Texture("tinhnang/oden_up.png");
        oDuocChon = new Texture("tinhnang/oden_down.png");

        nutThoatTruoc = new Texture("anh_nen/nutnho_up.png");
        nutThoatSau = new Texture("anh_nen/nutnho_down.png");
        nutThoat = new Rectangle(880, 0, 130, 40);
        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 20;
        parameter.color = Color.GOLD;
        parameter.characters = "Đ ó n g";
        font = generator.generateFont(parameter);

        parameter.size = 15;
        parameter.color = Color.GRAY;
        parameter.characters = "n ó n á o g ă t a y q u ầ i à v ũ k h í ò c ổ ẫ b ộ ù ú ô m ặ ạ j r ắ í p";
        fontTrangBi = generator.generateFont(parameter);

        parameter.size = 20;
        parameter.color = Color.WHITE;
        parameter.characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ Á"
            + "abcdefghijklmnopqrstuvwxyz"
            + "0123456789"
            + "àáạảãâầấậẩẫăằắặẳẵ"
            + "èéẹẻẽêềếệểễ"
            + "ìíịỉĩ"
            + "òóọỏõôồốộổỗơờớợởỡ"
            + "ùúụủũưừứựửữ"
            + "ỳýỵỷỹ"
            + "đĐ"
            + " !@#$%^&*()-_=+[]{};:'\",.<>?/\\|`~";
        fontTenItem = generator.generateFont(parameter);

        parameter.size = 16;
        parameter.color = Color.WHITE;
        parameter.characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ Á"
            + "abcdefghijklmnopqrstuvwxyz"
            + "0123456789"
            + "àáạảãâầấậẩẫăằắặẳẵ"
            + "èéẹẻẽêềếệểễ"
            + "ìíịỉĩ"
            + "òóọỏõôồốộổỗơờớợởỡ"
            + "ùúụủũưừứựửữ"
            + "ỳýỵỷỹ"
            + "đĐ"
            + " !@#$%^&*()-_=+[]{};:'\",.<>?/\\|`~";
        fontThongTinItem = generator.generateFont(parameter);
        generator.dispose();

        trangBiTypes = new Loai_Item[ROWS][COLS];
        phuKienTypes = new Loai_Item[phuKien];

        trangBiTypes[0][0] = Loai_Item.NON;
        trangBiTypes[1][0] = Loai_Item.AO;
        trangBiTypes[2][0] = Loai_Item.GANG_TAY;
        trangBiTypes[3][0] = Loai_Item.QUAN;
        trangBiTypes[4][0] = Loai_Item.GIAY;
        trangBiTypes[0][1] = Loai_Item.VU_KHI;
        trangBiTypes[1][1] = Loai_Item.VONG_CO;
        trangBiTypes[2][1] = Loai_Item.NHAN;
        trangBiTypes[3][1] = Loai_Item.BOI;
        trangBiTypes[4][1] = Loai_Item.BUA;

        phuKienTypes[0] = Loai_Item.THU_NUOI;
        phuKienTypes[1] = Loai_Item.MAT_NA;
        phuKienTypes[2] = Loai_Item.NINJA_YOROI;
        phuKienTypes[3] = Loai_Item.GIA_TOC;
        phuKienTypes[4] = Loai_Item.MAT;
        phuKienTypes[5] = Loai_Item.BI_KIP;

        slots = new Rectangle[ROWS][COLS];

        float startX = 344;
        float startY = 390;

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                float x = startX + col * (SLOT_SIZE + SLOT_PADDING_X);
                float y = startY - row * (SLOT_SIZE + SLOT_PADDING_Y);
                slots[row][col] = new Rectangle(x, y, SLOT_SIZE, SLOT_SIZE);
            }
        }

        slotPhuKien = new Rectangle[phuKien];

        float startXPhuKien = 344;
        float yPhuKien = 113;

        for (int i = 0; i < phuKien; i++) {
            float x = startXPhuKien + i * (SLOT_SIZE + phuKien_PADDING_X);
            slotPhuKien[i] = new Rectangle(x, yPhuKien, SLOT_SIZE, SLOT_SIZE);
        }

        items = new Item[ROWS][COLS];
        itemsPhuKien = new Item[phuKien];

        rectThongTin = new Rectangle(404, 172, 4.3f * SLOT_SIZE, 3 * SLOT_SIZE);

        veThongTinItem = new Ve_Thong_Tin_Item(
            rectThongTin,
            rectThongTin.x,
            rectThongTin.y + rectThongTin.height,
            10f,
            1f,
            10f
        );

        hudItem = new Button_Vuong(new String[]{"Cất vào \nhành trang"}, "C ấ t v à o h à n g r ");

        String aoId = DuLieuHeThong.getDuLieuNguoiChoi().getAoId();
        if (aoId != null) {
            Item ao = Item_Test.getItem(aoId);
            if (ao != null) {
                equipItem(ao);
            }
        }

        String quanId = DuLieuHeThong.getDuLieuNguoiChoi().getQuanId();
        if (quanId != null) {
            Item quan = Item_Test.getItem(quanId);
            if (quan != null) {
                equipItem(quan);
            }
        }

        String matNaId = DuLieuHeThong.getDuLieuNguoiChoi().getMatNaId();
        if (matNaId != null) {
            Item matNa = Item_Test.getItem(matNaId);
            if (matNa != null) {
                equipItem(matNa);
            }
        }
    }

    public void xuLyClick() {

        int mouseX = Gdx.input.getX();
        int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        if (Gdx.input.justTouched()) {
            if (nutThoat.contains(mouseX, mouseY)) {
                bamThoat = true;
            }
        }

        if (bamThoat && Gdx.input.isTouched()) {
            thoat = nutThoat.contains(mouseX, mouseY) ? 0 : -1;
        }

        if (bamThoat && !Gdx.input.isTouched()) {
            if (nutThoat.contains(mouseX, mouseY)) {
                daThoat = true;
            }
            bamThoat = false;
            thoat = -1;
        }

        if (hudItem.isDangMo()) return;

        if (Gdx.input.justTouched()) {

            for (int row = 0; row < ROWS; row++) {
                for (int col = 0; col < COLS; col++) {

                    if (slots[row][col].contains(mouseX, mouseY)) {
                        selectedRow = row;
                        selectedCol = col;
                        return;
                    }
                }
            }

            for (int i = 0; i < phuKien; i++) {
                if (slotPhuKien[i].contains(mouseX, mouseY)) {
                    selectedRow = -2;
                    selectedCol = i;
                    return;
                }
            }
        }

        Item item = getSelectedItem();
        if (item != itemDangChon) {
            itemDangChon = item;
            if (item != null) {
                chiSoItem = new Chi_So_Item(item, nhanVat, false);
                veThongTinItem.capNhat(chiSoItem, fontTenItem, fontThongTinItem);
            } else {
                veThongTinItem.xoaTat();
            }
        }
        veThongTinItem.xuLyClick();
    }

    public void xuLyPhim(){

        if (Gdx.input.isKeyJustPressed(Input.Keys.F2)){
            daThoat = true;
        }

        hudItem.xuLyKeo();

        if (hudItem.isDangMo()) {

            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            int action = hudItem.xuLyPhim();

            if (action == -1) {
                action = hudItem.xuLyClick(mouseX, mouseY,
                    Gdx.input.justTouched(), Gdx.input.isTouched());
            }

            if (Gdx.input.isKeyJustPressed(Input.Keys.F2)) {
                hudItem.dong();
                return;
            }

            if (Gdx.input.justTouched()) {

                boolean clickHud = hudItem.clickTrung(mouseX, mouseY);

                if (!clickHud) {
                    hudItem.dong();
                    return;
                }
            }

            if (action != -1) {
                xuLyAction(action);
                hudItem.dong();
            }

            return;
        }

        Item item = getSelectedItem();

        if(item != null){
            if(Gdx.input.isKeyJustPressed(Input.Keys.F1) || Gdx.input.isKeyJustPressed(Input.Keys.ENTER)){
                hudItem.mo();
            }
        }
    }

    private void xuLyAction(int action){

        Item item = getSelectedItem();
        if(item == null) return;

        if(action == 0){

            Loai_Item loaiItem = null;

            if(selectedRow >=0){
                loaiItem = trangBiTypes[selectedRow][selectedCol];
                items[selectedRow][selectedCol] = null;
            }
            else if(selectedRow == -2){
                loaiItem = phuKienTypes[selectedCol];
                itemsPhuKien[selectedCol] = null;
            }

            if(loaiItem == Loai_Item.AO){
                Item defaultAo = Item_Test.getItem("ao_0x_" + nhanVat.getGioiTinh());
                nhanVat.macItem(defaultAo);
                DuLieuHeThong.getDuLieuNguoiChoi().setAoId(null);
            }

            if(loaiItem == Loai_Item.QUAN){
                Item defaultQuan = Item_Test.getItem("quan_0x_" + nhanVat.getGioiTinh());
                nhanVat.macItem(defaultQuan);
                DuLieuHeThong.getDuLieuNguoiChoi().setQuanId(null);
            }

            if (loaiItem == Loai_Item.MAT_NA) {
                nhanVat.thaoMatNa();
                DuLieuHeThong.getDuLieuNguoiChoi().setMatNaId(null);
            }
            hanhTrang.addItem(item);
        }
    }

    private void resetSelect(){
        selectedRow = -1;
        selectedCol = -1;
        itemDangChon = null;
    }

    public boolean isDaThoat() {
        if (daThoat) {
            daThoat = false;
            resetSelect();
            veThongTinItem.xoaTat();
            return true;
        }
        return false;
    }

    public Item getSelectedItem(){

        if(selectedRow >=0){
            return items[selectedRow][selectedCol];
        }

        if(selectedRow == -2){
            return itemsPhuKien[selectedCol];
        }

        return null;
    }

    public void ve(Batch batch) {
        batch.draw(trangBi, (Gdx.graphics.getWidth() / 2f) - (trangBi.getWidth() / 2f), (Gdx.graphics.getHeight() / 2f) - (trangBi.getHeight() / 2f));

        Texture nut = (thoat == 0) ? nutThoatSau : nutThoatTruoc;
        batch.draw(nut, nutThoat.x, nutThoat.y, nutThoat.width, nutThoat.height);

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {

                Rectangle slot = slots[row][col];

                if (row == selectedRow && col == selectedCol) {
                    batch.draw(oDuocChon, slot.x, slot.y, slot.width, slot.height);
                } else {
                    batch.draw(oThuong, slot.x, slot.y, slot.width, slot.height);
                }

                Item item = items[row][col];

                if(item == null){
                    Loai_Item type = trangBiTypes[row][col];
                    if (type != null) {
                        String text = type.getDisplayName();
                        layout.setText(fontTrangBi, text);

                        float textX = slot.x + (slot.width - layout.width) / 2f;
                        float textY = slot.y + (slot.height + layout.height) / 2f;

                        fontTrangBi.draw(batch, layout, textX, textY);
                    }
                }else{
                    batch.draw(item.getIcon(), slot.x + 10, slot.y + 10, slot.width - 22f, slot.height - 22f);
                }
            }
        }

        for (int i = 0; i < phuKien; i++) {
            Rectangle slot = slotPhuKien[i];

            if (selectedRow == -2 && selectedCol == i) {
                batch.draw(oDuocChon, slot.x, slot.y, slot.width, slot.height);
            } else {
                batch.draw(oThuong, slot.x, slot.y, slot.width, slot.height);
            }

            Item item = itemsPhuKien[i];

            if(item == null){
                Loai_Item type = phuKienTypes[i];
                if (type != null) {

                    String text = type.getDisplayName();
                    layout.setText(fontTrangBi, text);

                    float textX = slot.x + (slot.width - layout.width) / 2f;
                    float textY = slot.y + (slot.height + layout.height) / 2f;

                    fontTrangBi.draw(batch, layout, textX, textY);
                }
            }else{
                batch.draw(item.getIcon(), slot.x + 10, slot.y + 10, slot.width - 22f, slot.height - 22f);
            }
        }

        nhanVat.vePreview(batch, 495f, 350f, 1.0f);

        veThongTinItem.ve(batch);

        String text = "Đóng";
        layout.setText(font, text);

        float textX = nutThoat.x + (nutThoat.width - layout.width) / 2f;
        float textY = nutThoat.y + (nutThoat.height + layout.height) / 2f;

        font.draw(batch, layout, textX, textY);

        hudItem.ve(batch);
    }

    public Item equipItem(Item item){

        for(int row=0; row<ROWS; row++){
            for(int col=0; col<COLS; col++){

                if(trangBiTypes[row][col] == item.getLoaiTrangBi()){

                    Item oldItem = items[row][col];
                    items[row][col] = item;

                    nhanVat.macItem(item);

                    return oldItem;
                }
            }
        }

        for(int i=0;i<phuKien;i++){
            if(phuKienTypes[i] == item.getLoaiTrangBi()){
                Item old = itemsPhuKien[i];
                itemsPhuKien[i] = item;

                nhanVat.macItem(item);

                return old;
            }
        }

        return item;
    }

    public void setHanhTrang(Ve_Hanh_Trang hanhTrang){
        this.hanhTrang = hanhTrang;

        if (this.hanhTrang != null) {
            String aoId = DuLieuHeThong.getDuLieuNguoiChoi().getAoId();
            if (aoId != null) {
                Item ao = Item_Test.getItem(aoId);
                if (ao != null) {
                    hanhTrang.removeItem(ao);
                }
            }

            String quanId = DuLieuHeThong.getDuLieuNguoiChoi().getQuanId();
            if (quanId != null) {
                Item quan = Item_Test.getItem(quanId);
                if (quan != null) {
                    hanhTrang.removeItem(quan);
                }
            }

            String matNaId = DuLieuHeThong.getDuLieuNguoiChoi().getMatNaId();
            if (matNaId != null) {
                Item matNa = Item_Test.getItem(matNaId);
                if (matNa != null) {
                    hanhTrang.removeItem(matNa);
                }
            }
        }
    }
}
