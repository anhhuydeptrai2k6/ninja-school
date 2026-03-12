package com.HUY.ninjagame.Ban_Than;

import com.HUY.ninjagame.Item.Item;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;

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

    public Ve_Hanh_Trang() {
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

                    if (slots[row][col].contains(mouseX, mouseY)) {
                        selectedRow = row;
                        selectedCol = col;
                    }
                }
            }
        }
    }

    public boolean isDaThoat() {
        if (daThoat) {
            daThoat = false;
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
                    batch.draw(item.getIcon(), slot.x + 4, slot.y + 4, slot.width - 8, slot.height - 8);
                }
            }
        }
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
