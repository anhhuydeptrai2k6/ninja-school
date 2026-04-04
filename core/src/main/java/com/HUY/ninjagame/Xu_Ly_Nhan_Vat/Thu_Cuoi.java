package com.HUY.ninjagame.Xu_Ly_Nhan_Vat;

import com.badlogic.gdx.graphics.Texture;

import java.util.HashMap;

public class Thu_Cuoi {

    private String id;
    private String ten;

    private Texture[] dungYen;
    private Texture[] diChuyen;
    private Texture nhay;
    private Texture roi;

    private float mountX;
    private float mountY;

    private HashMap<TRANGTHAI, Float> offsetThanX = new HashMap<>();
    private HashMap<TRANGTHAI, Float> offsetThanY = new HashMap<>();

    private HashMap<TRANGTHAI, Float> offsetDauX = new HashMap<>();
    private HashMap<TRANGTHAI, Float> offsetDauY = new HashMap<>();

    private HashMap<TRANGTHAI, Float> offsetThuX = new HashMap<>();
    private HashMap<TRANGTHAI, Float> offsetThuY = new HashMap<>();

    private TRANGTHAI lastState = null;
    private float time = 0;

    public Thu_Cuoi(String id, String ten, Texture[] dungYen, Texture[] diChuyen, Texture nhay, Texture roi) {

        this.id = id;
        this.ten = ten;

        this.dungYen = dungYen;
        this.diChuyen = diChuyen;
        this.nhay = nhay;
        this.roi = roi;
    }

    public Texture getFrame(TRANGTHAI trangthai, float delta){

        if (trangthai != lastState) {
            time = 0;
            lastState = trangthai;
        }

        time += delta;

        switch (trangthai){
            case DUNG_YEN:
                return dungYen[(int)(time / 0.5f) % dungYen.length];

            case DI_CHUYEN:
                return diChuyen[(int)(time / 0.13f) % diChuyen.length];

            case NHAY:
                return nhay;

            case ROI:
            default:
                return roi;
        }
    }

    public String getId() {
        return id;
    }

    public void setMountPoint(float x, float y){
        this.mountX = x;
        this.mountY = y;
    }

    public void setOffset(TRANGTHAI trangthai, float thanX, float thanY, float dauX, float dauY, float thuX, float thuY){
        offsetThanX.put(trangthai, thanX);
        offsetThanY.put(trangthai, thanY);

        offsetDauX.put(trangthai, dauX);
        offsetDauY.put(trangthai, dauY);

        offsetThuX.put(trangthai, thuX);
        offsetThuY.put(trangthai, thuY);
    }

    public float getMountX() {
        return mountX;
    }

    public float getMountY() {
        return mountY;
    }

    public float getThanX(TRANGTHAI trangthai){
        return offsetThanX.getOrDefault(trangthai, 0f);
    }
    public float getThanY(TRANGTHAI trangthai){
        return offsetThanY.getOrDefault(trangthai, 0f);
    }

    public float getDauX(TRANGTHAI trangthai){
        return offsetDauX.getOrDefault(trangthai, 0f);
    }
    public float getDauY(TRANGTHAI trangthai){
        return offsetDauY.getOrDefault(trangthai, 0f);
    }

    public float getThuX(TRANGTHAI trangthai){
        return offsetThuX.getOrDefault(trangthai, 0f);
    }
    public float getThuY(TRANGTHAI trangthai){
        return offsetThuY.getOrDefault(trangthai, 0f);
    }
}
