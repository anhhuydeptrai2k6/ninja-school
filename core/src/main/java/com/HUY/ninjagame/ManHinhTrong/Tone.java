package com.HUY.ninjagame.ManHinhTrong;

import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.He_thong.Thaotac;
import com.HUY.ninjagame.NhanVatNam.ADMIN;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.HUY.ninjagame.NhanVatNam.nhanvatdichuyen;
import java.util.zip.Adler32;

public class Tone implements Screen {

    final MainGame game;

    ShapeRenderer renderer;
    SpriteBatch batch;
    OrthographicCamera camera;

    nhanvatdichuyen admingame;

    public Tone(MainGame game){
        this.game = game;
    }


    @Override
    public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        renderer = new ShapeRenderer();

        admingame = new nhanvatdichuyen("nhanvat/nam/daunam/tocnhimdungim.png", "nhanvat/nam/set0x/than/than0xdungim.png", "nhanvat/nam/set0x/chan/chan0xdungim.png");

        admingame.setToadonhanvat(100, 150);

        Gdx.input.setInputProcessor(new Thaotac(admingame));
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0f,0f,0f,1f);
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        renderer.setProjectionMatrix(camera.combined);

        renderer.begin(ShapeRenderer.ShapeType.Filled);
        renderer.setColor(0/255f, 0/255f, 0/255f, 1f);
        renderer.rect(0, 150, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        renderer.end();

        renderer.begin(ShapeRenderer.ShapeType.Filled);
        renderer.setColor(255/255f, 255/255f, 255/255f, 1f);
        renderer.rect(0, 0, Gdx.graphics.getWidth(), 150);
        renderer.end();

        batch.begin();
        admingame.ve(batch);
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
