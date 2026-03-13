package com.HUY.ninjagame.Item;

import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
import com.badlogic.gdx.graphics.Texture;

public class Item_Test {
    public static Item ao_9x = new Item(
      "ao_9x",
        "Thái Dương Cốt Ngọc Giáp",
        new Texture("item/trang_bi/set_9x/ao_9x.png"),
        LoaiTrangBi.AO
    );

    public static Item quan_9x = new Item(
      "quan_9x",
      "Thái Dương Cốt Ngọc Hạ Giáp",
        new Texture("item/trang_bi/set_9x/quan_9x.png"),
        LoaiTrangBi.QUAN
    );
}
