package com.HUY.ninjagame.Xu_Ly_Nhan_Vat;


import com.HUY.ninjagame.Xu_Ly_Map.Vung_Dat;
import com.badlogic.gdx.math.Rectangle;

public class Va_Cham {
    public void Va_Cham_Tren(Di_Chuyen nhanvat, Rectangle dat){
        Rectangle nhanvatrect = nhanvat.getRectNhanVat();
        if (nhanvat.getvY() <= 0 && nhanvatrect.overlaps(dat) && nhanvatrect.getY() > dat.y + dat.height - 5 && nhanvatrect.getY() < dat.y + dat.height){
            nhanvat.setY(dat.y + dat.height);
            nhanvat.setvY(0);
            nhanvat.setDangNhay(false);
            nhanvat.setDangDungDat(true);
        }
    }
    public void Va_Cham_Duoi(Di_Chuyen nhanvat, Rectangle dat){
        Rectangle nhanvatrect = nhanvat.getRectNhanVat();
        if (nhanvat.getvY() > 0 && nhanvatrect.overlaps(dat) && nhanvatrect.getY() + nhanvatrect.getHeight() >= dat.y + 5 && nhanvatrect.getY() + nhanvatrect.getHeight() < dat.y){
            nhanvat.setY(dat.y - nhanvatrect.getHeight());
            nhanvat.setvY(0);
        }
    }
    public void Va_Cham_Trai(Di_Chuyen nhanvat, Rectangle dat){
        Rectangle nhanvatrect = nhanvat.getRectNhanVat();
        if (nhanvat.getvX() < 0 && nhanvatrect.overlaps(dat) && nhanvatrect.getX() + nhanvatrect.getWidth() > dat.x && nhanvatrect.getX() > dat.x + dat.width){
            nhanvat.setX(dat.x + dat.width);
        }
    }
    public void Va_Cham_Phai(Di_Chuyen nhanvat, Rectangle dat){
        Rectangle nhanvatrect = nhanvat.getRectNhanVat();
        if (nhanvat.getvX() > 0 && nhanvatrect.overlaps(dat) && nhanvatrect.getX() + nhanvatrect.getWidth() > dat.x + 5 && nhanvatrect.getX() < dat.x){
            nhanvat.setX(dat.x - nhanvatrect.getWidth());
        }
    }

    public void Xet_Va_Cham(Di_Chuyen nhanvat, Vung_Dat vungDat){
        if (!nhanvat.getRectNhanVat().overlaps(vungDat.vungDat)) return;

        switch (vungDat.loaiDat){
            case DATCUNG:
                Va_Cham_Tren(nhanvat, vungDat.vungDat);
                Va_Cham_Duoi(nhanvat, vungDat.vungDat);
                Va_Cham_Trai(nhanvat, vungDat.vungDat);
                Va_Cham_Phai(nhanvat, vungDat.vungDat);
                break;
            case ONEWAY:
                Va_Cham_Tren(nhanvat, vungDat.vungDat);
                break;
        }
    }
}
