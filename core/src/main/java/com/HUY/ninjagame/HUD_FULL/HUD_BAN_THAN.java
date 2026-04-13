package com.HUY.ninjagame.HUD_FULL;

import com.HUY.ninjagame.Ban_Than.Thu_Cuoi;
import com.HUY.ninjagame.Ban_Than.Trang_Bi;
import com.HUY.ninjagame.Ban_Than.Ve_Hanh_Trang;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;

public class HUD_BAN_THAN {
    private Texture nutThuong, nutSang;
    private Rectangle[] nut;
    private String[] tenNut = {"Hành trang", "Kỹ năng", "Tiềm năng", "Thông tin", "Trang bị", "Thú cưỡi", "Vĩ thú"};
    private int nutDuocChon = 0;

    private BitmapFont font;
    private GlyphLayout layout;

    private boolean dangMo = false;

    private float offsetX = 0;
    private float offsetTargetX = 0;
    private boolean dangKeo = false;
    private float xBanDau;

    private Ve_Hanh_Trang hanhTrang;
    private boolean hienHanhTrang = false;

    private Trang_Bi trangBi;
    private boolean hienTrangBi = false;

    private Thu_Cuoi thuCuoi;
    private boolean hienThuCuoi = false;

    private Tao_Nhan_Vat nhanVat;

    public HUD_BAN_THAN(Tao_Nhan_Vat nhanVat){

        this.nhanVat = nhanVat;

        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 16;
        parameter.color = Color.GOLD;
        parameter.characters = "H à n h t r a g K ỹ ă T i ề m ô t b ị ú c ư ỡ V ĩ";
        font = generator.generateFont(parameter);
        generator.dispose();

        nutThuong = new Texture("anh_nen/nutvuong_up.png");
        nutSang = new Texture("anh_nen/nutvuong_down.png");

        trangBi = new Trang_Bi(nhanVat, null);
        thuCuoi = new Thu_Cuoi(null);
        hanhTrang = new Ve_Hanh_Trang(trangBi, thuCuoi, nhanVat);
        trangBi.setHanhTrang(hanhTrang);
        thuCuoi.setHanhTrang(hanhTrang);

        nut = new Rectangle[tenNut.length];

        float w = 110;
        float h = 110;
        float khoangCach = 8;
        float tongChieuDai = tenNut.length * w + (tenNut.length - 1) * khoangCach;
        float x = (Gdx.graphics.getWidth() - tongChieuDai) / 2f;
        float y = 0;

        for (int i = 0; i < nut.length; i++){
            nut[i] = new Rectangle(x + i * (w + khoangCach), y, w, h);
        }
    }

    public void mo(){
        dangMo = true;
        nutDuocChon = 0;
    }

    public void dong(){
        dangMo = false;
        hienHanhTrang = false;
        hienTrangBi = false;
        hienThuCuoi = false;
    }

    public boolean isDangMo(){
        return dangMo;
    }

    public void xuLyPhim(){
        if (!dangMo) return;
        if (hienHanhTrang || hienTrangBi || hienThuCuoi) return;  // Không xử lý phím khi đang ở sub-HUD

        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)){
            nutDuocChon--;
            if (nutDuocChon < 0) nutDuocChon = nut.length - 1;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)){
            nutDuocChon++;
            if (nutDuocChon >= nut.length) nutDuocChon = 0;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER) || Gdx.input.isKeyJustPressed(Input.Keys.F1)) {
            switch (nutDuocChon) {
                case 0 :
                    hienHanhTrang = true;
                    break;
                case 4:
                    hienTrangBi = true;
                    break;
                case 5:
                    hienThuCuoi = true;
                    break;
            }
        }
    }

    public boolean clickTrung(float x, float y){
        if (!dangMo) return false;
        if (hienHanhTrang || hienTrangBi || hienThuCuoi) return false;
        for (Rectangle rectangle : nut){
            if (x >= rectangle.x + offsetX && x <= rectangle.x + rectangle.width + offsetX && y >= rectangle.y && y <= rectangle.y + rectangle.height) return true;
        }
        return false;
    }

    public void xuLyClick(float x, float y){
        if (!dangMo || hienHanhTrang || hienTrangBi || hienThuCuoi) return;

        for (int i = 0; i < nut.length; i++){
            if (x >= nut[i].x + offsetX && x <= nut[i].x + nut[i].width + offsetX && y >= nut[i].y && y <= nut[i].y + nut[i].height){
                nutDuocChon = i;
                break;
            }
        }
    }

    public boolean isHienHanhTrang(){
        return hienHanhTrang;
    }

    public void clickTrongHanhTrang(float x, float y){
        hanhTrang.xuLyClick();
    }

    public boolean isHienTrangBi(){
        return hienTrangBi;
    }

    public void clickTrongTrangBi(float x, float y){
        trangBi.xuLyClick();
    }

    public boolean isHienThuCuoi(){
        return hienThuCuoi;
    }

    public void clickTrongThuCuoi(float x, float y){
        thuCuoi.xuLyClick(nhanVat);
    }


    public void xuLyKeo(){
        if (!dangMo) return;
        if (hienHanhTrang || hienTrangBi || hienThuCuoi) return;

        float w = 110f;
        float khoangCach = 8f;
        float tongChieuRong = nut.length * w + (nut.length - 1) * khoangCach;
        float doLech = Math.max(0, (tongChieuRong - Gdx.graphics.getWidth()) / 2f);
        float max = doLech;
        float min = -doLech;

        if (Gdx.input.isTouched()){
            if (!dangKeo){
                xBanDau = Gdx.input.getX();
                dangKeo = true;
            }
            float dx = xBanDau - Gdx.input.getX();
            offsetX -= dx * 0.6f;
            offsetTargetX = offsetX;
            xBanDau = Gdx.input.getX();
        }
        else {
            if (dangKeo){
                if (offsetTargetX > max) offsetTargetX = max;
                if (offsetTargetX < min) offsetTargetX = min;
            }
            dangKeo = false;
            offsetX += (offsetTargetX - offsetX) * 0.1f;
        }
    }

    public void update() {
        if (!dangMo) return;

        xuLyKeo();

        if (hienHanhTrang) {

            hanhTrang.xuLyPhim();
            hanhTrang.xuLyClick();

            if (hanhTrang.isDaThoat()) {
                hienHanhTrang = false;
            }
        }

        if (hienTrangBi) {
            trangBi.xuLyClick();
            trangBi.xuLyPhim();

            if (trangBi.isDaThoat()) {
                hienTrangBi = false;
            }
        }

        if (hienThuCuoi) {
            thuCuoi.xuLyClick(nhanVat);
            thuCuoi.xuLyPhim();

            if (thuCuoi.isDaThoat()) {
                hienThuCuoi = false;
            }
        }
    }


    public void ve(SpriteBatch batch){
        if (!dangMo) return;

        if (!hienHanhTrang && !hienTrangBi && !hienThuCuoi) {
            for (int i = 0; i < nut.length; i++){
                Texture texture = (i == nutDuocChon) ? nutSang : nutThuong;
                batch.draw(texture, nut[i].x + offsetX, nut[i].y, nut[i].width, nut[i].height);

                layout.setText(font, tenNut[i]);
                float tx = nut[i].x + offsetX + (nut[i].width - layout.width) / 2f;
                float ty = nut[i].y + (nut[i].height + layout.height) / 2f;
                font.draw(batch, layout, tx, ty);
            }
        }
        if (hienHanhTrang) hanhTrang.ve(batch);
        if (hienTrangBi) trangBi.ve(batch);
        if (hienThuCuoi) thuCuoi.ve(batch);
    }
}
