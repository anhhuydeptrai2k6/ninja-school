package com.HUY.ninjagame.He_thong;

import java.awt.*;

public class VatCan {
   public float x, y, rong, cao;

   public VatCan(float x, float y, float rong, float cao){
       this.x = x;
       this.y = y;
       this.rong = rong;
       this.cao = cao;
   }
   public boolean vaChamTuTren(float nx, float ny, float nrong, float ncao, float vY){
       return vY <= 0 && nx + nrong > x && nx < x + rong && ny >= y + cao - 5 && ny <= y + cao;
   }
   public boolean vaChamTuduoi(float nx, float ny, float nrong, float ncao, float vY){
       return vY > 0 && nx + nrong > x && nx < x + rong && ny + ncao >= y && ny + ncao <= y + 7f;
   }
   public boolean vaChamBenPhai(float nx, float ny, float nrong, float ncao){
       return nx <= x + rong && nx + nrong > x + rong - 1.5f && ny + ncao > y && ny < y + cao;
   }
   public boolean vaChamBenTrai(float nx, float ny, float nrong, float ncao){
       return nx + nrong >= x && nx < x + 1.5f && ny + ncao > y && ny < y + cao;
   }
}
