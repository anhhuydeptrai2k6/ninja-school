package com.HUY.ninjagame.HUD_FULL;

import com.HUY.ninjagame.He_thong.Button_Vuong;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class HUD_TONG_HOP {
    private Button_Vuong buttonBar;

    public HUD_TONG_HOP() {
        String[] tenNut = {"Bản đồ", "Nhiệm vụ", "Gia tộc", "Vòng xoay\n may mắn", "Cấu hình"};
        String characters = "B ả n đ ồ N h i ệ m v ụ G a t ộ c V ò g x o y ắ C ấ u ì";

        buttonBar = new Button_Vuong(tenNut, characters);
    }

    public void mo() {
        buttonBar.mo();
    }

    public void dong() {
        buttonBar.dong();
    }

    public boolean isDangMo() {
        return buttonBar.isDangMo();
    }

    public void xuLyPhim() {
        buttonBar.xuLyPhim();
    }

    public boolean clickTrung(float x, float y) {
        return buttonBar.clickTrung(x, y);
    }

    public void xuLyClick(float x, float y) {
        buttonBar.xuLyClick(x, y, Gdx.input.justTouched(), Gdx.input.isTouched());
    }

    public void xuLyKeo() {
        buttonBar.xuLyKeo();
    }

    public void ve(SpriteBatch batch) {
        buttonBar.ve(batch);
    }
}
