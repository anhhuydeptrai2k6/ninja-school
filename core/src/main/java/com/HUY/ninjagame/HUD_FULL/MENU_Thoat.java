package com.HUY.ninjagame.HUD_FULL;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.He_thong.Loading_Screen;
import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.Man_Hinh_Ngoai.ManHinhChinh;
import com.HUY.ninjagame.network.ApiService;
import com.HUY.ninjagame.network.DTO.UserTraVe;

public class MENU_Thoat {
    private final MainGame game;

    public MENU_Thoat(MainGame game){
        this.game = game;
    }

    public void thucHien() {
        UserTraVe userTraVe = DuLieuHeThong.getUserTraVe();
        if (userTraVe != null) {
            DuLieuNguoiChoi duLieuNguoiChoi = DuLieuHeThong.getDuLieuNguoiChoi();
            UserTraVe userLuu = new UserTraVe();
            userLuu.id = DuLieuHeThong.getUserTraVe().id;
            userLuu.level = DuLieuHeThong.getUserTraVe().level;
            userLuu.x = duLieuNguoiChoi.getX();
            userLuu.y = duLieuNguoiChoi.getY();
            userLuu.username = DuLieuHeThong.getUserTraVe().username;
            userLuu.mapId = DuLieuNguoiChoi.getMapId();
            userLuu.aoId = DuLieuNguoiChoi.getAoId();
            userLuu.quanId = DuLieuNguoiChoi.getQuanId();
            userLuu.thuCuoiId = DuLieuNguoiChoi.getThuCuoiId();
            userLuu.yen = duLieuNguoiChoi.getYen();
            userLuu.xu = duLieuNguoiChoi.getXu();
            userLuu.luong = duLieuNguoiChoi.getLuong();
            ApiService.SaveGame(userLuu);
        }
        game.setScreen(new Loading_Screen(game, new ManHinhChinh(game)));
    }
}
