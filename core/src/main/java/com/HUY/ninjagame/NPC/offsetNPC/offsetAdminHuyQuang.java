package com.HUY.ninjagame.NPC.offsetNPC;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

public class offsetAdminHuyQuang {

    private int x, y;

    private static Texture[] dau = new Texture[3];
    private static Texture than;
    private static Texture chan;
    private static Texture[] haoQuang = new Texture[4];
    private static Texture[] danhHieu = new Texture[4];

    private static BitmapFont font;
    private static String ten = "Admin Huy Quang";
    private static GlyphLayout layout;

    private int dauFrame = 0;
    private float timeNhun = 0f;

    private float[] dauOffset = {0f, 1f, 0f, -1f, 0f};

    private float[] thanOffset = {0f, 1f, 0f, -1f, 0f};

    private int dauAnimFrame = 0;
    private float timeDauAnim = 0f;

    private int haoQuangFrame = 0;
    private int danhHieuFrame = 0;

    public static void load() {
        dau[0] = new Texture("nhanvat/nam/cai_trang/naruto_lucdao/dau_dung_im_1.png");
        dau[1] = new Texture("nhanvat/nam/cai_trang/naruto_lucdao/dau_dung_im_2.png");
        dau[2] = new Texture("nhanvat/nam/cai_trang/naruto_lucdao/dau_dung_im_3.png");
        than = new Texture("nhanvat/nam/cai_trang/naruto_lucdao/than_dung_im.png");
        chan = new Texture("nhanvat/nam/cai_trang/naruto_lucdao/chan_dung_im.png");
        haoQuang[0] = new Texture("nhanvat/nam/cai_trang/naruto_lucdao/hao_quang_1.png");
        haoQuang[1] = new Texture("nhanvat/nam/cai_trang/naruto_lucdao/hao_quang_2.png");
        haoQuang[2] = new Texture("nhanvat/nam/cai_trang/naruto_lucdao/hao_quang_3.png");
        haoQuang[3] = new Texture("nhanvat/nam/cai_trang/naruto_lucdao/hao_quang_4.png");
        danhHieu[0] = new Texture("danh_hieu/de_nhat_1.png");
        danhHieu[1] = new Texture("danh_hieu/de_nhat_2.png");
        danhHieu[2] = new Texture("danh_hieu/de_nhat_3.png");
        danhHieu[3] = new Texture("danh_hieu/de_nhat_4.png");

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 15;
        parameter.color = Color.GOLD;
        parameter.characters = "Admin Huy Quang";
        font = generator.generateFont(parameter);
        generator.dispose();

        layout = new GlyphLayout();
    }

    public offsetAdminHuyQuang(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update(float delta){
        timeNhun += delta;

        if(timeNhun >= 0.2f){
            timeNhun = 0;
            dauFrame++;

            if(dauFrame >= dauOffset.length)
                dauFrame = 0;
        }

        timeDauAnim += delta;
        if(timeDauAnim >= 0.15f){
            timeDauAnim = 0;
            dauAnimFrame++;
            haoQuangFrame++;
            danhHieuFrame++;

            if(dauAnimFrame >= dau.length) dauAnimFrame = 0;
            if(haoQuangFrame >= haoQuang.length) haoQuangFrame = 0;
            if(danhHieuFrame >= danhHieu.length) danhHieuFrame = 0;
        }
    }

    public void ve(Batch batch){

        float nhunDau = dauOffset[dauFrame];
        float nhunThan = thanOffset[dauFrame];

        layout.setText(font, ten);
        float textX = x + 16f - layout.width / 2f;
        float textY = y + 110f;

        batch.draw(haoQuang[haoQuangFrame], x - 25f, y, haoQuang[haoQuangFrame].getWidth() / 2f, haoQuang[haoQuangFrame].getHeight() / 2f);
        batch.draw(danhHieu[danhHieuFrame], x - 55f, y + 100f, danhHieu[danhHieuFrame].getWidth() / 2.5f, danhHieu[danhHieuFrame].getHeight() / 2.5f);
        font.draw(batch, ten, textX, textY);
        batch.draw(chan, x + 8f, y);
        batch.draw(than, x, y + 4f + nhunThan);
        batch.draw(dau[dauAnimFrame], x + 5f, y + 26f + nhunDau);
    }
}
