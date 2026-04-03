package com.HUY.ninjagame.Ban_Than;

import com.HUY.ninjagame.HUD_FULL.HUD_Item;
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

    private int thoat = -1;
    private boolean bamThoat = false;
    private boolean daThoat = false;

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

        generator.dispose();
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
    }

    public void xuLyPhim() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.F2)){
            daThoat = true;
        }
    }

    public boolean isDaThoat() {
        if (daThoat) {
            daThoat = false;
            return true;
        }
        return false;
    }

    public void ve(Batch batch) {
        batch.draw(thuCuoi, (Gdx.graphics.getWidth() / 2f) - (thuCuoi.getWidth() / 2f), (Gdx.graphics.getHeight() / 2f) - (thuCuoi.getHeight() / 2f));

        Texture nut = (thoat == 0) ? nutThoatSau : nutThoatTruoc;
        batch.draw(nut, nutThoat.x, nutThoat.y, nutThoat.width, nutThoat.height);

        String text = "Đóng";
        layout.setText(font, text);

        float textX = nutThoat.x + (nutThoat.width - layout.width) / 2f;
        float textY = nutThoat.y + (nutThoat.height + layout.height) / 2f;

        font.draw(batch, layout, textX, textY);
    }
}
