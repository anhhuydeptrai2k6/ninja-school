package com.HUY.ninjagame.Man_Hinh_Ngoai;

import com.HUY.ninjagame.Chon_Nhan_Vat.ChonNhanVat;
import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.He_thong.Toast;
import com.HUY.ninjagame.Xu_Ly_Map.BackGround;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.math.Rectangle;


public class ManHinhChinh implements Screen  {


    private final MainGame game;

    private SpriteBatch batch;
    private OrthographicCamera camera;
    private Texture ninja;
    private BackGround backGround;

    private Texture nutdangnhapthuong, nutdangnhapsang;
    private Rectangle[] nutdangnhap;
    private int nutduocchon = -1;

    private BitmapFont font, chumaychu;
    private GlyphLayout layout;
    private String[] chutrennut = new String[4];

    private Texture omaychuthuong, omaychusang;
    private Rectangle[] maychu;
    private int chonmaychu = -1;
    private String[] tenmaychu = {"Daisho", "Tekkan", "Fukiya", "Sensha", "Sanzu", "Tone", "Bokken", "Shuriken", "Tessen", "Kunai", "Katana"};

    private boolean hiendanhsach = false;
    private boolean hienmaychu = false;
    private float time;
    private int somaychu;
    private float[] ymaychu;

    private boolean dangkeo = false;
    private float Xbandau = 0;
    private float offsetX = 0;
    private float offsettargetX = 0;

    private boolean vuakeo = false;

    private Toast toast;
    private boolean bamChoiTiep = false;
    private boolean bamChoiMoi = false;


    public ManHinhChinh (MainGame game){
        this.game = game;
    }


    @Override
    public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        toast = new Toast("", false);

        backGround = new BackGround();

        ninja = new Texture("anh_nen/logoninja.png");

        layout = new GlyphLayout();
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 20;
        parameter.color = Color.WHITE;
        parameter.characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
            + "abcdefghijklmnopqrstuvwxyz"
            + "0123456789"
            + "àáạảãâầấậẩẫăằắặẳẵ"
            + "èéẹẻẽêềếệểễ"
            + "ìíịỉĩ"
            + "òóọỏõôồốộổỗơờớợởỡ"
            + "ùúụủũưừứựửữ"
            + "ỳýỵỷỹ"
            + "đĐ"
            + " !@#$%^&*()-_=+[]{};:'\",.<>?/\\|`~";
        font = generator.generateFont(parameter);

        parameter.size = 18;
        parameter.color = Color.GOLD;
        chumaychu = generator.generateFont(parameter);
        generator.dispose();

        nutdangnhapthuong = new Texture("anh_nen/nutdangnhap_up.png");
        nutdangnhapsang = new Texture("anh_nen/nutdangnhap_down.png");

        nutdangnhap = new Rectangle[4];
        float nutWidth = 616 / 2f * 1.05f;
        float nutHeight = 134 / 2f * 1.05f;
        float nutX = 350f;
        float nutY = 320f;
        for (int i = 0; i < nutdangnhap.length; i++){
            nutdangnhap[i] = new Rectangle(nutX, nutY - i * 70f, nutWidth, nutHeight);
        }

        omaychuthuong = new Texture("anh_nen/nutvuong_up.png");
        omaychusang = new Texture("anh_nen/nutvuong_down.png");

