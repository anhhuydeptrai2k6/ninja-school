package com.HUY.ninjagame.He_thong;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Rectangle;


public class Chuyen_Map {
    public Rectangle vungChuyenMap;
    public Screen mapTiepTheo;
    public float spawnX;
    public float spawnY;

    public Chuyen_Map(Rectangle vungChuyenMap, Screen mapTiepTheo, float spawnX, float spawnY){
        this.vungChuyenMap = vungChuyenMap;
        this.mapTiepTheo = mapTiepTheo;
        this.spawnX = spawnX;
        this.spawnY = spawnY;
    }
}
