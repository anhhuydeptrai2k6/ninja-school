package com.HUY.ninjagame.ManHinhTrong;

import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.HUD_FULL.HUD;
import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.He_thong.QuanLyCamera;
import com.HUY.ninjagame.He_thong.Thaotac;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.Xu_Ly_Map.*;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Di_Chuyen;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Va_Cham;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;


public class Tone implements Screen {

    private final MainGame game;

    private SpriteBatch batch;
    private OrthographicCamera camera;

    private Tao_Nhan_Vat nhanVat;
    private Thaotac thaotac;
    private QuanLyCamera quanLyCamera;
    private Gioi_Han_Map gioiHanMap;
    private Di_Chuyen diChuyen;
    private Va_Cham vaCham;

    private ArrayList<Vung_Dat> dsDat = new ArrayList<>();
    private Texture toneDatCung;
    private Texture toneOneWay;
    private Texture toneSauNV;
    private Texture toneTruocNV;
    private BackGround backGround;

    private float mapW;
    private float mapH;

    private HUD hud;

    private DuLieuNguoiChoi duLieuNguoiChoi;

    public Tone(MainGame game){
        this.game = game;
        this.duLieuNguoiChoi = new DuLieuNguoiChoi();
    }


    @Override
    public void show() {
        batch = new SpriteBatch();

        toneDatCung = game.assetManager.get("map/langtone/tone_Dat_Cung.png");
        toneOneWay = game.assetManager.get("map/langtone/tone_One_Way.png");
        toneTruocNV = game.assetManager.get("map/langtone/tone_Background_TruocNV.png");
        toneSauNV = game.assetManager.get("map/langtone/tone_Background_SauNV.png");

        backGround = new BackGround();

        mapW = toneDatCung.getWidth() / 2f;
        mapH = toneDatCung.getHeight() / 2f;

        quanLyCamera = new QuanLyCamera(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), mapW, mapH);
        camera = quanLyCamera.getCamera();
        gioiHanMap = new Gioi_Han_Map(mapW, mapH);

        diChuyen = new Di_Chuyen();
        diChuyen.setToaDoNhanVat(duLieuNguoiChoi.getX(), duLieuNguoiChoi.getY());

        vaCham = new Va_Cham();

        dsDat = new ArrayList<>();
        for (Rectangle datCung : Lay_Vung_Dat.getRectangle("map/langtone/tone_Dat_Cung.png")){
            dsDat.add(new Vung_Dat(datCung, Loai_Dat.DATCUNG));
        }
        for (Rectangle oneWay : Lay_Vung_Dat.getRectangle("map/langtone/tone_One_Way.png")){
            dsDat.add(new Vung_Dat(oneWay, Loai_Dat.ONEWAY));
        }

        nhanVat = new Tao_Nhan_Vat(diChuyen);
        nhanVat.macItem(Item_Test.ao_0x);
        nhanVat.macItem(Item_Test.quan_0x);

        hud = new HUD(game, nhanVat);

        thaotac = new Thaotac(diChuyen, hud);
        Gdx.input.setInputProcessor(thaotac);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1f);

        diChuyen.Cap_Nhat(delta);
        gioiHanMap.setGioiHan(diChuyen);
        nhanVat.capNhat(delta);
        quanLyCamera.follow(diChuyen.getX(), diChuyen.getY());
        camera.update();

        for (Vung_Dat dat : dsDat){
            vaCham.Xet_Va_Cham(diChuyen, dat);
        }

        batch.setProjectionMatrix(camera.combined);

        backGround.veBackground(batch, camera, 2, delta, toneSauNV.getWidth());

        batch.begin();
        batch.draw(toneSauNV, 0,0, mapW, mapH);
        nhanVat.ve(batch);
        batch.draw(toneTruocNV, 0,0, mapW, mapH);
        batch.end();

        hud.ve();
    }
    @Override
    public void resume() {}

    @Override
    public void pause() {}

    @Override
    public void hide() {}

    @Override
    public void resize(int width, int height) {}

    @Override
    public void dispose() {}
}
