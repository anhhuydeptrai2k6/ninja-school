package com.HUY.ninjagame.He_thong;

import com.HUY.ninjagame.ManHinhTrong.Tone;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.utils.ScreenUtils;

public class Loading_Screen implements Screen {
    private final MainGame game;
    private SpriteBatch batch;
    private Texture[] loadingScreen = new Texture[7];
    private int frame = 0;
    private float timeDoiFrame = 0;
    private int tang = 1;
    private BitmapFont fornDangTai;
    private GlyphLayout layout;
    private String dangTai = "Đang tải ...";
    private Screen screenSauLoading;

    public Loading_Screen(MainGame game, Screen screenSauLoading){
        this.game = game;
        this.screenSauLoading = screenSauLoading;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        loadingScreen[0] = new Texture("loading_screen/loading1.png");
        loadingScreen[1] = new Texture("loading_screen/loading2.png");
        loadingScreen[2] = new Texture("loading_screen/loading3.png");
        loadingScreen[3] = new Texture("loading_screen/loading4.png");
        loadingScreen[4] = new Texture("loading_screen/loading5.png");
        loadingScreen[5] = new Texture("loading_screen/loading6.png");
        loadingScreen[6] = new Texture("loading_screen/loading7.png");

        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 18;
        parameter.color = Color.WHITE;
        parameter.characters = "Đ a n g t ả i .";
        fornDangTai = generator.generateFont(parameter);

        game.assetManager.load("map/langtone/tone_Dat_Cung.png", Texture.class);
        game.assetManager.load("map/langtone/tone_One_Way.png", Texture.class);
        game.assetManager.load("map/langtone/tone_Background_SauNV.png", Texture.class);
        game.assetManager.load("map/langtone/tone_Background_TruocNV.png", Texture.class);

        game.assetManager.load("map/vach_ichidai/vach_ichidai_Dat_Cung.png", Texture.class);
        game.assetManager.load("map/vach_ichidai/vach_ichidai_One_Way.png", Texture.class);
        game.assetManager.load("map/vach_ichidai/vach_ichidai.png", Texture.class);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);

        timeDoiFrame += delta;
        if(timeDoiFrame > 0.05f){
            frame += tang;
            timeDoiFrame = 0;
            if (frame == 6) tang = -1;
            if (frame == 0) tang = 1;
        }

        if(game.assetManager.update()){
            game.setScreen(screenSauLoading);
            dispose();
            return;
        }
        batch.begin();
        batch.draw(loadingScreen[frame], Gdx.graphics.getWidth() / 2f - 40, Gdx.graphics.getHeight() / 2f, 60, 56);
        layout.setText(fornDangTai, dangTai);
        fornDangTai.draw(batch, dangTai,Gdx.graphics.getWidth() / 2f - 50, Gdx.graphics.getHeight() / 2f - 30);
        batch.end();
    }

    @Override
    public void resume() {}

    @Override
    public void resize(int i, int i1) {}

    @Override
    public void pause() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {}
}
