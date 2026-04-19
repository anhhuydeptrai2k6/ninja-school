package com.HUY.ninjagame.Man_Hinh_Ngoai;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.DuLieu.DuLieuNguoiChoi;
import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.He_thong.Toast;
import com.HUY.ninjagame.Xu_Ly_Map.BackGround;
import com.HUY.ninjagame.network.ApiService;
import com.HUY.ninjagame.network.DTO.LoginTraVe;
import com.HUY.ninjagame.network.DTO.NhanVatTraVe;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;

public class ManHinhLogin implements Screen {

    private final MainGame game;

    private SpriteBatch batch;
    private OrthographicCamera camera;
    private Texture ninja, khungdangnhap;
    private BackGround backGround;

    private Texture otaikhoanthuong;
    private Texture otaikhoansang;
    private Rectangle[] otaikhoan;
    private int oduocchon = 0;
    private Texture oOKtruoc, oOKsau;
    private Rectangle nutok;
    private int chonnutok = -1;

    private BitmapFont fonttruoc, fontsau, fontonho;
    private GlyphLayout layout;
    private String[] chutrongkhung = {"Tài khoản", "Mật khẩu"};
    private String chuok = "OK";

    boolean bamok = false;

    private Texture oDKtruoc, oDKsau;
    private Rectangle nutDK;
    private int chonNutDK = -1;
    private String chuDK = "Đăng ký";
    private boolean bamDK = false;

    private String[] taiKhoan = {"", ""};

    private Toast toast;

    public ManHinhLogin(MainGame game){
        this.game = game;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        toast = new Toast("", false);

        backGround = new BackGround();

        ninja = new Texture("anh_nen/logoninja.png");
        khungdangnhap = new Texture("anh_nen/khungdangnhap.png");

        otaikhoanthuong = new Texture("anh_nen/ghitaikhoan_up.png");
        otaikhoansang = new Texture("anh_nen/ghitaikhoan_down.png");
        otaikhoan = new Rectangle[2];
        float otaikhoanW = 302;
        float otaikhoanH = 52;
        float otaikhoanX = 355;
        float otaikhoanY = 290;
        for (int i = 0; i < otaikhoan.length; i++){
            otaikhoan[i] = new Rectangle(otaikhoanX, otaikhoanY - i * 70, otaikhoanW, otaikhoanH);
        }

        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 20;
        parameter.color = Color.WHITE;
        parameter.characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
            + "abcdefghijklmnopqrstuvwxyz"
            + "0123456789"
            + "àáạảãâầấậẩẫăằắặẳẵ"
            + "èéẹẻẽêềếệểễ"
            + "ìíịỉĩ"
            + "òóọỏõôồốộổỗơờớợởỡ"
            + "ùúụủũưừứựửữ"
            + "ỳýỵỷỹ"
            + "đĐ"
            + " !@#$%^&*()-_=+[]{};:'\",.<>?/\\|`~";
        fonttruoc = generator.generateFont(parameter);

        parameter.size = 16;
        parameter.color = Color.GRAY;
        parameter.characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
            + "abcdefghijklmnopqrstuvwxyz"
            + "0123456789"
            + "àáạảãâầấậẩẫăằắặẳẵ"
            + "èéẹẻẽêềếệểễ"
            + "ìíịỉĩ"
            + "òóọỏõôồốộổỗơờớợởỡ"
            + "ùúụủũưừứựửữ"
            + "ỳýỵỷỹ"
            + "đĐ"
            + " !@#$%^&*()-_=+[]{};:'\",.<>?/\\|`~";
        fontsau = generator.generateFont(parameter);

        parameter.size = 19;
        parameter.color = Color.ORANGE;
        fontonho = generator.generateFont(parameter);
        generator.dispose();

        oOKtruoc = new Texture("anh_nen/nutnho_up.png");
        oOKsau = new Texture("anh_nen/nutnho_down.png");
        nutok = new Rectangle(880, 0, 130, 40);

        oDKtruoc = new Texture("anh_nen/nutnho_up.png");
        oDKsau = new Texture("anh_nen/nutnho_down.png");
        nutDK = new Rectangle(0, 0, 130, 40);

        Gdx.input.setInputProcessor(new InputAdapter(){
            public boolean keyTyped(char character){
                if (character == '\b'){
                    if (taiKhoan[oduocchon].length() > 0){
                        taiKhoan[oduocchon] = taiKhoan[oduocchon].substring(0, taiKhoan[oduocchon].length() - 1);
                    }
                    return true;
                }
                if (Character.isISOControl(character)) return false;
                if (!Character.isLetterOrDigit(character)) return false;
                if (taiKhoan[oduocchon].length() < 20){
                    taiKhoan[oduocchon] += Character.toLowerCase(character);
                }
                return true;
            }
        });
    }


