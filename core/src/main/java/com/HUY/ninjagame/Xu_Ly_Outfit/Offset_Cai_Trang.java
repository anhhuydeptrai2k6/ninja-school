package com.HUY.ninjagame.Xu_Ly_Outfit;

import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;

public class Offset_Cai_Trang {
    private Offset_Quan_Ao offsetDau;
    private Offset_Quan_Ao offsetThan;
    private Offset_Quan_Ao offsetChan;

    private Offset_Quan_Ao offsetDauCuoiThu;

    public Offset_Cai_Trang setDau(TRANGTHAI tt, float x, float y, float scale) {
        if (offsetDau == null) offsetDau = new Offset_Quan_Ao();
        offsetDau.setOffset(tt, x, y, scale);
        return this;
    }

    public Offset_Cai_Trang setThan(TRANGTHAI tt, float x, float y, float scale) {
        if (offsetThan == null) offsetThan = new Offset_Quan_Ao();
        offsetThan.setOffset(tt, x, y, scale);
        return this;
    }

    public Offset_Cai_Trang setChan(TRANGTHAI tt, float x, float y, float scale) {
        if (offsetChan == null) offsetChan = new Offset_Quan_Ao();
        offsetChan.setOffset(tt, x, y, scale);
        return this;
    }

    public Offset_Cai_Trang setDauCuoiThu(TRANGTHAI tt, float x, float y, float scale) {
        if (offsetDauCuoiThu == null) offsetDauCuoiThu = new Offset_Quan_Ao();
        offsetDauCuoiThu.setOffset(tt, x, y, scale);
        return this;
    }

    public Offset_Trang_Phuc getDau(TRANGTHAI tt)  {
        return offsetDau  != null ? offsetDau.getOffset(tt)  : null;
    }
    public Offset_Trang_Phuc getThan(TRANGTHAI tt) {
        return offsetThan != null ? offsetThan.getOffset(tt) : null;
    }
    public Offset_Trang_Phuc getChan(TRANGTHAI tt) {
        return offsetChan != null ? offsetChan.getOffset(tt) : null;
    }

    public Offset_Trang_Phuc getDauCuoiThu(TRANGTHAI tt) {
        return offsetDauCuoiThu != null ? offsetDauCuoiThu.getOffset(tt) : null;
    }
}
