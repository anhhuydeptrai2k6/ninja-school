package com.HUY.ninjagame.DuLieu;

import com.HUY.ninjagame.network.DTO.UserTraVe;

public class DuLieuHeThong {
    private static UserTraVe userTraVe = null;
    private static DuLieuNguoiChoi duLieuNguoiChoi;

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
}
