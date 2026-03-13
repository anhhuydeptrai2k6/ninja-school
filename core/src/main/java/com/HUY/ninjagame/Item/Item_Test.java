package com.HUY.ninjagame.Item;

import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
import com.HUY.ninjagame.Xu_Ly_Outfit.Offset_Trang_Phuc;
import com.badlogic.gdx.graphics.Texture;

public class Item_Test {

    public static Item ao_0x;
    public static Item quan_0x;

    public static Item ao_9x;
    public static Item quan_9x;

    public static void load(){

        ao_0x = new Item(
            "ao_0x",
            "Áo Vải Thú",
            new Texture("item/trang_bi/set_0x/ao_0x.png"),
            LoaiTrangBi.AO,
            "nhanvat/nam/set0x/than",
            new Offset_Trang_Phuc(-6,12,1),
            new Offset_Trang_Phuc(-3,12,1.1f),
            new Offset_Trang_Phuc(-6,12,1),
            new Offset_Trang_Phuc(-6,14,1)
        );

        quan_0x = new Item(
            "quan_0x",
            "Quần Vải Thú",
            new Texture("item/trang_bi/set_0x/quan_0x.png"),
            LoaiTrangBi.QUAN,
            "nhanvat/nam/set0x/chan",
            new Offset_Trang_Phuc(0,0,1),
            new Offset_Trang_Phuc(0,0,1),
            new Offset_Trang_Phuc(0,-10,1),
            new Offset_Trang_Phuc(0,-7,1)
        );

        ao_9x = new Item(
            "ao_9x",
            "Thái Dương Cốt Ngọc Giáp",
            new Texture("item/trang_bi/set_9x/ao_9x.png"),
            LoaiTrangBi.AO,
            "nhanvat/nam/set9x/than",
            new Offset_Trang_Phuc(-6,12,1),
            new Offset_Trang_Phuc(-3,12,1.1f),
            new Offset_Trang_Phuc(-6,12,1),
            new Offset_Trang_Phuc(-6,14,1)
        );

        quan_9x = new Item(
            "quan_9x",
            "Thái Dương Cốt Ngọc Hạ Giáp",
            new Texture("item/trang_bi/set_9x/quan_9x.png"),
            LoaiTrangBi.QUAN,
            "nhanvat/nam/set9x/chan",
            new Offset_Trang_Phuc(0,0,1),
            new Offset_Trang_Phuc(0,0,1),
            new Offset_Trang_Phuc(0,-10,1),
            new Offset_Trang_Phuc(0,-7,1)
        );
    }
}
