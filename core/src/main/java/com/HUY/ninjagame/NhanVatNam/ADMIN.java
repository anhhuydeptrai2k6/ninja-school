package com.HUY.ninjagame.NhanVatNam;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class ADMIN {
    Texture dauAD,thanAD, chanAD;

    public ADMIN(String dau, String than, String chan){
        dauAD = new Texture(dau);
        thanAD = new Texture(than);
        chanAD = new Texture(chan);
    }

    public void venhanvatnam(SpriteBatch batch, float x, float y){
        batch.draw(chanAD, x, y + 5, 31, 16);
        batch.draw(thanAD, x - 6, y + 15, 41, 24);
        batch.draw(dauAD, x - 2, y + 34, 40, 39);
    }



}
