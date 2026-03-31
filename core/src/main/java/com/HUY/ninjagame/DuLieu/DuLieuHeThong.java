package com.HUY.ninjagame.DuLieu;

import com.HUY.ninjagame.network.DTO.UserTraVe;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;

public class DuLieuHeThong {
    private static UserTraVe userTraVe = null;
    private static DuLieuNguoiChoi duLieuNguoiChoi;
    private static Tao_Nhan_Vat nhanVat;

    public static UserTraVe getUserTraVe(){
        return userTraVe;
    }

    public static void setUserTraVe(UserTraVe userTraVee){
        userTraVe = userTraVee;
    }

    public static DuLieuNguoiChoi getDuLieuNguoiChoi() {
        return duLieuNguoiChoi;
    }

    public static void setDuLieuNguoiChoi(DuLieuNguoiChoi duLieuNguoiChoi) {
        DuLieuHeThong.duLieuNguoiChoi = duLieuNguoiChoi;
    }

    public static Tao_Nhan_Vat getNhanVat() {
        return nhanVat;
    }

    public static void setNhanVat(Tao_Nhan_Vat nhanVat) {
        DuLieuHeThong.nhanVat = nhanVat;
    }
}
