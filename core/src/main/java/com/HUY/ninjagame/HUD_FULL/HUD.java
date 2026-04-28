package com.HUY.ninjagame.HUD_FULL;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.He_thong.*;
import com.HUY.ninjagame.NPC.UI_STATE;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

public class HUD {
    private final MainGame game;
    private SpriteBatch batch;
    private OrthographicCamera camera;
    private Texture chat;
    private Texture HUD;
    private Texture menu;
    private Texture o_HP;
    private Texture o_MP;
    private Texture nuttron_up;
    private BitmapFont font, fontChiSo, fontLevel;
    private GlyphLayout layout;
    private long HP = 100, MP = 50;
    private int level = DuLieuHeThong.getUserTraVe().level;
    private Rectangle oLevel;
    private float phanTramLevel = 0.0f;
    private String levelReal = String.format("%.2f", phanTramLevel);
    private ShapeRenderer renderer;
    private MENU_HUD menuHud;
    private Rectangle nutMenu;
    private MENU_Thoat menuThoat;

    private Tao_Nhan_Vat nhanVat;

    private HUD_BAN_THAN hudBanThan;
    private HUD_TONG_HOP hudTongHop;
    private HUD_TINH_NANG hudTinhNang;
    private HUD_TIN_NHAN hudTinNhan;

    public HUD(MainGame game, Tao_Nhan_Vat nhanVat){

        this.game = game;
        this.nhanVat = nhanVat;

        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 21;
        parameter.color = Color.WHITE;
        parameter.characters ="F 0 1 2 3 4 5 6 7";
        font = generator.generateFont(parameter);

        parameter.size = 13;
        parameter.characters = "0 1 2 3 4 5 6 7 8 9 . % ,";
        fontChiSo = generator.generateFont(parameter);

        parameter.size = 25;
        parameter.color = Color.GOLD;
        parameter.characters = "0 1 2 3 4 5 6 7 8 9";
        fontLevel = generator.generateFont(parameter);
        generator.dispose();

        layout = new GlyphLayout();

        HUD = new Texture("anh_nen/HUD.png");
        chat = new Texture("anh_nen/chat.png");
        menu = new Texture("anh_nen/menu.png");
        o_HP = new Texture("anh_nen/o_hp.png");
        o_MP = new Texture("anh_nen/o_mp.png");
        nuttron_up = new Texture("anh_nen/nuttron_up.png");

        renderer = new ShapeRenderer();

        menuHud = new MENU_HUD();
        nutMenu = new Rectangle(20, 15, menu.getWidth() * 2f, menu.getHeight() * 2f);
        oLevel = new Rectangle(0, Gdx.graphics.getHeight() - 25f, 100f, 100f);
        menuThoat = new MENU_Thoat(game);
        hudBanThan = new HUD_BAN_THAN(nhanVat);
        hudTongHop = new HUD_TONG_HOP();
        hudTinhNang = new HUD_TINH_NANG();
        hudTinNhan = new HUD_TIN_NHAN();
    }

