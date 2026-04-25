package com.HUY.ninjagame.NPC.offsetNPC;

import com.HUY.ninjagame.NPC.NPC_Rectangle;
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
    private static Texture[] haoQuang = new Texture[5];
    private static Texture focus;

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

    private boolean flip = false;

    private NPC_Rectangle rectangle;
    private boolean focused = false;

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
        haoQuang[4] = new Texture("nhanvat/nam/cai_trang/naruto_lucdao/hao_quang_5.png");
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
        parameter.characters = "Admin Huy Quang";
        font = generator.generateFont(parameter);
        generator.dispose();

        layout = new GlyphLayout();
    }

    public offsetAdminHuyQuang(int x, int y) {
        this.x = x;
        this.y = y;
        rectangle = new NPC_Rectangle();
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

            if(dauAnimFrame >= dau.length) dauAnimFrame = 0;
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

        batch.draw(haoQuang[haoQuangFrame], x - 6f + ((flip) ? haoQuang[haoQuangFrame].getWidth() : 0f), y, (flip) ? -haoQuang[haoQuangFrame].getWidth() : haoQuang[haoQuangFrame].getWidth(), haoQuang[haoQuangFrame].getHeight());
        font.draw(batch, ten, textX, textY);
        if (focused) {
            batch.draw(focus, x + 20f, y + 80f, focus.getWidth() / 2f, focus.getHeight() / 2f);
        }
        float chanW = chan.getWidth();
        float chanH = chan.getHeight();
        float thanW = than.getWidth();
        float thanH = than.getHeight();
        float dauW = dau[dauAnimFrame].getWidth();
        float dauH = dau[dauAnimFrame].getHeight();

        if (flip) {
            // Vẽ flip ngang: dịch x sang phải thêm width, rồi dùng width âm
            batch.draw(chan,x + 8f + chanW, y, -chanW, chanH);
            batch.draw(than,x + thanW,y + 4f + nhunThan, -thanW, thanH);
            batch.draw(dau[dauAnimFrame], x + 1f + dauW, y + 26f + nhunDau, -dauW, dauH);
        } else {
            batch.draw(chan,x + 8f, y, chanW, chanH);
            batch.draw(than, x,y + 4f + nhunThan,  thanW, thanH);
            batch.draw(dau[dauAnimFrame],x + 5f, y + 26f + nhunDau, dauW, dauH);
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
}
