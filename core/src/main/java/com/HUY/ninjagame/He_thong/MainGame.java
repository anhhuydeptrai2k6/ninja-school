package com.HUY.ninjagame.He_thong;

import com.HUY.ninjagame.Man_Hinh_Ngoai.Khoidong;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.assets.AssetManager;


public class MainGame extends Game {
    public AssetManager assetManager;

    public MainGame(){
        assetManager = new AssetManager();
    }

    @Override
    public void create() {
        setScreen(new Khoidong(this));
    }
}
