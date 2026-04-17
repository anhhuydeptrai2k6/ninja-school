package com.HUY.ninjagame.He_thong;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.Man_Hinh_Ngoai.Khoidong;
import com.HUY.ninjagame.NPC.offsetNPC.offsetAdminHuyQuang;
import com.HUY.ninjagame.Xu_Ly_Outfit.Xu_Ly_Thu_Cuoi;
import com.HUY.ninjagame.network.ApiService;
import com.HUY.ninjagame.network.DTO.UserTraVe;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.assets.AssetManager;


public class MainGame extends Game {
    public AssetManager assetManager;

    public MainGame(){
        assetManager = new AssetManager();
    }

    @Override
    public void create() {

        Button_Vuong.load();
        Xu_Ly_Thu_Cuoi.load();
        Item_Test.load();
        offsetAdminHuyQuang.load();
        Toast.loadAssets();

        setScreen(new Khoidong(this));
    }

    @Override
    public void dispose() {
        UserTraVe userTraVe = DuLieuHeThong.getUserTraVe();
        if (userTraVe != null){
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
    }
}
