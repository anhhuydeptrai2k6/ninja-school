package com.HUY.ninjagame.Item;

import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
import com.HUY.ninjagame.Xu_Ly_Outfit.Offset_Trang_Phuc;
import com.badlogic.gdx.graphics.Texture;

import java.util.HashMap;

public class Item_Test {

    public static Item ao_0x_nam;
    public static Item ao_0x_nu;
    public static Item quan_0x_nam;
    public static Item quan_0x_nu;

    public static Item ao_9x_nam;
    public static Item ao_9x_nu;
    public static Item quan_9x_nam;
    public static Item quan_9x_nu;

    public static Item soi_trang;
    public static Item soi_den;
    public static Item bach_ho;

    public static HashMap<String, Item> items = new HashMap<>();

    public static void load(){

        // ===== SET 0X =====

        ao_0x_nam = new Item(
            "ao_0x_nam",
            "Áo Vải Thú",
            new Texture("item/trang_bi/nam/set_0x/ao_0x.png"),
            LoaiTrangBi.AO,
            7,
            "nhanvat/nam/set0x/than",
            "nam",
            new Offset_Trang_Phuc(0,16f,1f),
            new Offset_Trang_Phuc(1f,16f,1f),
            new Offset_Trang_Phuc(0,17f,1f),
            new Offset_Trang_Phuc(-3f,28f,1.1f)
        );

        ao_0x_nu = new Item(
            "ao_0x_nu",
            "Áo Vải Thú (Nữ)",
            new Texture("item/trang_bi/nu/set_0x/ao_0x.png"),
            LoaiTrangBi.AO,
            7,
            "nhanvat/nu/set0x/than",
            "nu",
            new Offset_Trang_Phuc(0,15f,1f),
            new Offset_Trang_Phuc(1f,16f,1f),
            new Offset_Trang_Phuc(0,17f,1f),
            new Offset_Trang_Phuc(-3f,28f,1.1f)
        );

        quan_0x_nam = new Item(
            "quan_0x_nam",
            "Quần Vải Thú (Nam)",
            new Texture("item/trang_bi/nam/set_0x/quan_0x.png"),
            LoaiTrangBi.QUAN,
            3,
            "nhanvat/nam/set0x/chan",
            "nam",
            new Offset_Trang_Phuc(2f,2f,1f),
            new Offset_Trang_Phuc(0,3f,1f),
            new Offset_Trang_Phuc(0,0f,1f),
            new Offset_Trang_Phuc(0,0f,1f)
        );

        quan_0x_nu = new Item(
            "quan_0x_nu",
            "Quần Vải Thú (Nữ)",
            new Texture("item/trang_bi/nu/set_0x/quan_0x.png"),
            LoaiTrangBi.QUAN,
            3,
            "nhanvat/nu/set0x/chan",
            "nu",
            new Offset_Trang_Phuc(2f,3f,1f),
            new Offset_Trang_Phuc(0,3f,1f),
            new Offset_Trang_Phuc(0,0f,1f),
            new Offset_Trang_Phuc(0,0f,1f)
        );

        // ===== SET 9X =====

        ao_9x_nam = new Item(
            "ao_9x_nam",
            "Giáp 9x (Nam)",
            new Texture("item/trang_bi/nam/set_9x/ao_9x.png"),
            LoaiTrangBi.AO,
            97,
            "nhanvat/nam/set9x/than",
            "nam",
            new Offset_Trang_Phuc(-2f,18f,1f),
            new Offset_Trang_Phuc(-2f,20f,1f),
            new Offset_Trang_Phuc(0f,23f,1.2f),
            new Offset_Trang_Phuc(-3f,31f,1.1f)
        );

        ao_9x_nu = new Item(
            "ao_9x_nu",
            "Giáp 9x (Nữ)",
            new Texture("item/trang_bi/nu/set_9x/ao_9x.png"),
            LoaiTrangBi.AO,
            97,
            "nhanvat/nu/set9x/than",
            "nu",
            new Offset_Trang_Phuc(-2f,18f,1f),
            new Offset_Trang_Phuc(0f,20f,1f),
            new Offset_Trang_Phuc(0f,23f,1.2f),
            new Offset_Trang_Phuc(-3f,30f,1.1f)
        );

        quan_9x_nam = new Item(
            "quan_9x_nam",
            "Quần 9x (Nam)",
            new Texture("item/trang_bi/nam/set_9x/quan_9x.png"),
            LoaiTrangBi.QUAN,
            93,
            "nhanvat/nam/set9x/chan",
            "nam",
            new Offset_Trang_Phuc(0,2f,1f),
            new Offset_Trang_Phuc(0,3f,1f),
            new Offset_Trang_Phuc(0,6f,1f),
            new Offset_Trang_Phuc(0,0f,1f)
        );

        quan_9x_nu = new Item(
            "quan_9x_nu",
            "Quần 9x (Nữ)",
            new Texture("item/trang_bi/nu/set_9x/quan_9x.png"),
            LoaiTrangBi.QUAN,
            93,
            "nhanvat/nu/set9x/chan",
            "nu",
            new Offset_Trang_Phuc(0,2f,1f),
            new Offset_Trang_Phuc(0,3f,1f),
            new Offset_Trang_Phuc(0,6f,1f),
            new Offset_Trang_Phuc(0,2f,1f)
        );

        // ===== THÚ CƯỠI (KHÔNG GIỚI TÍNH) =====

        soi_trang = new Item(
            "soi_trang",
            "Xích Nhãn Ngân Lang",
            new Texture("item/thu_cuoi/soi_trang/icon.png"),
            LoaiTrangBi.THU_CUOI,
            20,
            null,
            null,
            null,null,null,null
        );

        soi_den = new Item(
            "soi_den",
            "Huyết Sắc Hung Lang",
            new Texture("item/thu_cuoi/soi_den/icon.png"),
            LoaiTrangBi.THU_CUOI,
            20,
            null,
            null,
            null,null,null,null
        );

        bach_ho = new Item(
            "bach_ho",
            "Bạch Hổ",
            new Texture("item/thu_cuoi/bach_ho/icon.png"),
            LoaiTrangBi.THU_CUOI,
            10,
            null,
            null,
            null,null,null,null
        );

        // add vào map
        items.put(ao_0x_nam.getId(), ao_0x_nam);
        items.put(ao_0x_nu.getId(), ao_0x_nu);
        items.put(quan_0x_nam.getId(), quan_0x_nam);
        items.put(quan_0x_nu.getId(), quan_0x_nu);

        items.put(ao_9x_nam.getId(), ao_9x_nam);
        items.put(ao_9x_nu.getId(), ao_9x_nu);
        items.put(quan_9x_nam.getId(), quan_9x_nam);
        items.put(quan_9x_nu.getId(), quan_9x_nu);

        items.put(soi_trang.getId(), soi_trang);
        items.put(soi_den.getId(), soi_den);
        items.put(bach_ho.getId(), bach_ho);
    }

    public static Item getItem(String id) {
        return items.get(id);
    }
}
