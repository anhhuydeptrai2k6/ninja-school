package com.HUY.ninjagame.He_thong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class HUD {
    private SpriteBatch batch;
    private OrthographicCamera camera;
    private Texture chat;
    private Texture HUD;
    private Texture menu;
    private Texture o_HP;
    private Texture o_MP;
    private Texture nuttron_up;

    public HUD(){
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        HUD = new Texture("anh_nen/HUD.png");
        chat = new Texture("anh_nen/chat.png");
        menu = new Texture("anh_nen/menu.png");
        o_HP = new Texture("anh_nen/o_hp.png");
        o_MP = new Texture("anh_nen/o_mp.png");
        nuttron_up = new Texture("anh_nen/nuttron_up.png");
    }

    public void ve(){
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(HUD, 0, Gdx.graphics.getHeight() - HUD.getHeight() * 2f, HUD.getWidth() * 2f, HUD.getHeight() * 2f);
        batch.draw(menu, 20, 15, menu.getWidth() * 2f, menu.getHeight() * 2f);
        batch.draw(chat, menu.getWidth() * 2f + 50, 15, chat.getWidth() * 2f, chat.getHeight() * 2f);
        for (int i = 0; i<2; i++){
            batch.draw(nuttron_up, Gdx.graphics.getWidth() - o_HP.getWidth() * 2f - o_MP.getWidth() * 2f - 58 + i * nuttron_up.getWidth() * 2f, 5, nuttron_up.getWidth() * 2f, nuttron_up.getHeight() * 2f);
        }
        batch.draw(o_HP, Gdx.graphics.getWidth() - o_HP.getWidth() * 2f - o_MP.getWidth() * 2f - 42, 17, o_HP.getWidth() * 1.7f, o_HP.getHeight() * 1.7f);
        batch.draw(o_MP, Gdx.graphics.getWidth() - o_MP.getWidth() * 2f - 20, 17, o_MP.getWidth() * 1.7f, o_MP.getHeight() * 1.7f);
        batch.end();
    }
}
