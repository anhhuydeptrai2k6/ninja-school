package com.HUY.ninjagame.Ban_Than;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.He_thong.Button_Vuong;
import com.HUY.ninjagame.He_thong.Toast;
import com.HUY.ninjagame.Item.*;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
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

    private static int ROWS = 6;
    private static int COLS = 6;
    private static float SLOT_SIZE = 56;

    private Rectangle[][] slots;
    private int selectedRow = -1;
    private int selectedCol = -1;

    private static int VIEW_ROWS = 5;
    private float viewX = 208;
    private float viewY = 379 - (4 * SLOT_SIZE);
    private float viewWidth = 6 * SLOT_SIZE;
    private float viewHeight = 5 * SLOT_SIZE;

    private Rectangle viewRect;

    private float offsetY = 0;
    private float offsetTargetY = 0;
    private float Ybandau = 0;
    private boolean dangKeo = false;

    private float startX;
    private float startY;

    private Texture nutThoatTruoc, nutThoatSau;
    private Rectangle nutThoat;
    private BitmapFont font;
    private GlyphLayout layout;

    private int thoat = -1;
    private boolean bamThoat = false;
    private boolean daThoat = false;

    private Item[][] items;
    private Button_Vuong hudItem;
    private Item itemDangChon = null;

    private Trang_Bi trangBi;
    private Thu_Cuoi thuCuoi;
    private Tao_Nhan_Vat nhanVat;

    private DuLieuNguoiChoi duLieuNguoiChoi = DuLieuHeThong.getDuLieuNguoiChoi();
    private BitmapFont fontTien;
    private BitmapFont fontLuong;
    private DecimalFormat decimalFormat = new DecimalFormat("#,###");

    private Ve_Thong_Tin_Item veThongTinItem;
    private Chi_So_Item chiSoItem;
    private Rectangle rectThongTin;

    private BitmapFont fontTenItem;
    private BitmapFont fontThongTinItem;

    private Toast toast = new Toast("", false);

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

        viewRect = new Rectangle(viewX, viewY, viewWidth, viewHeight);

        slots = new Rectangle[ROWS][COLS];

        startX = 208;
        startY = 379;

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {

                float x = startX + col * SLOT_SIZE;
                float y = startY - row * SLOT_SIZE;

                slots[row][col] = new Rectangle(x, y, SLOT_SIZE, SLOT_SIZE);
            }
        }

        items = new Item[ROWS][COLS];

        rectThongTin = new Rectangle(550, 155, 5 * SLOT_SIZE - 15f, 5 * SLOT_SIZE - 5f);

        veThongTinItem = new Ve_Thong_Tin_Item(
            rectThongTin,
            rectThongTin.x,
            rectThongTin.y + rectThongTin.height, // startY = TOP
            10f,   // paddingY
            1f,   // lineGap
            10f    // paddingLeft
        );

        addItem(Item_Test.soi_trang);
        addItem(Item_Test.soi_den);
        addItem(Item_Test.bach_ho);

        hudItem = new Button_Vuong(new String[]{"Sử dụng", "Bỏ ra đất", "Sắp xếp"}, "S ử d ụ n g B ỏ r a đ ấ t S ắ p x ế");
    }

    public void xuLyClick() {

        if (toast.isHienThongBao()) {
            toast.xuLyClick();
            return;
        }

        int mouseX = Gdx.input.getX();
        int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        // ── Nút thoát ──────────────────────────────────────────────────────
        if (Gdx.input.justTouched()) {
            if (nutThoat.contains(mouseX, mouseY)) {
                bamThoat = true;
            }
        }
        if (bamThoat && Gdx.input.isTouched()) {
            thoat = nutThoat.contains(mouseX, mouseY) ? 0 : -1;
        }
        if (bamThoat && !Gdx.input.isTouched()) {
            if (nutThoat.contains(mouseX, mouseY)) daThoat = true;
            bamThoat = false;
            thoat = -1;
        }

        if (hudItem.isDangMo()) return;

        // ── Chọn slot ──────────────────────────────────────────────────────
        if (Gdx.input.justTouched()) {
            for (int row = 0; row < ROWS; row++) {
                for (int col = 0; col < COLS; col++) {
                    if (slots[row][col].contains(mouseX, mouseY)) {
                        if (!viewRect.contains(mouseX, mouseY)) continue;
                        selectedRow = row;
                        selectedCol = col;
                    }
                }
            }
        }

        // ── Kéo slot ───────────────────────────────────────────────────────
        if (Gdx.input.isTouched()) {
            if (viewRect.contains(mouseX, mouseY)) {
                if (!dangKeo) {
                    Ybandau = mouseY;
                    dangKeo = true;
                }
                float deltaY = Ybandau - mouseY;
                offsetY      -= deltaY * 0.6f;
                offsetTargetY = offsetY;
                Ybandau = mouseY;
            }

        } else {
            dangKeo = false;
            updateSlot();

            Rectangle firstRow = slots[0][0];
            Rectangle lastRow  = slots[ROWS - 1][0];

            float firstTop   = firstRow.y + SLOT_SIZE;
            float lastBottom = lastRow.y;
            float viewTop    = viewRect.y + viewRect.height;
            float viewBottom = viewRect.y;

            if (firstTop < viewTop) {
                offsetY += (viewTop - firstTop) * 0.1f;
            } else if (lastBottom > viewBottom) {
                offsetY -= (lastBottom - viewBottom) * 0.1f;
            }
        }

        // ── Cập nhật thông tin item (độc lập, không liên quan slot) ────────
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

        // ── Item bị cắt từ thu cưỡi ────────────────────────────────────────
        Item itemCat = thuCuoi.layItemDaCat();
        if (itemCat != null) {
            addItem(itemCat);
            resetSelect();
        }
    }

    public void xuLyPhim(){

        if (toast.isHienThongBao()) {
            toast.xuLyKeyPress();
            return;
        } else {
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

                if (item.getLevelYeuCau() > nhanVat.getLevel()) {
                    toast = new Toast("Trình độ không đạt yêu cầu", true);
                    return;
                }

                Loai_Item loai = item.getLoaiTrangBi();

                if(loai == Loai_Item.THU_CUOI || loai == Loai_Item.GIAP_THU || loai == Loai_Item.DAY_CUONG || loai == Loai_Item.YEN || loai == Loai_Item.TRANG_SUC){

                    Item oldThu = thuCuoi.equipItem(item, nhanVat);

                    if(oldThu != item){
                        if(oldThu != null) addItem(oldThu);
                        removeSelectedItem();
                    }

                } else {

                    if (item.getGioiTinh() != null && !item.getGioiTinh().equals(nhanVat.getGioiTinh())) {
                        toast = new Toast("Giới tính không phù hợp", true);
                        return;
                    }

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

    private void updateSlot(){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {

                float x = startX + col * SLOT_SIZE;
                float y = startY - row * SLOT_SIZE + offsetY;

                slots[row][col].setPosition(x, y);
            }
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
                    veThongTinItem.xoaTat();
                    return;
                }
            }
        }
    }

    private void resetSelect(){
        selectedRow = -1;
        selectedCol = -1;
        itemDangChon = null;
        veThongTinItem.xoaTat();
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

    public boolean coItem(Item item) {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                Item currentItem = items[row][col];
                if (currentItem != null && currentItem.getId().equals(item.getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean duNgocPhuongHoang() {
        Item[] ds = {
            Item_Test.ngoc_bang_1s,
            Item_Test.ngoc_bang_2s,
            Item_Test.ngoc_bang_3s,
            Item_Test.ngoc_bang_4s,
            Item_Test.ngoc_bang_5s,
            Item_Test.ngoc_bang_6s,
            Item_Test.ngoc_bang_7s,
        };

        for (Item item : ds) {
            if (!coItem(item)) {
                return false;
            }
        }
        return true;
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

        updateSlot();

        batch.flush();
        Gdx.gl.glEnable(GL20.GL_SCISSOR_TEST);

        Gdx.gl.glScissor((int) viewRect.x, (int) viewRect.y, (int) viewRect.width, (int) viewRect.height);

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {

                Rectangle slot = slots[row][col];

                if (row == selectedRow && col == selectedCol) {
                    batch.draw(oSang, slot.x, slot.y, slot.width, slot.height);
                } else {
                    batch.draw(oThuong, slot.x, slot.y, slot.width, slot.height);
                }

                Item item = items[row][col];
                if (item != null) {
                    batch.draw(item.getIcon(), slot.x + 14f, slot.y + 14f, slot.width - 30f, slot.height - 30f);
                }
            }
        }

        batch.flush();
        Gdx.gl.glDisable(GL20.GL_SCISSOR_TEST);

        veThongTinItem.ve(batch);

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
        toast.ve(batch);
    }

    public Item getSelectedItem(){
        if(selectedRow < 0 || selectedCol < 0) return null;
        return items[selectedRow][selectedCol];
    }

    public void removeSelectedItem(){
        if(selectedRow >=0 && selectedCol >=0){
            items[selectedRow][selectedCol] = null;
            itemDangChon = null;
            veThongTinItem.xoaTat();
        }
    }

}
