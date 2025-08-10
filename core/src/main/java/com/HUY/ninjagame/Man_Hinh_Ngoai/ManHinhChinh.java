package com.HUY.ninjagame.Man_Hinh_Ngoai;

import com.HUY.ninjagame.He_thong.MainGame;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ButtonGroup;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import jdk.incubator.vector.VectorOperators;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton.ImageButtonStyle;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

import java.awt.*;


public class ManHinhChinh implements Screen {


    final MainGame game;
    Stage stage;

    SpriteBatch batch;
    OrthographicCamera camera;
    float a1 = 0, a2 = 0, a3 = 0, a4 = 0;
    Texture may, nui, ruong, cay, ninja;
    ShapeRenderer renderer;

    Texture nutchunhatthuong, nutchunhatsang;
    ImageButton[] nutchunhat;
    ButtonGroup<ImageButton> buttonGroup;
    int nutbandau = -1;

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



        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        nutchunhatthuong = new Texture("anh_nen/nutdangnhap_up.png");
        nutchunhatsang = new Texture("anh_nen/nutdangnhap_down.png");

        ImageButton.ImageButtonStyle style = new ImageButton.ImageButtonStyle();
        style.imageUp = new TextureRegionDrawable(new TextureRegion(nutchunhatthuong));
        style.imageDown = new TextureRegionDrawable(new TextureRegion(nutchunhatsang));
        style.imageChecked = new TextureRegionDrawable(new TextureRegion(nutchunhatsang));

        nutchunhat = new ImageButton[4];
        buttonGroup = new ButtonGroup<>();
        buttonGroup.setMaxCheckCount(1);
        buttonGroup.setMinCheckCount(0);
        buttonGroup.setUncheckLast(true);

        for (int i = 0; i < nutchunhat.length; i++){
            nutchunhat[i] = new ImageButton(style);
            nutchunhat[i].setSize(616/2 * 1.05f, 134/2 * 1.05f);
            nutchunhat[i].setPosition(350, 300 - i *70);
            buttonGroup.add(nutchunhat[i]);
            stage.addActor(nutchunhat[i]);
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



        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)){
            if (nutbandau < nutchunhat.length - 1) nutbandau++;
            else nutbandau = 0;
            nutchunhat[nutbandau].setChecked(true);
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.UP)){
            if (nutbandau > 0) nutbandau --;
            else nutbandau = nutchunhat.length - 1;
            nutchunhat[nutbandau].setChecked(true);
        }

        stage.act(delta);
        stage.draw();

        batch.begin();
        for (int i = 0; i < nutchunhat.length; i++){
            layout.setText(font, chutrennut[i]);
            float textX = nutchunhat[i].getX() + (nutchunhat[i].getWidth() - layout.width) / 2;
            float textY = nutchunhat[i].getY() + (nutchunhat[i].getHeight() + layout.height) / 2 - 7;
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
