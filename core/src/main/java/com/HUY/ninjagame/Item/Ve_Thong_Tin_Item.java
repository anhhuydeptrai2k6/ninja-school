package com.HUY.ninjagame.Item;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Align;

import java.util.ArrayList;
import java.util.List;

public class Ve_Thong_Tin_Item {
    //  Cấu trúc 1 dòng thông tin
    public static class Dong {
        public String text;
        public BitmapFont font;
        public Color color;    // null = màu mặc định của font

        public Dong(String text, BitmapFont font, Color color) {
            this.text  = text;
            this.font  = font;
            this.color = color;
        }

        public Dong(String text, BitmapFont font) {
            this(text, font, null);
        }
    }

    //  Dữ liệu
    private List<Dong> danhSachDong = new ArrayList<>();
    private List<Rectangle> viTriDong = new ArrayList<>();

    /** Chiều cao đo được (sau wrap) của từng dòng — song song với danhSachDong */
    private List<Float> chieuCaoDong  = new ArrayList<>();

    //  Cấu hình
    private float PADDING_Y;

    /** Khoảng cách giữa 2 dòng */
    private float LINE_GAP;

    /** Lùi trái khi vẽ text */
    private float paddingLeft;

    /** Chiều rộng để wrap text = viewRect.width - paddingLeft */
    private float wrapWidth;

    //  Viewport
    private Rectangle viewRect;

    //  Gốc toạ độ (startY = đỉnh của dòng đầu tiên khi offsetY = 0)
    private float startX;
    private float startY;

    private float offsetY = 0;
    private float targetOffsetY = 0;
    private float Ybandau = 0;
    private boolean dangKeo = false;

    private GlyphLayout layout = new GlyphLayout();

    public Ve_Thong_Tin_Item(Rectangle viewRect, float startX, float startY, float paddingY, float lineGap, float paddingLeft) {
        this.viewRect    = viewRect;
        this.startX      = startX;
        this.startY      = startY;
        this.PADDING_Y   = paddingY;
        this.LINE_GAP    = lineGap;
        this.paddingLeft = paddingLeft;
        this.wrapWidth   = viewRect.width - paddingLeft;
    }

    // ================================================================== //
    //  Nhận Chi_So_Item → xoá cũ, build lại                              //
    // ================================================================== //
    public void capNhat(Chi_So_Item chiSo, BitmapFont fontTen, BitmapFont fontThongTin) {
        xoaTat();
        if (chiSo == null) return;

        for (Dong d : chiSo.taoDoiDong(fontTen, fontThongTin)) {
            themDong(d);
        }
    }

    // ------------------------------------------------------------------ //
    //  Thêm dòng — đo chiều cao thực ngay khi thêm                        //
    // ------------------------------------------------------------------ //
    public void themDong(Dong dong) {
        float h = doChieuCao(dong);

        danhSachDong.add(dong);
        chieuCaoDong.add(h);
        // Rectangle: x, y sẽ tính sau trong updateViTri
        viTriDong.add(new Rectangle(startX, 0, viewRect.width, h));
        updateViTri();
    }

    public void xoaDong(int index) {
        if (index < 0 || index >= danhSachDong.size()) return;
        danhSachDong.remove(index);
        chieuCaoDong.remove(index);
        viTriDong.remove(index);
        updateViTri();
    }

    public void xoaTat() {
        danhSachDong.clear();
        chieuCaoDong.clear();
        viTriDong.clear();
        offsetY = 0;
        targetOffsetY = 0;
    }

    // ------------------------------------------------------------------ //
    //  Đo chiều cao thực của 1 dòng sau khi wrap                          //
    // ------------------------------------------------------------------ //
    private float doChieuCao(Dong dong) {
        Color c = dong.color != null ? dong.color : dong.font.getColor();
        layout.setText(dong.font, dong.text, c, wrapWidth, Align.left, true);
        return layout.height + PADDING_Y * 2f;
    }

    private void updateViTri() {
        offsetY += (targetOffsetY - offsetY) * 0.2f;
        // currentY: đỉnh của dòng đang xét
        float currentY = startY + offsetY;

        for (int i = 0; i < danhSachDong.size(); i++) {
            float h = chieuCaoDong.get(i);

            // bottom của dòng = đỉnh - chiều cao
            float bottom = currentY - h;
            viTriDong.get(i).setPosition(startX, bottom);

            // đỉnh của dòng tiếp theo = bottom - LINE_GAP
            currentY = bottom - LINE_GAP;
        }
    }

    public void xuLyClick() {
        int mouseX = Gdx.input.getX();
        int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();

        if (Gdx.input.isTouched()) {
            if (viewRect.contains(mouseX, mouseY)) {
                if (!dangKeo) {
                    Ybandau = mouseY;
                    dangKeo = true;
                }
                float deltaY = Ybandau - mouseY;
                targetOffsetY -= deltaY * 0.6f;   // CHUYỂN SANG TARGET
                Ybandau = mouseY;
            }
        }
        else if (dangKeo) {
            dangKeo = false;

            updateViTri();

            if (danhSachDong.isEmpty()) return;

            float firstTop = viTriDong.get(0).y + chieuCaoDong.get(0);
            float lastBottom = viTriDong.get(danhSachDong.size() - 1).y;

            float viewTop = viewRect.y + viewRect.height;
            float viewBottom = viewRect.y;

            // ===== tổng chiều cao =====
            float totalHeight = 0;
            for (float h : chieuCaoDong) totalHeight += h;
            if (!chieuCaoDong.isEmpty()) {
                totalHeight += (chieuCaoDong.size() - 1) * LINE_GAP;
            }

            // ===== CASE NGẮN =====
            if (totalHeight <= viewRect.height) {
                targetOffsetY = 0;
            }
            // ===== CASE DÀI =====
            else {
                if (firstTop < viewTop) {
                    targetOffsetY += (viewTop - firstTop);
                } else if (lastBottom > viewBottom) {
                    targetOffsetY -= (lastBottom - viewBottom);
                }
            }
        }
    }

    public void ve(Batch batch) {

        updateViTri();

        batch.flush();
        Gdx.gl.glEnable(GL20.GL_SCISSOR_TEST);
        Gdx.gl.glScissor(
            (int) viewRect.x,
            (int) viewRect.y,
            (int) viewRect.width,
            (int) viewRect.height
        );

        for (int i = 0; i < danhSachDong.size(); i++) {
            Rectangle rect = viTriDong.get(i);
            Dong dong = danhSachDong.get(i);
            float h = chieuCaoDong.get(i);

            // Đo lại với wrap để lấy layout chính xác cho lần vẽ
            Color c = (dong.color != null) ? dong.color : dong.font.getColor();
            layout.setText(dong.font, dong.text, c, wrapWidth, Align.left, true);

            float textX = rect.x + paddingLeft;
            float textY = rect.y + h - PADDING_Y;

            if (dong.color != null) {
                Color old = dong.font.getColor().cpy();
                dong.font.setColor(dong.color);
                dong.font.draw(batch, layout, textX, textY);
                dong.font.setColor(old);
            } else {
                dong.font.draw(batch, layout, textX, textY);
            }
        }

        batch.flush();
        Gdx.gl.glDisable(GL20.GL_SCISSOR_TEST);
    }
}
