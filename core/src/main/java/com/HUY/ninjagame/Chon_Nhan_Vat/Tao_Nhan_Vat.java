package com.HUY.ninjagame.Chon_Nhan_Vat;

import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.Xu_Ly_Map.BackGround;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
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

public class Tao_Nhan_Vat implements Screen {

    private final MainGame game;

    private SpriteBatch batch;
    private OrthographicCamera camera;
    private BackGround backGround;

    // ==================== CONSTANTS ====================
    private float BUTTON_W = 70f * 1.75f;
    private float BUTTON_H = 22f * 1.75f;

    private float OUTFIT_X = 450f;
    private float OUTFIT_Y_START = 280f;
    private float OUTFIT_SPACING = 70f;

    private float TN_X_START = 200f;
    private float TN_Y = 40f;
    private float TN_SPACING = 250f;

    private float CHAR_X = 500f;
    private float CHAR_Y = 400f;
    private float doLechX = 0f;
    private float doLechY = 0f;


    // ==================== TEXTURES & UI ====================
    private Texture bgTaoNhanVat;
    private Texture nutThuong;
    private Texture nutSang;

    private Texture dau;
    private Texture than;
    private Texture chan;

    private Rectangle[] nutOutfit;
    private Rectangle[] nutTinhNang;

    private int chonOutfit = -1;
    private int chonTinhNang = -1;

    // ==================== NHÂN VẬT DATA ====================
    private boolean laNam = true;
    private int indexToc = 0;

    private String gioiTinh = "nam";
    private String kieuDau = "daunam";
    private String kieuToc = "toc_nhim_";

    private final String[] kieuTocNam = {"nhím", "bó xù", "đeo băng", "samurai"};
    private final String[] kieuTocNu = {"cài trâm", "búi", "ngắn", "xù"};

    // ==================== INPUT TÊN NHÂN VẬT ====================
    private Texture oNhapThuong;
    private Texture oNhapSang;
    private Rectangle oNhapTen;
    private int oDuocChon = 0;

    private String tenNhanVat = "";
    private String placeholder = "Tên nhân vật";

    private final String[] chuTinhNang = {"Đóng", "Tạo nhân vật"};

    // ==================== FONT ====================
    private BitmapFont font, fontTruoc, fontSau;
    private GlyphLayout layout;

    public Tao_Nhan_Vat(MainGame game) {
        this.game = game;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        backGround = new BackGround();

        layout = new GlyphLayout();

        // Font
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 18;
        parameter.color = Color.ORANGE;
        parameter.characters = "Đóng Tạo nhân vật nam nữ nhím bó xù đeo băng samurai cài trâm búi ngắn xù";
        font = generator.generateFont(parameter);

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
        fontTruoc = generator.generateFont(parameter);

        parameter.size = 16;
        parameter.color = Color.GRAY;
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
        fontSau = generator.generateFont(parameter);

        generator.dispose();

        // Textures
        bgTaoNhanVat = new Texture("tinhnang/taonhanvat.png");
        nutThuong = new Texture("anh_nen/nutnho_up.png");
        nutSang = new Texture("anh_nen/nutnho_down.png");
        oNhapThuong = new Texture("anh_nen/ghitaikhoan_up.png");
        oNhapSang = new Texture("anh_nen/ghitaikhoan_down.png");

        oNhapTen = new Rectangle(380, 340, 260, 45);

        // Buttons
        nutOutfit = new Rectangle[2];
        for (int i = 0; i < 2; i++) {
            nutOutfit[i] = new Rectangle(OUTFIT_X, OUTFIT_Y_START - i * OUTFIT_SPACING, BUTTON_W, BUTTON_H);
        }

        nutTinhNang = new Rectangle[2];
        for (int i = 0; i < 2; i++) {
            nutTinhNang[i] = new Rectangle(TN_X_START + i * TN_SPACING, TN_Y, BUTTON_W, BUTTON_H);
        }

        Gdx.input.setInputProcessor(new InputAdapter(){
            @Override
            public boolean keyTyped(char character){
                if (oDuocChon != 0) return false;

                if (character == '\b'){
                    if (tenNhanVat.length() > 0){
                        tenNhanVat = tenNhanVat.substring(0, tenNhanVat.length() - 1);
                    }
                    return true;
                }
                if (Character.isISOControl(character)) return false;
                if (!Character.isLetterOrDigit(character)) return false;
                if (tenNhanVat.length() < 20){
                    tenNhanVat += Character.toLowerCase(character);
                }
                return true;
            }
        });

        // Khởi tạo nhân vật lần đầu
        capNhatNhanVat();
    }

