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

    public Item(
        String id, String ten, Texture icon, Loai_Item loaiItem, int levelYeuCau, int giaMua, String loaiTienMua,
        String pathTrangPhuc,
        String gioiTinh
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
            this.gioiTinh
        );
    }
}