    @Override
    public void render(float delta) {
        ScreenUtils.clear(0f,0f,0f,1f);
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        backGround.veBackground(batch, camera, 1, delta, Gdx.graphics.getWidth());

        batch.begin();

        batch.draw(khungdangnhap, 315, 195, 380, 180);
        batch.draw(ninja, 380, 360, 280, 150);

        for (int i = 0; i<otaikhoan.length; i++){
            if (i == oduocchon){
                batch.draw(otaikhoansang, otaikhoan[i].x, otaikhoan[i].y, otaikhoan[i].width, otaikhoan[i].height);
            } else {
                batch.draw(otaikhoanthuong, otaikhoan[i].x, otaikhoan[i].y, otaikhoan[i].width, otaikhoan[i].height);
            }

            String textHienThi;
            BitmapFont fontVe;
            if (taiKhoan[i].isEmpty()){
                textHienThi = chutrongkhung[i];
                if(i == oduocchon) fontVe = fontsau;
                else fontVe = fonttruoc;
            }
            else {
                if (i == 1){
                    String matKhau = "";
                    for (int j = 0; j < taiKhoan[i].length(); j++){
                        matKhau += "*";
                    }
                    textHienThi = matKhau;
                }
                else textHienThi = taiKhoan[i];
                fontVe = fonttruoc;
            }

            layout.setText(fontVe, textHienThi);

            float textX = otaikhoan[i].x + 10;
            float textY = otaikhoan[i].y + (otaikhoan[i].height + layout.height) / 2;

            fontVe.draw(batch, layout, textX, textY);
        }

        for (int i = 0; i< 1; i++){
            if (i == chonnutok){
                batch.draw(oOKsau, nutok.x, nutok.y, nutok.width, nutok.height);
            }else batch.draw(oOKtruoc, nutok.x, nutok.y, nutok.width, nutok.height);
        }
        if (chonNutDK == 0){
            batch.draw(oDKsau, nutDK.x, nutDK.y, nutDK.width, nutDK.height);
        } else {
            batch.draw(oDKtruoc, nutDK.x, nutDK.y, nutDK.width, nutDK.height);
        }

        layout.setText(fontonho, chuok);
        float textX = nutok.x + (nutok.width - layout.width) / 2;
        float textY = nutok.y + (nutok.height + layout.height) / 2 - 2;
        fontonho.draw(batch, layout, textX, textY);

        layout.setText(fontonho, chuDK);
        float dkTextX = nutDK.x + (nutDK.width - layout.width) / 2;
        float dkTextY = nutDK.y + (nutDK.height + layout.height) / 2 - 2;
        fontonho.draw(batch, layout, dkTextX, dkTextY);
        batch.end();

        if (toast != null && toast.isHienThongBao()){

            batch.begin();
            toast.ve(batch);
            batch.end();

            toast.xuLyClick();
            toast.xuLyKeyPress();

            return;
        }

        if (Gdx.input.justTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            for (int i = 0; i < otaikhoan.length; i++){
                if (otaikhoan[i].contains(mouseX, mouseY)){
                    oduocchon = i;
                    break;
                }else oduocchon = -1;
            }
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)){
            if (oduocchon < otaikhoan.length - 1){
                oduocchon++;
            }else oduocchon = 0;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)){
            if (oduocchon > 0){
                oduocchon--;
            }else oduocchon = otaikhoan.length - 1;
        }

        if (Gdx.input.justTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
            for (int i = 0; i < 1; i++){
                if (nutok.contains(mouseX, mouseY)){
                    chonnutok = i;
                    break;
                }
            }
        }
        if (Gdx.input.justTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
            if (nutok.contains(mouseX, mouseY)){
                bamok = true;
            }
        }
        if (bamok && !Gdx.input.isTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
            if (nutok.contains(mouseX, mouseY)){
                LoginTraVe loginTraVe = ApiService.DangNhap(taiKhoan[0], taiKhoan[1]);
                if (loginTraVe != null){
                    DuLieuHeThong.setLoginTraVe(loginTraVe);
                    game.setScreen(new ManHinhChinh(game));
                }
                else {
                    toast = new Toast("Tài khoản hoặc mật khẩu không chính xác!", true);
                }
            }else chonnutok = -1;
            bamok = false;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)){
            LoginTraVe loginTraVe = ApiService.DangNhap(taiKhoan[0], taiKhoan[1]);
            if (loginTraVe != null){
                DuLieuHeThong.setLoginTraVe(loginTraVe);
                game.setScreen(new ManHinhChinh(game));
            }
            else {
                toast = new Toast("Tài khoản hoặc mật khẩu không chính xác!", true);
            }
        }

        if (Gdx.input.justTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (nutDK.contains(mouseX, mouseY)){
                bamDK = true;
                chonNutDK = 0;
            }
        }
        if (bamDK && !Gdx.input.isTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (nutDK.contains(mouseX, mouseY)){
                game.setScreen(new ManHinhRegister(game));
            }
            chonNutDK = -1;
            bamDK = false;
        }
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
