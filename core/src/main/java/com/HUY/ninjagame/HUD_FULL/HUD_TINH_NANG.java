package com.HUY.ninjagame.HUD_FULL;

import com.HUY.ninjagame.He_thong.Button_Vuong;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class HUD_TINH_NANG {
    private Button_Vuong nutBar;

    public HUD_TINH_NANG() {
        String[] tenNut = {"Bảo vệ tài \n   khoản", "Nhóm", "Bạn bè", "Thù địch", "Trạng thái PK", "Tự động"};
        String characters = "B ả o v ệ t à i k h n N ó m ạ b è T ù đ ị c r ạ g á P K ự ộ";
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
