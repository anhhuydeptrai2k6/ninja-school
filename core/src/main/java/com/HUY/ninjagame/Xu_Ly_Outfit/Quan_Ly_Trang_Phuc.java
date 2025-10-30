package com.HUY.ninjagame.Xu_Ly_Outfit;

public class Quan_Ly_Trang_Phuc {
    public Trang_Phuc getTrangPhuc(Set_Do setDo){
        switch (setDo){
            case SET_0x:
                return new Trang_Phuc("nhanvat/nam/set0x");
            case SET_9x:
                return new Trang_Phuc("nhanvat/nam/set9x");
            default:
                return new Trang_Phuc("nhanvat/nam/set0x");
        }
    }
}
