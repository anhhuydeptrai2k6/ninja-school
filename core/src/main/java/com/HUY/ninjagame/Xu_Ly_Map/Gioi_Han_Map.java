package com.HUY.ninjagame.Xu_Ly_Map;

import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Di_Chuyen;
import com.badlogic.gdx.math.MathUtils;

public class Gioi_Han_Map {
    private float mapW;
    private float mapH;

    public Gioi_Han_Map(float mapW, float mapH){
        this.mapW = mapW;
        this.mapH = mapH;
    }

    public void setGioiHan(Di_Chuyen nhanVat){
        float x = nhanVat.getX();
        float y = nhanVat.getY();

        float w = nhanVat.getRectNhanVat().width;
        float h = nhanVat.getRectNhanVat().height;

        x = MathUtils.clamp(x, 0, mapW - w);
        y = MathUtils.clamp(y, 0, mapH - h);

        nhanVat.setX(x);
        nhanVat.setY(y);
    }
}
