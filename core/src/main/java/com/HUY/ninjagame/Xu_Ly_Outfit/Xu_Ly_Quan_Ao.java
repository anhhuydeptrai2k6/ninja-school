package com.HUY.ninjagame.Xu_Ly_Outfit;

import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;

import java.util.HashMap;

public class Xu_Ly_Quan_Ao {
    private static final HashMap<String, Offset_Quan_Ao> mapAoQuan = new HashMap<>();

    public static void load() {

        // ===== SET 0X =====

        mapAoQuan.put("ao_0x_nam", new Offset_Quan_Ao()
            .setOffset(TRANGTHAI.DUNG_YEN,   0f, 16f, 1f)
            .setOffset(TRANGTHAI.DI_CHUYEN,  1f, 16f, 1f)
            .setOffset(TRANGTHAI.NHAY,        0f, 17f, 1f)
            .setOffset(TRANGTHAI.ROI,        -3f, 28f, 1.1f)
        );

        mapAoQuan.put("ao_0x_nu", new Offset_Quan_Ao()
            .setOffset(TRANGTHAI.DUNG_YEN,   0f, 15f, 1f)
            .setOffset(TRANGTHAI.DI_CHUYEN,  1f, 16f, 1f)
            .setOffset(TRANGTHAI.NHAY,        0f, 17f, 1f)
            .setOffset(TRANGTHAI.ROI,        -3f, 28f, 1.1f)
        );

        mapAoQuan.put("quan_0x_nam", new Offset_Quan_Ao()
            .setOffset(TRANGTHAI.DUNG_YEN,   2f, 2f, 1f)
            .setOffset(TRANGTHAI.DI_CHUYEN,  0f, 3f, 1f)
            .setOffset(TRANGTHAI.NHAY,        0f, 0f, 1f)
            .setOffset(TRANGTHAI.ROI,         0f, 0f, 1f)
        );

        mapAoQuan.put("quan_0x_nu", new Offset_Quan_Ao()
            .setOffset(TRANGTHAI.DUNG_YEN,   2f, 3f, 1f)
            .setOffset(TRANGTHAI.DI_CHUYEN,  0f, 3f, 1f)
            .setOffset(TRANGTHAI.NHAY,        0f, 0f, 1f)
            .setOffset(TRANGTHAI.ROI,         0f, 0f, 1f)
        );

        // ===== SET 9X =====

        mapAoQuan.put("ao_9x_nam", new Offset_Quan_Ao()
            .setOffset(TRANGTHAI.DUNG_YEN,  -2f, 18f, 1f)
            .setOffset(TRANGTHAI.DI_CHUYEN, -2f, 20f, 1f)
            .setOffset(TRANGTHAI.NHAY,       0f, 23f, 1.2f)
            .setOffset(TRANGTHAI.ROI,       -3f, 31f, 1.1f)
        );

        mapAoQuan.put("ao_9x_nu", new Offset_Quan_Ao()
            .setOffset(TRANGTHAI.DUNG_YEN,  -2f, 18f, 1f)
            .setOffset(TRANGTHAI.DI_CHUYEN,  0f, 20f, 1f)
            .setOffset(TRANGTHAI.NHAY,       0f, 23f, 1.2f)
            .setOffset(TRANGTHAI.ROI,       -3f, 30f, 1.1f)
        );

        mapAoQuan.put("quan_9x_nam", new Offset_Quan_Ao()
            .setOffset(TRANGTHAI.DUNG_YEN,  0f, 2f, 1f)
            .setOffset(TRANGTHAI.DI_CHUYEN, 0f, 3f, 1f)
            .setOffset(TRANGTHAI.NHAY,      0f, 6f, 1f)
            .setOffset(TRANGTHAI.ROI,       0f, 0f, 1f)
        );

        mapAoQuan.put("quan_9x_nu", new Offset_Quan_Ao()
            .setOffset(TRANGTHAI.DUNG_YEN,  0f, 2f, 1f)
            .setOffset(TRANGTHAI.DI_CHUYEN, 0f, 3f, 1f)
            .setOffset(TRANGTHAI.NHAY,      0f, 6f, 1f)
            .setOffset(TRANGTHAI.ROI,       0f, 2f, 1f)
        );
    }

    public static Offset_Quan_Ao getQuanAo(String id) {
        return mapAoQuan.get(id);
    }

}