    private void capNhatNhanVat() {
        // Cập nhật thông tin giới tính & kiểu tóc
        if (laNam) {
            gioiTinh = "nam";
            kieuDau = "daunam";
            doLechY = 27f;
            switch (indexToc) {
                case 0 :
                    kieuToc = "toc_nhim_";
                    doLechX = -5f;
                    break;
                case 1 :
                    kieuToc = "bo_xu_";
                    doLechX = -11f;
                    break;
                case 2 :
                    kieuToc = "deo_bang_";
                    doLechX = -6f;
                    break;
                case 3 :
                    kieuToc = "samurai_";
                    doLechX = -10f;
                    break;
            }
        } else {
            gioiTinh = "nu";
            kieuDau = "daunu";
            switch (indexToc) {
                case 0 :
                    kieuToc = "cai_tram_";
                    doLechX = -8f;
                    doLechY = 29f;
                    break;
                case 1 :
                    kieuToc = "toc_bui_";
                    doLechX = -13f;
                    doLechY = 27f;
                    break;
                case 2 :
                    kieuToc = "toc_ngan_";
                    doLechX = -9f;
                    doLechY = 27f;
                    break;
                case 3 :
                    kieuToc = "toc_xu_";
                    doLechX = -9f;
                    doLechY = 29f;
                    break;
            }
        }

        // Dispose texture cũ trước khi load mới
        if (dau != null) dau.dispose();
        if (than != null) than.dispose();
        if (chan != null) chan.dispose();

        // Load texture mới
        dau = new Texture("nhanvat/" + gioiTinh + "/" + kieuDau + "/" + kieuToc + "dung_im.png");
        than = new Texture("nhanvat/" + gioiTinh + "/set0x/than/than_dung_im.png");
        chan = new Texture("nhanvat/" + gioiTinh + "/set0x/chan/chan_dung_im.png");
    }

    private void xuLyClickOutfit() {
        if (Gdx.input.justTouched()) {
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            chonOutfit = -1;
            for (int i = 0; i < nutOutfit.length; i++) {
                if (nutOutfit[i].contains(mouseX, mouseY)) {
                    chonOutfit = i;
                    break;
                }
            }
        }

        if (chonOutfit != -1 && !Gdx.input.isTouched()) {
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (nutOutfit[chonOutfit].contains(mouseX, mouseY)) {
                if (chonOutfit == 0) {           // Đổi giới tính
                    laNam = !laNam;
                    indexToc = 0;
                } else if (chonOutfit == 1) {    // Đổi kiểu tóc
                    indexToc++;
                    if (laNam) {
                        if (indexToc >= kieuTocNam.length) indexToc = 0;
                    } else {
                        if (indexToc >= kieuTocNu.length) indexToc = 0;
                    }
                }
                capNhatNhanVat();   // ← Chỉ load lại texture khi thay đổi
            }
            chonOutfit = -1;
        }
    }

    private void xuLyClickTinhNang() {
        if (Gdx.input.justTouched()) {
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            chonTinhNang = -1;
            for (int i = 0; i < nutTinhNang.length; i++) {
                if (nutTinhNang[i].contains(mouseX, mouseY)) {
                    chonTinhNang = i;
                    break;
                }
            }
        }

        if (chonTinhNang != -1 && !Gdx.input.isTouched()) {
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (nutTinhNang[chonTinhNang].contains(mouseX, mouseY)) {
                if (chonTinhNang == 0) {
                    game.setScreen(new ChonNhanVat(game));
                } else if (chonTinhNang == 1) {
                    System.out.println("ngon");
                }
            }
            chonTinhNang = -1;
        }
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0f, 0f, 0f, 1f);
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        backGround.veBackground(batch, camera, 1, delta, Gdx.graphics.getWidth());

