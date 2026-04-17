package com.HUY.ninjagame.DuLieu;

public class DuLieuNguoiChoi {
    private float x;
    private float y;
    private int level;
    private static String aoId;
    private static String quanId;
    private static String thuCuoiId;
    private boolean dangLat;
    private static String mapId;
    private int yen;
    private int xu;
    private int luong;


    public DuLieuNguoiChoi(){
        this.x = DuLieuHeThong.getUserTraVe().x;
        this.y = DuLieuHeThong.getUserTraVe().y;
        this.level = DuLieuHeThong.getUserTraVe().level;
        aoId = DuLieuHeThong.getUserTraVe().aoId;
        quanId = DuLieuHeThong.getUserTraVe().quanId;
        thuCuoiId = DuLieuHeThong.getUserTraVe().thuCuoiId;
        this.dangLat = false;
        mapId = DuLieuHeThong.getUserTraVe().mapId;
        this.yen = DuLieuHeThong.getUserTraVe().yen;
        this.xu = DuLieuHeThong.getUserTraVe().xu;
        this.luong = DuLieuHeThong.getUserTraVe().luong;

        DuLieuHeThong.setDuLieuNguoiChoi(this);
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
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

    public static String getThuCuoiId() {
        return thuCuoiId;
    }

    public void setThuCuoiId(String thuCuoiIdd) {
        thuCuoiId = thuCuoiIdd;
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

    public int getYen() {
        return yen;
    }

    public void setYen(int yen) {
        this.yen = yen;
    }

    public boolean truYen(int soLuong){
        if (soLuong > yen){
            return false;
        }
        else {
            yen -= soLuong;
            return true;
        }
    }

    public void congYen(int soLuong){
        yen += soLuong;
    }

    public int getXu() {
        return xu;
    }

    public void setXu(int xu) {
        this.xu = xu;
    }

    public boolean truXu(int soLuong){
        if (soLuong > xu){
            return false;
        }
        else {
            xu -= soLuong;
            return true;
        }
    }

    public void congXu(int soLuong){
        xu += soLuong;
    }

    public int getLuong() {
        return luong;
    }

    public void setLuong(int luong) {
        this.luong = luong;
    }

    public boolean truLuong(int soLuong){
        if (soLuong > luong){
            return false;
        }
        else {
            luong -= soLuong;
            return true;
        }
    }

    public void congLuong(int soLuong){
        luong += soLuong;
    }
}
