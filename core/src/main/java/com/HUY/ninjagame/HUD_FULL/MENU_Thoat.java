package com.HUY.ninjagame.HUD_FULL;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.He_thong.Loading_Screen;
import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.Man_Hinh_Ngoai.ManHinhChinh;
import com.HUY.ninjagame.network.ApiService;
import com.HUY.ninjagame.network.DTO.NhanVatTraVe;

public class MENU_Thoat {
    private final MainGame game;

    public MENU_Thoat(MainGame game){
        this.game = game;
    }

    public void thucHien() {
        NhanVatTraVe nhanVatTraVe = DuLieuHeThong.getUserTraVe();
        if (nhanVatTraVe != null) {
            DuLieuNguoiChoi duLieuNguoiChoi = DuLieuHeThong.getDuLieuNguoiChoi();
            NhanVatTraVe userLuu = new NhanVatTraVe();
            userLuu.id = DuLieuHeThong.getUserTraVe().id;
            userLuu.level = DuLieuHeThong.getUserTraVe().level;
            userLuu.x = duLieuNguoiChoi.getX();
            userLuu.y = duLieuNguoiChoi.getY();
            userLuu.mapId = duLieuNguoiChoi.getMapId();
            userLuu.aoId = duLieuNguoiChoi.getAoId();
            userLuu.quanId = duLieuNguoiChoi.getQuanId();
            userLuu.matNaId = duLieuNguoiChoi.getMatNaId();
            userLuu.thuCuoiId = duLieuNguoiChoi.getThuCuoiId();
            userLuu.yen = duLieuNguoiChoi.getYen();
            userLuu.xu = duLieuNguoiChoi.getXu();
            userLuu.luong = duLieuNguoiChoi.getLuong();
            ApiService.SaveGame(userLuu);
        }
        game.setScreen(new ManHinhChinh(game));
    }
}
