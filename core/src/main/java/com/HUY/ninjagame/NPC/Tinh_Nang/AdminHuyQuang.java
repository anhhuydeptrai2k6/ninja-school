package com.HUY.ninjagame.NPC.Tinh_Nang;

import com.HUY.ninjagame.He_thong.Button_Vuong;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;

public class AdminHuyQuang {

    private Button_Vuong hud;
    private boolean dangMo = false;

    public AdminHuyQuang() {

        hud = new Button_Vuong(
            new String[]{"Shop item VIP"},
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 "
        );

    }

    public void moTinhNang() {
        dangMo = true;
        hud.mo();
    }

    public void dongTinhNang() {
        dangMo = false;
        hud.dong();
    }

    public void xuLyPhim() {
        if (!dangMo) return;

        int action = hud.xuLyPhim();
        if (action != -1) {
            xuLyAction(action);
        }
    }

    public void xuLyClick(float x, float y) {
        if (!dangMo) return;

        boolean justPressed = Gdx.input.justTouched();
        boolean isTouched = Gdx.input.isTouched();

        int action = hud.xuLyClick(x, y, justPressed, isTouched);

        if (action != -1) {
            xuLyAction(action);
        } else {
            if (justPressed && !hud.clickTrung(x, y)) {
                dongTinhNang();
            }
        }
    }

    public void xuLyKeo() {
        if (!dangMo) return;
        hud.xuLyKeo();
    }

    private void xuLyAction(int action) {
        switch (action) {
            case 0:
                System.out.println("Mở shop item vjp pro");
                break;
        }
        dongTinhNang();
    }

    public void update() {
        if (!dangMo) return;

        xuLyKeo();
        xuLyPhim();

        int mouseX = Gdx.input.getX();
        int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        xuLyClick(mouseX, mouseY);
    }

    public void ve(Batch batch) {
        if (!dangMo) return;
        hud.ve(batch);
    }

    public boolean isDangMo() {
        return dangMo;
    }

    public boolean clickTrung(float x, float y) {
        if (!dangMo) return false;
        return hud.clickTrung(x, y);
    }
}
