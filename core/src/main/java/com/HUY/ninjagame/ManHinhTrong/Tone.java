package com.HUY.ninjagame.ManHinhTrong;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.HUD_FULL.HUD;
import com.HUY.ninjagame.He_thong.*;
import com.HUY.ninjagame.Item.Item;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.NPC.Tinh_Nang.AdminHuyQuang;
import com.HUY.ninjagame.NPC.UI_STATE;
import com.HUY.ninjagame.NPC.offsetNPC.offsetAdminHuyQuang;
import com.HUY.ninjagame.Xu_Ly_Map.*;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Di_Chuyen;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Va_Cham;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;


public class Tone implements Screen {

    private final MainGame game;

    private SpriteBatch batch;
    private OrthographicCamera camera;
    private OrthographicCamera hudCamera;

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

    private ArrayList<Chuyen_Map> dsCong = new ArrayList<>();
    private boolean dangChuyenMap = false;

    private float mapW;
    private float mapH;

    private HUD hud;

    private offsetAdminHuyQuang npcAdminHuyQuang;
    private AdminHuyQuang adminHuyQuang;

    private DuLieuNguoiChoi duLieuNguoiChoi;

    public Tone(MainGame game, boolean isLuuMap) {
        this.game = game;
        this.duLieuNguoiChoi = DuLieuHeThong.getDuLieuNguoiChoi();
        if (this.duLieuNguoiChoi == null) {
            this.duLieuNguoiChoi = new DuLieuNguoiChoi();
        }
        if (isLuuMap) {
            this.duLieuNguoiChoi.setMapId("Tone");
        }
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

        hudCamera = new OrthographicCamera(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        hudCamera.position.set(Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f, 0);
        hudCamera.update();

        diChuyen = new Di_Chuyen();
        diChuyen.setToaDoNhanVat(duLieuNguoiChoi.getX(), duLieuNguoiChoi.getY());
        diChuyen.setDangLat(duLieuNguoiChoi.isDangLat());

        vaCham = new Va_Cham();

        Rectangle cua = new Rectangle(0, 384, 1, 96);

        dsDat = new ArrayList<>();
        for (Rectangle datCung : Lay_Vung_Dat.getRectangle("map/langtone/tone_Dat_Cung.png")){

            if (cua.contains(datCung.x + datCung.width / 2, datCung.y)){
                continue;
            }

            dsDat.add(new Vung_Dat(datCung, Loai_Dat.DATCUNG));
        }
        for (Rectangle oneWay : Lay_Vung_Dat.getRectangle("map/langtone/tone_One_Way.png")){
            dsDat.add(new Vung_Dat(oneWay, Loai_Dat.ONEWAY));
        }

        dsCong.clear();
        dsCong.add(new Chuyen_Map(cua, new Vach_Ichidai(game, false), 1314, 240));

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

        npcAdminHuyQuang = new offsetAdminHuyQuang(4128, 480);
        adminHuyQuang = new AdminHuyQuang(nhanVat, hud.getHudBanThan().getHanhTrang());

        thaotac = new Thaotac(diChuyen, hud);
        Gdx.input.setInputProcessor(thaotac);
    }

    public static void loadAsset(MainGame game){
        game.assetManager.load("map/langtone/tone_Dat_Cung.png", Texture.class);
        game.assetManager.load("map/langtone/tone_One_Way.png", Texture.class);
        game.assetManager.load("map/langtone/tone_Background_SauNV.png", Texture.class);
        game.assetManager.load("map/langtone/tone_Background_TruocNV.png", Texture.class);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1f);

        diChuyen.Cap_Nhat(delta);
        gioiHanMap.setGioiHan(diChuyen);
        nhanVat.capNhat(delta);
        UI_STATE.dangMoUI_NPC = adminHuyQuang.isDangMo();
        UI_STATE.dangMoUI_HUD = hud.dangMoMenu();
        UI_STATE.dangFocus_NPC = npcAdminHuyQuang.isFocused();
        npcAdminHuyQuang.update(delta);
        adminHuyQuang.update();
        thaotac.setEnabled(!(UI_STATE.dangMoUI_NPC || UI_STATE.dangMoUI_HUD));
        quanLyCamera.follow(diChuyen.getX(), diChuyen.getY());
        Toast_Ingame.update(Gdx.graphics.getDeltaTime());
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

        //--------------- FORCUS NPC-----------------------//
        if (!hud.dangMoMenu()) {
            boolean canFocusHuy = npcAdminHuyQuang.getRectangle().isInBox(diChuyen.getX(), diChuyen.getY());
            boolean canEnterHuy = npcAdminHuyQuang.getRectangle().isInEnterBox(diChuyen.getX(), diChuyen.getY());
            Vector3 vector3 = new Vector3();
            if (Gdx.input.justTouched()) {
                vector3.set(Gdx.input.getX(), Gdx.input.getY(), 0);
                camera.unproject(vector3);

                if (npcAdminHuyQuang.getRectangle().isClicked((int)vector3.x, (int)vector3.y)) {
                    npcAdminHuyQuang.setFocused(true);
                }
            }

            if (!canFocusHuy) npcAdminHuyQuang.setFocused(false);

            boolean focusAdminHuy = npcAdminHuyQuang.getRectangle().isInFocusRange(diChuyen.getX(), diChuyen.getY());
            if (!npcAdminHuyQuang.isFocused()) {
                npcAdminHuyQuang.setFocused(focusAdminHuy);
            }

            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                if (canEnterHuy && !adminHuyQuang.isDangMo()) {
                    float playerX = diChuyen.getX();
                    float npcX = 4128;

                    if (playerX < npcX) {
                        // player đứng bên trái NPC
                        diChuyen.setDangLat(false); // quay phải
                        npcAdminHuyQuang.setFlip(true); // NPC quay trái
                    } else {
                        // player đứng bên phải NPC
                        diChuyen.setDangLat(true); // quay trái
                        npcAdminHuyQuang.setFlip(false); // NPC quay phải
                    }

                    adminHuyQuang.moTinhNang();
                }
            }
        }

