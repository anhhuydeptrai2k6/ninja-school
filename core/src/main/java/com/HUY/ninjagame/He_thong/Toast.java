package com.HUY.ninjagame.He_thong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;

public class Toast {
    private static Texture thongBao;
    private static Texture nutDong_up;
    private static Texture nutDong_down;

    private static Rectangle nutDong;
    private boolean bamNutDong = false;

    private String noiDung;

    private static BitmapFont font;
    private static BitmapFont fontNutDong;
    private static GlyphLayout layout;

    private boolean hienThongBao = true;

    public Toast(String noiDung, boolean hienThongBao) {
        this.noiDung = noiDung;
        this.hienThongBao = hienThongBao;
    }

    public static void loadAssets() {
        thongBao = new Texture("anh_nen/toast.png");
        nutDong_up = new Texture("anh_nen/nutnho_up.png");
        nutDong_down = new Texture("anh_nen/nutnho_down.png");

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 20;
        parameter.color = Color.GOLD;
        parameter.characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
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
        font = generator.generateFont(parameter);
        fontNutDong = generator.generateFont(parameter);
        generator.dispose();

        layout = new GlyphLayout();

        nutDong = new Rectangle(Gdx.graphics.getWidth() / 2f - nutDong_up.getWidth() / 2f - 30f, 0, 130f, 40f);
    }

    public void xuLyClick() {
        if (!hienThongBao) return;

        float mouseX = Gdx.input.getX();
        float mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        if (Gdx.input.justTouched()){
            if (nutDong.contains(mouseX, mouseY)) {
                bamNutDong = true;
            }
        }

        if (bamNutDong && !Gdx.input.isTouched()) {
            bamNutDong = false;
            if (nutDong.contains(mouseX, mouseY)) {
                hienThongBao = false;
            }
        }
    }

    public void xuLyKeyPress() {
        if (!hienThongBao) return;

        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ENTER)) {
            hienThongBao = false;
        }
    }

    public boolean isHienThongBao() {
        return hienThongBao;
    }

    public void ve(Batch batch) {
        if (!hienThongBao) return;

        float x = Gdx.graphics.getWidth() / 2f - thongBao.getWidth() / 2f;
        float y = 60f;
        batch.draw(thongBao, x, y);

        layout.setText(font, noiDung);
        float textX = Gdx.graphics.getWidth() / 2f - layout.width / 2f;
        float textY = y + thongBao.getHeight() / 2f + layout.height / 2f - 10;
        font.draw(batch, noiDung, textX, textY);

        Texture nutTexture = bamNutDong ? nutDong_down : nutDong_up;
        batch.draw(nutTexture, nutDong.x, nutDong.y, nutDong.width, nutDong.height);

        String nutText = "Đóng";
        layout.setText(fontNutDong, nutText);
        float nutTextX = nutDong.x + nutDong.width / 2f - layout.width / 2f;
        float nutTextY = nutDong.y + nutDong.height / 2f + layout.height / 2f - 5;
        fontNutDong.draw(batch, nutText, nutTextX, nutTextY);
    }
}
