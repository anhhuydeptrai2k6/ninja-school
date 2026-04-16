package com.HUY.ninjagame.Xu_Ly_Outfit;

import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Thu_Cuoi;
import com.badlogic.gdx.graphics.Texture;

import java.util.HashMap;

public class Xu_Ly_Thu_Cuoi {

    public static HashMap<String, Thu_Cuoi> list = new HashMap<>();

    public static void load() {
        Thu_Cuoi soiTrang = taoThu("Xích Nhãn Ngân Lang", "item/thu_cuoi/soi_trang", 2, 3, "soi_trang");
        soiTrang.setMountPoint(-4f, 3f);
        soiTrang.setOffset(TRANGTHAI.DUNG_YEN, -6f, 4f, -6f, 5f, 0f, 18f);
        soiTrang.setOffset(TRANGTHAI.DI_CHUYEN, -2f, 6f, -4f, 9f, 0f, 18f);
        soiTrang.setOffset(TRANGTHAI.NHAY, -3f, 0f, -3f, 3f, 0f, 18f);
        soiTrang.setOffset(TRANGTHAI.ROI, 0f, -11f, -1f, 1f, 0f, 22f);
        list.put("soi_trang", soiTrang);

        Thu_Cuoi soiDen = taoThu("Huyết Sắc Hung Lang", "item/thu_cuoi/soi_den", 2, 3, "soi_den");
        soiDen.setMountPoint(-4f, 3f);
        soiDen.setOffset(TRANGTHAI.DUNG_YEN, -6f, 4f, -6f, 5f, 0f, 18f);
        soiDen.setOffset(TRANGTHAI.DI_CHUYEN, -2f, 6f, -4f, 9f, 0f, 18f);
        soiDen.setOffset(TRANGTHAI.NHAY, -3f, 0f, -3f, 3f, 0f, 18f);
        soiDen.setOffset(TRANGTHAI.ROI, 0f, -11f, -1f, 1f, 0f, 22f);
        list.put("soi_den", soiDen);

        Thu_Cuoi bachHo = taoThu("Bạch Hổ", "item/thu_cuoi/bach_ho", 3, 3, "bach_ho");
        bachHo.setMountPoint(-4f, 3f);
        bachHo.setOffset(TRANGTHAI.DUNG_YEN, 0f, 6f, 0f, 8f, 0f, 35f);
        bachHo.setOffset(TRANGTHAI.DI_CHUYEN, -3f, 8f, -2f, 10f, 0f, 35f);
        bachHo.setOffset(TRANGTHAI.NHAY, -3f, 3f, -1f, 6f, 0f, 35f);
        bachHo.setOffset(TRANGTHAI.ROI, -3f, -3f, -2f, 8f, 0f, 35f);
        list.put("bach_ho", bachHo);
    }

    private static Thu_Cuoi taoThu(String ten, String path, int frameDung,int frameChay, String id){

        Texture[] dungYen = new Texture[frameDung];
        for(int i = 0; i < frameDung; i++){
            dungYen[i] = new Texture(path + "/dung_im" + (i+1) + ".png");
        }

        Texture[] chay = new Texture[frameChay];
        for(int i = 0; i < frameChay; i++){
            chay[i] = new Texture(path + "/chay" + (i+1) + ".png");
        }

        Texture nhay = new Texture(path + "/nhay.png");
        Texture roi = new Texture(path + "/roi.png");

        return new Thu_Cuoi(id, ten, dungYen, chay, nhay, roi);
    }

    public static Thu_Cuoi get(String id){
        return list.get(id);
    }
}