        //-----------------------DRAW-----------------------//
        backGround.veBackground(batch, camera, 2, delta, toneSauNV.getWidth());

        batch.begin();
        batch.draw(toneSauNV, 0,0, mapW, mapH);
        npcAdminHuyQuang.ve(batch);
        nhanVat.ve(batch);
        batch.draw(toneTruocNV, 0,0, mapW, mapH);
        batch.end();

        hud.ve();

        batch.setProjectionMatrix(hudCamera.combined);

        batch.begin();
        adminHuyQuang.ve(batch);
        Toast_Ingame.render(batch);
        batch.end();

    }

    private void chuyenMap(Chuyen_Map cong){
        if(dangChuyenMap) return;

        if(diChuyen.getTrangthai() == TRANGTHAI.DUNG_YEN) return;

        dangChuyenMap = true;

        duLieuNguoiChoi.setX(cong.spawnX);
        duLieuNguoiChoi.setY(cong.spawnY);

        game.setScreen(new Loading_Screen(
            game,
            new Vach_Ichidai(game, true),
            () -> {
                // unload map hiện tại
                game.assetManager.unload("map/langtone/tone_Dat_Cung.png");
                game.assetManager.unload("map/langtone/tone_One_Way.png");
                game.assetManager.unload("map/langtone/tone_Background_SauNV.png");
                game.assetManager.unload("map/langtone/tone_Background_TruocNV.png");

                // load map mới
                game.assetManager.load("map/vach_ichidai/vach_ichidai_Dat_Cung.png", Texture.class);
                game.assetManager.load("map/vach_ichidai/vach_ichidai_One_Way.png", Texture.class);
                game.assetManager.load("map/vach_ichidai/vach_ichidai.png", Texture.class);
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
