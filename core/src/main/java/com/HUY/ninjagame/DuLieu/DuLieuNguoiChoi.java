package com.HUY.ninjagame.DuLieu;

public class DuLieuNguoiChoi {
    private float x;
    private float y;
    private String aoId;
    private String quanId;
    private boolean dangLat;
    private static String mapId;


    public DuLieuNguoiChoi(){
        this.x = DuLieuHeThong.getUserTraVe().x;
        this.y = DuLieuHeThong.getUserTraVe().y;
        this.aoId = null;
        this.quanId = null;
        this.dangLat = false;
        this.mapId = DuLieuHeThong.getUserTraVe().mapId;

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

    public String getAoId() {
        return aoId;
    }

    public void setAoId(String aoId) {
        this.aoId = aoId;
    }

    public String getQuanId() {
        return quanId;
    }

    public void setQuanId(String quanId) {
        this.quanId = quanId;
    }

    public boolean isDangLat() {
        return dangLat;
    }

    public void setDangLat(boolean dangLat) {
        this.dangLat = dangLat;
    }

    public void setMapId(String mapIdd) {
        mapId = mapIdd;
        System.out.println(mapId);
    }

    public static String getMapId() {
        return mapId;
    }
}
