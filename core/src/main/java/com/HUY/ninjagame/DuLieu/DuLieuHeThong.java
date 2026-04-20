package com.HUY.ninjagame.DuLieu;

import com.HUY.ninjagame.network.DTO.NhanVatTraVe;
import com.HUY.ninjagame.network.DTO.LoginTraVe;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;

public class DuLieuHeThong {
    private static NhanVatTraVe nhanVatTraVe = null;
    private static DuLieuNguoiChoi duLieuNguoiChoi;
    private static Tao_Nhan_Vat nhanVat;

    private static LoginTraVe loginTraVe;

    public static NhanVatTraVe getUserTraVe(){
        return nhanVatTraVe;
    }

    public static void setUserTraVe(NhanVatTraVe userTraVee){
        nhanVatTraVe = userTraVee;
    }

    public static LoginTraVe getLoginTraVe() {
        return loginTraVe;
    }

    public static void setLoginTraVe(LoginTraVe loginTraVee) {
        loginTraVe = loginTraVee;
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
