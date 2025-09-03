package com.HUY.ninjagame.NhanVatNam;

import com.HUY.ninjagame.He_thong.VatCan;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.ArrayList;

public class nhanvatdichuyen {
    Texture daudungim, thandungim, chandungim, daudichuyen;
    Texture thannhay, channhay,chanroi, thanroi;
    Texture[] thandichuyen = new Texture[5], chandichuyen = new Texture[5];
    Texture[] lonnguoi = new Texture[4];
    Texture trongsuat;
    private float timedoiframe = 0f, timelonnguoi = 0f;
    private int frame = 0, framelonnguoi = 0;
    private float x = 0, y = 0;
    private final float tocdodichuyen = 7, trongluc = -0.5f;
    private boolean phimtraidanggiu = false, phimphaidanggiu = false, phimnhaydanggiu = false;
    private float vX = 0, vY = 0;
    private boolean dangdungdat = true, danhay = false;
    private boolean flipX = false;
    private float rong, cao;

    public boolean dungnen = true;
    public float Ynen;

    private float maxmap;

    private TRANGTHAI trangthai = TRANGTHAI.DUNG_YEN;

    private final float tyle = 0.5f;
    private float tylethan = tyle;

    private float Xbandau = 0;

    public nhanvatdichuyen(){
        trongsuat = new Texture("anh_trong_suat.png");

        daudungim = new Texture("nhanvat/nam/daunam/tocnhimdungim.png");
        thandungim = new Texture("nhanvat/nam/set0x/than/than0xdungim.png");
        chandungim = new Texture("nhanvat/nam/set0x/chan/chan0xdungim.png");

        thannhay = new Texture("nhanvat/nam/set0x/than/than0xnhay.png");
        channhay = new Texture("nhanvat/nam/set0x/chan/chan0xnhay.png");

        lonnguoi[0] = new Texture("nhanvat/nhay/nhay_1.png");
        lonnguoi[1] = new Texture("nhanvat/nhay/nhay_2.png");
        lonnguoi[2] = new Texture("nhanvat/nhay/nhay_3.png");
        lonnguoi[3] = new Texture("nhanvat/nhay/nhay_4.png");

        thanroi = new Texture("nhanvat/nam/set0x/than/than0xroi.png");
        chanroi = new Texture("nhanvat/nam/set0x/chan/chan0xroi.png");

        thandichuyen[0] = new Texture("nhanvat/nam/set0x/than/than0xdichuyen_1.png");
        thandichuyen[1] = new Texture("nhanvat/nam/set0x/than/than0xdichuyen_2.png");
        thandichuyen[2] = new Texture("nhanvat/nam/set0x/than/than0xdichuyen_3.png");
        thandichuyen[3] = new Texture("nhanvat/nam/set0x/than/than0xdichuyen_4.png");
        thandichuyen[4] = new Texture("nhanvat/nam/set0x/than/than0xdichuyen_5.png");

        chandichuyen[0] = new Texture("nhanvat/nam/set0x/chan/chan0xdichuyen_1.png");
        chandichuyen[1] = new Texture("nhanvat/nam/set0x/chan/chan0xdichuyen_2.png");
        chandichuyen[2] = new Texture("nhanvat/nam/set0x/chan/chan0xdichuyen_3.png");
        chandichuyen[3] = new Texture("nhanvat/nam/set0x/chan/chan0xdichuyen_4.png");
        chandichuyen[4] = new Texture("nhanvat/nam/set0x/chan/chan0xdichuyen_5.png");

        daudichuyen = new Texture("nhanvat/nam/daunam/tocnhimdichuyen.png");

        rong = 31;
    }

    public void setToadonhanvat(float x, float y){
        this.x = x;
        this.y = y;
    }

    public float getX(){
        return x;
    }
    public float getY(){
        return y;
    }

    public void ve(SpriteBatch batch, ArrayList<VatCan> dsVatCan){
        capnhat(dsVatCan);
        float flipscale = flipX ? -1f : 1;
        float Xbase = flipX ? x + rong : x;

        Texture chanve = chandungim, thanve = thandungim, dauve = daudungim;
        switch (trangthai){
            case DUNG_YEN:
                chanve = chandungim;
                dauve = daudungim;
                thanve = thandungim;
                break;

            case DI_CHUYEN:
                timedoiframe += Gdx.graphics.getDeltaTime();
                if (timedoiframe > 0.09f) {
                    frame = (frame + 1)%5;
                    timedoiframe = 0f;
                }
                chanve = chandichuyen[frame];
                thanve = thandichuyen[frame];
                dauve = daudichuyen;
                break;

            case NHAY:
                chanve = channhay;
                thanve = thannhay;
                dauve = daudichuyen;
                break;

            case LON_NGUOI:
                timelonnguoi += Gdx.graphics.getDeltaTime();
                if (timelonnguoi > 0.06f){
                    framelonnguoi = (framelonnguoi + 1)%4;
                    timelonnguoi = 0;
                }
                chanve = trongsuat;
                thanve = lonnguoi[framelonnguoi];
                dauve = trongsuat;
                break;

            case ROI:
                chanve = chanroi;
                thanve = thanroi;
                dauve = daudungim;
                break;
            default:
                chanve = chandungim;
                thanve = thandungim;
                dauve = daudungim;
                break;

        }

        float[] offset = layOffSetTheoTrangThai(trangthai);
        batch.draw(chanve, Xbase + offset[4], y + offset[5] + 5 , chanve.getWidth()* tyle * flipscale, chanve.getHeight() * tyle);
        batch.draw(thanve, Xbase + offset[2] - 6 * flipscale , y + offset[3] + 15 , thanve.getWidth() * tylethan * flipscale, thanve.getHeight() * tylethan);
        batch.draw(dauve, Xbase + offset[0] - 2 * flipscale, y + offset[1] + 34, dauve.getWidth() * tyle * flipscale, dauve.getHeight() * tyle);

    }

