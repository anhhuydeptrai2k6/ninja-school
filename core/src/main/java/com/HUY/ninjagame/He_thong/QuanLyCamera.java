package com.HUY.ninjagame.He_thong;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;

public class QuanLyCamera {
    private OrthographicCamera camera;
    private float camW, camH;
    private float mapW, mapH;

    public QuanLyCamera(float camW, float camH, float mapW, float mapH){
        this.camW = camW;
        this.camH = camH;
        this.mapW = mapW;
        this.mapH = mapH;

        camera = new OrthographicCamera();
        camera.setToOrtho(false, camW, camH);
    }

    public void follow(float x, float y){
        float camX = x;
        float camY = y;

        camX = MathUtils.clamp(camX, camW/2f, mapW - camW/2f);
        camY = MathUtils.clamp(camY, camH/2f, mapH - camH/2f);

        if (camW >= mapW) camX = camW/2f;
        if (camH >= mapH) camY = camH/2f;

        camera.position.x += (camX - camera.position.x) * 0.1f;
        camera.position.y += (camY - camera.position.y) * 0.1f;

        camera.update();
    }

    public OrthographicCamera getCamera(){
        return camera;
    }
}
