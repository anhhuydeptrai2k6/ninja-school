package com.HUY.ninjagame.Ban_Than;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.Item.Item;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.HUY.ninjagame.Xu_Ly_Outfit.Xu_Ly_Thu_Cuoi;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;

public class Thu_Cuoi {

    private Texture bg;
    private Texture oUp, oDown;
    private Texture oToUp, oToDown;

    private Texture nutThoatTruoc, nutThoatSau;
    private Rectangle nutThoat;

    private BitmapFont font;
    private BitmapFont fontPhuKien;
    private BitmapFont fontTenThuCuoi;
    private GlyphLayout layout;

    private static final int ROWS = 2;
    private static final int COLS = 2;

    private static final float SLOT_SIZE = 62;
    private static final float SLOT_PADDING_X = 190;
    private static final float SLOT_PADDING_Y = 10;

    private static final float WIDTH = 170;
    private static final float HEIGHT = 135;

    private Rectangle oThuCuoi;
    private Rectangle[][] phuKien;

    private int selectedRow = -1;
    private int selectedCol = -1;

    private LoaiTrangBi[][] loaiSlotPhuKien;

    private Item thuCuoiItem;
    private Item[][] itemsPhuKien;

    private String idThuDangChon;

    private int thoat = -1;
    private boolean bamThoat = false;
    private boolean daThoat = false;

    private Texture nutCatTruoc, nutCatSau;
    private Rectangle nutCat;

    private int cat = -1;
    private boolean bamCat = false;
    private Item itemDaCat = null;

    private Ve_Hanh_Trang hanhTrang;

