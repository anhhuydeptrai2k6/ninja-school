package com.HUY.ninjagame.Item;

import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;
import com.HUY.ninjagame.Xu_Ly_Outfit.Offset_Trang_Phuc;
import com.badlogic.gdx.graphics.Texture;

public class Item {
    private String id;
    private String ten;
    private Texture icon;
    private Loai_Item loaiItem;
    private int levelYeuCau;
    private int giaMua;
    private String loaiTienMua;

    private String pathTrangPhuc; // null nếu không phải đồ mặc
    private String gioiTinh; // "nam", "nu", hoặc null (dùng chung)

    private Offset_Trang_Phuc dungYen;
    private Offset_Trang_Phuc diChuyen;
    private Offset_Trang_Phuc nhay;
    private Offset_Trang_Phuc roi;

    public Item(
        String id, String ten, Texture icon, Loai_Item loaiItem, int levelYeuCau, int giaMua, String loaiTienMua,
        String pathTrangPhuc,
        String gioiTinh,
        Offset_Trang_Phuc dungYen,
        Offset_Trang_Phuc diChuyen,
        Offset_Trang_Phuc nhay,
        Offset_Trang_Phuc roi
    ) {
        this.id = id;
        this.ten = ten;
        this.icon = icon;
        this.loaiItem = loaiItem;
        this.pathTrangPhuc = pathTrangPhuc;
        this.levelYeuCau = levelYeuCau;
        this.gioiTinh = gioiTinh;
        this.giaMua = giaMua;
        this.loaiTienMua = loaiTienMua;

        this.dungYen = dungYen;
        this.diChuyen = diChuyen;
        this.nhay = nhay;
        this.roi = roi;
    }

    public Offset_Trang_Phuc getOffset(TRANGTHAI trangthai){
        if(dungYen == null) return null;

        switch (trangthai){
            case DI_CHUYEN: return diChuyen;
            case NHAY: return nhay;
            case ROI: return roi;
            default: return dungYen;
        }
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public int getLevelYeuCau() {
        return levelYeuCau;
    }

    public String getPathTrangPhuc() {
        return pathTrangPhuc;
    }

    public Texture getIcon() {
        return icon;
    }

    public String getTen() {
        return ten;
    }

    public Loai_Item getLoaiTrangBi() {
        return loaiItem;
    }

    public String getId() {
        return id;
    }

    public int getGiaMua() {
        return giaMua;
    }

    public String getLoaiTienMua() {
        return loaiTienMua;
    }

    public Item clone() {
        return new Item(
            this.id,
            this.ten,
            this.icon,
            this.loaiItem,
            this.levelYeuCau,
            this.giaMua,
            this.loaiTienMua,
            this.pathTrangPhuc,
            this.gioiTinh,
            this.dungYen,
            this.diChuyen,
            this.nhay,
            this.roi
        );
    }
}
