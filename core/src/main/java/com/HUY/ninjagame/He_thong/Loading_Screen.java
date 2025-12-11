package com.HUY.ninjagame.He_thong;

import com.HUY.ninjagame.ManHinhTrong.Tone;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

public class Loading_Screen implements Screen {
    private final MainGame game;
    private SpriteBatch batch;
    private Texture test;

    public Loading_Screen(MainGame game){
        this.game = game;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        test = new Texture("anh_nen/nutnho_up.png");

        game.assetManager.load("map/langtone/tone_Dat_Cung.png", Texture.class);
        game.assetManager.load("map/langtone/tone_One_Way.png", Texture.class);
        game.assetManager.load("map/langtone/tone_Background_SauNV.png", Texture.class);
        game.assetManager.load("map/langtone/tone_Background_TruocNV.png", Texture.class);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);

        if(game.assetManager.update()){
            game.setScreen(new Tone(game));
            dispose();
            return;
        }
        batch.begin();
        batch.draw(test, 100, 100);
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
