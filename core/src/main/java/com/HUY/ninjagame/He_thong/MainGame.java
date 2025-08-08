package com.HUY.ninjagame.He_thong;

import com.HUY.ninjagame.Man_Hinh_Ngoai.Khoidong;
import com.badlogic.gdx.Game;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class MainGame extends Game {

    @Override
    public void create() {
        setScreen(new Khoidong(this));
    }
}
