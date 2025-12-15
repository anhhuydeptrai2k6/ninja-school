package com.HUY.ninjagame.Trang_Bi;

import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;
import com.HUY.ninjagame.Xu_Ly_Outfit.Offset_Trang_Phuc;

public class Offset_Set0x {
    public Offset_Trang_Phuc getOffset(TRANGTHAI trangthai, boolean flip){
        float dauX = -3f, dauY = 28f;
        float thanX = -6f, thanY = 12f;
        float chanX = 0f, chanY = 0f;

        float scaleDau = 1f;
        float scaleThan = 1f;
        float scaleChan = 1f;

        switch (trangthai){
            case DUNG_YEN:
                if(flip) dauX = -8f;
                break;
            case DI_CHUYEN:
                if (flip){
                    dauX = -10f;
                    dauY = 27f;
                }
                else {
                    thanX = -3f;
                    dauX = 1f;
                    dauY = 27f;
                }
                scaleThan = 1.15f;
                break;
            case NHAY:
                if (flip){
                    chanX = 10f;
                    chanY = -10f;
                }
                else {
                    chanY = -10f;
                }
                break;
            case ROI:
                if (flip){
                    chanY = -7f;
                    thanY = 16f;
                    chanX = 2f;
                }
                else {
                    chanY = -6f;
                    thanY = 17f;
                    chanX = 2f;
                    thanX = -14f;
                }
                break;
        }
        return new Offset_Trang_Phuc(dauX, dauY, thanX, thanY, chanX, chanY, scaleDau, scaleThan, scaleChan);
    }
}
