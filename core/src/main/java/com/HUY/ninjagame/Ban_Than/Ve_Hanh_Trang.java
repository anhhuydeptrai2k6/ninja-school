package com.HUY.ninjagame.Ban_Than;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.HUD_FULL.HUD_Item;
import com.HUY.ninjagame.Item.Item;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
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

import java.text.DecimalFormat;

public class Ve_Hanh_Trang {
    private Texture hanhTrang;
    private Texture oThuong;
    private Texture oSang;

    private static int ROWS = 5;
    private static int COLS = 6;
    private static float SLOT_SIZE = 56;

    private Rectangle[][] slots;
    private int selectedRow = -1;
    private int selectedCol = -1;

    private Texture nutThoatTruoc, nutThoatSau;
    private Rectangle nutThoat;
    private BitmapFont font;
    private GlyphLayout layout;

    private int thoat = -1;
    private boolean bamThoat = false;
    private boolean daThoat = false;

    private Item[][] items;
    private HUD_Item hudItem;

    private Trang_Bi trangBi;
    private Thu_Cuoi thuCuoi;
    private Tao_Nhan_Vat nhanVat;

    private DuLieuNguoiChoi duLieuNguoiChoi = DuLieuHeThong.getDuLieuNguoiChoi();
    private BitmapFont fontTien;
    private BitmapFont fontLuong;
    private DecimalFormat decimalFormat = new DecimalFormat("#,###");

    public Ve_Hanh_Trang(Trang_Bi trangBi, Thu_Cuoi thuCuoi, Tao_Nhan_Vat nhanVat) {
        this.trangBi = trangBi;
        this.nhanVat = nhanVat;
        this.thuCuoi = thuCuoi;

        hanhTrang = new Texture("ruongdo/hanhtrang.jpg");
        oThuong = new Texture("ruongdo/obinhthuong.png");
        oSang = new Texture("ruongdo/osang.png");

        nutThoatTruoc = new Texture("anh_nen/nutnho_up.png");
        nutThoatSau = new Texture("anh_nen/nutnho_down.png");
        nutThoat = new Rectangle(880, 0, 130, 40);
        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 20;
        parameter.color = Color.GOLD;
        parameter.characters = "Đóng";
        font = generator.generateFont(parameter);

        parameter.size = 16;
        parameter.color = Color.WHITE;
        parameter.borderWidth = 0.5f;
        parameter.borderColor = Color.WHITE;
        parameter.characters = "Yên: 0123456789 Xu: 0123456789 .";
        fontTien = generator.generateFont(parameter);

        parameter.size = 16;
        parameter.color = Color.GOLD;
        parameter.borderWidth = 0.5f;
        parameter.borderColor = Color.GOLD;
        parameter.characters = "Lượng: 0123456789 .";
        fontLuong = generator.generateFont(parameter);

        decimalFormat.setGroupingSize(3);
        decimalFormat.setGroupingUsed(true);

        generator.dispose();

        slots = new Rectangle[ROWS][COLS];

        float startX = 208;
        float startY = 379;

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {

                float x = startX + col * SLOT_SIZE;
                float y = startY - row * SLOT_SIZE;

                slots[row][col] = new Rectangle(x, y, SLOT_SIZE, SLOT_SIZE);
            }
        }

        items = new Item[ROWS][COLS];

        addItem(Item_Test.ao_9x);
        addItem(Item_Test.quan_9x);
        addItem(Item_Test.ao_0x);
        addItem(Item_Test.quan_0x);
        addItem(Item_Test.soi_trang);
        addItem(Item_Test.soi_den);
        addItem(Item_Test.bach_ho);

