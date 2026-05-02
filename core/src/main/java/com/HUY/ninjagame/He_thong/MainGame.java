package com.HUY.ninjagame.He_thong;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.ManHinhTrong.Tone;
import com.HUY.ninjagame.Man_Hinh_Ngoai.Khoidong;
import com.HUY.ninjagame.NPC.offsetNPC.offsetAdminHuyQuang;
import com.HUY.ninjagame.NPC.offsetNPC.offsetAdminDangHai;
import com.HUY.ninjagame.Xu_Ly_Outfit.Xu_Ly_Cai_Trang;
import com.HUY.ninjagame.Xu_Ly_Outfit.Xu_Ly_Quan_Ao;
import com.HUY.ninjagame.Xu_Ly_Outfit.Xu_Ly_Thu_Cuoi;
import com.HUY.ninjagame.network.ApiService;
import com.HUY.ninjagame.network.DTO.NhanVatTraVe;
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
        Xu_Ly_Quan_Ao.load();
        Xu_Ly_Cai_Trang.load();
        Item_Test.load();
        offsetAdminHuyQuang.load();
        offsetAdminDangHai.load();
        Toast.loadAssets();
        Toast_Ingame.loadAssets();

        setScreen(new Khoidong(this));
    }

    @Override
    public void dispose() {
        NhanVatTraVe nhanVatTraVe = DuLieuHeThong.getUserTraVe();
        if (nhanVatTraVe != null){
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
    }
}
