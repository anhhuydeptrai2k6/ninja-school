package com.HUY.ninjagame.Chon_Nhan_Vat;

import com.HUY.ninjagame.DuLieu.DuLieuHeThong;
import com.HUY.ninjagame.He_thong.MainGame;
import com.HUY.ninjagame.He_thong.Toast;
import com.HUY.ninjagame.Xu_Ly_Map.BackGround;
import com.HUY.ninjagame.Xu_Ly_Outfit.Trang_Phuc;
import com.HUY.ninjagame.network.ApiService;
import com.HUY.ninjagame.network.DTO.NhanVatTraVe;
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
    private Toast toast;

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

    private Trang_Phuc previewTrangPhuc;   // ← DÙNG CHUNG VỚI INGAME

    private Rectangle[] nutOutfit;
    private Rectangle[] nutTinhNang;

    private int chonOutfit = -1;
    private int chonTinhNang = -1;

    // ==================== NHÂN VẬT DATA ====================
    private boolean laNam = true;
    private int indexToc = 0;

    private String gioiTinh = "nam";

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
        fontSau = generator.generateFont(parameter);

        generator.dispose();

        // Textures UI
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

        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyTyped(char character) {
                if (oDuocChon != 0) return false;
                if (character == '\b') {
                    if (tenNhanVat.length() > 0) {
                        tenNhanVat = tenNhanVat.substring(0, tenNhanVat.length() - 1);
                    }
                    return true;
                }
                if (Character.isISOControl(character)) return false;
                if (!Character.isLetterOrDigit(character)) return false;
                if (tenNhanVat.length() < 20) {
                    tenNhanVat += Character.toLowerCase(character);
                }
                return true;
            }
        });

        // Khởi tạo preview lần đầu
        capNhatNhanVat();
    }

    private void capNhatNhanVat() {
        gioiTinh = laNam ? "nam" : "nu";

        // Cập nhật offset cho preview (vẫn giữ như cũ)
        doLechY = laNam ? 27f : 29f;
        if (laNam) {
            switch (indexToc) {
                case 0: doLechX = -5f; break;
                case 1: doLechX = -11f; break;
                case 2: doLechX = -6f; break;
                case 3: doLechX = -10f; break;
            }
        } else {
            switch (indexToc) {
                case 0: doLechX = -8f;  doLechY = 29f; break;
                case 1: doLechX = -13f; doLechY = 27f; break;
                case 2: doLechX = -9f;  doLechY = 27f; break;
                case 3: doLechX = -9f;  doLechY = 29f; break;
            }
        }

        // Tạo mới Trang_Phuc (đây là điểm quan trọng)
        if (previewTrangPhuc != null) {
            previewTrangPhuc.dispose();
        }
        previewTrangPhuc = new Trang_Phuc(gioiTinh, indexToc);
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
                capNhatNhanVat();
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
                if (chonTinhNang == 0) {                    // Đóng
                    game.setScreen(new ChonNhanVat(game));
                } else if (chonTinhNang == 1) {             // TẠO NHÂN VẬT
                    String ten = tenNhanVat.trim();
                    if (ten.isEmpty()) {
                        toast = new Toast("Tên nhân vật không được để trống !", true);
                        chonTinhNang = -1;
                        return;
                    }

                    String gt = laNam ? "nam" : "nu";

                    NhanVatTraVe nv = ApiService.TaoNhanVat(
                        DuLieuHeThong.getLoginTraVe().accountId,
                        ten,
                        gt,
                        indexToc
                    );

                    if (nv != null) {
                        toast = new Toast("Tạo nhân vật thành công !", true);

                        // add vào list hiện tại
                        DuLieuHeThong.getLoginTraVe().characterIds.add(nv.id);

                        game.setScreen(new ChonNhanVat(game));
                    } else {
                        toast = new Toast("Tạo nhân vật thất bại, nhân vật đã tồn tại !", true);
                    }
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

        if (Gdx.input.justTouched()) {
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (oNhapTen.contains(mouseX, mouseY)) {
                oDuocChon = 0;
            } else {
                oDuocChon = -1;
            }
        }

        batch.begin();

        // Background UI
        batch.draw(bgTaoNhanVat,
            (Gdx.graphics.getWidth() / 2f - bgTaoNhanVat.getWidth() / 2f),
            Gdx.graphics.getHeight() / 2f - bgTaoNhanVat.getHeight() / 2f + 40f);

        // Render preview nhân vật (dùng Trang_Phuc)
        Texture dau = previewTrangPhuc.dauDungIm;
        Texture than = previewTrangPhuc.thanDungIm;
        Texture chan = previewTrangPhuc.chanDungIm;

        batch.draw(chan, CHAR_X, CHAR_Y, chan.getWidth() / 2f, chan.getHeight() / 2f);
        batch.draw(than, CHAR_X - 7f, CHAR_Y + 11f, than.getWidth() / 2f, than.getHeight() / 2f);
        batch.draw(dau, CHAR_X + doLechX, CHAR_Y + doLechY, dau.getWidth() / 2f, dau.getHeight() / 2f);

        // Ô nhập tên
        if (oDuocChon == 0) {
            batch.draw(oNhapSang, oNhapTen.x, oNhapTen.y, oNhapTen.width, oNhapTen.height);
        } else {
            batch.draw(oNhapThuong, oNhapTen.x, oNhapTen.y, oNhapTen.width, oNhapTen.height);
        }

        String textHienThi = tenNhanVat.isEmpty() ? placeholder : tenNhanVat;
        BitmapFont fontVe = (tenNhanVat.isEmpty() && oDuocChon == 0) ? fontTruoc : fontSau;

        layout.setText(fontVe, textHienThi);
        float tenX = oNhapTen.x + 10;
        float tenY = oNhapTen.y + (oNhapTen.height + layout.height) / 2;
        fontVe.draw(batch, layout, tenX, tenY);

        // Nút Outfit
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

        // Nút Tính năng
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
        fontTruoc.dispose();
        fontSau.dispose();
        bgTaoNhanVat.dispose();
        nutThuong.dispose();
        nutSang.dispose();
        oNhapThuong.dispose();
        oNhapSang.dispose();

        if (previewTrangPhuc != null) {
            previewTrangPhuc.dispose();
        }
    }

    @Override public void resume() {}
    @Override public void pause() {}
    @Override public void hide() {}
    @Override public void resize(int width, int height) {}
}
