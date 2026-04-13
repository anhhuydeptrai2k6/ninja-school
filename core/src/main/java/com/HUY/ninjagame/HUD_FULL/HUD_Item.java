package com.HUY.ninjagame.HUD_FULL;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;

public class HUD_Item {
    private Texture nutThuong, nutSang;

    private Rectangle[] nut;

    private String[] tenNut;

    private int nutDuocChon = 0;

    private BitmapFont font;
    private GlyphLayout layout;

    private boolean dangMo = false;

    private float offsetX = 0;
    private float offsetTargetX = 0;
    private boolean dangKeo = false;
    private float xBanDau;

    public HUD_Item(String[] tenNut) {

        this.tenNut = tenNut;

        layout = new GlyphLayout();

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 15;
        parameter.color = Color.GOLD;
        parameter.borderWidth = 0.5f;
        parameter.borderColor = Color.GOLD;

        String chars = "";
        for(String s : tenNut){
            chars += s + " ";
        }
        parameter.characters = chars;

        font = generator.generateFont(parameter);
        generator.dispose();

        nutThuong = new Texture("anh_nen/nutvuong_up.png");
        nutSang = new Texture("anh_nen/nutvuong_down.png");

        nut = new Rectangle[tenNut.length];

        float w = 110;
        float h = 110;
        float khoangCach = 8;
        float tong = tenNut.length * w + (tenNut.length - 1) * khoangCach;
        float x = (Gdx.graphics.getWidth() - tong) / 2f;
        float y = 0;

        for (int i = 0; i < nut.length; i++){
            nut[i] = new Rectangle(x + i * (w + khoangCach), y, w, h);
        }
    }

    public void mo(){
        dangMo = true;
        nutDuocChon = 0;
        dangKeo = false;
    }

    public void dong(){
        dangMo = false;
    }

    public boolean isDangMo(){
        return dangMo;
    }

    public int xuLyPhim(){

        if(!dangMo) return -1;

        if(Gdx.input.isKeyJustPressed(Input.Keys.LEFT)){
            nutDuocChon--;
            if(nutDuocChon < 0) nutDuocChon = nut.length-1;
        }

        if(Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)){
            nutDuocChon++;
            if(nutDuocChon >= nut.length) nutDuocChon = 0;
        }

        if(Gdx.input.isKeyJustPressed(Input.Keys.ENTER) || Gdx.input.isKeyJustPressed(Input.Keys.F1)){
            return nutDuocChon;
        }

        return -1;
    }

    public int xuLyClick(float x, float y){
        if (!dangMo || !Gdx.input.justTouched()) return -1;

        for (int i = 0; i < nut.length; i++){
            if (x >= nut[i].x + offsetX && x <= nut[i].x + nut[i].width + offsetX && y >= nut[i].y && y <= nut[i].y + nut[i].height){
                return i;
            }
        }
        return -1;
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
                xBanDau = Gdx.input.getX();
                dangKeo = true;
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

    public void ve(Batch batch){

        if(!dangMo) return;

        for(int i=0;i<nut.length;i++){

            Texture texture = (i == nutDuocChon) ? nutSang : nutThuong;

            batch.draw(texture, nut[i].x + offsetX, nut[i].y, nut[i].width, nut[i].height);

            layout.setText(font, tenNut[i]);

            float tx = (nut[i].x + offsetX) + (nut[i].width - layout.width)/2f;
            float ty = nut[i].y + (nut[i].height + layout.height)/2f;

            font.draw(batch, layout, tx, ty);
        }
    }
}
