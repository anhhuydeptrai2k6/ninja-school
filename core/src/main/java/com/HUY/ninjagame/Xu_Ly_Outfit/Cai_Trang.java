package com.HUY.ninjagame.Xu_Ly_Outfit;

import com.badlogic.gdx.graphics.Texture;

public class Cai_Trang {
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

    public Cai_Trang(Du_Lieu_Cai_Trang dl) {
        loadDau(dl.pathDau);
        if (dl.pathThan != null) loadThan(dl.pathThan);
        if (dl.pathChan != null) loadChan(dl.pathChan);
    }

    private void loadDau(String path) {
        dauDungIm   = new Texture(path + "/dau_dung_im.png");
        dauDiChuyen = new Texture(path + "/dau_di_chuyen.png");
    }

    private void loadThan(String path) {
        thanDungIm = new Texture(path + "/than_dung_im.png");
        for (int i = 0; i < 5; i++)
            thanDiChuyen[i] = new Texture(path + "/than_di_chuyen_" + (i + 1) + ".png");
        thanNhay = new Texture(path + "/than_nhay.png");
        thanRoi  = new Texture(path + "/than_roi.png");
    }

    private void loadChan(String path) {
        chanDungIm = new Texture(path + "/chan_dung_im.png");
        for (int i = 0; i < 5; i++)
            chanDiChuyen[i] = new Texture(path + "/chan_di_chuyen_" + (i + 1) + ".png");
        chanNhay = new Texture(path + "/chan_nhay.png");
        chanRoi  = new Texture(path + "/chan_roi.png");
    }

    public void dispose() {
        if (dauDungIm != null)   dauDungIm.dispose();
        if (dauDiChuyen != null) dauDiChuyen.dispose();
        if (thanDungIm != null)  thanDungIm.dispose();
        for (Texture t : thanDiChuyen) if (t != null) t.dispose();
        if (thanNhay != null) thanNhay.dispose();
        if (thanRoi  != null) thanRoi.dispose();
        if (chanDungIm != null)  chanDungIm.dispose();
        for (Texture t : chanDiChuyen) if (t != null) t.dispose();
        if (chanNhay != null) chanNhay.dispose();
        if (chanRoi  != null) chanRoi.dispose();
    }
}
