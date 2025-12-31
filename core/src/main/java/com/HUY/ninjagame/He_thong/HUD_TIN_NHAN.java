package com.HUY.ninjagame.He_thong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;

public class HUD_TIN_NHAN {
    private Texture nutThuong, nutSang;
    private Rectangle[] nut;
    private String[] tenNut = {"Công cộng", "Chung nhóm", "Kênh thế giới", "Gia tộc", "Chặn tin nhắn", "Báo lỗi với \n   Admin"};
    private int nutDuocChon = 0;

    private BitmapFont font;
    private GlyphLayout layout;

    private boolean dangMo = false;
    private boolean dangKeo = false;

    private float offsetX = 0;
    private float offsetTargetX = 0;
    private float xBanDau;

    public HUD_TIN_NHAN(){
        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 16;
        parameter.color = Color.GOLD;
        parameter.characters = "C ô n g c ộ h u ó m K ê t ế i ớ G a ộ C ặ ắ B á o l ỗ v ớ A d";
        font = generator.generateFont(parameter);
        generator.dispose();

        nutThuong = new Texture("anh_nen/nutvuong_up.png");
        nutSang = new Texture("anh_nen/nutvuong_down.png");

        nut = new Rectangle[tenNut.length];

        float w = 110f;
        float h = 110f;
        float khoangCach = 8f;
        float tongChieuDai = w * tenNut.length + (tenNut.length - 1) * khoangCach;
        float x = (Gdx.graphics.getWidth() - tongChieuDai) / 2f;
        float y = 0;

        for (int i = 0; i < nut.length; i++){
            nut[i] = new Rectangle(x + i * (w + khoangCach), y, w, h);
        }
    }

    public void mo(){
        dangMo = true;
        nutDuocChon = 0;
    }

    public void dong(){
        dangMo = false;
    }

    public boolean isDangMo(){
        return dangMo;
    }

    public void xuLyPhim(){
        if (!dangMo) return;

        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)){
            nutDuocChon--;
            if (nutDuocChon < 0) nutDuocChon = nut.length - 1;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)){
            nutDuocChon++;
            if (nutDuocChon >= nut.length) nutDuocChon = 0;
        }
    }

    public boolean clickTrung(float x, float y){
        if (!dangMo) return false;

        for (Rectangle rectangle : nut){
            if (x >= rectangle.x + offsetX && x <= rectangle.x + rectangle.width + offsetX && y >= rectangle.y && y <= rectangle.y + rectangle.height) return true;
        }
        return false;
    }

    public void xuLyClick(float x, float y){
        if (!dangMo) return;

        for (int i = 0; i < nut.length; i++){
            if (x >= nut[i].x + offsetX && x <= nut[i].x + nut[i].width + offsetX && y >= nut[i].y && y <= nut[i].y + nut[i].height){
                nutDuocChon = i;
                break;
            }
        }
    }

    public void xuLyKeo(){
        if (!dangMo) return;

        float w = 110f;
        float khoangCach = 8f;
        float tongChieuRong = nut.length * w + (nut.length - 1) * khoangCach;
        float doLech = Math.max(0, (tongChieuRong - Gdx.graphics.getWidth()) / 2f);
        float max = doLech;
        float min = -doLech;

        if (Gdx.input.isTouched()){
            if (!dangKeo){
                dangKeo = true;
                xBanDau = Gdx.input.getX();
            }
            float dx = xBanDau - Gdx.input.getX();
            offsetX -= dx * 0.6f;
            offsetTargetX = offsetX;
            xBanDau = Gdx.input.getX();
        }
        else {
            if (dangKeo){
                if (offsetTargetX > max) offsetTargetX = max;
                if (offsetTargetX < min) offsetTargetX = min;
            }
            dangKeo = false;
            offsetX += (offsetTargetX - offsetX) * 0.1f;
        }
    }

    public void ve(SpriteBatch batch){
        if (!dangMo) return;

        for (int i = 0; i < nut.length; i++){
            Texture texture = (nutDuocChon == i) ? nutSang : nutThuong;
            batch.draw(texture, nut[i].x + offsetX, nut[i].y, nut[i].width, nut[i].height);

            layout.setText(font, tenNut[i]);
            float tx = nut[i].x + offsetX + (nut[i].width - layout.width) / 2f;
            float ty = nut[i].y + nut[i].height / 2f + layout.height / 2f;
            font.draw(batch, layout, tx, ty);
        }
    }
}
