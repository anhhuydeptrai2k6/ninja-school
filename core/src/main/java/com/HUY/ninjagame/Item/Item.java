package com.HUY.ninjagame.Item;

import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
import com.badlogic.gdx.graphics.Texture;

public class Item {
    private String id;
    private String ten;
    private Texture icon;
    private LoaiTrangBi loaiTrangBi;

    public Item(String id, String ten, Texture icon, LoaiTrangBi loaiTrangBi) {
        this.id = id;
        this.ten = ten;
        this.icon = icon;
        this.loaiTrangBi = loaiTrangBi;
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
}
