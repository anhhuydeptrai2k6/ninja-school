package com.HUY.ninjagame.HUD_FULL;

import com.HUY.ninjagame.He_thong.Button_Vuong;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;


public class HUD_TIN_NHAN {
    private Button_Vuong nutBar;

    public HUD_TIN_NHAN() {
        String[] tenNut = {"Công cộng", "Chung nhóm", "Kênh thế giới", "Gia tộc", "Chặn tin nhắn", "Báo lỗi với \n   Admin"};
        String characters = "C ô n g c ộ h u ó m K ê t ế i ớ G a ộ C ặ ắ B á o l ỗ v ớ A d";
        nutBar = new Button_Vuong(tenNut, characters);
    }

    public void mo() {
        nutBar.mo();
    }

    public void dong() {
        nutBar.dong();
    }

    public boolean isDangMo() {
        return nutBar.isDangMo();
    }

    public void xuLyPhim() {
        nutBar.xuLyPhim();
    }

    public boolean clickTrung(float x, float y) {
        return nutBar.clickTrung(x, y);
    }

    public void xuLyClick(float x, float y) {
        nutBar.xuLyClick(x, y, Gdx.input.justTouched(), Gdx.input.isTouched());
    }

    public void xuLyKeo() {
        nutBar.xuLyKeo();
    }

    public void ve(SpriteBatch batch) {
        nutBar.ve(batch);
    }
}
