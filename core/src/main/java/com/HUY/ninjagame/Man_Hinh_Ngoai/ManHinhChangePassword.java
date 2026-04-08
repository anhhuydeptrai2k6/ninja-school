package com.HUY.ninjagame.Man_Hinh_Ngoai;

import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.He_thong.Toast;
import com.HUY.ninjagame.Xu_Ly_Map.BackGround;
import com.HUY.ninjagame.network.ApiService;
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

public class ManHinhChangePassword implements Screen {
    private final MainGame game;

    private SpriteBatch batch;
    private OrthographicCamera camera;
    private Texture ninja, khungdangnhap;
    private BackGround backGround;

    private Texture otaikhoanthuong;
    private Texture otaikhoansang;
    private Rectangle[] otaikhoan;
    private int oduocchon = 0;

    private Texture otruoc, osau;
    private Rectangle nutDoi;
    private int chonNutDoi = -1;
    private boolean bamDoi = false;
    private String chuDoi = "Đổi mật khẩu";

    private BitmapFont fonttruoc, fontsau, fontonho;
    private GlyphLayout layout;

    private String[] chutrongkhung = {"Tài khoản", "Mật khẩu cũ", "Mật khẩu mới", "Nhập lại mật khẩu mới"};
    private String[] input = {"", "", "", ""};

    private Toast toast;
    private boolean doiMatKhauThanhCong = false;

    public ManHinhChangePassword(MainGame game) {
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

        otaikhoan = new Rectangle[4];
        float w = 302;
        float h = 52;
        float x = 355;
        float y = 320;

        for (int i = 0; i < otaikhoan.length; i++) {
            otaikhoan[i] = new Rectangle(x, y - i * 70, w, h);
        }

        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 20;
        parameter.color = Color.WHITE;
        parameter.characters = FreeTypeFontGenerator.DEFAULT_CHARS + "àáạảãâăđêôơư ậ ẩ Đ ũ ớ ổ";
        fonttruoc = generator.generateFont(parameter);

        parameter.size = 16;
        parameter.color = Color.GRAY;
        fontsau = generator.generateFont(parameter);

        parameter.size = 19;
        parameter.color = Color.ORANGE;
        fontonho = generator.generateFont(parameter);
        generator.dispose();

        otruoc = new Texture("anh_nen/nutnho_up.png");
        osau = new Texture("anh_nen/nutnho_down.png");
        nutDoi = new Rectangle(880, 0, 130, 40);

        Gdx.input.setInputProcessor(new InputAdapter() {
            public boolean keyTyped(char character) {
                if (character == '\b') {
                    if (input[oduocchon].length() > 0) {
                        input[oduocchon] = input[oduocchon].substring(0, input[oduocchon].length() - 1);
                    }
                    return true;
                }
                if (Character.isISOControl(character)) return false;
                if (!Character.isLetterOrDigit(character)) return false;

                if (input[oduocchon].length() < 20) {
                    input[oduocchon] += Character.toLowerCase(character);
                }
                return true;
            }
        });
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0,0,0,1);
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        backGround.veBackground(batch, camera, 1, delta, Gdx.graphics.getWidth());

        batch.begin();

        batch.draw(khungdangnhap, 315, 100, 380, 300);
        batch.draw(ninja, 380, 430, 280, 150);

        for (int i = 0; i < otaikhoan.length; i++) {
            if (i == oduocchon) {
                batch.draw(otaikhoansang, otaikhoan[i].x, otaikhoan[i].y, otaikhoan[i].width, otaikhoan[i].height);
            } else {
                batch.draw(otaikhoanthuong, otaikhoan[i].x, otaikhoan[i].y, otaikhoan[i].width, otaikhoan[i].height);
            }

            String text;
            BitmapFont font;

            if (input[i].isEmpty()) {
                text = chutrongkhung[i];
                font = (i == oduocchon) ? fontsau : fonttruoc;
            } else {
                if (i >= 1) {
                    String matKhau = "";
                    for (int j = 0; j < input[i].length(); j++) {
                        matKhau += "*";
                    }
                    text = matKhau;
                } else {
                    text = input[i];
                }
                font = fonttruoc;
            }

            layout.setText(font, text);

            float textX = otaikhoan[i].x + 10;
            float textY = otaikhoan[i].y + (otaikhoan[i].height + layout.height) / 2;

            font.draw(batch, layout, textX, textY);
        }

        if (chonNutDoi == 0) {
            batch.draw(osau, nutDoi.x, nutDoi.y, nutDoi.width, nutDoi.height);
        } else {
            batch.draw(otruoc, nutDoi.x, nutDoi.y, nutDoi.width, nutDoi.height);
        }

        layout.setText(fontonho, chuDoi);
        float x = nutDoi.x + (nutDoi.width - layout.width) / 2;
        float y = nutDoi.y + (nutDoi.height + layout.height) / 2 - 2;
        fontonho.draw(batch, layout, x, y);

        batch.end();

        if (toast != null && toast.isHienThongBao()) {
            batch.begin();
            toast.ve(batch);
            batch.end();
            toast.xuLyClick();
            toast.xuLyKeyPress();
            return;
        }

        if (doiMatKhauThanhCong && (toast == null || !toast.isHienThongBao())) {
            doiMatKhauThanhCong = false;
            input = new String[]{"", "", "", ""};
            game.setScreen(new ManHinhLogin(game));
        }

        if (Gdx.input.justTouched()) {
            int mx = Gdx.input.getX();
            int my = Gdx.graphics.getHeight() - Gdx.input.getY();

            for (int i = 0; i < otaikhoan.length; i++) {
                if (otaikhoan[i].contains(mx, my)) {
                    oduocchon = i;
                    break;
                }
            }

            if (nutDoi.contains(mx, my)) {
                bamDoi = true;
                chonNutDoi = 0;
            }
        }

        if (bamDoi && !Gdx.input.isTouched()) {
            int mx = Gdx.input.getX();
            int my = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (nutDoi.contains(mx, my)) {

                if (input[0].equals("") || input[1].equals("") || input[2].equals("") || input[3].equals("")) {
                    toast = new Toast("Vui lòng điền đầy đủ thông tin!", true);
                } else

                if (input[1].equals(input[2])) {
                    toast = new Toast("Mật khẩu mới phải khác mật khẩu cũ!", true);
                }
                if (!input[2].equals(input[3])) {
                    toast = new Toast("Mật khẩu không khớp !", true);
                } else {
                    boolean success = ApiService.DoiMatKhau(input[0], input[1], input[2]);
                    if (success) {
                        toast = new Toast("Đổi mật khẩu thành công", true);
                        doiMatKhauThanhCong = true;
                    } else {
                        toast = new Toast("Đổi mật khẩu thất bại!", true);
                    }
                }
            }

            chonNutDoi = -1;
            bamDoi = false;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)) {
            oduocchon = (oduocchon + 1) % otaikhoan.length;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
            oduocchon = (oduocchon - 1 + otaikhoan.length) % otaikhoan.length;
        }
    }

    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() {}
}
