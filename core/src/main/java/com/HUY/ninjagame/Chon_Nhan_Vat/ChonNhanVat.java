package com.HUY.ninjagame.Chon_Nhan_Vat;

import com.HUY.ninjagame.He_thong.MainGame;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;

public class ChonNhanVat implements Screen {
    final MainGame game;

    SpriteBatch batch;
    OrthographicCamera camera;
    float a1 = 0, a2 = 0, a3 = 0, a4 = 0;
    Texture may, nui, ruong, cay;
    ShapeRenderer renderer;

    Texture chonnhanvatthuong;
    Texture chonnhanvatsang;
    Rectangle[] chonnhanvat;
    int nhanvatchon = -1;

    public ChonNhanVat(MainGame game){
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
        renderer = new ShapeRenderer();

        chonnhanvatthuong = new Texture("anh_nen/chonnhanvat_up.png");
        chonnhanvatsang = new Texture("anh_nen/chonnhanvat_down.png");
        chonnhanvat = new Rectangle[3];
        for (int i = 0; i<chonnhanvat.length; i++){
            chonnhanvat[i] = new Rectangle(240 + i * 200, 210, 155, 235);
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
        batch.end();

        if (Gdx.input.justTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            for (int i = 0; i< chonnhanvat.length; i++){
                if (chonnhanvat[i].contains(mouseX, mouseY)){
                    nhanvatchon = i;
                    break;
                }else nhanvatchon = -1;
            }
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)){
            if (nhanvatchon < chonnhanvat.length - 1){
                nhanvatchon++;
            }else nhanvatchon = 0;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)){
            if (nhanvatchon > 0){
                nhanvatchon--;
            }else nhanvatchon = chonnhanvat.length - 1;
        }
        batch.begin();
        for (int i = 0;i<chonnhanvat.length; i++){
            if (nhanvatchon == i){
                batch.draw(chonnhanvatsang, chonnhanvat[i].x, chonnhanvat[i].y, chonnhanvat[i].width, chonnhanvat[i].height);
            }else {
                batch.draw(chonnhanvatthuong, chonnhanvat[i].x, chonnhanvat[i].y, chonnhanvat[i].width, chonnhanvat[i].height);
            }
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
