package com.HUY.ninjagame.Xu_Ly_Outfit;

import com.badlogic.gdx.graphics.Texture;

public class Trang_Phuc {

    public Texture dauDungIm;
    public Texture dauDiChuyen;

    public Texture thanDungIm;
    public Texture[] thanDiChuyen = new Texture[5];
    public Texture thanNhay;
    public Texture thanRoi;

    public Texture chanDungIm;
    public Texture[] chanDiChuyen = new Texture[5];
    public Texture chanNhay;
    public Texture chanRoi;

    public Texture[] lonNguoi = new Texture[4];
    public Texture trongSuat;

    public Trang_Phuc(String gioiTinh, int indexToc) {
        String kieuDau = gioiTinh.equals("nam") ? "daunam" : "daunu";
        String hair = getHair(gioiTinh, indexToc);

        String headPath = "nhanvat/" + gioiTinh + "/" + kieuDau + "/" + hair;

        loadDau(headPath);

        // set0x (sau này outfit khác sẽ thay bằng item)
        String setPath = "nhanvat/" + gioiTinh + "/set0x";
        loadThan(setPath + "/than");
        loadChan(setPath + "/chan");

        // lonNguoi và trongSuat chung
        lonNguoi[0] = new Texture("nhanvat/nhay/nhay_1.png");
        lonNguoi[1] = new Texture("nhanvat/nhay/nhay_2.png");
        lonNguoi[2] = new Texture("nhanvat/nhay/nhay_3.png");
        lonNguoi[3] = new Texture("nhanvat/nhay/nhay_4.png");
        trongSuat = new Texture("anh_trong_suat.png");
    }

    private String getHair(String gioiTinh, int indexToc) {
        if (gioiTinh.equals("nam")) {
            switch (indexToc) {
                case 0: return "toc_nhim";
                case 1: return "bo_xu";
                case 2: return "deo_bang";
                case 3: return "samurai";
                default: return "toc_nhim";
            }
        } else { // nữ
            switch (indexToc) {
                case 0: return "cai_tram";
                case 1: return "toc_bui";
                case 2: return "toc_ngan";
                case 3: return "toc_xu";
                default: return "cai_tram";
            }
        }
    }

    public void loadDau(String path){

        dauDungIm = new Texture(path + "_dung_im.png");
        dauDiChuyen = new Texture(path + "_di_chuyen.png");
    }

    public void loadThan(String path){

        if (thanDungIm != null) thanDungIm.dispose();

        thanDungIm = new Texture(path + "/than_dung_im.png");

        for(int i=0;i<5;i++){
            if (thanDiChuyen[i] != null) thanDiChuyen[i].dispose();
            thanDiChuyen[i] = new Texture(path + "/than_di_chuyen_" + (i+1) + ".png");
        }

        if (thanNhay != null) thanNhay.dispose();
        if (thanRoi != null) thanRoi.dispose();

        thanNhay = new Texture(path + "/than_nhay.png");
        thanRoi = new Texture(path + "/than_roi.png");
    }

    public void loadChan(String path){

        if (chanDungIm != null) chanDungIm.dispose();

        chanDungIm = new Texture(path + "/chan_dung_im.png");

        for(int i=0;i<5;i++){
            if (chanDiChuyen[i] != null) chanDiChuyen[i].dispose();
            chanDiChuyen[i] = new Texture(path + "/chan_di_chuyen_" + (i+1) + ".png");
        }

        if (chanNhay != null) chanNhay.dispose();
        if (chanRoi != null) chanRoi.dispose();

        chanNhay = new Texture(path + "/chan_nhay.png");
        chanRoi = new Texture(path + "/chan_roi.png");
    }

    public void thayAo(String path){
        loadThan(path);
    }

    public void thayQuan(String path){
        loadChan(path);
    }

    public void dispose() {
        if (dauDungIm != null) dauDungIm.dispose();
        if (dauDiChuyen != null) dauDiChuyen.dispose();
        if (thanDungIm != null) thanDungIm.dispose();
        for (Texture t : thanDiChuyen) if (t != null) t.dispose();
        if (thanNhay != null) thanNhay.dispose();
        if (thanRoi != null) thanRoi.dispose();
        if (chanDungIm != null) chanDungIm.dispose();
        for (Texture t : chanDiChuyen) if (t != null) t.dispose();
        if (chanNhay != null) chanNhay.dispose();
        if (chanRoi != null) chanRoi.dispose();
        for (Texture t : lonNguoi) if (t != null) t.dispose();
        if (trongSuat != null) trongSuat.dispose();
    }
}
