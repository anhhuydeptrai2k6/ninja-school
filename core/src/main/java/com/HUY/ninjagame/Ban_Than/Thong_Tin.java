package com.HUY.ninjagame.Ban_Than;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;


public class Thong_Tin {
    private Texture thongTinTexture ;

    private Texture nutDongTruoc;
    private Texture nutDongSau;
    private Rectangle nutDongRect;
    private int dong = -1;
    private boolean bamNutDong = false;
    private boolean daDong = false;

    private BitmapFont fontDong;
    private GlyphLayout layout;

    public Thong_Tin() {
        thongTinTexture = new Texture("tinhnang/thongtin.png");

        nutDongTruoc = new Texture("anh_nen/nutnho_up.png");
        nutDongSau = new Texture("anh_nen/nutnho_down.png");
        nutDongRect = new Rectangle(880, 0, 130f, 40f);

        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 20;
        parameter.color = Color.GOLD;
        parameter.characters = "Đ óng";
        fontDong = generator.generateFont(parameter);

        generator.dispose();
    }

    public void xuLyClick() {
        int mouseX = Gdx.input.getX();
        int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        if (Gdx.input.justTouched()) {
            if (nutDongRect.contains(mouseX, mouseY)) {
                bamNutDong = true;
                return;
            }
        }

        if (bamNutDong && Gdx.input.isTouched()) {
            dong = nutDongRect.contains(mouseX, mouseY) ? 0 : -1;
        }

        if (bamNutDong && !Gdx.input.justTouched()) {
            if (nutDongRect.contains(mouseX, mouseY)) daDong = true;
            bamNutDong = false;
            dong = -1;
        }
    }

    public void xuLyPhim() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.F2)) daDong = true;
    }

    public boolean isDaThoat() {
        if (daDong) {
            daDong = false;
            return true;
        }
        return false;
    }

    public void ve(Batch batch) {
        batch.draw(thongTinTexture, (Gdx.graphics.getWidth() / 2f) - (thongTinTexture.getWidth() / 2f), (Gdx.graphics.getHeight() / 2f) - (thongTinTexture.getHeight() / 2f));

        Texture nutDong = (dong == 0) ? nutDongSau : nutDongTruoc;
        batch.draw(nutDong, nutDongRect.x, nutDongRect.y, nutDongRect.width, nutDongRect.height);

        layout.setText(fontDong, "Đóng");
        float textX = nutDongRect.x + (nutDongRect.width - layout.width) / 2f;
        float textY = nutDongRect.y + (nutDongRect.height + layout.height) / 2f;
        fontDong.draw(batch, layout, textX, textY);
    }
}
