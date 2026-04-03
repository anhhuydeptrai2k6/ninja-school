package com.HUY.ninjagame.Trang_Bi;

public enum ThuCuoi {
    YEN("Yên"),
    DAY_CUONG("Dây\ncương"),
    GIAP_THU("áo\ngiáp"),
    TRANG_SUC("trang\nsức");

    private final String displayName;

    ThuCuoi(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
