package com.HUY.ninjagame.NPC.offsetNPC;

import com.HUY.ninjagame.NPC.NPC_Rectangle;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

public class offsetAdminDangHai {

    private int x, y;

    private static Texture dau;
    private static Texture than;
    private static Texture chan;
    private static Texture[] haoQuang = new Texture[4];
    private static Texture focus;

    private static BitmapFont font;
    private static String ten = "Admin Đăng Hải";
    private static GlyphLayout layout;

    private float timeNhun = 0f;
    private float timeAnimation = 0f;

    private float[] dauOffset = {0f, 1f, 0f, -1f, 0f};

    private float[] thanOffset = {0f, 1f, 0f, -1f, 0f};

    private int dauFrame = 0;
    private int haoQuangFrame = 0;

    private boolean flip = false;

    private NPC_Rectangle rectangle;
    private boolean focused = false;

    public static void load() {
        dau = new Texture("nhanvat/nam/cai_trang/hokage/dau_dung_im.png");
        than = new Texture("nhanvat/nam/cai_trang/hokage/than_dung_im.png");
        chan = new Texture("nhanvat/nam/cai_trang/hokage/chan_dung_im.png");
        haoQuang[0] = new Texture("nhanvat/nam/cai_trang/hokage/hao_quang_1.png");
        haoQuang[1] = new Texture("nhanvat/nam/cai_trang/hokage/hao_quang_2.png");
        haoQuang[2] = new Texture("nhanvat/nam/cai_trang/hokage/hao_quang_3.png");
        haoQuang[3] = new Texture("nhanvat/nam/cai_trang/hokage/hao_quang_4.png");
        focus = new Texture("tinhnang/focus.png");

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 14;
        parameter.color = Color.GOLD;
        parameter.borderWidth = 1f;
        parameter.borderColor = Color.BLACK;
        parameter.shadowOffsetX = 2;
        parameter.shadowOffsetY = 2;
        parameter.shadowColor = new Color(0, 0, 0, 0.75f);
        parameter.characters = "Admin Đăng Hải";
        font = generator.generateFont(parameter);
        generator.dispose();

        layout = new GlyphLayout();
    }

    public offsetAdminDangHai(int x, int y) {
        this.x = x;
        this.y = y;
        rectangle = new NPC_Rectangle();
    }

    public void update(float delta){
        timeNhun += delta;
        timeAnimation += delta;

        if(timeNhun >= 0.2f){
            timeNhun = 0;
            dauFrame++;
            if(dauFrame >= dauOffset.length) dauFrame = 0;
        }

        if(timeAnimation >= 0.15f){
            timeAnimation = 0;
            haoQuangFrame++;
            if(haoQuangFrame >= haoQuang.length) haoQuangFrame = 0;
        }

        rectangle.taoRect(x, y);
    }

    public void ve(Batch batch){

        float nhunDau = dauOffset[dauFrame];
        float nhunThan = thanOffset[dauFrame];

        layout.setText(font, ten);
        float textX = x + 18f - layout.width / 2f;
        float textY = y + ((focused) ? 110f : 100f);

        batch.draw(haoQuang[haoQuangFrame], x - 20f + ((flip) ? 80f : 0f), y + 10f, (flip) ? -haoQuang[haoQuangFrame].getWidth() / 1.8f : haoQuang[haoQuangFrame].getWidth() / 1.8f, haoQuang[haoQuangFrame].getHeight() / 1.8f);
        font.draw(batch, ten, textX, textY);
        if (focused) {
            batch.draw(focus, x + 20f, y + 80f, focus.getWidth() / 2f, focus.getHeight() / 2f);
        }
        float chanW = chan.getWidth() / 2f;
        float chanH = chan.getHeight() / 2f;
        float thanW = than.getWidth() / 2f;
        float thanH = than.getHeight() / 2f;
        float dauW = dau.getWidth() / 2f;
        float dauH = dau.getHeight() / 2f;

        if (flip) {
            // Vẽ flip ngang: dịch x sang phải thêm width, rồi dùng width âm
            batch.draw(chan,x + 8f + chanW, y, -chanW, chanH);
            batch.draw(than,x + thanW,y + 6f + nhunThan, -thanW, thanH);
            batch.draw(dau, x - 8f + dauW, y + 24f + nhunDau, -dauW, dauH);
        } else {
            batch.draw(chan,x + 8f, y, chanW, chanH);
            batch.draw(than, x,y + 6f + nhunThan,  thanW, thanH);
            batch.draw(dau, x - 3f, y + 24f + nhunDau, dauW, dauH);
        }
    }

    public void setFlip(boolean flip) {
        this.flip = flip;
    }

    public NPC_Rectangle getRectangle() {
        return rectangle;
    }

    public void setFocused(boolean focused) {
        this.focused = focused;
    }

    public boolean isFocused() {
        return focused;
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public boolean isFlip() {
        return flip;
    }
}
