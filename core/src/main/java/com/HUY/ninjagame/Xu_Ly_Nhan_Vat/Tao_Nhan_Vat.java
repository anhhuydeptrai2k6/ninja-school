package com.HUY.ninjagame.Xu_Ly_Nhan_Vat;

import com.HUY.ninjagame.Trang_Bi.Offset_Set0x;
import com.HUY.ninjagame.Xu_Ly_Outfit.*;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class Tao_Nhan_Vat {
    private Di_Chuyen diChuyen;
    private Trang_Phuc trangPhuc;
    private Offset_Set0x offsetSet;

    private int frame = 0;
    private float timeDoiFrame = 0;

    public Tao_Nhan_Vat(Di_Chuyen diChuyen, Set_Do setDo){
        this.diChuyen = diChuyen;
        Du_Lieu_Trang_Phuc duLieuTrangPhuc = new Quan_Ly_Trang_Phuc().get(setDo);
        this.trangPhuc = duLieuTrangPhuc.trangPhuc;
        this.offsetSet = duLieuTrangPhuc.offsetSet0x;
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
        Offset_Trang_Phuc offsetTrangPhuc = offsetSet.getOffset(trangthai, flip);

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
                break;
            case DI_CHUYEN:
                veDau = trangPhuc.dauDiChuyen;
                veThan = trangPhuc.thanDiChuyen[frame];
                veChan = trangPhuc.chanDiChuyen[frame];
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
                break;
        }
        veNhanVat(batch, veChan, x + offsetTrangPhuc.offsetChanX, y + offsetTrangPhuc.offsetChanY, offsetTrangPhuc.scaleChan, flip);
        veNhanVat(batch, veThan, x + offsetTrangPhuc.offsetThanX, y + offsetTrangPhuc.offsetThanY, offsetTrangPhuc.scaleThan, flip);
        veNhanVat(batch, veDau, x + offsetTrangPhuc.offsetDauX, y + offsetTrangPhuc.offsetDauY, offsetTrangPhuc.scaleDau, flip);
    }
    public void veNhanVat(Batch batch, Texture texture, float x, float y, float scale, boolean flip){
        if (texture == null) return;

        float w = texture.getWidth() / 2f * scale;
        float h = texture.getHeight() / 2f * scale;

        if (flip){
            batch.draw(texture, x + w, y, -w, h);
        } else {
            batch.draw(texture, x, y, w, h);
        }
    }
}
