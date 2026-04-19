package com.HUY.ninjagame.Chon_Nhan_Vat;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.He_thong.Loading_Screen;
import com.HUY.ninjagame.Item.Item;
import com.HUY.ninjagame.Item.Item_Test;
import com.HUY.ninjagame.ManHinhTrong.Tone;
import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.ManHinhTrong.Vach_Ichidai;
import com.HUY.ninjagame.Man_Hinh_Ngoai.ManHinhChinh;
import com.HUY.ninjagame.Xu_Ly_Map.BackGround;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Di_Chuyen;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.Tao_Nhan_Vat;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;

public class ChonNhanVat implements Screen {
    private final MainGame game;

    private SpriteBatch batch;
    private OrthographicCamera camera;
    private BackGround backGround;

    private Texture chonnhanvatthuong;
    private Texture chonnhanvatsang;
    private Rectangle[] chonnhanvat;
    private int nhanvatchon = 0;

    private BitmapFont fontten, fontLevel, thoat;
    private String tenAD = "admin";
    private GlyphLayout layout;
    private int level = DuLieuHeThong.getUserTraVe().level;

    private Rectangle nutthoat;
    private Texture nutthoatthuong;
    private Texture nutthoatsang;
    private int chonnutthoat = -1;
    private String tenthoat = "Thoát";
    private boolean nhanthoat = false;

    private Tao_Nhan_Vat nhanVat;
    private Di_Chuyen diChuyen;

    public ChonNhanVat(MainGame game){
        this.game = game;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        backGround = new BackGround();

        diChuyen = new Di_Chuyen();
        nhanVat = new Tao_Nhan_Vat(diChuyen);

        String aoId = DuLieuHeThong.getDuLieuNguoiChoi().getAoId();
        if (aoId != null) {
            Item ao = Item_Test.getItem(aoId);
            if (ao != null) nhanVat.macItem(ao);
        }

        String quanId = DuLieuHeThong.getDuLieuNguoiChoi().getQuanId();
        if (quanId != null) {
            Item quan = Item_Test.getItem(quanId);
            if (quan != null) nhanVat.macItem(quan);
        }

        chonnhanvatthuong = new Texture("anh_nen/chonnhanvat_up.png");
        chonnhanvatsang = new Texture("anh_nen/chonnhanvat_down.png");
        chonnhanvat = new Rectangle[3];
        for (int i = 0; i<chonnhanvat.length; i++){
            chonnhanvat[i] = new Rectangle(240 + i * 200, 210, 155, 235);
        }

        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 21;
        parameter.color = Color.GOLD;
        fontten = generator.generateFont(parameter);

        parameter.size = 18;
        parameter.color = Color.WHITE;
        parameter.characters = "Level : 0123456789";
        fontLevel = generator.generateFont(parameter);

        parameter.size = 18;
        parameter.color = Color.ORANGE;
        parameter.characters = "T h o á t";
        thoat = generator.generateFont(parameter);
        generator.dispose();

        nutthoatthuong = new Texture("anh_nen/nutnho_up.png");
        nutthoatsang = new Texture("anh_nen/nutnho_down.png");

        nutthoat = new Rectangle(670, 40, 70 * 1.75f, 22 * 1.75f);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0f,0f,0f,1f);
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        backGround.veBackground(batch, camera, 1, delta, Gdx.graphics.getWidth());

        if (Gdx.input.justTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            for (int i = 0; i< chonnhanvat.length; i++){
                if (chonnhanvat[i].contains(mouseX, mouseY)){
                    nhanvatchon = i;
                    if (i == 0) {
                        if (DuLieuHeThong.getUserTraVe().mapId.equals("Tone")) game.setScreen(new Loading_Screen(game, new Tone(game, true)));
                        if (DuLieuHeThong.getUserTraVe().mapId.equals("Vach_Ichidai")) game.setScreen(new Loading_Screen(game, new Vach_Ichidai(game, true)));
                    }
                    if (i == 1){
                        game.setScreen(new com.HUY.ninjagame.Chon_Nhan_Vat.Tao_Nhan_Vat(game));
                    }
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
            if (i == 0 && nhanVat != null){

                float centerX = chonnhanvat[i].x + chonnhanvat[i].width / 2f;
                float centerY = chonnhanvat[i].y + chonnhanvat[i].height / 2f;

                nhanVat.vePreview(batch, centerX, centerY, 1f);

                layout.setText(fontten, tenAD);
                float textX = chonnhanvat[i].x + (chonnhanvat[i].width - layout.width) / 2;
                float textY = chonnhanvat[i].y + (chonnhanvat[i].height + layout.height) / 2 - 35;
                fontten.draw(batch, layout, textX, textY);

                layout.setText(fontLevel, "Level: " + level);
                float levelX = chonnhanvat[i].x + (chonnhanvat[i].width - layout.width) / 2;
                float levelY = chonnhanvat[i].y + (chonnhanvat[i].height + layout.height) / 2 - 60;
                fontLevel.draw(batch, layout, levelX, levelY);
            }
        }
        batch.end();

        if (Gdx.input.justTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (nutthoat.contains(mouseX, mouseY)){
                chonnutthoat = 0;
            } else chonnutthoat = -1;
        }
        if (Gdx.input.justTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
            if (nutthoat.contains(mouseX, mouseY)){
                nhanthoat = true;
            }
        }
        if (nhanthoat && !Gdx.input.isTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
            if (nutthoat.contains(mouseX, mouseY)){
                game.setScreen(new ManHinhChinh(game));
            }else chonnutthoat = -1;
            nhanthoat = false;
        }

        batch.begin();
        if (chonnutthoat == 0){
            batch.draw(nutthoatsang, nutthoat.x, nutthoat.y, nutthoat.width, nutthoat.height);
        }else {
            batch.draw(nutthoatthuong, nutthoat.x, nutthoat.y, nutthoat.width, nutthoat.height);
        }

        layout.setText(thoat, tenthoat);
        float textX = nutthoat.x + (nutthoat.width - layout.width) / 2;
        float textY = nutthoat.y + (nutthoat.height + layout.height) / 2 - 3;
        thoat.draw(batch, layout, textX, textY);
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
