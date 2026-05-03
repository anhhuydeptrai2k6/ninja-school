package com.HUY.ninjagame.He_thong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;

public class Button_Vuong {

    private static Texture nutThuong;
    private static Texture nutSang;
    private Rectangle[] nut;
    private String[] tenNut;

    private int nutDuocChon = 0;

    private BitmapFont font;
    private GlyphLayout layout;

    private boolean dangMo = false;

    private boolean dangKeo = false;
    private float offsetX = 0;
    private float offsetTargetX = 0;
    private float xBanDau;

    private boolean dangPress = false;
    private int pressIndex = -1;

    public static void load() {
        if (nutThuong == null)
            nutThuong = new Texture("anh_nen/nutvuong_up.png");

        if (nutSang == null)
            nutSang = new Texture("anh_nen/nutvuong_down.png");
    }

    public Button_Vuong(String[] tenNut, String fontCharacters) {
        this.tenNut = tenNut;

        layout = new GlyphLayout();

        FreeTypeFontGenerator generator =
            new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));

        FreeTypeFontGenerator.FreeTypeFontParameter parameter =
            new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 15;
        parameter.color = Color.GOLD;
        parameter.characters = fontCharacters;

        font = generator.generateFont(parameter);
        generator.dispose();

        this.nutThuong = Button_Vuong.nutThuong;
        this.nutSang = Button_Vuong.nutSang;

        nut = new Rectangle[tenNut.length];

        float w = 110f;
        float h = 110f;
        float khoangCach = 8f;

        float tongChieuDai = w * tenNut.length + (tenNut.length - 1) * khoangCach;
        float x = (Gdx.graphics.getWidth() - tongChieuDai) / 2f;
        float y = 0;

        for (int i = 0; i < nut.length; i++) {
            nut[i] = new Rectangle(x + i * (w + khoangCach), y, w, h);
        }
    }

    public void mo() {
        dangMo = true;
        nutDuocChon = 0;
    }

    public void dong() {
        dangMo = false;
    }

    public boolean isDangMo() {
        return dangMo;
    }

    public int xuLyPhim() {
        if (!dangMo) return -1;

        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT))
            nutDuocChon = (nutDuocChon - 1 + nut.length) % nut.length;

        if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT))
            nutDuocChon = (nutDuocChon + 1) % nut.length;

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)
            || Gdx.input.isKeyJustPressed(Input.Keys.F1)) {
            return nutDuocChon;
        }

        return -1;
    }

    public int xuLyClick(float x, float y, boolean justPressed, boolean isTouched) {
        if (!dangMo) return -1;

        // ===== bắt đầu press =====
        if (justPressed) {
            dangPress = true;
            pressIndex = getIndexAt(x, y);
            return -1;
        }

        // ===== đang giữ -> coi như kéo, không làm gì =====
        if (isTouched && dangPress) {
            return -1;
        }

        // ===== thả chuột =====
        if (!isTouched && dangPress) {

            int releaseIndex = getIndexAt(x, y);

            // chỉ hợp lệ nếu press và release cùng 1 ô
            if (pressIndex != -1 && pressIndex == releaseIndex) {
                nutDuocChon = releaseIndex;
                dangPress = false;
                pressIndex = -1;
                return releaseIndex;
            }

            // nếu lệch -> coi như drag
            dangPress = false;
            pressIndex = -1;
        }

        return -1;
    }

    public boolean clickTrung(float x, float y) {
        for (int i = 0; i < nut.length; i++) {
            if (x >= nut[i].x + offsetX &&
                x <= nut[i].x + nut[i].width + offsetX &&
                y >= nut[i].y &&
                y <= nut[i].y + nut[i].height) {
                return true;
            }
        }
        return false;
    }

    private int getIndexAt(float x, float y) {
        for (int i = 0; i < nut.length; i++) {
            if (x >= nut[i].x + offsetX &&
                x <= nut[i].x + nut[i].width + offsetX &&
                y >= nut[i].y &&
                y <= nut[i].y + nut[i].height) {
                return i;
            }
        }
        return -1;
    }

    public void xuLyKeo() {
        if (!dangMo) return;

        float w = 110f;
        float khoangCach = 8f;

        float tongChieuRong =
            nut.length * w + (nut.length - 1) * khoangCach;

        float doLech =
            Math.max(0, (tongChieuRong - Gdx.graphics.getWidth()) / 2f);

        float max = doLech;
        float min = -doLech;

        if (Gdx.input.isTouched()) {

            if (!dangKeo) {
                dangKeo = true;
                xBanDau = Gdx.input.getX();
            }

            float dx = xBanDau - Gdx.input.getX();

            offsetX -= dx * 0.6f;
            offsetTargetX = offsetX;

            xBanDau = Gdx.input.getX();
        } else {

            if (dangKeo) {
                if (offsetTargetX > max) offsetTargetX = max;
                if (offsetTargetX < min) offsetTargetX = min;
            }

            dangKeo = false;
            offsetX += (offsetTargetX - offsetX) * 0.1f;
        }
    }

    public void ve(Batch batch) {
        if (!dangMo) return;

        for (int i = 0; i < nut.length; i++) {

            Texture tex = (nutDuocChon == i) ? nutSang : nutThuong;

            batch.draw(tex,
                nut[i].x + offsetX,
                nut[i].y,
                nut[i].width,
                nut[i].height);

            layout.setText(font, tenNut[i]);

            float tx = nut[i].x + offsetX
                + (nut[i].width - layout.width) / 2f;

            float ty = nut[i].y
                + (nut[i].height + layout.height) / 2f;

            font.draw(batch, layout, tx, ty);
        }
    }

    public int getNutDuocChon() {
        return nutDuocChon;
    }
}
