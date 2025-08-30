package com.HUY.ninjagame.ManHinhTrong;

import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.He_thong.Matdat;
import com.HUY.ninjagame.He_thong.QuanLyCamera;
import com.HUY.ninjagame.He_thong.Thaotac;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.HUY.ninjagame.NhanVatNam.nhanvatdichuyen;
import com.HUY.ninjagame.*;

import java.util.ArrayList;

public class Tone implements Screen {

    final MainGame game;
    float mapdai = 5662;
    float mapcao = 2880;
    Texture langTone, caytre;

    QuanLyCamera quanLyCamera;
    SpriteBatch batch;

    nhanvatdichuyen admingame;

    ArrayList<Matdat> dsNen;

    public Tone(MainGame game){
        this.game = game;
    }


    @Override
    public void show() {
        batch = new SpriteBatch();

        langTone = new Texture("map/langtone/langTone_1.png");
        caytre = new Texture("map/langtone/langTone_2.png");

        admingame = new nhanvatdichuyen();

        admingame.setToadonhanvat(100, 300);

        Gdx.input.setInputProcessor(new Thaotac(admingame));

        admingame.setGioiHanMap(mapdai);

        quanLyCamera = new QuanLyCamera(admingame);

        dsNen = new ArrayList<>();
        dsNen.add(new Matdat(0, 500, 300));
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0f,0f,0f,1f);

        quanLyCamera.set_MapW_MapH(mapdai,mapcao);
        quanLyCamera.setViTriCamera();

        quanLyCamera.setGioiHanCamera();
        quanLyCamera.camera.update();
        batch.setProjectionMatrix(quanLyCamera.camera.combined);

        batch.begin();
        batch.draw(langTone,0, 0, mapdai, mapcao);
        admingame.ve(batch, dsNen);
        batch.draw(caytre, 0, 0, mapdai, mapcao);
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
