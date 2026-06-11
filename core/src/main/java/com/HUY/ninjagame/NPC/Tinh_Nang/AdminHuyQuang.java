package com.HUY.ninjagame.NPC.Tinh_Nang;

import com.HUY.ninjagame.Ban_Than.Ve_Hanh_Trang;
import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.He_thong.Button_Vuong;
import com.HUY.ninjagame.He_thong.Toast;
import com.HUY.ninjagame.He_thong.Toast_Ingame;
import com.HUY.ninjagame.Item.*;
import com.HUY.ninjagame.NPC.UI_STATE;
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

public class AdminHuyQuang {

    private Tao_Nhan_Vat nhanVat;
    private Ve_Hanh_Trang hanhTrang;
    private Toast toast;

    private Button_Vuong hud;
    private boolean dangMo = false;
    private boolean dangMoShop = false;

    private Texture background, oThuong, oSang;

    private static int ROWS = 5, COLS = 6;
    private static float SLOT_SIZE = 56;

    private Rectangle[][] slots;
    private Item[][] items;

    private int selectedRow = -1, selectedCol = -1;

    private float startX = 208, startY = 379;

    private float offsetY = 0, Ybandau = 0;
    private boolean dangKeo = false;

    private Rectangle viewRect;

    private DuLieuNguoiChoi duLieuNguoiChoi = DuLieuHeThong.getDuLieuNguoiChoi();
    private BitmapFont fontTien;
    private BitmapFont fontLuong;
    private DecimalFormat decimalFormat = new DecimalFormat("#,###");

    // ====== INFO ITEM (GIỐNG HÀNH TRANG) ======
    private Ve_Thong_Tin_Item veThongTinItem;
    private Chi_So_Item chiSoItem;
    private Rectangle rectThongTin;

    private BitmapFont fontTenItem;
    private BitmapFont fontThongTinItem;

    private Item itemDangChon = null;

    // ====== BUTTON ======
    private Button_Vuong hudItem;

    private Texture nutThoatTruoc, nutThoatSau;
    private Rectangle nutThoat;
    private int thoat = -1;
    private boolean bamThoat = false;

    private BitmapFont font;
    private GlyphLayout layout;