    public void dichtrai(){
        phimtraidanggiu = true;
        phimphaidanggiu = false;
    }
    public void dichphai(){
        phimphaidanggiu = true;
        phimtraidanggiu = false;
    }
    public void dungtrai(){
        phimtraidanggiu = false;
    }
    public void dungphai(){
        phimphaidanggiu = false;
    }
    public void nhay(){
        phimnhaydanggiu = true;
        if (!danhay){
            Xbandau = x;
        }
    }
    public void roi(){
        phimnhaydanggiu = false;
    }
    public void setfliptrai(){
        flipX = true;
    }
    public void setflipphai(){
        flipX = false;
    }
    public void capnhat(ArrayList<VatCan> dsVatCan){
        float newX = x + vX;
        float newY = y + vY;

        if (!dangdungdat && Xbandau != x){
            vX = 0;
        }else {
            if (phimtraidanggiu) vX = -tocdodichuyen;
            else if (phimphaidanggiu) vX = tocdodichuyen;
            else vX = 0;
        }

        x += vX;
        if (x + rong >= maxmap){
            x = maxmap - rong - 1;
        }
        if (x <= 0){
            x = 1;
        }

        if (dangdungdat && phimnhaydanggiu && !danhay){
            vY = 12;
            dangdungdat = false;
            danhay = true;
        }
        if (!dangdungdat){
            vY += trongluc;
            if (Xbandau != x){
                float flipscale = flipX ? -1f : 1f;
                x += flipscale * -trongluc * 14;
            }
        }
        y += vY;
        dungnen = false;

        for (int i = 0; i < dsVatCan.size(); i++){
            VatCan vatcan = dsVatCan.get(i);
            boolean chamX = (x < vatcan.x + vatcan.rong && x + rong > vatcan.x && y < vatcan.y + vatcan.cao && y + cao > vatcan.y);
            if (chamX){
                vX = 0;
                x = Xbandau;
            }
            boolean chamY = (x < vatcan.x + vatcan.rong && x + rong > vatcan.x && y < vatcan.y + vatcan.cao && y + cao > vatcan.y);
            if (chamY){
                if (vY < 0){
                    y = vatcan.y + vatcan.cao;
                    vY = 0;
                    dungnen = true;
                    dangdungdat = true;
                    danhay = false;
                }else if (vY > 0){
                    y = vatcan.y - cao;
                    vY = 0;
                }
            }
        }
        if (!dangdungdat){
            if (vY > 0) {
                trangthai = TRANGTHAI.NHAY;
                if (vY < 6 && vY > 0) trangthai = TRANGTHAI.LON_NGUOI;
            } else trangthai = TRANGTHAI.ROI;
        }else {
            if (vX != 0) {
                trangthai = TRANGTHAI.DI_CHUYEN;
            }else trangthai = TRANGTHAI.DUNG_YEN;
        }
    }

    public float[] layOffSetTheoTrangThai(TRANGTHAI trangthai){
        float offsetchanX = 0, offsetchanY = 0;
        float offsetthanX = 0, offsetthanY = 0;
        float offsetdauX = 0, offsetdauY = 0;

        switch (trangthai){
            case DUNG_YEN:
                tylethan = tyle;
                offsetdauY = -1;
                break;

            case DI_CHUYEN:
                tylethan = tyle * 1.05f;
                if (flipX){
                    offsetthanX = -9;
                }else offsetthanX = 9;
                offsetthanY = 4;
                offsetdauY = -2;
                if (flipX){
                    offsetdauX = -4;
                }else offsetdauX = 4;
                break;

            case NHAY:
                tylethan = tyle;
                offsetthanY = 4;
                offsetchanY = -8;
                if (flipX){
                    offsetchanX = -4;
                }else offsetchanX = 4;
                break;

            case LON_NGUOI:
                tylethan = tyle * 0.8f;
                break;

            case ROI:
                tylethan = tyle * 1.05f;
                offsetchanY = -9;
                if (flipX){
                    offsetthanX = 10;
                    offsetchanX = -2;
                }else{
                    offsetthanX = -10;
                    offsetchanX = 2;
                }
                offsetthanY = 7;
                break;
        }
        float[] offset = new float[]{offsetdauX, offsetdauY, offsetthanX, offsetthanY, offsetchanX, offsetchanY};
        return offset;
    }
    public void setGioiHanMap(float gioiHanMap){
        this.maxmap = gioiHanMap;
    }
}
