package com.HUY.ninjagame.Xu_Ly_Nhan_Vat;

import com.HUY.ninjagame.Xu_Ly_Outfit.Offset_Trang_Phuc;
import com.HUY.ninjagame.Xu_Ly_Outfit.Quan_Ly_Trang_Phuc;
import com.HUY.ninjagame.Xu_Ly_Outfit.Set_Do;
import com.HUY.ninjagame.Xu_Ly_Outfit.Trang_Phuc;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class Tao_Nhan_Vat {
    private Di_Chuyen diChuyen;
    private Trang_Phuc trangPhuc;
    private Offset_Trang_Phuc offsetTrangPhuc;
    private int frame = 0;
    private float timeDoiFrame = 0;
    private float offsetDau;
    private float offsetThan;
    private float offsetChan;
    private float offsetChanY;
    private float offsetThanY;

    public Tao_Nhan_Vat(Di_Chuyen diChuyen, Set_Do setDo){
        this.diChuyen = diChuyen;
        this.trangPhuc = new Quan_Ly_Trang_Phuc().getTrangPhuc(setDo);
        this.offsetTrangPhuc = Offset_Trang_Phuc.SET_0x;
    }

    public void capNhat(float delta){
        timeDoiFrame += delta;
        if (timeDoiFrame >= 0.1f){
            frame++;
            timeDoiFrame = 0;
            if (frame >= 5) frame = 0;
        }
    }

    public void ve(Batch batch){
        TRANGTHAI trangthai = diChuyen.getTrangthai();
        boolean flip = diChuyen.getDangLat();

        float x = diChuyen.getX();
        float y = diChuyen.getY();

        Texture veDau = null;
        Texture veThan = null;
        Texture veChan = null;

        switch (trangthai){
            case DUNG_YEN:
                veDau = trangPhuc.dauDungIm;
                veThan = trangPhuc.thanDungIm;
                veChan = trangPhuc.chanDungIm;
                if (flip) offsetDau = offsetTrangPhuc.offsetDauX - 5;
                else offsetDau = offsetTrangPhuc.offsetDauX;
                offsetThan = offsetTrangPhuc.offsetThanX;
                offsetChan = offsetTrangPhuc.offsetChanX;
                offsetChanY = offsetTrangPhuc.offsetChanY;
                offsetThanY = offsetTrangPhuc.offsetThanY;
                break;
            case DI_CHUYEN:
                veDau = trangPhuc.dauDiChuyen;
                veThan = trangPhuc.thanDiChuyen[frame];
                veChan = trangPhuc.chanDiChuyen[frame];
                if (flip) offsetDau = offsetTrangPhuc.offsetDauX - 5;
                else offsetDau = offsetTrangPhuc.offsetDauX;
                offsetThan = offsetTrangPhuc.offsetThanX;
                offsetChan = offsetTrangPhuc.offsetChanX;
                offsetChanY = offsetTrangPhuc.offsetChanY;
                offsetThanY = offsetTrangPhuc.offsetThanY;
                break;
            case NHAY:
                veDau = trangPhuc.dauDungIm;
                veThan = trangPhuc.thanNhay;
                veChan = trangPhuc.chanNhay;
                break;
            case LON_NGUOI:
                veDau = trangPhuc.trongSuat;
                veThan = trangPhuc.lonNguoi[frame % 4];
                veChan = trangPhuc.trongSuat;
                break;
            case ROI:
                veDau = trangPhuc.dauDungIm;
                veThan = trangPhuc.thanRoi;
                veChan = trangPhuc.chanRoi;
                if (flip){
                    offsetChanY = offsetTrangPhuc.offsetChanY - 5;
                    offsetThanY = offsetTrangPhuc.offsetThanY + 4;
                    offsetThan = offsetTrangPhuc.offsetThanX;
                }
                else{
                    offsetChanY = offsetTrangPhuc.offsetChanY - 6;
                    offsetThanY = offsetTrangPhuc.offsetThanY + 5;
                    offsetChan = offsetTrangPhuc.offsetChanX + 2;
                    offsetThan = offsetTrangPhuc.offsetThanX - 8;
                }
                break;
        }
        veNhanVat(batch, veChan, x + offsetChan, y + offsetChanY, flip);
        veNhanVat(batch, veThan, x + offsetThan, y + offsetThanY, flip);
        veNhanVat(batch, veDau, x + offsetDau, y + offsetTrangPhuc.offsetDauY, flip);
    }
    public void veNhanVat(Batch batch, Texture texture, float x, float y, boolean flip){
        if (texture == null) return;

        Sprite sprite = new Sprite(texture);
        sprite.setSize(texture.getWidth() / 2f, texture.getHeight() / 2f);
        sprite.setPosition(x, y);
        if (flip){
            sprite.flip(true, false);
        }
        sprite.draw(batch);
    }
}
