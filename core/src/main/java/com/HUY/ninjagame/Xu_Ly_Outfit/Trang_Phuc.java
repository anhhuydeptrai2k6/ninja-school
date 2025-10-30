package com.HUY.ninjagame.Xu_Ly_Outfit;

import com.badlogic.gdx.graphics.Texture;

import java.security.PublicKey;

public class Trang_Phuc {
    public Texture dauDungIm, dauDiChuyen;
    public Texture thanDungIm, thanNhay, thanRoi;
    public Texture[] thanDiChuyen = new Texture[5];
    public Texture chanDungIm, chanNhay, chanRoi;
    public Texture[] chanDiChuyen = new Texture[5];
    public Texture[] lonNguoi = new Texture[4];
    public Texture trongSuat;

    public Trang_Phuc(String setdo){
        dauDungIm = new Texture("nhanvat/nam/daunam/toc_nhim_dung_im.png");
        dauDiChuyen = new Texture("nhanvat/nam/daunam/toc_nhim_di_chuyen.png");

        thanDungIm = new Texture(setdo + "/than/than_dung_im.png");
        thanDiChuyen[0] = new Texture(setdo + "/than/than_di_chuyen_1.png");
        thanDiChuyen[1] = new Texture(setdo + "/than/than_di_chuyen_2.png");
        thanDiChuyen[2] = new Texture(setdo + "/than/than_di_chuyen_3.png");
        thanDiChuyen[3] = new Texture(setdo + "/than/than_di_chuyen_4.png");
        thanDiChuyen[4] = new Texture(setdo + "/than/than_di_chuyen_5.png");
        thanNhay = new Texture(setdo + "/than/than_nhay.png");
        thanRoi = new Texture(setdo + "/than/than_roi.png");

        chanDungIm = new Texture(setdo + "/chan/chan_dung_im.png");
        chanDiChuyen[0] = new Texture(setdo + "/chan/chan_di_chuyen_1.png");
        chanDiChuyen[1] = new Texture(setdo + "/chan/chan_di_chuyen_2.png");
        chanDiChuyen[2] = new Texture(setdo + "/chan/chan_di_chuyen_3.png");
        chanDiChuyen[3] = new Texture(setdo + "/chan/chan_di_chuyen_4.png");
        chanDiChuyen[4] = new Texture(setdo + "/chan/chan_di_chuyen_5.png");
        chanNhay = new Texture(setdo + "/chan/chan_nhay.png");
        chanRoi = new Texture(setdo + "/chan/chan_roi.png");

        lonNguoi[0] = new Texture("nhanvat/nhay/nhay_1.png");
        lonNguoi[1] = new Texture("nhanvat/nhay/nhay_2.png");
        lonNguoi[2] = new Texture("nhanvat/nhay/nhay_3.png");
        lonNguoi[3] = new Texture("nhanvat/nhay/nhay_4.png");

        trongSuat = new Texture("anh_trong_suat.png");
    }
}
