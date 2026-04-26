package com.HUY.ninjagame.Item;

import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

import java.util.ArrayList;
import java.util.List;

public class Chi_So_Item {
    // ------------------------------------------------------------------ //
    //  Thông tin cơ bản — lấy từ Item                                     //
    // ------------------------------------------------------------------ //
    private Tao_Nhan_Vat nhanVat;
    public String ten;
    public String gioiTinh;     // "nam" / "nu" / null (dùng chung → không hiện)
    public int levelYeuCau;     // 0 → không hiện

    public Chi_So_Item(Item item, Tao_Nhan_Vat nhanVat) {
        this.nhanVat = nhanVat;
        this.ten = item.getTen();
        this.gioiTinh = item.getGioiTinh();
        this.levelYeuCau = item.getLevelYeuCau();
    }

    public List<Ve_Thong_Tin_Item.Dong> taoDoiDong(BitmapFont fontTen, BitmapFont fontThongTin) {

        List<Ve_Thong_Tin_Item.Dong> ds = new ArrayList<>();

        ds.add(new Ve_Thong_Tin_Item.Dong(ten, fontTen, Color.WHITE));

        // --- Giới tính (null = dùng chung → bỏ qua) ---
        if (gioiTinh != null) {
            String hienThi = gioiTinh.equals("nam") ? "Giới tính: Nam" : "Giới tính: Nữ";
            ds.add(new Ve_Thong_Tin_Item.Dong(hienThi, fontThongTin, (nhanVat.getGioiTinh().equals(gioiTinh)) ? Color.WHITE : Color.RED));
        }

        // --- Level yêu cầu ---
        ds.add(new Ve_Thong_Tin_Item.Dong("Yêu cầu: trình độ cấp " + levelYeuCau, fontThongTin, (nhanVat.getLevel() > levelYeuCau) ? Color.WHITE : Color.RED));

        return ds;
    }
}
