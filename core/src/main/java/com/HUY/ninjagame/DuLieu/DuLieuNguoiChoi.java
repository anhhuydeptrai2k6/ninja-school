package com.HUY.ninjagame.DuLieu;

public class DuLieuNguoiChoi {
    private float x;
    private float y;
    private static String aoId;
    private static String quanId;
    private boolean dangLat;
    private static String mapId;


    public DuLieuNguoiChoi(){
        this.x = DuLieuHeThong.getUserTraVe().x;
        this.y = DuLieuHeThong.getUserTraVe().y;
        aoId = DuLieuHeThong.getUserTraVe().aoId;
        quanId = DuLieuHeThong.getUserTraVe().quanId;
        this.dangLat = false;
        mapId = DuLieuHeThong.getUserTraVe().mapId;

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

    public static String getAoId() {
        return aoId;
    }

    public void setAoId(String aoIdd) {
        aoId = aoIdd;
    }

    public static String getQuanId() {
        return quanId;
    }

    public void setQuanId(String quanIdd) {
        quanId = quanIdd;
    }

    public boolean isDangLat() {
        return dangLat;
    }

    public void setDangLat(boolean dangLat) {
        this.dangLat = dangLat;
    }

    public void setMapId(String mapIdd) {
        mapId = mapIdd;
    }

    public static String getMapId() {
        return mapId;
    }
}
