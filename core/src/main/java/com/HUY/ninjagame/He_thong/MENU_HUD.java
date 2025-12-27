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

public class MENU_HUD {
    private Texture nutThuong, nutSang;
    private Rectangle[] nut;
    private float[] yNut;

    private String[] tenNut = {"Bản thân", "Tổng hợp", "Tính năng", "Tin nhắn", "Thoát"};

    private int soNut;
    private int soNutDangHien = 0;
    private int nutDuocChon = 0;

    private boolean vuaMo = false;
    private boolean dangMo = false;
    private float time = 0;

    private float offsetX = 0;
    private float offsetTargetX = 0;
    private boolean dangKeo = false;
    private float xBanDau;

    private BitmapFont font;
    private GlyphLayout layout;

    private MENU_EVENT menuEvent = MENU_EVENT.NONE;

    public MENU_HUD(){
        soNut = tenNut.length;

        nutThuong = new Texture("anh_nen/nutvuong_up.png");
        nutSang = new Texture("anh_nen/nutvuong_down.png");

        nut = new Rectangle[soNut];
        yNut = new float[soNut];

        float w = 110;
        float h = 110;
        float khoangCach = 8;
        float tongChieuRong = soNut * w + (soNut - 1) * khoangCach;
        float xBatDau = (Gdx.graphics.getWidth() - tongChieuRong) / 2f;
        float y = 90;

        for (int i = 0; i < soNut; i++){
            nut[i] = new Rectangle(xBatDau + i * (w + khoangCach), y, w, h);
            yNut[i] = -120;
        }

        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 16;
        parameter.color = Color.GOLD;
        parameter.characters = "B ả n t h â T ổ g h ợ p í ă i ắ o á";
        font = generator.generateFont(parameter);
        generator.dispose();
    }

    public MENU_EVENT menuEvent(int index){
        switch (index){
            case 0 : return MENU_EVENT.BAN_THAN;
            case 1 : return MENU_EVENT.TONG_HOP;
            case 2 : return MENU_EVENT.TINH_NANG;
            case 3 : return MENU_EVENT.TIN_NHAN;
            case 4 : return MENU_EVENT.THOAT;
        }
        return MENU_EVENT.NONE;
    }

    public MENU_EVENT getMenuEvent(){
        return menuEvent;
    }

    public void resetMenuEvent(){
        menuEvent = MENU_EVENT.NONE;
    }

    public void mo(){
        if (dangMo) return;
        dangMo = true;
        vuaMo = true;
        soNutDangHien = 0;
        time = 0;
        offsetX = offsetTargetX = 0;
    }

    public void dong(){
        dangMo = false;
    }

    public boolean isDangMo(){
        return dangMo;
    }


    public boolean clickTrongMenu(float x, float y){
        if (!dangMo) return false;

        for (int i = 0; i < soNutDangHien; i++){
            float rx = nut[i].x + offsetX;
            float ry = yNut[i];
            if (x >= rx && x <= rx + nut[i].width && y >= ry && y <= ry + nut[i].height){
                return true;
            }
        }
        return false;
    }

    public void xuLyClick(float x, float y){
        if (!dangMo) return;

        boolean daChon = false;

        for (int i = 0; i < soNutDangHien; i++){
            if (x >= nut[i].x + offsetX && x <= nut[i].x + nut[i].width + offsetX && y >= yNut[i] && y <= yNut[i] + nut[i].height){
                nutDuocChon = i;
                daChon = true;
                break;
            }
        }

        if (daChon) menuEvent = menuEvent(nutDuocChon);
    }

    public void xuLyPhim(){
        if (!dangMo) return;

        if (vuaMo){
            vuaMo = false;
            return;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)){
            nutDuocChon--;
            if (nutDuocChon < 0) nutDuocChon = soNutDangHien - 1;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)){
            nutDuocChon++;
            if (nutDuocChon >= soNutDangHien) nutDuocChon = 0;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER) || Gdx.input.isKeyJustPressed(Input.Keys.F1)) menuEvent = menuEvent(nutDuocChon);
    }

    public void xuLyKeo(){
        if (!dangMo) return;

        float tongChieuRong = soNut * 110f + (soNut - 1) * 8f;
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

    public void update(float delta){
        if (!dangMo) return;

        time += delta;
        if (time > 0.05f && soNutDangHien < soNut){
            yNut[soNutDangHien] = -120;
            soNutDangHien++;
            time = 0;
        }
        for (int i = 0; i < soNutDangHien; i++){
            if (yNut[i] < 0){
                yNut[i] += 400 * delta;
                if (yNut[i] > 0) yNut[i] = 0;
            }
        }
    }

    public void ve(SpriteBatch batch){
        if (!dangMo) return;

        for (int i = 0; i < soNutDangHien; i++){
            Texture texture = (i == nutDuocChon) ? nutSang : nutThuong;

            batch.draw(texture, nut[i].x + offsetX, yNut[i], nut[i].width, nut[i].height);
            layout.setText(font, tenNut[i]);
            float tx = nut[i].x + offsetX + (nut[i].width - layout.width) / 2f;
            float ty = yNut[i] + (nut[i].height + layout.height) / 2f;
            font.draw(batch, layout, tx, ty);
        }
    }
}