        maychu = new Rectangle[11];
        ymaychu = new float[11];
        for (int i = 0; i < maychu.length; i++){
            maychu[i] = new Rectangle(0 + i * 115f, 0, 110, 110);
            ymaychu[i] = -100;
        }
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0f,0f,0f,1f);
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        backGround.veBackground(batch, camera, 1, delta, Gdx.graphics.getWidth());

        if (DuLieuHeThong.getLoginTraVe() != null){
            chutrennut[0] = "Chơi tiếp: " + DuLieuHeThong.getLoginTraVe().username;
        } else {
            chutrennut[0] = "Chơi tiếp";
        }

        chutrennut[1] = "Chơi mới";
        chutrennut[2] = "Đổi tài khoản";
        chutrennut[3] = "Máy Chủ : ";

        batch.begin();

        batch.draw(ninja, 380, 380, 280, 150);

        for (int i = 0; i < nutdangnhap.length; i++){
            if (i == nutduocchon){
                batch.draw(nutdangnhapsang, nutdangnhap[i].x, nutdangnhap[i].y, nutdangnhap[i].width, nutdangnhap[i].height);
            } else {
                batch.draw(nutdangnhapthuong, nutdangnhap[i].x, nutdangnhap[i].y, nutdangnhap[i].width, nutdangnhap[i].height);
            }

            layout.setText(font, chutrennut[i]);
            float textX = nutdangnhap[i].x + (nutdangnhap[i].width - layout.width) / 2;
            float textY = nutdangnhap[i].y + (nutdangnhap[i].height + layout.height) / 2 - 7;
            font.draw(batch, layout, textX, textY);
        }
        batch.end();

        if (toast != null && toast.isHienThongBao()) {
            batch.begin();
            toast.ve(batch);
            batch.end();
            toast.xuLyClick();
            toast.xuLyKeyPress();
            return;
        }

        if (toast == null || !toast.isHienThongBao()) {
            if (bamChoiTiep) {
                game.setScreen(new ManHinhLogin(game));
                bamChoiTiep = false;
            }
            if (bamChoiMoi) {
                game.setScreen(new ManHinhRegister(game));
                bamChoiMoi = false;
            }
        }

        if (Gdx.input.justTouched() && !dangkeo){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            boolean daxuly = false;

            for (int i = 0; i < nutdangnhap.length; i++){
                if (nutdangnhap[i].contains(mouseX, mouseY)){
                    nutduocchon = i;
                    if (i == 0) {
                        if (DuLieuHeThong.getLoginTraVe() != null) {
                            game.setScreen(new ChonNhanVat(game));
                        } else {
                            toast = new Toast("Bạn cần đăng nhập để tiếp tục chơi !", true);
                            bamChoiTiep = true;
                        }
                    }
                    if (i == 1) {
                        toast = new Toast("Bạn cần đăng ký tài khoản để lưu giữ tiến trình chơi !", true);
                        bamChoiMoi = true;
                    }
                    if (i == 2) game.setScreen(new ManHinhLogin(game));
                    if (i == 3){
                        hiendanhsach = true;
                        somaychu = 0;
                        time = 0;
                        hienmaychu = false;
                    }
                    if (i != 3){
                        hiendanhsach = false;
                        hienmaychu = false;
                    }
                    daxuly = true;
                    break;
                }
            }
            if (!daxuly && hiendanhsach && !dangkeo){
                boolean clickmaychu = false;
                for (int i = 0; i < maychu.length; i++){
                    if (mouseX >= maychu[i].x + offsetX && mouseX <= maychu[i].x + offsetX + maychu[i].width && mouseY >= ymaychu[i] && mouseY <= ymaychu[i] + maychu[i].height){
                        chonmaychu = i;
                        hienmaychu = true;
                        clickmaychu = true;
                        break;
                    }
                }
                if (!clickmaychu && !nutdangnhap[3].contains(mouseX, mouseY)){
                    hiendanhsach = false;
                    hienmaychu = false;
                    chonmaychu = -1;
                }
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)){
            if (!hiendanhsach && !hienmaychu){
                if (nutduocchon < nutdangnhap.length - 1) nutduocchon++;
                else nutduocchon = 0;
            }
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)){
            if (!hienmaychu && !hiendanhsach){
                if (nutduocchon > 0) nutduocchon--;
                else nutduocchon = nutdangnhap.length - 1;
            }
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)){
            if (nutduocchon == 0) {
                if (DuLieuHeThong.getLoginTraVe() != null) {
                    game.setScreen(new ChonNhanVat(game));
                } else {
                    toast = new Toast("Bạn cần đăng nhập để tiếp tục chơi !", true);
                    bamChoiTiep = true;
                }
            };
            if (nutduocchon == 1) {
                toast = new Toast("Bạn cần đăng ký tài khoản để lưu giữ tiến trình chơi !", true);
                bamChoiMoi = true;
            }
            if (nutduocchon == 2) game.setScreen(new ManHinhLogin(game));
            if (nutduocchon == 3){
                hiendanhsach = true;
                somaychu = 0;
                chonmaychu = 0;
                time = 0;
                hienmaychu = false;
            }
        }

        float maxkeo=0, minkeo=-(maychu.length * 115 - Gdx.graphics.getWidth());
        if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT) || Gdx.input.isKeyJustPressed(Input.Keys.UP)){
            if (chonmaychu < maychu.length - 1){
                chonmaychu++;
                offsettargetX -= 80;
                if (offsettargetX < minkeo) offsettargetX = minkeo;
            }
            else {
                chonmaychu = 0;
                offsettargetX = maxkeo;
            }
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT) || Gdx.input.isKeyJustPressed(Input.Keys.DOWN)){
            if (chonmaychu > 0){
                chonmaychu--;
                offsettargetX += 80;
                if (offsettargetX > maxkeo) offsettargetX = maxkeo;
            }
            else {
                chonmaychu = maychu.length - 1;
                offsettargetX = minkeo;
            }
        }

        if (hiendanhsach){

            if (Gdx.input.isTouched()){
                if (!dangkeo){
                    Xbandau = Gdx.input.getX();
                    dangkeo = true;
                }
                float Xhientai = Gdx.input.getX();
                float deltaX = Xbandau - Xhientai;
                offsetX -= deltaX * 0.6f;
                offsettargetX = offsetX;
                Xbandau = Xhientai;
            }else {
                if (dangkeo){
                    float minoffset = -(maychu.length * 115 - Gdx.graphics.getWidth());
                    if (offsettargetX < minoffset) offsettargetX = minoffset;
                    if (offsettargetX > 0) offsettargetX = 0;
                }
                dangkeo = false;
                offsetX += (offsettargetX - offsetX) * 0.1f;
            }

            time += delta;
            if (time > 0.04f && somaychu < maychu.length){
                somaychu++;
                time = 0;
                ymaychu[somaychu - 1] = -100;
            }
            batch.begin();
            for (int i = 0; i < somaychu; i++) {
                if (ymaychu[i] < 0){
                    ymaychu[i] += 400 * delta;
                }else ymaychu[i] = 0;

                if (i == chonmaychu){
                    batch.draw(omaychusang, maychu[i].x + offsetX, ymaychu[i], maychu[i].width, maychu[i].height);
                }else batch.draw(omaychuthuong, maychu[i].x + offsetX, ymaychu[i], maychu[i].width, maychu[i].height);

                layout.setText(chumaychu, tenmaychu[i]);
                float textX = (maychu[i].x + offsetX) + (maychu[i].width - layout.width) / 2;
                float textY = ymaychu[i] + (maychu[i].height + layout.height) / 2;
                chumaychu.draw(batch, layout, textX, textY);
            }
            batch.end();
        }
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
