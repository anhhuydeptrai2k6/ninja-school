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
            renderer.rect(0, 150, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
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
            for ( int i = 0; i <= (mapW / may.getWidth()) + 3; i++){
                batch.draw(may, a1 + i * 180, 200, 180, 120 );
            }
            for ( int i = 0; i <= (mapW / nui.getWidth()) + 3; i++){
                batch.draw(nui, a2 + i * 204, 160, 204, 100 );
            }
            for ( int i = 0; i <= (mapW / ruong.getWidth()) + 3; i++){
                batch.draw(ruong, a3 + i * 204, 100, 204, 90 );
            }
            for (int i = 0; i <= (mapW / cay.getWidth()) + 3; i++){
                batch.draw(cay, a4 + i *204 , 0, 204, 120);
            }
            batch.end();
        }

        if (I == 2){
            renderer.begin(ShapeRenderer.ShapeType.Filled);
            renderer.setColor(93/255f, 175/255f, 239/255f, 1f);
            renderer.rect(0, 150, 11328 / 2f, 1536 / 2f);
            renderer.end();

            batch.begin();
            for (int i = 0; i <= (mapW / nuiTuyetCao.getWidth()) + 3; i++){
                batch.draw(nuiTuyetCao, i * 130, 330, 130, 140);
            }
            for (int i = 0; i <= (mapW / nhieuNha.getWidth()) + 3; i++){
                batch.draw(nhieuNha, i * 385, 300, 385, 65);
            }
            for (int i = 0; i <= (mapW / buiCayTo.getWidth()) + 3; i++){
                batch.draw(buiCayTo, i * 50, 240, 50, 60);
            }
            for (int i = 0; i <= (mapW / buiCayNho.getWidth()) + 3; i++){
                batch.draw(buiCayNho, i * 50, 120, 50, 120);
            }
            for (int i = 0; i <= (mapW / buiCayNho.getWidth()) + 3; i++){
                batch.draw(buiCayNho, i * 50, 0, 50, 120);
            }
            batch.end();
        }
    }
}
