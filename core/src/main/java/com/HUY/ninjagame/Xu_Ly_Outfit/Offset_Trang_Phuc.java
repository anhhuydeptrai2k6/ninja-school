package com.HUY.ninjagame.Xu_Ly_Outfit;

public class Offset_Trang_Phuc {
    public float offsetDauX, offsetDauY;
    public float offsetThanX, offsetThanY;
    public float offsetChanX, offsetChanY;

    public float scaleDau;
    public float scaleThan;
    public float scaleChan;

    public Offset_Trang_Phuc(float dauX, float dauY, float thanX, float thanY, float chanX, float chanY, float scaleDau, float scaleThan, float scaleChan){
        this.offsetDauX = dauX;
        this.offsetDauY = dauY;
        this.offsetThanX = thanX;
        this.offsetThanY = thanY;
        this.offsetChanX = chanX;
        this.offsetChanY = chanY;

        this.scaleDau = scaleDau;
        this.scaleThan = scaleThan;
        this.scaleChan = scaleChan;
    }
}
