package com.HUY.ninjagame.Item;

public enum Loai_Item {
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
    TRANG_SUC("Trang\nsức"),
    NGOC_RONG("Ngọc\nrồng");

    private final String displayName;

    Loai_Item(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
