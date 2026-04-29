package com.HUY.ninjagame.ManHinhTrong;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.HUD_FULL.HUD;
import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.He_thong.QuanLyCamera;
import com.HUY.ninjagame.He_thong.Thaotac;
import com.HUY.ninjagame.He_thong.Chuyen_Map;
import com.HUY.ninjagame.He_thong.Loading_Screen;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.Item.Item;
import com.HUY.ninjagame.Xu_Ly_Map.*;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Di_Chuyen;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;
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

public class Vach_Ichidai implements Screen {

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
    private Texture ichidaiDatCung;
    private Texture ichidaiOneWay;
    private Texture ichidai;
    private BackGround backGround;

    private ArrayList<Chuyen_Map> dsCong = new ArrayList<>();
    private boolean dangChuyenMap = false;

    private float mapW;
    private float mapH;

    private HUD hud;

    private DuLieuNguoiChoi duLieuNguoiChoi;

    public Vach_Ichidai(MainGame game, boolean isLuuMap) {
        this.game = game;
        this.duLieuNguoiChoi = DuLieuHeThong.getDuLieuNguoiChoi();
        if (this.duLieuNguoiChoi == null) {
            this.duLieuNguoiChoi = new DuLieuNguoiChoi();
        }
        if (isLuuMap) {
            this.duLieuNguoiChoi.setMapId("Vach_Ichidai");
        }
    }

    @Override
    public void show() {
        batch = new SpriteBatch();

        ichidaiDatCung = game.assetManager.get("map/vach_ichidai/vach_ichidai_Dat_Cung.png");
        ichidaiOneWay = game.assetManager.get("map/vach_ichidai/vach_ichidai_One_Way.png");
        ichidai = game.assetManager.get("map/vach_ichidai/vach_ichidai.png");
        backGround = new BackGround();

        mapW = ichidaiDatCung.getWidth() / 2f;
        mapH = ichidaiDatCung.getHeight() / 2f;

        quanLyCamera = new QuanLyCamera(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), mapW, mapH);
        camera = quanLyCamera.getCamera();
        gioiHanMap = new Gioi_Han_Map(mapW, mapH);

        diChuyen = new Di_Chuyen();
        diChuyen.setToaDoNhanVat(duLieuNguoiChoi.getX(), duLieuNguoiChoi.getY());
        diChuyen.setDangLat(duLieuNguoiChoi.isDangLat());

        vaCham = new Va_Cham();

        Rectangle cua = new Rectangle(1344, 240, 1, 96);

        dsDat = new ArrayList<>();
        for (Rectangle datCung : Lay_Vung_Dat.getRectangle("map/vach_ichidai/vach_ichidai_Dat_Cung.png")){

            if (cua.contains(datCung.x + datCung.width / 2, datCung.y)){
                continue;
            }

            dsDat.add(new Vung_Dat(datCung, Loai_Dat.DATCUNG));
        }
        for (Rectangle oneWay : Lay_Vung_Dat.getRectangle("map/vach_ichidai/vach_ichidai_One_Way.png")){
            dsDat.add(new Vung_Dat(oneWay, Loai_Dat.ONEWAY));
        }

        dsCong.clear();
        dsCong.add(new Chuyen_Map(cua, new Tone(game, false), 4, 384));

        nhanVat = DuLieuHeThong.getNhanVat();
        if (nhanVat == null) {
            nhanVat = new Tao_Nhan_Vat(diChuyen);
            DuLieuHeThong.setNhanVat(nhanVat);
        } else {
            nhanVat.setDiChuyen(diChuyen);
        }

        if (duLieuNguoiChoi.getAoId() != null) {
            Item ao = Item_Test.getItem(duLieuNguoiChoi.getAoId());
            if (ao != null) nhanVat.macItem(ao);
        }
        if (duLieuNguoiChoi.getQuanId() != null) {
            Item quan = Item_Test.getItem(duLieuNguoiChoi.getQuanId());
            if (quan != null) nhanVat.macItem(quan);
        }

        hud = new HUD(game, nhanVat);

        thaotac = new Thaotac(diChuyen, hud);
        Gdx.input.setInputProcessor(thaotac);
    }

    public static void loadAsset(MainGame game) {
        game.assetManager.load("map/vach_ichidai/vach_ichidai_Dat_Cung.png", Texture.class);
        game.assetManager.load("map/vach_ichidai/vach_ichidai_One_Way.png", Texture.class);
        game.assetManager.load("map/vach_ichidai/vach_ichidai.png", Texture.class);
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

        Rectangle hitboxNV = new Rectangle(diChuyen.getX(), diChuyen.getY(), 32, 48);

        for(Chuyen_Map cong : dsCong){
            if(hitboxNV.overlaps(cong.vungChuyenMap)){
                chuyenMap(cong);
                break;
            }
        }

        batch.setProjectionMatrix(camera.combined);

        backGround.veBackground(batch, camera, 2, delta, ichidai.getWidth());

        batch.begin();
        batch.draw(ichidai, 0,0, mapW, mapH);
        nhanVat.ve(batch);
        batch.end();

        hud.ve();
    }

    private void chuyenMap(Chuyen_Map cong){
        if(dangChuyenMap) return;

        if(diChuyen.getTrangthai() == TRANGTHAI.DUNG_YEN) return;

        dangChuyenMap = true;

        duLieuNguoiChoi.setX(cong.spawnX);
        duLieuNguoiChoi.setY(cong.spawnY);

        game.setScreen(new Loading_Screen(
            game,
            new Tone(game, true),
            () -> {
                // unload map hiện tại
                game.assetManager.unload("map/vach_ichidai/vach_ichidai_Dat_Cung.png");
                game.assetManager.unload("map/vach_ichidai/vach_ichidai_One_Way.png");
                game.assetManager.unload("map/vach_ichidai/vach_ichidai.png");

                // load map mới
                game.assetManager.load("map/langtone/tone_Dat_Cung.png", Texture.class);
                game.assetManager.load("map/langtone/tone_One_Way.png", Texture.class);
                game.assetManager.load("map/langtone/tone_Background_SauNV.png", Texture.class);
                game.assetManager.load("map/langtone/tone_Background_TruocNV.png", Texture.class);
            }
        ));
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
