package com.HUY.ninjagame.HUD_FULL;

import com.HUY.ninjagame.Ban_Than.Thong_Tin;
import com.HUY.ninjagame.Ban_Than.Thu_Cuoi;
import com.HUY.ninjagame.Ban_Than.Trang_Bi;
import com.HUY.ninjagame.Ban_Than.Ve_Hanh_Trang;
import com.HUY.ninjagame.He_thong.Button_Vuong;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class HUD_BAN_THAN {
    private Button_Vuong nutBar;

    private boolean dangMo = false;

    private Ve_Hanh_Trang hanhTrang;
    private boolean hienHanhTrang = false;

    private Thong_Tin thongTin;
    private boolean hienThongTin = false;

    private Trang_Bi trangBi;
    private boolean hienTrangBi = false;

    private Thu_Cuoi thuCuoi;
    private boolean hienThuCuoi = false;

    private Tao_Nhan_Vat nhanVat;

    public HUD_BAN_THAN(Tao_Nhan_Vat nhanVat) {
        this.nhanVat = nhanVat;

        String[] tenNut = {"Hành trang", "Kỹ năng", "Tiềm năng", "Thông tin", "Trang bị", "Thú cưỡi", "Vĩ thú"};
        String characters = "H à n h t r a g K ỹ ă T i ề m ô t b ị ú c ư ỡ V ĩ";
        nutBar = new Button_Vuong(tenNut, characters);

        trangBi = new Trang_Bi(nhanVat, null);
        thuCuoi = new Thu_Cuoi(null);
        hanhTrang = new Ve_Hanh_Trang(trangBi, thuCuoi, nhanVat);
        thongTin = new Thong_Tin();
        trangBi.setHanhTrang(hanhTrang);
        thuCuoi.setHanhTrang(hanhTrang);
    }

    public void mo() {
        dangMo = true;
        nutBar.mo();
    }

    public void dong() {
        dangMo = false;
        nutBar.dong();
        hienHanhTrang = false;
        hienThongTin = false;
        hienTrangBi = false;
        hienThuCuoi = false;
    }

    public boolean isDangMo() {
        return dangMo;
    }

    public void xuLyPhim() {
        if (!dangMo) return;
        if (hienHanhTrang || hienThongTin || hienTrangBi || hienThuCuoi) return;


        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER) || Gdx.input.isKeyJustPressed(Input.Keys.F1)) {
            switch (nutBar.getNutDuocChon()) {
                case 0: hienHanhTrang = true; break;
                case 3: hienThongTin = true; break;
                case 4: hienTrangBi = true; break;
                case 5: hienThuCuoi = true; break;
            }
        }
    }

    public boolean clickTrung(float x, float y) {
        if (!dangMo) return false;
        if (hienHanhTrang || hienThongTin || hienTrangBi || hienThuCuoi) return false;
        return nutBar.clickTrung(x, y);
    }

    public void xuLyClick(float x, float y) {
        if (!dangMo || hienHanhTrang || hienThongTin || hienTrangBi || hienThuCuoi) return;

        boolean justPressed = Gdx.input.justTouched();
        boolean isTouched = Gdx.input.isTouched();

        int action = nutBar.xuLyClick(x, y, justPressed, isTouched);

        if (action != -1) {
            switch (action) {
                case 0: hienHanhTrang = true; break;
                case 3: hienThongTin = true; break;
                case 4: hienTrangBi = true; break;
                case 5: hienThuCuoi = true; break;
            }
        }
    }

    public void xuLyKeo() {
        if (!dangMo) return;
        if (hienHanhTrang || hienThongTin || hienTrangBi || hienThuCuoi) return;
        nutBar.xuLyKeo();
    }

    public boolean isHienHanhTrang() {
        return hienHanhTrang;
    }
    public void clickTrongHanhTrang(float x, float y) {
        hanhTrang.xuLyClick();
    }

    public boolean isHienThongTin() {
        return hienThongTin;
    }
    public void clickTrongThongTin(float x, float y) {
        thongTin.xuLyClick();
    }

    public boolean isHienTrangBi() {
        return hienTrangBi;
    }
    public void clickTrongTrangBi(float x, float y) {
        trangBi.xuLyClick();
    }

    public boolean isHienThuCuoi() {
        return hienThuCuoi;
    }
    public void clickTrongThuCuoi(float x, float y) {
        thuCuoi.xuLyClick(nhanVat);
    }

    public void update() {
        if (!dangMo) return;

        xuLyKeo();

        if (!hienHanhTrang && !hienThongTin && !hienTrangBi && !hienThuCuoi) {
            nutBar.xuLyPhim();
        }

        if (hienHanhTrang) {
            hanhTrang.xuLyPhim();
            hanhTrang.xuLyClick();
            if (hanhTrang.isDaThoat()) hienHanhTrang = false;
        }
        if (hienThongTin) {
            thongTin.xuLyClick();
            thongTin.xuLyPhim();
            if (thongTin.isDaThoat()) hienThongTin = false;
        }
        if (hienTrangBi) {
            trangBi.xuLyClick();
            trangBi.xuLyPhim();
            if (trangBi.isDaThoat()) hienTrangBi = false;
        }
        if (hienThuCuoi) {
            thuCuoi.xuLyClick(nhanVat);
            thuCuoi.xuLyPhim();
            if (thuCuoi.isDaThoat()) hienThuCuoi = false;
        }
    }

    public void ve(SpriteBatch batch) {
        if (!dangMo) return;

        if (!hienHanhTrang && !hienThongTin && !hienTrangBi && !hienThuCuoi) {
            nutBar.ve(batch);
        }
        if (hienHanhTrang) hanhTrang.ve(batch);
        if (hienThongTin) thongTin.ve(batch);
        if (hienTrangBi) trangBi.ve(batch);
        if (hienThuCuoi) thuCuoi.ve(batch);
    }

    public Ve_Hanh_Trang getHanhTrang() {
        return hanhTrang;
    }
}
