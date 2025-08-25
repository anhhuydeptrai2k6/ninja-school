package com.HUY.ninjagame.NhanVatNam;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class nhanvatdichuyen {
    Texture dauAD,thanAD, chanAD;
    private float x = 0, y = 0;
    private final float tocdodichuyen = 7, trongluc = -0.5f;
    private boolean phimtraidanggiu = false, phimphaidanggiu = false, phimnhaydanggiu = false;
    private float vX = 0, vY = 0;
    private boolean dangdungdat = true, danhay = false;
    private boolean flipX = false;
    private float rong, cao;



    public nhanvatdichuyen(String dau, String than, String chan){
        dauAD = new Texture(dau);
        thanAD = new Texture(than);
        chanAD = new Texture(chan);
        rong = 31;
    }

    public void venhanvatnam(SpriteBatch batch, float x, float y){
        batch.draw(chanAD, x, y + 5, 31, 16);
        batch.draw(thanAD, x - 6, y + 15, 41, 24);
        batch.draw(dauAD, x - 2, y + 34, 40, 39);
    }

    public void setToadonhanvat(float x, float y){
        this.x = x;
        this.y = y;
    }

    public void ve(SpriteBatch batch){
        capnhat();
        float flipscale = flipX ? -1f : 1;
        float Xbase = flipX ? x + rong : x;
        batch.draw(chanAD, Xbase, y + 5 , 31 * flipscale, 16);
        batch.draw(thanAD, Xbase - 6 * flipscale , y + 15 , 41 * flipscale, 24);
        batch.draw(dauAD, Xbase - 2 * flipscale, y + 34, 40 * flipscale, 39);
    }

    public void dichtrai(){
        phimtraidanggiu = true;
        phimphaidanggiu = false;
    }
    public void dichphai(){
        phimphaidanggiu = true;
        phimtraidanggiu = false;
    }
    public void dungtrai(){
        phimtraidanggiu = false;
    }
    public void dungphai(){
        phimphaidanggiu = false;
    }
    public void nhay(){
        phimnhaydanggiu = true;
    }
    public void roi(){
        phimnhaydanggiu = false;
    }
    public void setfliptrai(){
        flipX = true;
    }
    public void setflipphai(){
        flipX = false;
    }
    public void capnhat(){
        if (phimtraidanggiu) vX = -tocdodichuyen;
        else if (phimphaidanggiu) vX = tocdodichuyen;
        else vX = 0;
        x += vX;

        if (dangdungdat  && phimnhaydanggiu && !danhay){
            vY = 10;
            dangdungdat = false;
            danhay = true;
        }
        if (!dangdungdat){
            vY += trongluc;
        }
        y += vY;
        if (y < 150){
            y = 150;
            danhay = false;
            dangdungdat = true;
            vY = 0;
        }
    }





}
