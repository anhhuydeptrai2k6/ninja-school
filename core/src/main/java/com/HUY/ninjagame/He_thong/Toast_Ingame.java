package com.HUY.ninjagame.He_thong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

public class Toast_Ingame {

    // ── Vị trí & kích thước khung ──
    private static final float BOX_WIDTH  = 500f;
    private static final float BOX_HEIGHT = 35f;
    private static final float BOX_X      = Gdx.graphics.getWidth() / 2f - BOX_WIDTH / 2f;
    private static final float BOX_Y      = 80f;

    // ── Tốc độ (pixel/giây) ──
    public static float SPEED_IN  = 800f;   // chạy vào  (nhanh hơn)
    public static float SPEED_OUT = 180f;   // chạy ra   (chậm hơn)

    // ── Thời gian dừng & giới hạn tổng ──
    private static final float PAUSE_DURATION = 1.5f;  // giây dừng giữa
    private static final float MAX_DISPLAY    = 5f;   // tối đa 10 s

    // ── Static assets ──
    private static Texture bgPixel;   // 1×1 trắng dùng để vẽ nền mờ
    private static BitmapFont font;
    private static GlyphLayout layout;

    // ── Chỉ 1 instance tồn tại cùng lúc ──
    private static Toast_Ingame current = null;

    // ── Trạng thái animation ──
    private enum State {
        SLIDING_IN,
        PAUSING,
        SLIDING_OUT,
        DONE }

    private String text;
    private float textX;          // vị trí x hiện tại của chữ
    private final float textY;    // vị trí y cố định
    private float textWidth;

    private State state      = State.SLIDING_IN;
    private float pauseTimer = 0f;
    private float totalTimer = 0f;

    private Toast_Ingame(String text) {
        this.text = text;
        layout.setText(font, text);
        textWidth = layout.width;

        // Chữ bắt đầu từ ngay ngoài cạnh phải khung
        textX = BOX_X + BOX_WIDTH;
        textY = BOX_Y + BOX_HEIGHT / 2f + layout.height / 2f - 2f;
    }

    public static void loadAssets() {
        // Tạo texture 1×1 trắng để vẽ hình chữ nhật màu tùy ý
        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pm.setColor(Color.WHITE);
        pm.fill();
        bgPixel = new Texture(pm);
        pm.dispose();

        FreeTypeFontGenerator gen = new FreeTypeFontGenerator(Gdx.files.internal("font/fontDangNhap.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter p = new FreeTypeFontGenerator.FreeTypeFontParameter();

        p.size  = 16;
        p.color = Color.WHITE;
        p.characters =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ Á"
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

        font = gen.generateFont(p);
        gen.dispose();

        layout = new GlyphLayout();
    }

    public static void dispose() {
        if (bgPixel != null) bgPixel.dispose();
        if (font    != null) font.dispose();
    }

    public static void show(String text) {
        current = new Toast_Ingame(text);
    }

    public static boolean isShowing() {
        return current != null;
    }

    public static void update(float delta) {
        if (current == null) return;

        current.totalTimer += delta;

        // Hết thời gian tối đa → ẩn ngay
        if (current.totalTimer >= MAX_DISPLAY) {
            current = null;
            return;
        }

        switch (current.state) {

            case SLIDING_IN:
                current.textX -= SPEED_IN * delta;
                // Dừng khi ký tự đầu chạm cạnh trái khung
                if (current.textX <= BOX_X) {
                    current.textX  = BOX_X;
                    current.state  = State.PAUSING;
                    current.pauseTimer = 0f;
                }
                break;

            case PAUSING:
                current.pauseTimer += delta;
                if (current.pauseTimer >= PAUSE_DURATION) {
                    current.state = State.SLIDING_OUT;
                }
                break;

            case SLIDING_OUT:
                current.textX -= SPEED_OUT * delta;
                // Chữ đã hoàn toàn ra ngoài bên trái → xong
                if (current.textX + current.textWidth < BOX_X) {
                    current = null;
                }
                break;

            default:
                current = null;
                break;
        }
    }

    public static void appendText(String them) {
        if (current == null) return;
        current.text += them;
        layout.setText(font, current.text);
        current.textWidth = layout.width;
    }

    public static void render(Batch batch) {
        if (current == null) return;

        // 1. Vẽ nền trong suốt tối (alpha ~0.55)
        batch.setColor(0f, 0f, 0f, 0.55f);
        batch.draw(bgPixel, BOX_X, BOX_Y, BOX_WIDTH, BOX_HEIGHT);
        batch.setColor(Color.WHITE);

        // 2. Clip chữ trong phạm vi khung bằng GL Scissor
        batch.flush();  // đẩy hết draw call trước khi bật scissor

        Gdx.gl.glEnable(GL20.GL_SCISSOR_TEST);
        Gdx.gl.glScissor(
            (int) BOX_X,
            (int) BOX_Y,
            (int) BOX_WIDTH,
            (int) BOX_HEIGHT
        );

        font.draw(batch, current.text, current.textX, current.textY);
        batch.flush();  // đẩy chữ ra trước khi tắt scissor

        Gdx.gl.glDisable(GL20.GL_SCISSOR_TEST);
    }
}
