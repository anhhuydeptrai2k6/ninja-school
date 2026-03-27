package com.HUY.ninjagame.Xu_Ly_Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class BackGround {
    private float a1 = 0, a2 = 0, a3 = 0, a4 = 0;
    private Texture may, nui, ruong, cay;
    private Texture buiCayTo, buiCayNho, nhieuNha, nuiTuyetCao;
    private ShapeRenderer renderer;

    public BackGround(){
        may = new Texture("background/may.png");
        nui = new Texture("background/nui.png");
        ruong = new Texture("background/ruong.png");
        cay = new Texture("background/cay.png");

        buiCayTo = new Texture("background/buicayto.png");
        buiCayNho = new Texture("background/buicaynho.png");
        nhieuNha = new Texture("background/nhieunha.png");
        nuiTuyetCao = new Texture("background/nuituyetcao.png");

        renderer = new ShapeRenderer();
    }

    public void veBackground(Batch batch, Camera camera, int I, float delta, float mapW){
        renderer.setProjectionMatrix(camera.combined);
        if (I == 1){
            renderer.begin(ShapeRenderer.ShapeType.Filled);
            renderer.setColor(0/255f, 200/255f, 240/255f, 1f);
            float rectX = camera.position.x - Gdx.graphics.getWidth() / 2f;
            float rectY = camera.position.y - Gdx.graphics.getHeight() / 2f + 150;
            renderer.rect(rectX, rectY, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
            renderer.end();

            a1 -= 10 * delta;
            a2 -= 20 * delta;
            a3 -= 40 * delta;
            a4 -= 60 * delta;

            if (a1 <= -180) a1 += 180;
            if (a2 <= -204) a2 += 204;
            if (a3 <= -204) a3 += 204;
            if (a4 <= -204) a4 += 204;

            batch.begin();
            // Vẽ may
            float left = camera.position.x - Gdx.graphics.getWidth() / 2f;
            float right = camera.position.x + Gdx.graphics.getWidth() / 2f;
            float tileWidth = 180;
            float startX = left - ((left - a1) % tileWidth);
            if (startX > left) startX -= tileWidth;
            float worldY = camera.position.y + (200 - Gdx.graphics.getHeight() / 2f);
            for (float x = startX; x < right; x += tileWidth) {
                batch.draw(may, x, worldY, tileWidth, 120);
            }
            // Vẽ nui
            tileWidth = 204;
            startX = left - ((left - a2) % tileWidth);
            if (startX > left) startX -= tileWidth;
            worldY = camera.position.y + (160 - Gdx.graphics.getHeight() / 2f);
            for (float x = startX; x < right; x += tileWidth) {
                batch.draw(nui, x, worldY, tileWidth, 100);
            }
            // Vẽ ruong
            tileWidth = 204;
            startX = left - ((left - a3) % tileWidth);
            if (startX > left) startX -= tileWidth;
            worldY = camera.position.y + (100 - Gdx.graphics.getHeight() / 2f);
            for (float x = startX; x < right; x += tileWidth) {
                batch.draw(ruong, x, worldY, tileWidth, 90);
            }
            // Vẽ cay
            tileWidth = 204;
            startX = left - ((left - a4) % tileWidth);
            if (startX > left) startX -= tileWidth;
            worldY = camera.position.y + (0 - Gdx.graphics.getHeight() / 2f);
            for (float x = startX; x < right; x += tileWidth) {
                batch.draw(cay, x, worldY, tileWidth, 120);
            }
            batch.end();
        }

        if (I == 2){
            renderer.begin(ShapeRenderer.ShapeType.Filled);
            renderer.setColor(93/255f, 175/255f, 239/255f, 1f);
            float rectX = camera.position.x - Gdx.graphics.getWidth() / 2f;
            float rectY = camera.position.y - Gdx.graphics.getHeight() / 2f + 150;
            renderer.rect(rectX, rectY, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
            renderer.end();

            batch.begin();
            float left = camera.position.x - Gdx.graphics.getWidth() / 2f;
            float right = camera.position.x + Gdx.graphics.getWidth() / 2f;
            // nuiTuyetCao
            float tileWidth = 130;
            float startX = left - (left % tileWidth);
            float worldY = camera.position.y + (330 - Gdx.graphics.getHeight() / 2f);
            for (float x = startX; x < right; x += tileWidth) {
                batch.draw(nuiTuyetCao, x, worldY, tileWidth, 140);
            }
            // nhieuNha
            tileWidth = 385;
            startX = left - (left % tileWidth);
            worldY = camera.position.y + (300 - Gdx.graphics.getHeight() / 2f);
            for (float x = startX; x < right; x += tileWidth) {
                batch.draw(nhieuNha, x, worldY, tileWidth, 65);
            }
            // buiCayTo
            tileWidth = 50;
            startX = left - (left % tileWidth);
            worldY = camera.position.y + (240 - Gdx.graphics.getHeight() / 2f);
            for (float x = startX; x < right; x += tileWidth) {
                batch.draw(buiCayTo, x, worldY, tileWidth, 60);
            }
            // buiCayNho (2 hàng)
            tileWidth = 50;
            startX = left - (left % tileWidth);
            worldY = camera.position.y + (120 - Gdx.graphics.getHeight() / 2f);
            for (float x = startX; x < right; x += tileWidth) {
                batch.draw(buiCayNho, x, worldY, tileWidth, 120);
            }
            worldY = camera.position.y + (0 - Gdx.graphics.getHeight() / 2f);
            for (float x = startX; x < right; x += tileWidth) {
                batch.draw(buiCayNho, x, worldY, tileWidth, 120);
            }
            batch.end();
        }
    }
}
