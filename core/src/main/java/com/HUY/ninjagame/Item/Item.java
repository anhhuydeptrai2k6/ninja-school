package com.HUY.ninjagame.Item;

import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;
import com.HUY.ninjagame.Xu_Ly_Outfit.Offset_Trang_Phuc;
import com.badlogic.gdx.graphics.Texture;

public class Item {
    private String id;
    private String ten;
    private Texture icon;
    private LoaiTrangBi loaiTrangBi;
    private String pathTrangPhuc;
    private String idThuCuoi;

    private Offset_Trang_Phuc dungYen;
    private Offset_Trang_Phuc diChuyen;
    private Offset_Trang_Phuc nhay;
    private Offset_Trang_Phuc roi;

    public Item(String id, String ten, Texture icon, LoaiTrangBi loaiTrangBi, String pathTrangPhuc, Offset_Trang_Phuc dungYen, Offset_Trang_Phuc diChuyen, Offset_Trang_Phuc nhay, Offset_Trang_Phuc roi, String idThuCuoi) {

        this.id = id;
        this.ten = ten;
        this.icon = icon;
        this.loaiTrangBi = loaiTrangBi;
        this.pathTrangPhuc = pathTrangPhuc;

        this.dungYen = dungYen;
        this.diChuyen = diChuyen;
        this.nhay = nhay;
        this.roi = roi;

        this.idThuCuoi = idThuCuoi;
    }

    public Offset_Trang_Phuc getOffset(TRANGTHAI tt){
        switch (tt){
            case DI_CHUYEN: return diChuyen;
            case NHAY: return nhay;
            case ROI: return roi;
            default: return dungYen;
        }
    }

    public Texture getIcon() {
        return icon;
    }

    public String getTen() {
        return ten;
    }

    public LoaiTrangBi getLoaiTrangBi() {
        return loaiTrangBi;
    }

    public String getPathTrangPhuc() {
        return pathTrangPhuc;
    }

    public String getId() {
        return id;
    }

    public String getIdThuCuoi() {
        return idThuCuoi;
    }
}
