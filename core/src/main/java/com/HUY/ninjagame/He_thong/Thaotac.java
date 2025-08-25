package com.HUY.ninjagame.He_thong;

import com.badlogic.gdx.InputAdapter;
import com.HUY.ninjagame.NhanVatNam.*;
import com.badlogic.gdx.*;

public class Thaotac extends InputAdapter {

    nhanvatdichuyen Nhanvatnam;

    public Thaotac(nhanvatdichuyen Nhanvat){
        this.Nhanvatnam = Nhanvat;
    }

    @Override
    public boolean keyDown(int keycode) {
        switch (keycode) {
            case  Input.Keys.LEFT: Nhanvatnam.dichtrai();Nhanvatnam.setfliptrai();break;

            case  Input.Keys.RIGHT: Nhanvatnam.dichphai();Nhanvatnam.setflipphai();break;

            case Input.Keys.UP: Nhanvatnam.nhay();break;
        }
        return true;
    }
    @Override
    public boolean keyUp(int keycode) {
        switch (keycode) {
            case  Input.Keys.LEFT: Nhanvatnam.dungtrai();break;

            case  Input.Keys.RIGHT: Nhanvatnam.dungphai();break;

            case Input.Keys.UP: Nhanvatnam.roi();break;
        }
        return true;
    }
}