    public Thu_Cuoi(Ve_Hanh_Trang hanhTrang) {
        this.hanhTrang = hanhTrang;

        bg = new Texture("tinhnang/thucuoi.png");
        oUp = new Texture("tinhnang/odenvien_up.png");
        oDown = new Texture("tinhnang/odenvien_down.png");
        oToUp = new Texture("tinhnang/odenviento_up.png");
        oToDown = new Texture("tinhnang/odenviento_down.png");

        nutThoatTruoc = new Texture("anh_nen/nutnho_up.png");
        nutThoatSau = new Texture("anh_nen/nutnho_down.png");
        nutThoat = new Rectangle(880, 0, 130, 40);

        layout = new GlyphLayout();

        FreeTypeFontGenerator gen = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter p = new FreeTypeFontGenerator.FreeTypeFontParameter();

        p.size = 20;
        p.color = Color.GOLD;
        p.characters = "Đ ó n g C ấ t v à o t ú i";
        font = gen.generateFont(p);

        p.size = 15;
        p.color = Color.GRAY;
        p.characters = "Y ê n D â y c ư ơ g Á o G i á p T r a n g s ứ c";
        fontPhuKien = gen.generateFont(p);

        p.size = 20;
        p.color = Color.WHITE;
        p.characters = "X í c h n h ã n g â n l a n g T ê n t h ú c ư ỡ i H u y ế t s ắ h B ạ ổ N L S";
        fontTenThuCuoi = gen.generateFont(p);

        gen.dispose();

        loaiSlotPhuKien = new LoaiTrangBi[ROWS][COLS];
        loaiSlotPhuKien[0][0] = LoaiTrangBi.TRANG_SUC;
        loaiSlotPhuKien[0][1] = LoaiTrangBi.YEN;
        loaiSlotPhuKien[1][0] = LoaiTrangBi.GIAP_THU;
        loaiSlotPhuKien[1][1] = LoaiTrangBi.DAY_CUONG;

        phuKien = new Rectangle[ROWS][COLS];

        float startX = 220;
        float startY = 320;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                float x = startX + c * (SLOT_SIZE + SLOT_PADDING_X);
                float y = startY - r * (SLOT_SIZE + SLOT_PADDING_Y);
                phuKien[r][c] = new Rectangle(x, y, SLOT_SIZE, SLOT_SIZE);
            }
        }

        oThuCuoi = new Rectangle(290, 245, WIDTH, HEIGHT);

        itemsPhuKien = new Item[ROWS][COLS];
        thuCuoiItem = null;

        nutCatTruoc = new Texture("anh_nen/nutnho_up.png");
        nutCatSau = new Texture("anh_nen/nutnho_down.png");

        nutCat = new Rectangle(10, 0, 130, 40);

        String id = DuLieuHeThong.getDuLieuNguoiChoi().getThuCuoiId();
        if (id != null) {
            Item item = Item_Test.getItem(id);
            if (item != null){
                equipItem(item, null);
            }
        }
    }


    public void xuLyClick(Tao_Nhan_Vat nv) {

        int mouseX = Gdx.input.getX();
        int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        if (Gdx.input.justTouched()) {

            if (nutThoat.contains(mouseX, mouseY)) {
                bamThoat = true;
                return;
            }

            if (coTheCat() && nutCat.contains(mouseX, mouseY)) {
                bamCat = true;
                return;
            }

            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if (phuKien[r][c].contains(mouseX, mouseY)) {
                        selectedRow = r;
                        selectedCol = c;
                        return;
                    }
                }
            }

            if (oThuCuoi.contains(mouseX, mouseY)) {
                selectedRow = -1;
                selectedCol = -1;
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

        if (bamCat && Gdx.input.isTouched()) {
            cat = nutCat.contains(mouseX, mouseY) ? 0 : -1;
        }

        if (bamCat && !Gdx.input.isTouched()) {
            if (nutCat.contains(mouseX, mouseY)) {
                itemDaCat = xuLyCat(nv);
            }
            bamCat = false;
            cat = -1;
        }
    }

    public void xuLyPhim() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.F2)) daThoat = true;
    }

    private Item xuLyCat(Tao_Nhan_Vat nv) {

        if (selectedRow == -1 && selectedCol == -1) {

            if (thuCuoiItem == null) return null;

            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if (itemsPhuKien[r][c] != null) {
                        return null;
                    }
                }
            }

            Item old = thuCuoiItem;
            thuCuoiItem = null;

            idThuDangChon = null;
            nv.xuongThu();
            DuLieuHeThong.getDuLieuNguoiChoi().setThuCuoiId(null);

            return old;
        }

        if (selectedRow >= 0) {

            Item old = itemsPhuKien[selectedRow][selectedCol];
            itemsPhuKien[selectedRow][selectedCol] = null;

            return old;
        }

        return null;
    }

    public Item layItemDaCat() {
        Item temp = itemDaCat;
        itemDaCat = null;
        return temp;
    }

    public boolean isDaThoat() {
        if (daThoat) {
            daThoat = false;
            selectedRow = -1;
            selectedCol = -1;
            return true;
        }
        return false;
    }


    public Item equipItem(Item item, Tao_Nhan_Vat nv) {

        if (item.getLoaiTrangBi() == LoaiTrangBi.THU_CUOI) {

            Item old = thuCuoiItem;
            thuCuoiItem = item;

            String id = item.getId();
            if (id != null) {
                idThuDangChon = id;

                if (nv != null) {
                    nv.cuoiThu(id);
                }

                DuLieuHeThong.getDuLieuNguoiChoi().setThuCuoiId(id);
            }

            return old;
        }

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {

                if (thuCuoiItem == null) return item;

                if (loaiSlotPhuKien[r][c] == item.getLoaiTrangBi()) {

                    Item old = itemsPhuKien[r][c];
                    itemsPhuKien[r][c] = item;

                    return old;
                }
            }
        }

        return item;
    }

    public Item getSelectedItem() {

        if (selectedRow == -1 && selectedCol == -1) return thuCuoiItem;
        if (selectedRow >= 0) return itemsPhuKien[selectedRow][selectedCol];

        return null;
    }

    private boolean coTheCat() {

        if (selectedRow == -1 && selectedCol == -1) {
            return thuCuoiItem != null;
        }

        if (selectedRow >= 0) {
            return itemsPhuKien[selectedRow][selectedCol] != null;
        }

        return false;
    }

    public void setHanhTrang(Ve_Hanh_Trang hanhTrang){
        this.hanhTrang = hanhTrang;

        if (this.hanhTrang != null) {
            String thuId = DuLieuHeThong.getDuLieuNguoiChoi().getThuCuoiId();
            if (thuId != null) {
                Item thu = Item_Test.getItem(thuId);
                if (thu != null){
                    hanhTrang.removeItem(thu);
                }
            }
        }
    }

    public void ve(Batch batch) {

        batch.draw(bg, (Gdx.graphics.getWidth() / 2f) - (bg.getWidth() / 2f), (Gdx.graphics.getHeight() / 2f) - (bg.getHeight() / 2f));

        Texture nut = (thoat == 0) ? nutThoatSau : nutThoatTruoc;
        batch.draw(nut, nutThoat.x, nutThoat.y, nutThoat.width, nutThoat.height);

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {

                Rectangle slot = phuKien[r][c];

                batch.draw((r == selectedRow && c == selectedCol) ? oDown : oUp, slot.x, slot.y, slot.width, slot.height);

                String text = loaiSlotPhuKien[r][c].getDisplayName();
                layout.setText(fontPhuKien, text);

                fontPhuKien.draw(batch, layout, slot.x + (slot.width - layout.width) / 2f, slot.y + (slot.height + layout.height) / 2f);

                Item item = itemsPhuKien[r][c];
                if (item != null) {
                    batch.draw(item.getIcon(), slot.x + 6, slot.y + 6, slot.width - 12, slot.height - 12);
                }
            }
        }

        batch.draw((selectedRow == -1 && selectedCol == -1) ? oToDown : oToUp, oThuCuoi.x, oThuCuoi.y, WIDTH, HEIGHT);

        if (thuCuoiItem != null) {

            String itemId = DuLieuHeThong.getDuLieuNguoiChoi().getThuCuoiId();
            Item item = Item_Test.getItem(itemId);

            com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Thu_Cuoi thu = null;
            if (item != null) {
                thu = Xu_Ly_Thu_Cuoi.get(item.getId());
            }

            if (thu != null) {

                Texture frame = thu.getFrame(com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI.DUNG_YEN, Gdx.graphics.getDeltaTime() * 0.05f);

                float scale = 0.5f;

                float w = frame.getWidth() * scale;
                float h = frame.getHeight() * scale;

                float x = oThuCuoi.x + (WIDTH - w) / 2f;
                float y = oThuCuoi.y + (HEIGHT - h) / 2f;

                batch.draw(frame, x, y, w, h);
            }
        }

        String key = (thuCuoiItem == null) ? "Tên thú cưỡi" : thuCuoiItem.getTen();
        layout.setText(fontTenThuCuoi, key);
        fontTenThuCuoi.draw(batch, layout, oThuCuoi.x + (WIDTH - layout.width) / 2f, oThuCuoi.y + HEIGHT + layout.height + 20);

        layout.setText(font, "Đóng");
        font.draw(batch, layout, nutThoat.x + (nutThoat.width - layout.width) / 2f, nutThoat.y + (nutThoat.height + layout.height) / 2f);

        if (coTheCat()) {
            Texture nutt = (cat == 0) ? nutCatSau : nutCatTruoc;
            batch.draw(nutt, nutCat.x, nutCat.y, nutCat.width, nutCat.height);

            layout.setText(font, "Cất vào túi");
            font.draw(batch, layout, nutCat.x + (nutCat.width - layout.width) / 2f, nutCat.y + (nutCat.height + layout.height) / 2f);
        }
    }
}
