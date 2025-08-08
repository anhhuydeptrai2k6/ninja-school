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
    String[] tennut = {"Chơi tiếp", "Chơi mới", "Đổi tài khoản", "Máy Chủ"};
    GlyphLayout layout ;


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

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        nutchunhatthuong = new Texture("anh_nen/nutchunhat_up.png");
        nutchunhatsang = new Texture("anh_nen/nutchunhat_down.png");

        ImageButton.ImageButtonStyle style = new ImageButton.ImageButtonStyle();
        style.imageUp = new TextureRegionDrawable(new TextureRegion(nutchunhatthuong));
        style.imageDown = new TextureRegionDrawable(new TextureRegion(nutchunhatsang));
        style.imageChecked = new TextureRegionDrawable(new TextureRegion(nutchunhatsang));
// alooooo
        nutchunhat = new ImageButton[4];
        buttonGroup = new ButtonGroup<>();
        buttonGroup.setMaxCheckCount(1);
        buttonGroup.setMinCheckCount(0);
        buttonGroup.setUncheckLast(true);

        for (int i = 0; i < nutchunhat.length; i++){
            nutchunhat[i] = new ImageButton(style);
            nutchunhat[i].setSize(500, 80);
            nutchunhat[i].setPosition(250, 350 - i *80);
            buttonGroup.add(nutchunhat[i]);
            stage.addActor(nutchunhat[i]);
        }
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/ChuHeThong.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 28;
        parameter.characters = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠàáâãèéêìíòóôõùúăđĩũơƯĂẠẢẤẦẨẪẬẮẰẲẴẶẸẺẼỀỀỂưăạảấầẩẫậắằẳẵặẹẻẽềềểỄỆỈỊỌỎỐỒỔỖỘỚỜỞỠỢỤỦỨỪễệỉịọỏốồổỗộớờởỡợụủứừỬỮỰỲỴÝỶỸỳỵỷỹý ế Ế";
        parameter.color = Color.WHITE;
        font = generator.generateFont(parameter);
        generator.dispose();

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

        batch.draw(ninja, 370, 450, 250, 100);

        batch.end();

        for (int i = 0; i < nutchunhat.length; i++){

        renderer.begin(ShapeRenderer.ShapeType.Filled);
        renderer.setColor(0/255f, 0/255f, 0/255f, 1f);
        renderer.rect(325, 349 - i * 80, 350, 69);
        renderer.end();
        }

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

        for (int i = 0; i < nutchunhat.length; i++) {
            float nutX = nutchunhat[i].getX();
            float nutY = nutchunhat[i].getY();
            float nutWidth = nutchunhat[i].getWidth();
            float nutHeight = nutchunhat[i].getHeight();

            // Tính kích thước thật của chữ
            layout.setText(font, tennut[i]);
            // font, tenNut[i]
            float textWidth = layout.width;
            float textHeight = layout.height;

            // Vị trí canh giữa chữ trong nút
            float textX = nutX + (nutWidth - textWidth) / 2;
            float textY = nutY + (nutHeight + textHeight) / 2;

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
