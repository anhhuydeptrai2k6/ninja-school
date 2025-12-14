package com.HUY.ninjagame.Man_Hinh_Ngoai;

import com.HUY.ninjagame.He_thong.MainGame;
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
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;

public class ManHinhLogin implements Screen {

    final MainGame game;

    SpriteBatch batch;
    OrthographicCamera camera;
    float a1 = 0, a2 = 0, a3 = 0, a4 = 0;
    Texture may, nui, ruong, cay, ninja, khungdangnhap;
    ShapeRenderer renderer;

    Texture otaikhoanthuong;
    Texture otaikhoansang;
    Rectangle[] otaikhoan;
    int oduocchon = 0;
    Texture oOKtruoc, oOKsau;
    Rectangle nutok;
    int chonnutok = -1;

    BitmapFont fonttruoc, fontsau, fontonho;
    GlyphLayout layout;
    String[] chutrongkhung = {"Tài khoản", "Mật khẩu"};
    String chuok = "OK";

    boolean bamok = false;

    private String[] taiKhoan = {"", ""};

    public ManHinhLogin(MainGame game){
        this.game = game;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        may = new Texture("background/may.png");
        nui = new Texture("background/nui.png");
        ruong = new Texture("background/ruong.png");
        cay = new Texture("background/cay.png");
        ninja = new Texture("anh_nen/logoninja.png");
        khungdangnhap = new Texture("anh_nen/khungdangnhap.png");
        renderer = new ShapeRenderer();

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

        Gdx.input.setInputProcessor(new InputAdapter(){
            public boolean keyTyped(char character){
                if (character == '\n' || character == '\r'){
                    game.setScreen(new ManHinhChinh(game));
                    return true;
                }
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
        renderer.setProjectionMatrix(camera.combined);

        renderer.begin(ShapeRenderer.ShapeType.Filled);
        renderer.setColor(0/255f, 200/255f, 240/255f, 1f);
        renderer.rect(0, 150, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        renderer.end();

        a1 -= 10 * delta;
        a2 -= 20 * delta;
        a3 -= 40 * delta;
        a4 -= 60 * delta;

        if (a1 <= -180) a1 += 180;
        if(a2 <= -204) a2 += 204;
        if(a3 <= -204) a3 += 204;
        if (a4 <= -204) a4 += 204;

        batch.begin();
        for ( int i = 0; i <= 7; i++){
            batch.draw(may, a1 + i * 180, 200, 180, 120 );
        }
        for ( int i = 0; i <= 6; i++){
            batch.draw(nui, a2 + i * 204, 160, 204, 100 );
        }
        for ( int i = 0; i <= 6; i++){
            batch.draw(ruong, a3 + i * 204, 100, 204, 90 );
        }
        for (int i = 0; i <= 6; i++){
            batch.draw(cay, a4 + i *204 , 0, 204, 120);
        }
        batch.draw(khungdangnhap, 315, 195, 380, 180);
        batch.draw(ninja, 380, 360, 280, 150);
        batch.end();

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
        batch.begin();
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
        batch.end();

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
                game.setScreen(new ManHinhChinh(game));
            }else chonnutok = -1;
            bamok = false;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)){
            game.setScreen(new ManHinhChinh(game));
        }
        batch.begin();
        for (int i = 0; i< 1; i++){
            if (i == chonnutok){
                batch.draw(oOKsau, nutok.x, nutok.y, nutok.width, nutok.height);
            }else batch.draw(oOKtruoc, nutok.x, nutok.y, nutok.width, nutok.height);
        }
        layout.setText(fontonho, chuok);
        float textX = nutok.x + (nutok.width - layout.width) / 2;
        float textY = nutok.y + (nutok.height + layout.height) / 2 - 2;
        fontonho.draw(batch, layout, textX, textY);
        batch.end();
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
