package com.HUY.ninjagame.Item;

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

    public static Item cai_trang_ngo_khong;

    public static Item soi_trang;
    public static Item soi_den;
    public static Item bach_ho;

    public static Item ngoc_bang_1s;
    public static Item ngoc_bang_2s;
    public static Item ngoc_bang_3s;
    public static Item ngoc_bang_4s;
    public static Item ngoc_bang_5s;
    public static Item ngoc_bang_6s;
    public static Item ngoc_bang_7s;

    public static HashMap<String, Item> items = new HashMap<>();

    public static void load(){

        // ===== SET 0X =====

        ao_0x_nam = new Item(
            "ao_0x_nam",
            "Áo Vải Thú",
            new Texture("item/trang_bi/nam/set_0x/ao_0x.png"),
            Loai_Item.AO,
            7,
            "nhanvat/nam/set0x/than",
            "nam"
        );

        ao_0x_nu = new Item(
            "ao_0x_nu",
            "Áo Vải Thú",
            new Texture("item/trang_bi/nu/set_0x/ao_0x.png"),
            Loai_Item.AO,
            7,
            "nhanvat/nu/set0x/than",
            "nu"
        );

        quan_0x_nam = new Item(
            "quan_0x_nam",
            "Quần Vải Thú",
            new Texture("item/trang_bi/nam/set_0x/quan_0x.png"),
            Loai_Item.QUAN,
            3,
            "nhanvat/nam/set0x/chan",
            "nam"
        );

        quan_0x_nu = new Item(
            "quan_0x_nu",
            "Quần Vải Thú",
            new Texture("item/trang_bi/nu/set_0x/quan_0x.png"),
            Loai_Item.QUAN,
            3,
            "nhanvat/nu/set0x/chan",
            "nu"
        );

        // ===== SET 9X =====

        ao_9x_nam = new Item(
            "ao_9x_nam",
            "Thái Dương Cốt Ngọc Giáp",
            new Texture("item/trang_bi/nam/set_9x/ao_9x.png"),
            Loai_Item.AO,
            97,
            "nhanvat/nam/set9x/than",
            "nam"
        );

        ao_9x_nu = new Item(
            "ao_9x_nu",
            "Thái Dương Cốt Ngọc Giáp",
            new Texture("item/trang_bi/nu/set_9x/ao_9x.png"),
            Loai_Item.AO,
            97,
            "nhanvat/nu/set9x/than",
            "nu"
        );

        quan_9x_nam = new Item(
            "quan_9x_nam",
            "Thái Dương Cốt Ngọc Hạ Giáp",
            new Texture("item/trang_bi/nam/set_9x/quan_9x.png"),
            Loai_Item.QUAN,
            93,
            "nhanvat/nam/set9x/chan",
            "nam"
        );

        quan_9x_nu = new Item(
            "quan_9x_nu",
            "Thái Dương Cốt Ngọc Hạ Giáp",
            new Texture("item/trang_bi/nu/set_9x/quan_9x.png"),
            Loai_Item.QUAN,
            93,
            "nhanvat/nu/set9x/chan",
            "nu"
        );

        // ===== CẢI TRANG =====

        cai_trang_ngo_khong = new Item(
            "cai_trang_ngo_khong",
            "Mặt nạ Tề Thiên Đại Thánh",
            new Texture("nhanvat/nam/cai_trang/ngo_khong/icon.png"),
            Loai_Item.MAT_NA,
            50,
            null,
            "nam"
        );


        // ===== THÚ CƯỠI (KHÔNG GIỚI TÍNH) =====

        soi_trang = new Item(
            "soi_trang",
            "Xích Nhãn Ngân Lang",
            new Texture("item/thu_cuoi/soi_trang/icon.png"),
            Loai_Item.THU_CUOI,
            20,
            null,
            null
        );

        soi_den = new Item(
            "soi_den",
            "Huyết Sắc Hung Lang",
            new Texture("item/thu_cuoi/soi_den/icon.png"),
            Loai_Item.THU_CUOI,
            20,
            null,
            null
        );

        bach_ho = new Item(
            "bach_ho",
            "Bạch Hổ",
            new Texture("item/thu_cuoi/bach_ho/icon.png"),
            Loai_Item.THU_CUOI,
            10,
            null,
            null
        );

        // ===== NGỌC RỒNG =====

        ngoc_bang_1s = new Item(
            "ngoc_bang_1s",
            "Ngọc Băng 1 Sao",
            new Texture("item/item/ngoc_phuong_hoang_1s.png"),
            Loai_Item.NGOC_RONG,
            1,
            null,
            null
        );

        ngoc_bang_2s = new Item(
            "ngoc_bang_2s",
            "Ngọc Băng 2 Sao",
            new Texture("item/item/ngoc_phuong_hoang_2s.png"),
            Loai_Item.NGOC_RONG,
            1,
            null,
            null
        );

        ngoc_bang_3s = new Item(
            "ngoc_bang_3s",
            "Ngọc Băng 3 Sao",
            new Texture("item/item/ngoc_phuong_hoang_3s.png"),
            Loai_Item.NGOC_RONG,
            1,
            null,
            null
        );

        ngoc_bang_4s = new Item(
            "ngoc_bang_4s",
            "Ngọc Băng 4 Sao",
            new Texture("item/item/ngoc_phuong_hoang_4s.png"),
            Loai_Item.NGOC_RONG,
            1,
            null,
            null
        );

        ngoc_bang_5s = new Item(
            "ngoc_bang_5s",
            "Ngọc Băng 5 Sao",
            new Texture("item/item/ngoc_phuong_hoang_5s.png"),
            Loai_Item.NGOC_RONG,
            1,
            null,
            null
        );

        ngoc_bang_6s = new Item(
            "ngoc_bang_6s",
            "Ngọc Băng 6 Sao",
            new Texture("item/item/ngoc_phuong_hoang_6s.png"),
            Loai_Item.NGOC_RONG,
            1,
            null,
            null
        );

        ngoc_bang_7s = new Item(
            "ngoc_bang_7s",
            "Ngọc Băng 7 Sao",
            new Texture("item/item/ngoc_phuong_hoang_7s.png"),
            Loai_Item.NGOC_RONG,
            1,
            null,
            null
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

        items.put(cai_trang_ngo_khong.getId(), cai_trang_ngo_khong);

        items.put(soi_trang.getId(), soi_trang);
        items.put(soi_den.getId(), soi_den);
        items.put(bach_ho.getId(), bach_ho);

        items.put(ngoc_bang_1s.getId(), ngoc_bang_1s);
        items.put(ngoc_bang_2s.getId(), ngoc_bang_2s);
        items.put(ngoc_bang_3s.getId(), ngoc_bang_3s);
        items.put(ngoc_bang_4s.getId(), ngoc_bang_4s);
        items.put(ngoc_bang_5s.getId(), ngoc_bang_5s);
        items.put(ngoc_bang_6s.getId(), ngoc_bang_6s);
        items.put(ngoc_bang_7s.getId(), ngoc_bang_7s);
    }

    public static Item getItem(String id) {
        return items.get(id);
    }
}