    public void ve(){
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        renderer.setProjectionMatrix(camera.combined);

        renderer.begin(ShapeRenderer.ShapeType.Filled);
        renderer.setColor(Color.RED);
        renderer.rect(110, Gdx.graphics.getHeight() - 33, 156, 20);
        renderer.setColor(Color.BLUE);
        renderer.rect(108, Gdx.graphics.getHeight() - 58, 110, 12);
        renderer.end();

        batch.begin();
        batch.draw(HUD, 0, Gdx.graphics.getHeight() - HUD.getHeight() * 2f, HUD.getWidth() * 2f, HUD.getHeight() * 2f);
        if (!dangMoMenu() && !UI_STATE.dangMoUI_NPC) {
            batch.draw(menu, 20, 15, menu.getWidth() * 2f, menu.getHeight() * 2f);
            batch.draw(chat, menu.getWidth() * 2f + 50, 15, chat.getWidth() * 2f, chat.getHeight() * 2f);
            for (int i = 0; i < 2; i++) {
                batch.draw(nuttron_up, Gdx.graphics.getWidth() - o_HP.getWidth() * 2f - o_MP.getWidth() * 2f - 65 + i * nuttron_up.getWidth() * 2.5f, 5, nuttron_up.getWidth() * 2f, nuttron_up.getHeight() * 2f);
            }
            batch.draw(o_HP, Gdx.graphics.getWidth() - o_HP.getWidth() * 2f - o_MP.getWidth() * 2f - 51, 17, o_HP.getWidth() * 1.9f, o_HP.getHeight() * 1.9f);
            batch.draw(o_MP, Gdx.graphics.getWidth() - o_MP.getWidth() * 2f - 11, 17, o_MP.getWidth() * 1.9f, o_MP.getHeight() * 1.9f);
            font.draw(batch, "F1", 15 + menu.getWidth(), 38 + menu.getHeight() * 2f);
            font.draw(batch, "0", menu.getWidth() * 3f + 47, 37 + chat.getHeight() * 2f);
            font.draw(batch, "6", Gdx.graphics.getWidth() - o_HP.getWidth() * 2f - o_MP.getWidth() * 2f - 38, 25 + nuttron_up.getWidth() * 2f);
            font.draw(batch, "7", Gdx.graphics.getWidth() - o_MP.getWidth() * 2f + 2, 25 + nuttron_up.getWidth() * 2f);
        }
        fontChiSo.draw(batch, HP + "", 123, Gdx.graphics.getHeight() - 19);
        fontChiSo.draw(batch, MP + "", 120, Gdx.graphics.getHeight() - 48);
        layout.setText(fontLevel, level + "");
        float levelX = oLevel.x + (oLevel.width - layout.width) / 2;
        float levelY = oLevel.y + (oLevel.height + layout.height) / 2 - 60;
        fontLevel.draw(batch, layout, levelX, levelY);
        fontChiSo.draw(batch, levelReal + "%", 35, Gdx.graphics.getHeight() - 55);
        menuHud.ve(batch);
        hudBanThan.update();
        hudBanThan.ve(batch);
        hudTongHop.ve(batch);
        hudTinhNang.ve(batch);
        hudTinNhan.ve(batch);
        batch.end();

        if (UI_STATE.dangMoUI_NPC) return;

        if (Gdx.input.isKeyJustPressed(Input.Keys.F1)){
            if (!dangMoMenu()){
                menuHud.resetMenuEvent();
                menuHud.mo();
            }
        }

        if (Gdx.input.justTouched()){
            float x = Gdx.input.getX();
            float y = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (hudTinNhan.isDangMo()){
                if (hudTinNhan.clickTrung(x, y)){
                    hudTinNhan.xuLyClick(x, y);
                }
                else dongHUD();
                return;
            }
            else if (hudTinhNang.isDangMo()){
                if (hudTinhNang.clickTrung(x, y)){
                    hudTinhNang.xuLyClick(x, y);
                }
                else dongHUD();
                return;
            }
            else if (hudTongHop.isDangMo()){
                if (hudTongHop.clickTrung(x, y)){
                    hudTongHop.xuLyClick(x, y);
                }
                else dongHUD();
                return;
            }
            else if (hudBanThan.isDangMo()){
                if (hudBanThan.isHienHanhTrang()){
                    hudBanThan.clickTrongHanhTrang(x, y);
                }
                else if (hudBanThan.isHienThongTin()){
                    hudBanThan.clickTrongThongTin(x, y);
                }
                else if (hudBanThan.isHienTrangBi()){
                    hudBanThan.clickTrongTrangBi(x, y);
                }
                else if (hudBanThan.isHienThuCuoi()){
                    hudBanThan.clickTrongThuCuoi(x, y);
                }
                else {
                    if (hudBanThan.clickTrung(x, y)){
                        hudBanThan.xuLyClick(x, y);
                    }
                    else dongHUD();
                }
                return;
            }
            else if (menuHud.isDangMo()){
                if (menuHud.clickTrongMenu(x, y)){
                    menuHud.xuLyClick(x, y);
                }
                else dongHUD();
                return;
            }
            else {
                if (nutMenu.contains(x, y)){
                    menuHud.mo();
                }
            }
        }

        MENU_EVENT menuEvent = menuHud.getMenuEvent();
        if (menuEvent != MENU_EVENT.NONE){
            if (menuEvent == MENU_EVENT.BAN_THAN){
                dongHUD();
                hudBanThan.mo();
                menuHud.resetMenuEvent();
            }
            else if (menuEvent == MENU_EVENT.TONG_HOP){
                dongHUD();
                hudTongHop.mo();
                menuHud.resetMenuEvent();
            }
            else if (menuEvent == MENU_EVENT.TINH_NANG){
                dongHUD();
                hudTinhNang.mo();
                menuHud.resetMenuEvent();
            }
            else if (menuEvent == MENU_EVENT.TIN_NHAN){
                dongHUD();
                hudTinNhan.mo();
                menuHud.resetMenuEvent();
            }
            else if (menuEvent == MENU_EVENT.THOAT){
                menuThoat.thucHien();
                menuHud.resetMenuEvent();
            }
            return;
        }

        if (hudTinNhan.isDangMo()){
            hudTinNhan.xuLyPhim();
            hudTinNhan.xuLyKeo();
            return;
        } else if (hudTinhNang.isDangMo()){
            hudTinhNang.xuLyPhim();
            hudTinhNang.xuLyKeo();
            return;
        } else if (hudTongHop.isDangMo()){
            hudTongHop.xuLyPhim();
            hudTongHop.xuLyKeo();
            return;
        } else if (menuHud.isDangMo()){
            menuHud.xuLyPhim();
            menuHud.xuLyKeo();
            menuHud.update(Gdx.graphics.getDeltaTime());
            return;
        } else if (hudBanThan.isDangMo()){
            if (hudBanThan.isHienHanhTrang()){
                hudBanThan.xuLyPhim();
                hudBanThan.xuLyKeo();
            }
            else if (hudBanThan.isHienThongTin()){
                hudBanThan.xuLyPhim();
                hudBanThan.xuLyKeo();
            }
            else if (hudBanThan.isHienTrangBi()){
                hudBanThan.xuLyPhim();
                hudBanThan.xuLyKeo();
            }
            else if (hudBanThan.isHienThuCuoi()){
                hudBanThan.xuLyPhim();
                hudBanThan.xuLyKeo();
            }
            else {
                hudBanThan.xuLyPhim();
                hudBanThan.xuLyKeo();
            }
            return;
        }
    }

    public boolean dangMoMenu(){
        return menuHud.isDangMo() || hudBanThan.isDangMo() || hudTongHop.isDangMo() || hudTinhNang.isDangMo() || hudTinNhan.isDangMo();
    }

    public void dongHUD(){
        menuHud.dong();
        hudBanThan.dong();
        hudTongHop.dong();
        hudTinhNang.dong();
        hudTinNhan.dong();
    }

    public HUD_BAN_THAN getHudBanThan() {
        return hudBanThan;
    }
}
