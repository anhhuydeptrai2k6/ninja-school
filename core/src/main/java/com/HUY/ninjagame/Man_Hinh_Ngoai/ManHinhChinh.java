package com.HUY.ninjagame.Man_Hinh_Ngoai;

import com.HUY.ninjagame.Chon_Nhan_Vat.ChonNhanVat;
import com.HUY.ninjagame.He_thong.MainGame;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;


public class ManHinhChinh implements Screen  {


    final MainGame game;

    SpriteBatch batch;
    OrthographicCamera camera;
    float a1 = 0, a2 = 0, a3 = 0, a4 = 0;
    Texture may, nui, ruong, cay, ninja;
    ShapeRenderer renderer;

    Texture nutdangnhapthuong, nutdangnhapsang;
    Rectangle[] nutdangnhap;
    int nutduocchon = -1;

    BitmapFont font;
    GlyphLayout layout;
    String[] chutrennut = {"Chơi tiếp", "Chơi mới", "Đổi tài khoản", "Máy Chủ"};


    public ManHinhChinh (MainGame game){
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

        renderer = new ShapeRenderer();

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
        font = generator.generateFont(parameter);
        generator.dispose();

        nutdangnhapthuong = new Texture("anh_nen/nutdangnhap_up.png");
        nutdangnhapsang = new Texture("anh_nen/nutdangnhap_down.png");

        nutdangnhap = new Rectangle[4];
        float nutWidth = 616 / 2f * 1.05f;
        float nutHeight = 134 / 2f * 1.05f;
        float nutX = 350;
        float nutY = 300;
        for (int i = 0; i < nutdangnhap.length; i++){
            nutdangnhap[i] = new Rectangle(nutX, nutY - i * 70, nutWidth, nutHeight);
        }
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

        batch.draw(ninja, 380, 360, 280, 150);

        batch.end();

        if(Gdx.input.justTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            for (int i = 0; i < nutdangnhap.length; i++ ){
                if (nutdangnhap[i].contains(mouseX, mouseY)){
                    nutduocchon = i;
                    break;
                }
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)){
            if (nutduocchon < nutdangnhap.length - 1){
                nutduocchon++;
            } else nutduocchon = 0;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)){
            if (nutduocchon > 0){
                nutduocchon--;
            } else nutduocchon = nutdangnhap.length - 1;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER) || Gdx.input.justTouched() && nutduocchon == 2){
            game.setScreen(new ManHinhLogin(game));
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER) || Gdx.input.justTouched() && nutduocchon == 1){
            game.setScreen(new ChonNhanVat(game));
        }

        batch.begin();
        for (int i = 0; i < nutdangnhap.length; i++){
            if (i == nutduocchon){
                batch.draw(nutdangnhapsang, nutdangnhap[i].x, nutdangnhap[i].y, nutdangnhap[i].width, nutdangnhap[i].height);
            } else {
                batch.draw(nutdangnhapthuong, nutdangnhap[i].x, nutdangnhap[i].y, nutdangnhap[i].width, nutdangnhap[i].height);
            }

            layout.setText(font, chutrennut[i]);
            float textX = nutdangnhap[i].x + (nutdangnhap[i].width - layout.width) / 2;
            float textY = nutdangnhap[i].y + (nutdangnhap[i].height + layout.height) / 2 - 7;
            font.draw(batch, layout, textX, textY);
        }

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
