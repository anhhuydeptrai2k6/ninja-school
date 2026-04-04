package com.HUY.ninjagame.Ban_Than;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.HUD_FULL.HUD_Item;
import com.HUY.ninjagame.Item.Item;
import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
import com.HUY.ninjagame.Trang_Bi.ThuCuoi;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.HUY.ninjagame.Xu_Ly_Outfit.Xu_Ly_Thu_Cuoi;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;

public class Thu_Cuoi {
    private Texture thuCuoi;
    private Texture odenvien_up;
    private Texture odenvien_down;
    private Texture odenviento_up;
    private Texture odenviento_down;

    private Texture nutThoatTruoc, nutThoatSau;
    private Rectangle nutThoat;
    private BitmapFont font;
    private GlyphLayout layout;

    private static final int ROWS = 2;
    private static final int COLS = 2;

    private static final float SLOT_SIZE = 62;
    private static final float SLOT_PADDING_X = 190;
    private static final float SLOT_PADDING_Y = 10;

    private static final float WIDTH = 170;
    private static final float HEIGHT = 135;
    private Rectangle oThuCuoi;
    private boolean chonThuCuoi = false;

    private Rectangle[][] phuKien;
    private int selectedRow = -1;
    private int selectedCol = -1;

    private BitmapFont fortPhuKien;

    private ThuCuoi[][] loaiPhuKien;

    private int thoat = -1;
    private boolean bamThoat = false;
    private boolean daThoat = false;

    private String idThuDangChon;

    public Thu_Cuoi(){
        thuCuoi = new Texture("tinhnang/thucuoi.png");
        odenvien_up = new Texture("tinhnang/odenvien_up.png");
        odenvien_down = new Texture("tinhnang/odenvien_down.png");
        odenviento_up = new Texture("tinhnang/odenviento_up.png");
        odenviento_down = new Texture("tinhnang/odenviento_down.png");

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
        parameter.characters = "Y ê n D â y c ư ơ g Á o G i á p T r a s ứ";
        fortPhuKien = generator.generateFont(parameter);

        generator.dispose();

        loaiPhuKien = new ThuCuoi[ROWS][COLS];

        loaiPhuKien[0][0] = ThuCuoi.GIAP_THU;
        loaiPhuKien[0][1] = ThuCuoi.DAY_CUONG;
        loaiPhuKien[1][0] = ThuCuoi.YEN;
        loaiPhuKien[1][1] = ThuCuoi.TRANG_SUC;

        phuKien = new Rectangle[ROWS][COLS];

        float startX = 220;
        float startY = 320;

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {

                float x = startX + col * (SLOT_SIZE + SLOT_PADDING_X);
                float y = startY - row * (SLOT_SIZE + SLOT_PADDING_Y);

                phuKien[row][col] = new Rectangle(x, y, SLOT_SIZE, SLOT_SIZE);
            }
        }

        oThuCuoi = new Rectangle(290, 245, WIDTH, HEIGHT);

        idThuDangChon = "soi_trang";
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

        if (Gdx.input.justTouched()) {

            for (int row = 0; row < ROWS; row++) {
                for (int col = 0; col < COLS; col++) {

                    if (phuKien[row][col].contains(mouseX, mouseY)) {
                        selectedRow = row;
                        selectedCol = col;
                        chonThuCuoi = false;
                        return;
                    }
                }
            }
        }

        if (Gdx.input.justTouched()) {
            if (oThuCuoi.contains(mouseX, mouseY)) {
                chonThuCuoi = true;
                selectedCol = -1;
                selectedRow = -1;
            }
        }
    }

    public void xuLyPhim() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.F2)){
            daThoat = true;
        }
    }

    private void resetSelect(){
        selectedRow = -1;
        selectedCol = -1;
        chonThuCuoi = false;
    }

    public boolean isDaThoat() {
        if (daThoat) {
            daThoat = false;
            resetSelect();
            return true;
        }
        return false;
    }

    public void equipThu(Item item, Tao_Nhan_Vat nv){

        if(item.getLoaiTrangBi() != LoaiTrangBi.THU_CUOI)
            return;

        String id = item.getIdThuCuoi();

        if(idThuDangChon != null && idThuDangChon.equals(id)){
            idThuDangChon = null;
            nv.xuongThu();
        } else {
            idThuDangChon = id;
            nv.cuoiThu(id);
        }
    }

    public void ve(Batch batch) {
        batch.draw(thuCuoi, (Gdx.graphics.getWidth() / 2f) - (thuCuoi.getWidth() / 2f), (Gdx.graphics.getHeight() / 2f) - (thuCuoi.getHeight() / 2f));

        Texture nut = (thoat == 0) ? nutThoatSau : nutThoatTruoc;
        batch.draw(nut, nutThoat.x, nutThoat.y, nutThoat.width, nutThoat.height);

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {

                Rectangle slot = phuKien[row][col];

                if (row == selectedRow && col == selectedCol) {
                    batch.draw(odenvien_down, slot.x, slot.y, slot.width, slot.height);
                } else {
                    batch.draw(odenvien_up, slot.x, slot.y, slot.width, slot.height);
                }

                ThuCuoi type = loaiPhuKien[row][col];
                if (type != null) {

                    String text = type.getDisplayName();
                    layout.setText(fortPhuKien, text);

                    float textX = slot.x + (slot.width - layout.width) / 2f;
                    float textY = slot.y + (slot.height + layout.height) / 2f;

                    fortPhuKien.draw(batch, layout, textX, textY);
                }
            }
        }

        Texture veOThuCuoi = (chonThuCuoi) ? odenviento_down : odenviento_up;
        batch.draw(veOThuCuoi, oThuCuoi.x, oThuCuoi.y, WIDTH, HEIGHT);

        if(idThuDangChon != null){

            com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Thu_Cuoi thu = Xu_Ly_Thu_Cuoi.get(idThuDangChon);

            if(thu != null){
                Texture frame = thu.getFrame(TRANGTHAI.DUNG_YEN, Gdx.graphics.getDeltaTime());

                float scale = 0.6f;

                float w = frame.getWidth() * scale;
                float h = frame.getHeight() * scale;

                float drawX = oThuCuoi.x + (WIDTH - w) / 2f;
                float drawY = oThuCuoi.y + (HEIGHT - h) / 2f;

                batch.draw(frame, drawX, drawY, w, h);
            }
        }

        String text = "Đóng";
        layout.setText(font, text);

        float textX = nutThoat.x + (nutThoat.width - layout.width) / 2f;
        float textY = nutThoat.y + (nutThoat.height + layout.height) / 2f;

        font.draw(batch, layout, textX, textY);
    }
}
