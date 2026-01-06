package com.HUY.ninjagame.HUD_FULL;

import com.HUY.ninjagame.He_thong.Loading_Screen;
import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.Man_Hinh_Ngoai.ManHinhChinh;

public class MENU_Thoat {
    private final MainGame game;

    public MENU_Thoat(MainGame game){
        this.game = game;
    }

    public void thucHien(){
        game.setScreen(new Loading_Screen(game, new ManHinhChinh(game)));
    }
}
