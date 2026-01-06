package com.HUY.ninjagame.Xu_Ly_Nhan_Vat;

import com.HUY.ninjagame.Trang_Bi.Offset_Set0x;
import com.HUY.ninjagame.Xu_Ly_Outfit.*;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Tao_Nhan_Vat {
    private Di_Chuyen diChuyen;
    private Trang_Phuc trangPhuc;
    private Offset_Set0x offsetSet;

    private int frame = 0;
    private float timeDoiFrame = 0;

    private float timeDoiHoatAnh = 0;
    private float hoatAnhDungIm = 0;
    private float hoatAnhThat;

    public Tao_Nhan_Vat(Di_Chuyen diChuyen, Set_Do setDo){
        this.diChuyen = diChuyen;
        Du_Lieu_Trang_Phuc duLieuTrangPhuc = new Quan_Ly_Trang_Phuc().get(setDo);
        this.trangPhuc = duLieuTrangPhuc.trangPhuc;
        this.offsetSet = duLieuTrangPhuc.offsetSet0x;
    }

    public void capNhat(float delta){
        timeDoiFrame += delta;
        timeDoiHoatAnh += delta;

        if (timeDoiFrame >= 0.1f){
            frame++;
            timeDoiFrame = 0;
            if (frame >= 5) frame = 0;
        }

        if (timeDoiHoatAnh >= 0.5f){
            timeDoiHoatAnh = 0;
            if (hoatAnhDungIm == 0) hoatAnhDungIm = 3;
            else if (hoatAnhDungIm == 3) hoatAnhDungIm = 2;
            else if (hoatAnhDungIm == 2) hoatAnhDungIm = 1;
            else hoatAnhDungIm = 0;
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
                hoatAnhThat = hoatAnhDungIm;
                break;
            case DI_CHUYEN:
                veDau = trangPhuc.dauDiChuyen;
                veThan = trangPhuc.thanDiChuyen[frame];
                veChan = trangPhuc.chanDiChuyen[frame];
                hoatAnhThat = 0;
                break;
            case NHAY:
                veDau = trangPhuc.dauDungIm;
                veThan = trangPhuc.thanNhay;
                veChan = trangPhuc.chanNhay;
                hoatAnhThat = 0;
                break;
            case LON_NGUOI:
                veDau = trangPhuc.trongSuat;
                veThan = trangPhuc.lonNguoi[frame % 4];
                veChan = trangPhuc.trongSuat;
                hoatAnhThat = 0;
                break;
            case ROI:
                veDau = trangPhuc.dauDungIm;
                veThan = trangPhuc.thanRoi;
                veChan = trangPhuc.chanRoi;
                hoatAnhThat = 0;
                break;
        }
        veNhanVat(batch, veChan, x + offsetTrangPhuc.offsetChanX, y + offsetTrangPhuc.offsetChanY, offsetTrangPhuc.scaleChan, flip);
        veNhanVat(batch, veThan, x + offsetTrangPhuc.offsetThanX, y + offsetTrangPhuc.offsetThanY + hoatAnhThat, offsetTrangPhuc.scaleThan, flip);
        veNhanVat(batch, veDau, x + offsetTrangPhuc.offsetDauX, y + offsetTrangPhuc.offsetDauY + hoatAnhThat, offsetTrangPhuc.scaleDau, flip);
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
