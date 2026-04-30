package com.HUY.ninjagame.Item;

import java.util.HashMap;

public class Xu_Ly_Gia_Item {
    private static final HashMap<String, Gia_Item> map = new HashMap<>();

    // NPC gọi cái này khi add item vào shop
    public static void setGia(String itemId, int gia, String loaiTien) {
        map.put(itemId, new Gia_Item(gia, loaiTien));
    }

    public static Gia_Item getGia(String itemId) {
        return map.get(itemId); // null nếu chưa set
    }
}
