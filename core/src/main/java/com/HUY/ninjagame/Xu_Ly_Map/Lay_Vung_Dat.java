package com.HUY.ninjagame.Xu_Ly_Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;


public class Lay_Vung_Dat {
    public static ArrayList<Rectangle> getRectangle(String linkAnh){
        Pixmap map = new Pixmap(Gdx.files.internal(linkAnh));
        ArrayList<Rectangle> danhSach = new ArrayList<>();
        ArrayList<Rectangle> hangTruoc = new ArrayList<>();

        for (int y = 0; y < map.getHeight(); y++){
            int batdau = -1;
            ArrayList<Rectangle> hangNay = new ArrayList<>();
            for (int x = 0; x < map.getWidth(); x++){
                int pixel = map.getPixel(x, y);
                int alpha = (pixel >>> 24) & 0xff;

                if (alpha > 149){
                    if (batdau == -1) batdau = x;
                }
                else {
                    if (batdau != -1){
                        int chieuRong = x - batdau;
                        int yThuc = map.getHeight() - y - 1;
                        hangNay.add(new Rectangle(batdau / 2f, yThuc /2f, chieuRong/2f, 1f/2f));
                        batdau = -1;
                    }
                }
            }
            if (batdau != -1){
                int chieuRong = map.getWidth() - batdau;
                int yThuc = map.getHeight() - y - 1;
                hangNay.add(new Rectangle(batdau/2f, yThuc/2f, chieuRong/2f, 1f/2f));
            }
            ArrayList<Rectangle> hangmoi = new ArrayList<>();
            for (Rectangle moi : hangNay){
                boolean daGop = false;
                for (Rectangle cu : hangTruoc){
                    if (Math.abs(moi.x - cu.x) < 0.001f &&
                        Math.abs(moi.width - cu.width) < 0.001f &&
                        Math.abs(moi.y + moi.height - cu.y) < 0.001f){
                        cu.y = moi.y;
                        cu.height += moi.height;
                        hangmoi.add(cu);
                        daGop = true;
                        break;
                    }
                }
                if (!daGop){
                    danhSach.add(moi);
                    hangmoi.add(moi);
                }
            }
            hangTruoc = hangmoi;
        }
        map.dispose();
        return danhSach;
    }
}