        hudItem = new HUD_Item(new String[]{"Sử dụng", "Bỏ ra đất", "Sắp xếp"});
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
        }

        Item itemCat = thuCuoi.layItemDaCat();
        if(itemCat != null){
            addItem(itemCat);
            resetSelect();
        }
    }

    public void xuLyPhim(){

        if (Gdx.input.isKeyJustPressed(Input.Keys.F2)){
            daThoat = true;
        }

        hudItem.xuLyKeo();

        if(hudItem.isDangMo()){

            int action = hudItem.xuLyPhim();

            if(action == -1){
                int mouseX = Gdx.input.getX();
                int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
                action = hudItem.xuLyClick(mouseX, mouseY);
            }

            if(action != -1){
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

        switch(action){

            case 0:
                LoaiTrangBi loai = item.getLoaiTrangBi();

                if(loai == LoaiTrangBi.THU_CUOI || loai == LoaiTrangBi.GIAP_THU || loai == LoaiTrangBi.DAY_CUONG || loai == LoaiTrangBi.YEN || loai == LoaiTrangBi.TRANG_SUC){

                    Item oldThu = thuCuoi.equipItem(item, nhanVat);

                    if(oldThu != item){
                        if(oldThu != null) addItem(oldThu);
                        removeSelectedItem();
                    }

                } else {

                    Item old = trangBi.equipItem(item);

                    if(old != item){
                        if(old != null) addItem(old);
                        removeSelectedItem();
                    }
                }

                break;

            case 1:
                removeSelectedItem();
                break;

            case 2:
                break;
        }
    }

    public void addItem(Item item){
        for(int row=0; row<ROWS; row++){
            for(int col=0; col<COLS; col++){
                if(items[row][col] == null){
                    items[row][col] = item;
                    return;
                }
            }
        }
    }

    public void removeItem(Item item){
        for(int row=0; row<ROWS; row++){
            for(int col=0; col<COLS; col++){
                if(items[row][col] == item){
                    items[row][col] = null;
                    return;
                }
            }
        }
    }

    private void resetSelect(){
        selectedRow = -1;
        selectedCol = -1;
    }

    public boolean isDaThoat() {
        if (daThoat) {
            daThoat = false;
            resetSelect();
            return true;
        }
        return false;
    }

    public void ve (Batch batch) {
        batch.draw(hanhTrang, (Gdx.graphics.getWidth() / 2f) - (hanhTrang.getWidth() / 2f), (Gdx.graphics.getHeight() / 2f) - (hanhTrang.getHeight() / 2f));

        Texture nut = (thoat == 0) ? nutThoatSau : nutThoatTruoc;
        batch.draw(nut, nutThoat.x, nutThoat.y, nutThoat.width, nutThoat.height);

        String text = "Đóng";
        layout.setText(font, text);

        float textX = nutThoat.x + (nutThoat.width - layout.width) / 2f;
        float textY = nutThoat.y + (nutThoat.height + layout.height) / 2f;

        font.draw(batch, layout, textX, textY);

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {

                Rectangle slot = slots[row][col];

                if (row == selectedRow && col == selectedCol) {
                    batch.draw(oSang, slot.x, slot.y, slot.width, slot.height);
                } else {
                    batch.draw(oThuong, slot.x, slot.y, slot.width, slot.height);
                }

                Item item = items[row][col];
                if(item != null){
                    batch.draw(item.getIcon(), slot.x + 10, slot.y + 10, slot.width - 25, slot.height - 25);
                }
            }
        }

        float bgX = (Gdx.graphics.getWidth() / 2f) - (hanhTrang.getWidth() / 2f);
        float bgY = (Gdx.graphics.getHeight() / 2f) - (hanhTrang.getHeight() / 2f);

        String yenText = "Yên: " + decimalFormat.format(duLieuNguoiChoi.getYen());
        String xuText = "Xu: " + decimalFormat.format(duLieuNguoiChoi.getXu());
        String luongText = "Lượng: " + decimalFormat.format(duLieuNguoiChoi.getLuong());

        layout.setText(fontTien, yenText);
        fontTien.draw(batch, layout, bgX + hanhTrang.getWidth() - layout.width - 15f, bgY + 45f);

        fontTien.draw(batch, xuText, bgX + 15f, bgY + 45f);

        layout.setText(fontLuong, luongText);
        fontLuong.draw(batch, layout, bgX + hanhTrang.getWidth() / 2f - layout.width / 2f - 10f, bgY + 20f);

        hudItem.ve(batch);
    }

    public Item getSelectedItem(){
        if(selectedRow < 0 || selectedCol < 0) return null;
        return items[selectedRow][selectedCol];
    }

    public void removeSelectedItem(){
        if(selectedRow >=0 && selectedCol >=0){
            items[selectedRow][selectedCol] = null;
        }
    }

}
