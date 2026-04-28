package com.HUY.ninjagame.He_thong;

import com.HUY.ninjagame.HUD_FULL.HUD;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Di_Chuyen;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.*;

public class Thaotac extends InputAdapter {

    private Di_Chuyen nhanVat;

    private boolean bamPhimTrai = false;
    private boolean bamPhimPhai = false;

    private HUD hud;

    private boolean enabled = true;

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public Thaotac(Di_Chuyen nhanVat, HUD hud){
        this.nhanVat = nhanVat;
        this.hud = hud;
    }

    @Override
    public boolean keyDown(int keycode) {
        if (hud.dangMoMenu()) return true;
        if (!enabled) return false;
        switch (keycode) {
            case  Input.Keys.LEFT:
                nhanVat.Sang_Trai();
                nhanVat.setMoveLeft(true);
                nhanVat.setMoveRight(false);
                break;
            case  Input.Keys.RIGHT:
                nhanVat.Sang_Phai();
                nhanVat.setMoveRight(true);
                nhanVat.setMoveLeft(false);
                break;
            case Input.Keys.UP:
                if (nhanVat.getTrangthai() != TRANGTHAI.ROI) nhanVat.Nhay();
                break;
        }
        return true;
    }
    @Override
    public boolean keyUp(int keycode) {
        if (hud.dangMoMenu()) return true;
        if (!enabled) return false;
        switch (keycode) {
            case  Input.Keys.LEFT:
                nhanVat.setMoveLeft(false);
                break;
            case  Input.Keys.RIGHT:
                nhanVat.setMoveRight(false);
                break;
        }
        if (bamPhimTrai && !bamPhimPhai) nhanVat.Sang_Trai();
        else if (bamPhimPhai && !bamPhimTrai) nhanVat.Sang_Phai();
        else if (!bamPhimTrai && !bamPhimPhai) nhanVat.Dung_Im();

        return true;
    }
}
