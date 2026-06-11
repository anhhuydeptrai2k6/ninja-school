package com.HUY.ninjagame.ManHinhTrong;

import com.HUY.ninjagame.Ban_Than.Ve_Hanh_Trang;
import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.HUD_FULL.HUD;
import com.HUY.ninjagame.He_thong.*;
import com.HUY.ninjagame.Item.Item;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.NPC.Tinh_Nang.AdminDangHai;
import com.HUY.ninjagame.NPC.Tinh_Nang.AdminHuyQuang;
import com.HUY.ninjagame.NPC.UI_STATE;
import com.HUY.ninjagame.NPC.offsetNPC.offsetAdminDangHai;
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
    private offsetAdminDangHai npcAdminDangHai;
    private AdminDangHai adminDangHai;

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

        npcAdminHuyQuang = new offsetAdminHuyQuang(4078, 384);
        adminHuyQuang = new AdminHuyQuang(nhanVat, hud.getHudBanThan().getHanhTrang());
        npcAdminDangHai = new offsetAdminDangHai(4228, 384);
        adminDangHai = new AdminDangHai(npcAdminDangHai, hud.getHudBanThan().getHanhTrang());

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
        UI_STATE.dangMoUI_NPC = adminHuyQuang.isDangMo() || adminDangHai.isDangMo();
        UI_STATE.dangMoUI_HUD = hud.dangMoMenu();
        UI_STATE.dangFocus_NPC = npcAdminHuyQuang.isFocused() || npcAdminDangHai.isFocused();
        npcAdminHuyQuang.update(delta);
        npcAdminDangHai.update(delta);
        adminHuyQuang.update();
        adminDangHai.update();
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

        //--------------- FOCUS NPC (chỉ 1 NPC được focus tại 1 thời điểm) -----------------------//
        if (!hud.dangMoMenu()) {
            float px = diChuyen.getX();
            float py = diChuyen.getY();

            boolean inRangeHuy  = npcAdminHuyQuang.getRectangle().isInFocusRange(px, py);
            boolean inRangeDang = npcAdminDangHai.getRectangle().isInFocusRange(px, py);
            boolean canEnterHuy  = npcAdminHuyQuang.getRectangle().isInEnterBox(px, py);
            boolean canEnterDang = npcAdminDangHai.getRectangle().isInEnterBox(px, py);

            // 1. Nếu NPC đang focus bị ra ngoài vùng → bỏ focus
            if (npcAdminHuyQuang.isFocused() && !inRangeHuy) {
                npcAdminHuyQuang.setFocused(false);
            }
            if (npcAdminDangHai.isFocused() && !inRangeDang) {
                npcAdminDangHai.setFocused(false);
            }

            // 2. Click trực tiếp vào NPC → chuyển focus sang NPC đó (chỉ khi trong vùng)
            if (Gdx.input.justTouched()) {
                Vector3 vector3 = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
                camera.unproject(vector3);

                boolean clickHuy  = npcAdminHuyQuang.getRectangle().isClicked((int)vector3.x, (int)vector3.y);
                boolean clickDang = npcAdminDangHai.getRectangle().isClicked((int)vector3.x, (int)vector3.y);

                if (clickHuy && inRangeHuy) {
                    npcAdminHuyQuang.setFocused(true);
                    npcAdminDangHai.setFocused(false);
                } else if (clickDang && inRangeDang) {
                    npcAdminDangHai.setFocused(true);
                    npcAdminHuyQuang.setFocused(false);
                }
            }

            // 3. Auto-focus khi chưa có NPC nào được focus (tính 1 lần khi bước vào vùng)
            //    Khi đã focus rồi thì không tính lại → tránh đổi qua lại liên tục
            if (!npcAdminHuyQuang.isFocused() && !npcAdminDangHai.isFocused()) {
                if (inRangeHuy && inRangeDang) {
                    // Hai vùng giao nhau → ưu tiên NPC gần hơn
                    float distHuy  = Math.abs(px - 4078);
                    float distDang = Math.abs(px - 4228);
                    if (distHuy <= distDang) {
                        npcAdminHuyQuang.setFocused(true);
                    } else {
                        npcAdminDangHai.setFocused(true);
                    }
                } else if (inRangeHuy) {
                    npcAdminHuyQuang.setFocused(true);
                } else if (inRangeDang) {
                    npcAdminDangHai.setFocused(true);
                }
            }

            // 4. Xử lý ENTER để mở tính năng / flip NPC
            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                if (canEnterHuy && npcAdminHuyQuang.isFocused() && !adminHuyQuang.isDangMo()) {
                    if (px < 4078) {
                        diChuyen.setDangLat(false);     // player quay phải
                        npcAdminHuyQuang.setFlip(true); // NPC quay trái nhìn player
                    } else {
                        diChuyen.setDangLat(true);
                        npcAdminHuyQuang.setFlip(false);
                    }
                    adminHuyQuang.moTinhNang();
                } else if (canEnterDang && npcAdminDangHai.isFocused() && !adminDangHai.isDangMo()) {
                    if (px < 4228) {
                        diChuyen.setDangLat(false);
                        npcAdminDangHai.setFlip(true);
                    } else {
                        diChuyen.setDangLat(true);
                        npcAdminDangHai.setFlip(false);
                    }
                    adminDangHai.moTinhNang();
                }
            }
        }

        //-----------------------DRAW-----------------------//
        backGround.veBackground(batch, camera, 2, delta, toneSauNV.getWidth());

        batch.begin();
        batch.draw(toneSauNV, 0,0, mapW, mapH);
        npcAdminHuyQuang.ve(batch);
        npcAdminDangHai.ve(batch);
        adminDangHai.veWorld(batch);
        nhanVat.ve(batch);
        batch.draw(toneTruocNV, 0,0, mapW, mapH);
        batch.end();

        hud.ve();

        batch.setProjectionMatrix(hudCamera.combined);

        batch.begin();
        adminHuyQuang.ve(batch);
        adminDangHai.veHUD(batch);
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
