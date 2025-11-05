package com.HUY.ninjagame.Xu_Ly_Nhan_Vat;


import com.HUY.ninjagame.Xu_Ly_Map.Vung_Dat;
import com.badlogic.gdx.math.Rectangle;

public class Va_Cham {
    public void Va_Cham_Tren(Di_Chuyen nhanvat, Rectangle dat){
        Rectangle nhanVat = nhanvat.getRectNhanVat();
        if (nhanvat.getvY() <= 0 && nhanVat.getY() >= dat.y + dat.height - 5 && nhanVat.getY() <= dat.y + dat.height && nhanVat.overlaps(dat)){
            nhanvat.setY(dat.y + dat.height);
            nhanvat.setvY(0);
            nhanvat.setDangDungDat(true);
            nhanvat.setDangNhay(false);
        }
    }
    public void Va_Cham_Duoi(Di_Chuyen nhanvat, Rectangle dat){
        Rectangle nhanVat = nhanvat.getRectNhanVat();
        if (nhanvat.getvY() > 0 && nhanVat.y + nhanVat.height < dat.y + 5 && nhanVat.y + nhanVat.height >= dat.y - 5 && nhanVat.overlaps(dat)){
            nhanvat.setY(dat.y - nhanVat.height);
            nhanvat.setvY(0);
        }
    }
    public void Va_Cham_Trai(Di_Chuyen nhanvat, Rectangle dat){
        Rectangle nhanVat = nhanvat.getRectNhanVat();
        if (nhanvat.getvX() < 0 && nhanVat.x + nhanVat.width > dat.x + dat.width && nhanVat.x < dat.x + dat.width && nhanVat.overlaps(dat)){
            nhanvat.setX(dat.x + dat.width);
        }
    }
    public void Va_Cham_Phai(Di_Chuyen nhanvat, Rectangle dat){
        Rectangle nhanVat = nhanvat.getRectNhanVat();
        if (nhanvat.getvX() > 0 && nhanVat.x + nhanVat.width > dat.x && nhanVat.x < dat.x && nhanVat.overlaps(dat)){
            nhanvat.setX(dat.x - nhanVat.width);
        }
    }
    public void Va_Cham_ONEWAY(Di_Chuyen nhanvat, Rectangle dat, float yHienTai){
        Rectangle nhanVat = nhanvat.getRectNhanVat();
        if (nhanvat.getvY() <= 0
            && nhanVat.overlaps(dat)
            && nhanVat.y >= dat.y + dat.height - 6
            && nhanVat.y <= dat.y + dat.height + 2
            && yHienTai >= dat.y + dat.height
            && nhanVat.x + nhanVat.width > dat.x + 5
            && nhanVat.x < dat.x + dat.width - 5){
            nhanvat.setY(dat.y + dat.height);
            nhanvat.setvY(0);
            nhanvat.setDangDungDat(true);
            nhanvat.setDangNhay(false);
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
                Va_Cham_ONEWAY(nhanvat, vungDat.vungDat, nhanvat.getyHienTai());
                break;
        }
    }
}
