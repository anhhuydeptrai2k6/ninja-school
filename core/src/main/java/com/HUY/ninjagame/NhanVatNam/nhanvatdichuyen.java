package com.HUY.ninjagame.NhanVatNam;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class nhanvatdichuyen {
    Texture daudungim, thandungim, chandungim, daudichuyen;
    Texture thannhay, channhay,chanroi;
    Texture[] thanroi = new Texture[2];
    Texture[] thandichuyen = new Texture[5], chandichuyen = new Texture[5];
    private float timedoiframe = 0f;
    private int frame = 0;
    private float x = 0, y = 0;
    private final float tocdodichuyen = 7, trongluc = -0.5f;
    private boolean phimtraidanggiu = false, phimphaidanggiu = false, phimnhaydanggiu = false;
    private float vX = 0, vY = 0;
    private boolean dangdungdat = true, danhay = false;
    private boolean flipX = false;
    private float rong, cao;

    private TRANGTHAI trangthai = TRANGTHAI.DUNG_YEN;

    public nhanvatdichuyen(String dau, String than, String chan){
        daudungim = new Texture(dau);
        thandungim = new Texture(than);
        chandungim = new Texture(chan);

        thannhay = new Texture("nhanvat/nam/set0x/than/than0xnhay.png");
        channhay = new Texture("nhanvat/nam/set0x/chan/chan0xnhay.png");

        thanroi[0] = new Texture("nhanvat/nam/set0x/than/than0xroi_1.png");
        thanroi[1] = new Texture("nhanvat/nam/set0x/than/than0xroi_2.png");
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

    public void venhanvatnam(SpriteBatch batch, float x, float y){
        batch.draw(chandungim, x, y + 5, 31, 16);
        batch.draw(thandungim, x - 6, y + 15, 41, 24);
        batch.draw(daudungim, x - 2, y + 34, 40, 39);
    }

    public void setToadonhanvat(float x, float y){
        this.x = x;
        this.y = y;
    }

    public void ve(SpriteBatch batch){
        capnhat();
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
                if (timedoiframe > 0.08f) {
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

            case ROI_CAO:
                chanve = chanroi;
                thanve = thanroi[0];
                dauve = daudungim;
                break;

            case ROI_THAP:
                chanve = chanroi;
                thanve = thanroi[1];
                dauve = daudungim;
                break;
            default:
                chanve = chandungim;
                thanve = thandungim;
                dauve = daudungim;
                break;

        }

        batch.draw(chanve, Xbase, y + 5 , 31 * flipscale, 16);
        batch.draw(thanve, Xbase - 6 * flipscale , y + 15 , 41 * flipscale, 24);
        batch.draw(dauve, Xbase - 2 * flipscale, y + 34, 40 * flipscale, 39);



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
    public void capnhat(){
        if (phimtraidanggiu) vX = -tocdodichuyen;
        else if (phimphaidanggiu) vX = tocdodichuyen;
        else vX = 0;
        x += vX;

        if (dangdungdat && phimnhaydanggiu && !danhay){
            vY = 12;
            dangdungdat = false;
            danhay = true;
        }
        if (!dangdungdat){
            vY += trongluc;
        }
        y += vY;
        if (y < 150){
            y = 150;
            danhay = false;
            dangdungdat = true;
            vY = 0;
        }
        if (!dangdungdat){
            if (vY > 0) {
                trangthai = TRANGTHAI.NHAY;
            } else{
                if (vY <= 0 && vY >= -3){
                    trangthai = TRANGTHAI.ROI_CAO;
                }else trangthai = TRANGTHAI.ROI_THAP;
            }
        }else {
            if (vX != 0) {
                trangthai = TRANGTHAI.DI_CHUYEN;
            }else trangthai = TRANGTHAI.DUNG_YEN;
        }
    }

}
