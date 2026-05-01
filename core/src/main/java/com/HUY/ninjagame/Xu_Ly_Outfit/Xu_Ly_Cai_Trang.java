package com.HUY.ninjagame.Xu_Ly_Outfit;

import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;

import java.util.HashMap;

public class Xu_Ly_Cai_Trang {
    private static final HashMap<String, Du_Lieu_Cai_Trang> duLieuMap = new HashMap<>();
    private static final HashMap<String, Cai_Trang> trangPhucCache = new HashMap<>();
    private static final HashMap<String, Offset_Cai_Trang> offsetMap = new HashMap<>();

    public static void load() {

        // Toàn thân
        duLieuMap.put("cai_trang_ngo_khong", new Du_Lieu_Cai_Trang(
            "nhanvat/nam/cai_trang/ngo_khong/dau",
            "nhanvat/nam/cai_trang/ngo_khong/than",
            "nhanvat/nam/cai_trang/ngo_khong/chan"
        ));

        // offset cho cải trang ngộ không
        offsetMap.put("cai_trang_ngo_khong", new Offset_Cai_Trang()
            .setDau(TRANGTHAI.DUNG_YEN,   -10f, 19f, 0.9f)
            .setDau(TRANGTHAI.DI_CHUYEN,  -23f, 14f, 0.9f)
            .setDau(TRANGTHAI.NHAY,       -6f, 12f, 0.9f)
            .setDau(TRANGTHAI.ROI,        -10f, 20f, 0.9f)
            .setThan(TRANGTHAI.DUNG_YEN,   -8f, 20f, 1f)
            .setThan(TRANGTHAI.DI_CHUYEN,  1f, 16f, 1f)
            .setThan(TRANGTHAI.NHAY,       -4f, 20f, 1f)
            .setThan(TRANGTHAI.ROI,       -10f, 28f, 1.1f)
            .setChan(TRANGTHAI.DUNG_YEN,   2f,  2f, 1f)
            .setChan(TRANGTHAI.DI_CHUYEN,  0f,  3f, 1f)
            .setChan(TRANGTHAI.NHAY,       0f,  0f, 1f)
            .setChan(TRANGTHAI.ROI,        0f,  0f, 1f)
            .setDauCuoiThu(TRANGTHAI.DUNG_YEN,  -25f, 14f, 0.9f)
            .setDauCuoiThu(TRANGTHAI.DI_CHUYEN, -20f, 10f, 0.9f)
            .setDauCuoiThu(TRANGTHAI.NHAY,      -25f, 14f, 0.9f)
            .setDauCuoiThu(TRANGTHAI.ROI,       -30f, 15f, 0.9f)
        );
    }

    public static Cai_Trang get(String id) {
        if (trangPhucCache.containsKey(id)) return trangPhucCache.get(id);
        Du_Lieu_Cai_Trang dl = duLieuMap.get(id);
        if (dl == null) return null;
        Cai_Trang tp = new Cai_Trang(dl);
        trangPhucCache.put(id, tp);
        return tp;
    }

    public static Offset_Cai_Trang getOffset(String id) {
        return offsetMap.get(id);
    }

    public static void dispose() {
        for (Cai_Trang tp : trangPhucCache.values()) tp.dispose();
        trangPhucCache.clear();
    }
}
