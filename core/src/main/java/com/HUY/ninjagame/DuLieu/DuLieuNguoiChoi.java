package com.HUY.ninjagame.DuLieu;

public class DuLieuNguoiChoi {
    private float x;
    private float y;
    private String name;
    private int level;
    private String gioiTinh;
    private int kieuToc;
    private String aoId;
    private String quanId;
    private String matNaId;
    private String thuCuoiId;
    private boolean dangLat;
    private String mapId;
    private int yen;
    private int xu;
    private int luong;


    public DuLieuNguoiChoi(){
        this.x = DuLieuHeThong.getUserTraVe().x;
        this.y = DuLieuHeThong.getUserTraVe().y;
        this.name = DuLieuHeThong.getUserTraVe().name;
        this.level = DuLieuHeThong.getUserTraVe().level;
        this.gioiTinh = DuLieuHeThong.getUserTraVe().gioiTinh;
        this.kieuToc = DuLieuHeThong.getUserTraVe().kieuToc;
        this.aoId = DuLieuHeThong.getUserTraVe().aoId;
        this.quanId = DuLieuHeThong.getUserTraVe().quanId;
        this.matNaId = DuLieuHeThong.getUserTraVe().matNaId;
        this.thuCuoiId = DuLieuHeThong.getUserTraVe().thuCuoiId;
        this.dangLat = false;
        this.mapId = DuLieuHeThong.getUserTraVe().mapId;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setKieuToc(int kieuToc) {
        this.kieuToc = kieuToc;
    }

    public int getKieuToc() {
        return kieuToc;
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

    public void setAoId(String aoIdd) {
        aoId = aoIdd;
    }

    public String getQuanId() {
        return quanId;
    }

    public void setQuanId(String quanIdd) {
        quanId = quanIdd;
    }

    public String getMatNaId() {
        return matNaId;
    }

    public void setMatNaId(String matNaId) {
        this.matNaId = matNaId;
    }

    public String getThuCuoiId() {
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

    public String getMapId() {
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
