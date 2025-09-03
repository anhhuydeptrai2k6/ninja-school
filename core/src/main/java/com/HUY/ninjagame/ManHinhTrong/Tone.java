package com.HUY.ninjagame.ManHinhTrong;

import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.He_thong.QuanLyCamera;
import com.HUY.ninjagame.He_thong.Thaotac;
import com.HUY.ninjagame.He_thong.VatCan;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.HUY.ninjagame.NhanVatNam.nhanvatdichuyen;

import java.util.ArrayList;

public class Tone implements Screen {

    final MainGame game;
    float mapdai = 5662;
    float mapcao = 2880;
    Texture langTone, caytre;

    QuanLyCamera quanLyCamera;
    SpriteBatch batch;

    nhanvatdichuyen admingame;

    ArrayList<VatCan> dsVatCan;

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
        quanLyCamera.set_MapW_MapH(mapdai,mapcao);

        dsVatCan = new ArrayList<>();
        dsVatCan.add(new VatCan(0, 46 * 6, 46 * 2, 46));
        dsVatCan.add(new VatCan(300, 50, 50, 300));
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0f,0f,0f,1f);

        quanLyCamera.setViTriCamera();

        quanLyCamera.setGioiHanCamera();
        quanLyCamera.camera.update();
        batch.setProjectionMatrix(quanLyCamera.camera.combined);

        batch.begin();
        batch.draw(langTone,0, 0, mapdai, mapcao);
        admingame.ve(batch, dsVatCan);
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
