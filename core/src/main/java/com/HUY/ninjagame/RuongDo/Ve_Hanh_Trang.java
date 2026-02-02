package com.HUY.ninjagame.RuongDo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Rectangle;

public class Ve_Hanh_Trang {
    private Texture hanhTrang;
    private Texture oThuong;
    private Texture oSang;

    private Texture nutThoatTruoc, nutThoatSau;
    private Rectangle nutThoat;

    private int thoat = -1;
    private boolean bamThoat = false;
    private boolean daThoat = false;

    public Ve_Hanh_Trang() {
        hanhTrang = new Texture("ruongdo/hanhtrang.jpg");
        oThuong = new Texture("ruongdo/obinhthuong.png");
        oSang = new Texture("ruongdo/osang.png");

        nutThoatTruoc = new Texture("anh_nen/nutnho_up.png");
        nutThoatSau = new Texture("anh_nen/nutnho_down.png");
        nutThoat = new Rectangle(880, 0, 130, 40);
    }

    public void xuLyClick() {
        int mouseX = Gdx.input.getX();
        int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        if (Gdx.input.justTouched()) {
            if (nutThoat.contains(mouseX, mouseY)) {
                bamThoat = true;
            }
        }

        if (bamThoat && Gdx.input.isTouched()) {
            thoat = nutThoat.contains(mouseX, mouseY) ? 0 : -1;
        }

        if (bamThoat && !Gdx.input.isTouched()) {
            if (nutThoat.contains(mouseX, mouseY)) {
                daThoat = true;
            }
            bamThoat = false;
            thoat = -1;
        }
    }

    public boolean isDaThoat() {
        if (daThoat) {
            daThoat = false;
            return true;
        }
        return false;
    }

    public void ve (Batch batch) {
        batch.draw(hanhTrang, (Gdx.graphics.getWidth() / 2f) - (hanhTrang.getWidth() / 2f), (Gdx.graphics.getHeight() / 2f) - (hanhTrang.getHeight() / 2f));

        Texture nut = (thoat == 0) ? nutThoatSau : nutThoatTruoc;
        batch.draw(nut, nutThoat.x, nutThoat.y, nutThoat.width, nutThoat.height);

    }

}