        xuLyClickOutfit();
        xuLyClickTinhNang();

        if (Gdx.input.justTouched()){
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (oNhapTen.contains(mouseX, mouseY)){
                oDuocChon = 0;
            }
            else oDuocChon = -1;
        }

        batch.begin();

        // Background UI
        batch.draw(bgTaoNhanVat,
            (Gdx.graphics.getWidth() / 2f - bgTaoNhanVat.getWidth() / 2f),
            Gdx.graphics.getHeight() / 2f - bgTaoNhanVat.getHeight() / 2f + 40f);

        // Nhân vật
        batch.draw(chan, CHAR_X, CHAR_Y, chan.getWidth() / 2f, chan.getHeight() / 2f);
        batch.draw(than, CHAR_X - 7f, CHAR_Y + 11f, than.getWidth() / 2f, than.getHeight() / 2f);
        batch.draw(dau, CHAR_X + doLechX, CHAR_Y + doLechY, dau.getWidth() / 2f, dau.getHeight() / 2f);

        // Vẽ ô nhập
        if (oDuocChon == 0){
            batch.draw(oNhapSang, oNhapTen.x, oNhapTen.y, oNhapTen.width, oNhapTen.height);
        } else {
            batch.draw(oNhapThuong, oNhapTen.x, oNhapTen.y, oNhapTen.width, oNhapTen.height);
        }

        // Text hiển thị
        String textHienThi;
        BitmapFont fontVe;

        if (tenNhanVat.isEmpty()){
            textHienThi = placeholder;
            fontVe = (oDuocChon == 0) ? fontTruoc : fontSau; // dùng font xám khi focus
        } else {
            textHienThi = tenNhanVat;
            fontVe = fontTruoc;
        }

        layout.setText(fontVe, textHienThi);

        float tenX = oNhapTen.x + 10;
        float tenY = oNhapTen.y + (oNhapTen.height + layout.height) / 2;

        fontVe.draw(batch, layout, tenX, tenY);

        // Nút Outfit (Giới tính + Kiểu tóc)
        for (int i = 0; i < nutOutfit.length; i++) {
            batch.draw((chonOutfit == i) ? nutSang : nutThuong,
                nutOutfit[i].x, nutOutfit[i].y, nutOutfit[i].width, nutOutfit[i].height);

            String text = (i == 0) ? (laNam ? "nam" : "nữ")
                : (laNam ? kieuTocNam[indexToc] : kieuTocNu[indexToc]);

            layout.setText(font, text);
            float textX = nutOutfit[i].x + (nutOutfit[i].width - layout.width) / 2;
            float textY = nutOutfit[i].y + (nutOutfit[i].height + layout.height) / 2 - 3;
            font.draw(batch, layout, textX, textY);
        }

        // Nút Tính năng (Đóng + Tạo)
        for (int i = 0; i < nutTinhNang.length; i++) {
            batch.draw((chonTinhNang == i) ? nutSang : nutThuong,
                nutTinhNang[i].x, nutTinhNang[i].y,
                nutTinhNang[i].width, nutTinhNang[i].height);

            layout.setText(font, chuTinhNang[i]);
            float textX = nutTinhNang[i].x + (nutTinhNang[i].width - layout.width) / 2;
            float textY = nutTinhNang[i].y + (nutTinhNang[i].height + layout.height) / 2 - 3;
            font.draw(batch, layout, textX, textY);
        }

        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        bgTaoNhanVat.dispose();
        nutThuong.dispose();
        nutSang.dispose();
        oNhapThuong.dispose();
        oNhapSang.dispose();
        if (dau != null) dau.dispose();
        if (than != null) than.dispose();
        if (chan != null) chan.dispose();
    }

    @Override public void resume() {}
    @Override public void pause() {}
    @Override public void hide() {}
    @Override public void resize(int width, int height) {}
}
