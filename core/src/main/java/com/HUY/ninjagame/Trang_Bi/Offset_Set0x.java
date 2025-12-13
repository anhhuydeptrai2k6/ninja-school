package com.HUY.ninjagame.Trang_Bi;

import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;
import com.HUY.ninjagame.Xu_Ly_Outfit.Offset_Trang_Phuc;

public class Offset_Set0x {
    public Offset_Trang_Phuc getOffset(TRANGTHAI trangthai, boolean flip){
        float dauX = -3, dauY = 28;
        float thanX = -6, thanY = 12;
        float chanX = 0, chanY = 0;

        switch (trangthai){
            case DUNG_YEN:
                if(flip) dauX = -8;
                break;
            case DI_CHUYEN:
                if (flip) dauX = -8;
                break;
            case ROI:
                if (flip){
                    chanY = -7;
                    thanY = 16;
                    chanX = 2;
                }
                else {
                    chanY = -6;
                    thanY = 17;
                    chanX = 2;
                    thanX = -14;
                }
                break;
        }
        return new Offset_Trang_Phuc(dauX, dauY, thanX, thanY, chanX, chanY);
    }
}
