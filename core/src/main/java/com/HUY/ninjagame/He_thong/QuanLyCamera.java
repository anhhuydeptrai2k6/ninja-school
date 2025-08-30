package com.HUY.ninjagame.He_thong;
import com.HUY.ninjagame.NhanVatNam.*;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;

public class QuanLyCamera {
    private nhanvatdichuyen nhanVat;
    public OrthographicCamera camera;
    private float mapWidth;
    private float mapHeight;
    public QuanLyCamera(nhanvatdichuyen nhanVat) {
        this.nhanVat = nhanVat;
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    public void setViTriCamera() {
        camera.position.set(nhanVat.getX(), nhanVat.getY(), 0);
    }
    public float getCameradai() {
        return camera.viewportWidth;
    }
    public float getCameracao() {
        return camera.viewportHeight;
    }
    public void setGioiHanCamera() {
        float camX = Math.min(Math.max(getCameradai()/ 2,nhanVat.getX()), mapWidth - getCameradai() / 2);
        float camY = Math.min(Math.max(getCameracao() / 2, nhanVat.getY()), mapHeight - getCameracao() / 2);
        camera.position.set(camX, camY, 0);
    }
    public void set_MapW_MapH(float w, float h) {
        this.mapWidth = w;
        this.mapHeight = h;
    }
}
