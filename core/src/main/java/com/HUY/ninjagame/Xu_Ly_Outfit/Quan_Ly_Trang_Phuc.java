package com.HUY.ninjagame.Xu_Ly_Outfit;

import com.HUY.ninjagame.Trang_Bi.Offset_Set0x;

public class Quan_Ly_Trang_Phuc {
   public Du_Lieu_Trang_Phuc get(Set_Do setDo){
       switch (setDo){
           case SET_0x:
               return new Du_Lieu_Trang_Phuc(new Trang_Phuc("nhanvat/nam/set0x"), new Offset_Set0x());
           default:
               return new Du_Lieu_Trang_Phuc(new Trang_Phuc("nhanvat/nam/set0x"), new Offset_Set0x());
       }
   }
}