    public AdminHuyQuang(Tao_Nhan_Vat nhanVat, Ve_Hanh_Trang hanhTrang) {

        this.nhanVat = nhanVat;
        this.hanhTrang = hanhTrang;
        toast = new Toast("", false);
        decimalFormat.setGroupingSize(3);
        decimalFormat.setGroupingUsed(true);

        hud = new Button_Vuong(
            new String[]{"Shop item VIP"},
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 "
        );

        background = new Texture("ruongdo/hanhtrang.jpg");
        oThuong = new Texture("ruongdo/obinhthuong.png");
        oSang = new Texture("ruongdo/osang.png");

        nutThoatTruoc = new Texture("anh_nen/nutnho_up.png");
        nutThoatSau = new Texture("anh_nen/nutnho_down.png");
        nutThoat = new Rectangle(880, 0, 130, 40);

        viewRect = new Rectangle(208, 379 - (4 * SLOT_SIZE), 6 * SLOT_SIZE, 5 * SLOT_SIZE);

        slots = new Rectangle[ROWS][COLS];
        items = new Item[ROWS][COLS];

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                float x = startX + c * SLOT_SIZE;
                float y = startY - r * SLOT_SIZE;
                slots[r][c] = new Rectangle(x, y, SLOT_SIZE, SLOT_SIZE);
            }
        }

        // ====== INFO PANEL ======
        rectThongTin = new Rectangle(550, 155, 5 * SLOT_SIZE - 15f, 5 * SLOT_SIZE - 5f);

        veThongTinItem = new Ve_Thong_Tin_Item(
            rectThongTin,
            rectThongTin.x,
            rectThongTin.y + rectThongTin.height,
            10f, 1f, 10f
        );

        layout = new GlyphLayout();

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 20;
        parameter.color = Color.GOLD;
        parameter.characters = "Đóng";
        font = generator.generateFont(parameter);

        parameter.size = 20;
        parameter.color = Color.WHITE;
        parameter.characters =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "abcdefghijklmnopqrstuvwxyz"
                + "0123456789"
                + "àáạảãâầấậẩẫăằắặẳẵÁ"
                + "èéẹẻẽêềếệểễ"
                + "ìíịỉĩ"
                + "òóọỏõôồốộổỗơờớợởỡ"
                + "ùúụủũưừứựửữ"
                + "ỳýỵỷỹ"
                + "đĐ"
                + " !@#$%^&*()-_=+[]{};:'\",.<>?/\\|`~";
        fontTenItem = generator.generateFont(parameter);

        parameter.size = 16;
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

        generator.dispose();

        // ====== HUD ITEM ======
        hudItem = new Button_Vuong(
            new String[]{"Mua"},
            "M u a"
        );

        // thêm item
        themVaoShop(nhanVat.getGioiTinh().equals("nam") ? Item_Test.ao_0x_nam   : Item_Test.ao_0x_nu,   10,      "yen");
        themVaoShop(nhanVat.getGioiTinh().equals("nam") ? Item_Test.quan_0x_nam : Item_Test.quan_0x_nu,  10,      "yen");
        themVaoShop(nhanVat.getGioiTinh().equals("nam") ? Item_Test.ao_9x_nam   : Item_Test.ao_9x_nu,   7000000, "xu");
        themVaoShop(nhanVat.getGioiTinh().equals("nam") ? Item_Test.quan_9x_nam : Item_Test.quan_9x_nu, 5000000, "xu");
        themVaoShop(Item_Test.bach_ho,   500, "luong");
        themVaoShop(Item_Test.soi_den,   100, "luong");
        themVaoShop(Item_Test.soi_trang, 200000, "xu");
        themVaoShop(Item_Test.cai_trang_ngo_khong, 250, "luong");
        themVaoShop(Item_Test.ngoc_bang_1s, 100, "luong");
        themVaoShop(Item_Test.ngoc_bang_2s, 200, "luong");
        themVaoShop(Item_Test.ngoc_bang_3s, 400, "luong");
        themVaoShop(Item_Test.ngoc_bang_4s, 800, "luong");
        themVaoShop(Item_Test.ngoc_bang_5s, 1600, "luong");
        themVaoShop(Item_Test.ngoc_bang_6s, 3200, "luong");
        themVaoShop(Item_Test.ngoc_bang_7s, 6400, "luong");
    }

    public void moTinhNang() {
        dangMo = true;
        hud.mo();
    }

    private void xuLyAction(int action) {
        if (action == 0) {
            dangMoShop = true;
            hudItem.dong();
            selectedRow = -1;
            selectedCol = -1;
            itemDangChon = null;
        }
        dangMo = false;
        hud.dong();
    }

    public void update() {

        if (toast.isHienThongBao()) {
            toast.xuLyClick();
            toast.xuLyKeyPress();
            return;
        }

        if (dangMoShop) {
            UI_STATE.dangMoUI_NPC = true;
            xuLyShop();
            return;
        }

        if (!dangMo) return;

        hud.xuLyKeo();

        int action = hud.xuLyPhim();

        int mouseX = Gdx.input.getX();
        int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        if (action == -1) {
            action = hud.xuLyClick(mouseX, mouseY,
                Gdx.input.justTouched(), Gdx.input.isTouched());
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.F2)) {
            dangMo = false;
            hud.dong();
        }

        if (Gdx.input.justTouched()) {
            boolean clickTrungHud = hud.clickTrung(mouseX, mouseY);

            if (!clickTrungHud) {
                dangMo = false;
                hud.dong();
            }
        }

        if (action != -1) xuLyAction(action);
    }

    private void xuLyShop() {

        if (Gdx.input.isKeyJustPressed(Input.Keys.F2)) {
            dangMoShop = false;
            dangMo = false;
            hud.dong();
            selectedRow = -1;
            selectedCol = -1;
            itemDangChon = null;
            return;
        }

        int mouseX = Gdx.input.getX();
        int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        // ====== NÚT THOÁT ======
        if (Gdx.input.justTouched() && nutThoat.contains(mouseX, mouseY)) {
            bamThoat = true;
        }

        if (bamThoat && !Gdx.input.isTouched()) {
            if (nutThoat.contains(mouseX, mouseY)) {
                dangMoShop = false;
                dangMo = false;
                hud.dong();
                selectedRow = -1;
                selectedCol = -1;
                itemDangChon = null;
            }
            bamThoat = false;
        }

        // ====== CLICK SLOT ======
        if (Gdx.input.justTouched()) {
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if (slots[r][c].contains(mouseX, mouseY) && viewRect.contains(mouseX, mouseY)) {
                        selectedRow = r;
                        selectedCol = c;
                    }
                }
            }
        }

        // ====== SCROLL ======
        if (Gdx.input.isTouched()) {
            if (viewRect.contains(mouseX, mouseY)) {
                if (!dangKeo) {
                    Ybandau = mouseY;
                    dangKeo = true;
                }
                float deltaY = Ybandau - mouseY;
                offsetY -= deltaY * 0.6f;
                Ybandau = mouseY;
            }
        } else {
            dangKeo = false;
            updateSlot();

            Rectangle first = slots[0][0];
            Rectangle last = slots[ROWS - 1][0];

            float firstTop = first.y + SLOT_SIZE;
            float lastBottom = last.y;

            float viewTop = viewRect.y + viewRect.height;
            float viewBottom = viewRect.y;

            if (firstTop < viewTop) offsetY += (viewTop - firstTop) * 0.1f;
            else if (lastBottom > viewBottom) offsetY -= (lastBottom - viewBottom) * 0.1f;
        }

        // ====== UPDATE ITEM INFO ======
        Item item = getSelectedItem();
        if (item != itemDangChon) {
            itemDangChon = item;
            if (item != null) {
                chiSoItem = new Chi_So_Item(item, nhanVat, true);
                veThongTinItem.capNhat(chiSoItem, fontTenItem, fontThongTinItem);
            } else {
                veThongTinItem.xoaTat();
            }
        }
        veThongTinItem.xuLyClick();

        // ====== HUD ITEM ======
        hudItem.xuLyKeo();

        if (hudItem.isDangMo()) {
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

                boolean clickTrungHudItem = hudItem.clickTrung(mouseX, mouseY);

                if (!clickTrungHudItem) {
                    hudItem.dong();
                    return;
                }
            }

            if (action == 0) {
                muaItem();
                hudItem.dong();
            }
            return;
        }

        if (item != null) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.F1)
                || Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                hudItem.mo();
            }
        }
    }

    private void updateSlot() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                float x = startX + c * SLOT_SIZE;
                float y = startY - r * SLOT_SIZE + offsetY;
                slots[r][c].setPosition(x, y);
            }
        }
    }

    private void muaItem() {

        Item item = getSelectedItem();
        if (item == null) return;

        Gia_Item gia = Xu_Ly_Gia_Item.getGia(item.getId());
        if (gia == null) return; // item không có giá → không mua được

        DuLieuNguoiChoi data = DuLieuHeThong.getDuLieuNguoiChoi();

        boolean thanhCong = false;

        switch (gia.loaiTien) {
            case "yen":
                thanhCong = data.truYen(gia.gia);
                break;
            case "xu":
                thanhCong = data.truXu(gia.gia);
                break;
            case "luong":
                thanhCong = data.truLuong(gia.gia);
                break;
        }

        if (!thanhCong) {
            switch (gia.loaiTien) {
                case "yen" :
                    toast = new Toast("Không đủ yên", true);
                    break;
                case "xu" :
                    toast = new Toast("Không đủ xu", true);
                    break;
                case "luong" :
                    toast = new Toast("Không đủ lượng", true);
                    break;
            }
            return;
        }

        // add vào hành trang (CLONE)
        hanhTrang.addItem(item.clone());

        if (Toast_Ingame.isShowing()) {
            Toast_Ingame.appendText(", " + item.getTen());
        } else {
            Toast_Ingame.show("Bạn nhận được " + item.getTen());
        }
    }

    public void ve(Batch batch) {

        if (dangMoShop) {

            batch.draw(background,
                (Gdx.graphics.getWidth() - background.getWidth()) / 2f,
                (Gdx.graphics.getHeight() - background.getHeight()) / 2f);

            batch.draw((thoat == 0) ? nutThoatSau : nutThoatTruoc,
                nutThoat.x, nutThoat.y, nutThoat.width, nutThoat.height);

            String text = "Đóng";
            layout.setText(font, text);

            float textX = nutThoat.x + (nutThoat.width - layout.width) / 2f;
            float textY = nutThoat.y + (nutThoat.height + layout.height) / 2f;

            font.draw(batch, layout, textX, textY);

            updateSlot();

            batch.flush();
            Gdx.gl.glEnable(GL20.GL_SCISSOR_TEST);
            Gdx.gl.glScissor((int) viewRect.x, (int) viewRect.y,
                (int) viewRect.width, (int) viewRect.height);

            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {

                    Rectangle slot = slots[r][c];

                    batch.draw(
                        (r == selectedRow && c == selectedCol) ? oSang : oThuong,
                        slot.x, slot.y, slot.width, slot.height
                    );

                    Item item = items[r][c];
                    if (item != null) {
                        batch.draw(item.getIcon(),
                            slot.x + 14, slot.y + 14,
                            slot.width - 30, slot.height - 30);
                    }
                }
            }

            batch.flush();
            Gdx.gl.glDisable(GL20.GL_SCISSOR_TEST);

            float bgX = (Gdx.graphics.getWidth() / 2f) - (background.getWidth() / 2f);
            float bgY = (Gdx.graphics.getHeight() / 2f) - (background.getHeight() / 2f);

            String yenText = "Yên: " + decimalFormat.format(duLieuNguoiChoi.getYen());
            String xuText = "Xu: " + decimalFormat.format(duLieuNguoiChoi.getXu());
            String luongText = "Lượng: " + decimalFormat.format(duLieuNguoiChoi.getLuong());

            layout.setText(fontTien, yenText);
            fontTien.draw(batch, layout, bgX + background.getWidth() - layout.width - 15f, bgY + 45f);

            fontTien.draw(batch, xuText, bgX + 15f, bgY + 45f);

            layout.setText(fontLuong, luongText);
            fontLuong.draw(batch, layout, bgX + background.getWidth() / 2f - layout.width / 2f - 10f, bgY + 20f);

            // ====== VẼ INFO ======
            veThongTinItem.ve(batch);
            hudItem.ve(batch);
            toast.ve(batch);

            return;
        }

        if (!dangMo) return;
        hud.ve(batch);
    }

    private void themVaoShop(Item item, int gia, String loaiTien) {
        Xu_Ly_Gia_Item.setGia(item.getId(), gia, loaiTien);
        addItem(item);
    }

    public void addItem(Item item) {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (items[r][c] == null) {
                    items[r][c] = item;
                    return;
                }
            }
        }
    }

    public Item getSelectedItem() {
        if (selectedRow < 0 || selectedCol < 0) return null;
        return items[selectedRow][selectedCol];
    }

    public boolean isDangMo() {
        return dangMo;
    }
}
