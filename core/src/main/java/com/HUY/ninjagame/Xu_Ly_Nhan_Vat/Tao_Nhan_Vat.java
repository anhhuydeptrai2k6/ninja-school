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
    private float hoatAnhDungIm = -1;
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
            if (hoatAnhDungIm == -1) hoatAnhDungIm = 1;
            else hoatAnhDungIm = -1;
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

    private void veNhanVatUI(Batch batch, Texture texture, float x, float y, float scale, boolean flip) {

        if (texture == null) return;

        float w = texture.getWidth() / 2f * scale;
        float h = texture.getHeight() / 2f * scale;

        if (flip) {
            batch.draw(texture, x + w, y, -w, h);
        } else {
            batch.draw(texture, x, y, w, h);
        }
    }

    public void vePreview(Batch batch, float x, float y, float scaleUI) {
        TRANGTHAI trangthai = TRANGTHAI.DUNG_YEN;
        boolean flip = false;
        float hoatAnh = hoatAnhDungIm;

        Offset_Trang_Phuc offsetTrangPhuc = offsetSet.getOffset(trangthai, flip);

        Texture veDau = trangPhuc.dauDungIm;
        Texture veThan = trangPhuc.thanDungIm;
        Texture veChan = trangPhuc.chanDungIm;

        veNhanVatUI(batch, veChan, x + offsetTrangPhuc.offsetChanX * scaleUI, y + offsetTrangPhuc.offsetChanY * scaleUI, offsetTrangPhuc.scaleChan * scaleUI, flip);

        veNhanVatUI(batch, veThan, x + offsetTrangPhuc.offsetThanX * scaleUI, (y + offsetTrangPhuc.offsetThanY + hoatAnh) * scaleUI, offsetTrangPhuc.scaleThan * scaleUI, flip);

        veNhanVatUI(batch, veDau, x + offsetTrangPhuc.offsetDauX * scaleUI, (y + offsetTrangPhuc.offsetDauY + hoatAnh) * scaleUI, offsetTrangPhuc.scaleDau * scaleUI, flip);
    }
}
