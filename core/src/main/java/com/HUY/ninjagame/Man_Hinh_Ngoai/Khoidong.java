package com.HUY.ninjagame.Man_Hinh_Ngoai;

import com.HUY.ninjagame.He_thong.MainGame;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

public class Khoidong implements Screen {
    private SpriteBatch batch;
    private Texture khoidong;
    private OrthographicCamera camera;
    private float time;
    private final MainGame game;

   public Khoidong(MainGame game){
       this.game = game;
   }

    @Override
    public void show() {

        batch = new SpriteBatch();
        khoidong = new Texture("anh_nen/khoi dong.png");
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        time = 0f;

    }

    @Override
    public void render(float delta) {

        time += delta;

        ScreenUtils.clear(0f, 0f, 0f, 1f);
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(khoidong, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.end();

        if (time >= 2f){
            game.setScreen(new ManHinhChinh(game));
        }
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void dispose() {

    }
}
