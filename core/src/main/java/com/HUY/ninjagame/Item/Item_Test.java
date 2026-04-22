package com.HUY.ninjagame.Item;

import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
import com.HUY.ninjagame.Xu_Ly_Outfit.Offset_Trang_Phuc;
import com.badlogic.gdx.graphics.Texture;

import java.util.HashMap;

public class Item_Test {

    public static Item ao_0x;
    public static Item quan_0x;

    public static Item ao_9x;
    public static Item quan_9x;

    public static Item soi_trang;
    public static Item soi_den;
    public static Item bach_ho;

    public static HashMap<String, Item> items = new HashMap<>();

    public static void load(){

        ao_0x = new Item(
            "ao_0x",
            "Áo Vải Thú",
            new Texture("item/trang_bi/set_0x/ao_0x.png"),
            LoaiTrangBi.AO,
            "nhanvat/nam/set0x/than",
            "nhanvat/nu/set0x/than",
            //NAM
            new Offset_Trang_Phuc(0,16f,1f),
            new Offset_Trang_Phuc(1f,16f,1f),
            new Offset_Trang_Phuc(0,17f,1f),
            new Offset_Trang_Phuc(-3f,28f,1.1f),
            //NU
            new Offset_Trang_Phuc(0,15f,1f),
            new Offset_Trang_Phuc(1f,16f,1f),
            new Offset_Trang_Phuc(0,17f,1f),
            new Offset_Trang_Phuc(-3f,28f,1.1f)
        );

        quan_0x = new Item(
            "quan_0x",
            "Quần Vải Thú",
            new Texture("item/trang_bi/set_0x/quan_0x.png"),
            LoaiTrangBi.QUAN,
            "nhanvat/nam/set0x/chan",
            "nhanvat/nu/set0x/chan",
            //NAM
            new Offset_Trang_Phuc(2f,2f,1f),
            new Offset_Trang_Phuc(0,3f,1f),
            new Offset_Trang_Phuc(0,0f,1f),
            new Offset_Trang_Phuc(0,0f,1f),
            //NU
            new Offset_Trang_Phuc(2f,3f,1f),
            new Offset_Trang_Phuc(0,3f,1f),
            new Offset_Trang_Phuc(0,0f,1f),
            new Offset_Trang_Phuc(0,0f,1f)
        );

        ao_9x = new Item(
            "ao_9x",
            "Thái Dương Cốt Ngọc Giáp",
            new Texture("item/trang_bi/set_9x/ao_9x.png"),
            LoaiTrangBi.AO,
            "nhanvat/nam/set9x/than",
            "nhanvat/nu/set9x/than",
            //NAM
            new Offset_Trang_Phuc(-2f,18f,1f),
            new Offset_Trang_Phuc(-2f,20f,1f),
            new Offset_Trang_Phuc(0f,23f,1.2f),
            new Offset_Trang_Phuc(-3f,31f,1.1f),
            //NU
            new Offset_Trang_Phuc(-2f,18f,1f),
            new Offset_Trang_Phuc(0f,20f,1f),
            new Offset_Trang_Phuc(0f,23f,1.2f),
            new Offset_Trang_Phuc(-3f,30f,1.1f)
        );

        quan_9x = new Item(
            "quan_9x",
            "Thái Dương Cốt Ngọc Hạ Giáp",
            new Texture("item/trang_bi/set_9x/quan_9x.png"),
            LoaiTrangBi.QUAN,
            "nhanvat/nam/set9x/chan",
            "nhanvat/nu/set9x/chan",
            //NAM
            new Offset_Trang_Phuc(0,2f,1f),
            new Offset_Trang_Phuc(0,3f,1f),
            new Offset_Trang_Phuc(0,6f,1f),
            new Offset_Trang_Phuc(0,0f,1f),
            //NU
            new Offset_Trang_Phuc(0,2f,1f),
            new Offset_Trang_Phuc(0,3f,1f),
            new Offset_Trang_Phuc(0,6f,1f),
            new Offset_Trang_Phuc(0,2f,1f)
        );

        soi_trang = new Item(
            "soi_trang",
            "Xích Nhãn Ngân Lang",
            new Texture("item/thu_cuoi/soi_trang/icon.png"),
            LoaiTrangBi.THU_CUOI,
            null,
            null,
            null,null,null,null,
            null,null,null,null
        );

        soi_den = new Item(
            "soi_den",
            "Huyết Sắc Hung Lang",
            new Texture("item/thu_cuoi/soi_den/icon.png"),
            LoaiTrangBi.THU_CUOI,
            null,
            null,
            null, null, null, null,
            null,null,null,null
        );

        bach_ho = new Item(
            "bach_ho",
            "Bạch Hổ",
            new Texture("item/thu_cuoi/bach_ho/icon.png"),
            LoaiTrangBi.THU_CUOI,
            null,
            null,
            null, null, null, null,
            null,null,null,null
        );

        items.put(ao_0x.getId(), ao_0x);
        items.put(quan_0x.getId(), quan_0x);
        items.put(ao_9x.getId(), ao_9x);
        items.put(quan_9x.getId(), quan_9x);
        items.put(soi_trang.getId(), soi_trang);
        items.put(soi_den.getId(), soi_den);
        items.put(bach_ho.getId(), bach_ho);
    }

    public static Item getItem(String id) {
        return items.get(id);
    }
}
