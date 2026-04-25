package com.HUY.ninjagame.Xu_Ly_Nhan_Vat;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Rectangle;


public class Di_Chuyen {
    private float x, y;
    private float vX = 0, vY = 0, yHienTai = 0;
    private float rong = 50f / 2f;
    private float cao = 160f / 2f;
    private float tocDoDiChuyen = 320f;
    private float lucNhay = 480f;
    private float trongLuc = -800f;

    private boolean moveLeft = false;
    private boolean moveRight = false;
    private float maSatNhay = 0f;

    private boolean flipX = false;
    private TRANGTHAI trangthai;

    private boolean dangDungDat = true;
    private boolean dangNhay = false;
    private boolean vuaChamDat = false;

    public void Dung_Im(){
        if (dangDungDat) trangthai = TRANGTHAI.DUNG_YEN;
    }
    public void Sang_Phai(){
        flipX = false;
        if (dangDungDat) trangthai = TRANGTHAI.DI_CHUYEN;
        DuLieuHeThong.getDuLieuNguoiChoi().setDangLat(flipX);
    }
    public void Sang_Trai(){
        flipX = true;
        if (dangDungDat) trangthai = TRANGTHAI.DI_CHUYEN;
        DuLieuHeThong.getDuLieuNguoiChoi().setDangLat(flipX);
    }
    public void Nhay(){
        if (dangDungDat && !dangNhay){
            vY = lucNhay;
            dangNhay = true;
            dangDungDat = false;
            trangthai = TRANGTHAI.NHAY;
        }
    }
    public void Roi(){
        if (!dangDungDat){
            dangNhay = false;
            trangthai = TRANGTHAI.ROI;
        }
    }

    public void Cap_Nhat(float delta){

        if (moveLeft) {
            vX = -tocDoDiChuyen;
        }
        if (moveRight) {
            vX = tocDoDiChuyen;
        }

        if (!moveLeft && !moveRight) {
            float fric = dangDungDat ? 2800f : 50f;

            if (vX > 0) {
                vX -= fric * delta;
                if (vX < 0) vX = 0;
            } else if (vX < 0) {
                vX += fric * delta;
                if (vX > 0) vX = 0;
            }
        }

        this.setX(x + vX * delta);

        yHienTai = y;
        this.setY(y + vY * delta);
        vY += trongLuc * delta;

        if (dangDungDat){
            if (Math.abs(vX) < tocDoDiChuyen / 2.5f) trangthai = TRANGTHAI.DUNG_YEN;
            else trangthai = TRANGTHAI.DI_CHUYEN;
        } else {
            if (vY > 0f){
                if (vY > lucNhay * 0.6f) trangthai = TRANGTHAI.NHAY;
                else trangthai = TRANGTHAI.LON_NGUOI;
            } else {
                trangthai = TRANGTHAI.ROI;
            }
        }

        if (yHienTai - y > 1f) trangthai = TRANGTHAI.ROI;

        if (!vuaChamDat && dangDungDat){
            if (Gdx.input.isKeyPressed(Input.Keys.UP)) Nhay();
            if (flipX) {
                vX = -10f;
            } else vX = 10f;
        }

        vuaChamDat = dangDungDat;
    }

    public void setToaDoNhanVat(float x, float y){
        this.x = x;
        this.y = y;
    }
    public float getX(){
        return x;
    }
    public float getY(){
        return y;
    }
    public float getyHienTai(){
        return yHienTai;
    }
    public float getvX(){
        return vX;
    }
    public float getvY(){
        return vY;
    }
    public TRANGTHAI getTrangthai(){
        return trangthai;
    }
    public void setX(float x){
        this.x = x;
        DuLieuHeThong.getDuLieuNguoiChoi().setX(x);
    }
    public void setY(float y){
        this.y = y;
        DuLieuHeThong.getDuLieuNguoiChoi().setY(y);
    }
    public void setvX(float vX){
        this.vX  =vX;
    }
    public void setvY(float vY){
        this.vY = vY;
    }
    public void setTocDoDiChuyen(float tocDoDiChuyen) {
        this.tocDoDiChuyen = tocDoDiChuyen;
    }
    public void setDangDungDat(boolean dangDungDat){
        this.dangDungDat = dangDungDat;
    }
    public void setDangNhay(boolean dangNhay){
        this.dangNhay = dangNhay;
    }
    public boolean getDangLat(){
        return flipX;
    }
    public boolean getDangDungDat(){
        return dangDungDat;
    }
    public Rectangle getRectNhanVat(){
        return new Rectangle(x, y, rong, cao);
    }
    public void setDangLat(boolean dangLat){
        this.flipX = dangLat;
        DuLieuHeThong.getDuLieuNguoiChoi().setDangLat(dangLat);
    }
    public void setMoveLeft(boolean value){
        this.moveLeft = value;
    }

    public void setMoveRight(boolean value){
        this.moveRight = value;
    }
}
