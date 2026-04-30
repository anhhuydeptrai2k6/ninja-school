package com.HUY.ninjagame.Xu_Ly_Outfit;

import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;

import java.util.HashMap;

public class Offset_Quan_Ao {
    private final HashMap<TRANGTHAI, Offset_Trang_Phuc> offsets = new HashMap<>();

    public Offset_Quan_Ao setOffset(TRANGTHAI tt, float x, float y, float scale) {
        offsets.put(tt, new Offset_Trang_Phuc(x, y, scale));
        return this;
    }

    public Offset_Trang_Phuc getOffset(TRANGTHAI tt) {
        Offset_Trang_Phuc offsetTrangPhuc = offsets.get(tt);
        return offsetTrangPhuc != null ? offsetTrangPhuc : offsets.get(TRANGTHAI.DUNG_YEN);
    }
}
