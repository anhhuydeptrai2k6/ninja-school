package com.HUY.ninjagame.DuLieu;

public class DuLieuNguoiChoi {
    private float x;
    private float y;


    public DuLieuNguoiChoi(){
        this.x = DuLieuHeThong.getUserTraVe().x;
        this.y = DuLieuHeThong.getUserTraVe().y;

        DuLieuHeThong.setDuLieuNguoiChoi(this);
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }
}
