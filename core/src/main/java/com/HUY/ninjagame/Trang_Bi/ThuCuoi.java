package com.HUY.ninjagame.Trang_Bi;

public enum ThuCuoi {
    YEN("Yên"),
    DAY_CUONG("Dây\ncương"),
    GIAP_THU("Áo\ngiáp"),
    TRANG_SUC("Trang\nsức");

    private final String displayName;

    ThuCuoi(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
