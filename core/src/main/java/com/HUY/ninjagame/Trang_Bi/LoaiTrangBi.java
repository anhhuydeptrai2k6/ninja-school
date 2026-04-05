package com.HUY.ninjagame.Trang_Bi;

public enum LoaiTrangBi {
    NON("nón"),
    AO("áo"),
    GANG_TAY("găng\ntay"),
    QUAN("quần"),
    GIAY("giày"),
    VU_KHI("vũ\nkhí"),
    VONG_CO("vòng\ncổ"),
    NHAN("nhẫn"),
    BOI("bội"),
    BUA("bùa"),
    THU_NUOI("thú\nnuôi"),
    MAT_NA("mặt\nnạ"),
    NINJA_YOROI("ninja\nyoroi"),
    GIA_TOC("gia\ntộc"),
    MAT("mắt"),
    BI_KIP("bí\nkíp"),
    THU_CUOI("thú\ncưỡi"),
    YEN("Yên"),
    DAY_CUONG("Dây\ncương"),
    GIAP_THU("Áo\ngiáp"),
    TRANG_SUC("Trang\nsức");

    private final String displayName;

    LoaiTrangBi(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
