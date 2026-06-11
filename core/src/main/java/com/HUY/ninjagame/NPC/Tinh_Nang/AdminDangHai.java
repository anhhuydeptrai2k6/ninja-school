package com.HUY.ninjagame.NPC.Tinh_Nang;

import com.HUY.ninjagame.Ban_Than.Ve_Hanh_Trang;
import com.HUY.ninjagame.He_thong.Button_Vuong;
import com.HUY.ninjagame.NPC.offsetNPC.offsetAdminDangHai;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class AdminDangHai {
    private Ve_Hanh_Trang hanhTrang;

    private Button_Vuong hud;
    private boolean dangMo = false;
    private boolean skipFrameTrieuHoi = false; // chặn ENTER frame mở

    private Button_Vuong hudDieuUoc;
    private boolean dangMoDieuUoc = false;
    private boolean skipFrameDieuUoc = false; // chặn ENTER frame mở

    private Texture[] canh = new Texture[9];
    private Texture[] dau = new Texture[5];
    private Texture[] duoi = new Texture[3];
    private Texture chan;

    private boolean daTrieuHoi = false;
    private offsetAdminDangHai adminDangHai;

    private float timeAnim = 0f;

    private int frameCanh = 0;
    private int frameDau = 0;
    private int frameDuoi = 0;

    public AdminDangHai(offsetAdminDangHai adminDangHai, Ve_Hanh_Trang hanhTrang) {
        this.adminDangHai = adminDangHai;
        this.hanhTrang = hanhTrang;

        hud = new Button_Vuong(
            new String[]{"   Triệu hồi\nPhượng Hoàng"},
            "Triệu hồi Phượng Hoàng"
        );

        hudDieuUoc = new Button_Vuong(
            new String[]{
                "Điều ước 1",
                "Điều ước 2",
                "Điều ước 3"
            },
            "Chọn điều ước 123 Đ"
        );

        canh[0] = new Texture("than_phuong_hoang/canh_1.png");
        canh[1] = new Texture("than_phuong_hoang/canh_2.png");
        canh[2] = new Texture("than_phuong_hoang/canh_3.png");
        canh[3] = new Texture("than_phuong_hoang/canh_4.png");
        canh[4] = new Texture("than_phuong_hoang/canh_5.png");
        canh[5] = new Texture("than_phuong_hoang/canh_6.png");
        canh[6] = new Texture("than_phuong_hoang/canh_7.png");
        canh[7] = new Texture("than_phuong_hoang/canh_8.png");
        canh[8] = new Texture("than_phuong_hoang/canh_9.png");

        dau[0] = new Texture("than_phuong_hoang/dau_1.png");
        dau[1] = new Texture("than_phuong_hoang/dau_2.png");
        dau[2] = new Texture("than_phuong_hoang/dau_3.png");
        dau[3] = new Texture("than_phuong_hoang/dau_4.png");
        dau[4] = new Texture("than_phuong_hoang/dau_5.png");

        duoi[0] = new Texture("than_phuong_hoang/duoi_1.png");
        duoi[1] = new Texture("than_phuong_hoang/duoi_2.png");
        duoi[2] = new Texture("than_phuong_hoang/duoi_3.png");

        chan = new Texture("than_phuong_hoang/chan.png");
    }

    public void moTinhNang() {
        dangMo = true;
        skipFrameTrieuHoi = true;
        hud.mo();
    }

    private void xuLyAction(int action) {
        dangMo = false;
        hud.dong();

        if (action == 0) {

            if (!hanhTrang.duNgocPhuongHoang()) {
                System.out.println("Bạn cần đủ 7 Ngọc Phượng Hoàng để triệu hồi!");
                return;
            }

            daTrieuHoi = true;
            dangMoDieuUoc = true;
            skipFrameDieuUoc = true;
            hudDieuUoc.mo();
        }
    }

    public void update() {
        // ===== PHƯỢNG HOÀNG =====
        if (daTrieuHoi) {
            updatePhuongHoang(Gdx.graphics.getDeltaTime());
        }
    }

    private void updatePhuongHoang(float delta) {

        timeAnim += delta;

        if (timeAnim >= 0.1f) {
            timeAnim = 0f;

            frameCanh++;
            if (frameCanh >= canh.length) frameCanh = 0;

            frameDau++;
            if (frameDau >= dau.length) frameDau = 0;

            frameDuoi++;
            if (frameDuoi >= duoi.length) frameDuoi = 0;
        }
    }

    private void xuLyDieuUoc(int action) {
        System.out.println("Đã chọn điều ước: " + action);
        dangMoDieuUoc = false;
        hudDieuUoc.dong();
        daTrieuHoi = false; // phượng hoàng biến mất SAU KHI chọn xong
        frameCanh = frameDau = frameDuoi = 0;
        timeAnim = 0f;
    }

    // ====== VẼ PHƯỢNG HOÀNG — gọi trong world camera batch ======
    public void veWorld(Batch batch) {
        if (daTrieuHoi) {
            renderPhuongHoang(batch);
        }
    }

    // ====== VẼ HUD + INPUT — gọi trong hud camera batch ======
    public void veHUD(Batch batch) {

        // --- RENDER ---
        if (dangMoDieuUoc) {
            hudDieuUoc.ve(batch);
        } else if (dangMo) {
            hud.ve(batch);
        }

        // --- INPUT ---
        int mouseX = Gdx.input.getX();
        int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
        boolean justTouched = Gdx.input.justTouched();
        boolean isTouched   = Gdx.input.isTouched();

        if (dangMoDieuUoc) {
            hudDieuUoc.xuLyKeo();

            // skip frame vừa mở
            if (skipFrameDieuUoc) {
                skipFrameDieuUoc = false;
                return;
            }

            // xử lý action — gọi mỗi frame để bắt cả press lẫn release
            int actionUoc = hudDieuUoc.xuLyPhim();
            if (actionUoc == -1) {
                actionUoc = hudDieuUoc.xuLyClick(mouseX, mouseY, justTouched, isTouched);
            }
            if (actionUoc != -1) {
                xuLyDieuUoc(actionUoc);
            }
            return;
        } else if (dangMo) {
            hud.xuLyKeo();

            // skip frame vừa mở
            if (skipFrameTrieuHoi) {
                skipFrameTrieuHoi = false;
                return;
            }

            // F2 đóng
            if (Gdx.input.isKeyJustPressed(Input.Keys.F2)) {
                dangMo = false;
                hud.dong();
                return;
            }

            // đóng khi click ra ngoài
            if (justTouched && !hud.clickTrung(mouseX, mouseY)) {
                dangMo = false;
                hud.dong();
                return;
            }

            // xử lý action — gọi mỗi frame
            int action = hud.xuLyPhim();
            if (action == -1) {
                action = hud.xuLyClick(mouseX, mouseY, justTouched, isTouched);
            }
            if (action != -1) {
                xuLyAction(action);
            }
        }
    }

    public boolean isDangMo() {
        return dangMo || dangMoDieuUoc || daTrieuHoi;
    }

    private void renderPhuongHoang(Batch batch) {

        if (adminDangHai == null) return;

        float baseX = adminDangHai.getX();
        float baseY = adminDangHai.getY() + 100f;

        boolean flip = adminDangHai.isFlip();

        float scale = 1.2f;

        Texture texChan = chan;
        Texture texDuoi = duoi[frameDuoi];
        Texture texDau = dau[frameDau];
        Texture texCanh = canh[frameCanh];

        float wChan = texChan.getWidth() * scale;
        float hChan = texChan.getHeight() * scale;

        float wDuoi = texDuoi.getWidth() * scale;
        float hDuoi = texDuoi.getHeight() * scale;

        float wDau = texDau.getWidth() * scale;
        float hDau = texDau.getHeight() * scale;

        float wCanh = texCanh.getWidth() * scale * 1.2f;
        float hCanh = texCanh.getHeight() * scale * 1.2f;

        // ===== OFFSET =====
        float offChanX = 0,  offChanY = -3;
        float offDuoiX = flip ? 80 : -300, offDuoiY = -35;
        float offDauX  = flip ? -130 : -30,   offDauY  = 30;
        float offCanhX = flip ? -90 : -250, offCanhY = -140;

        if (flip) {

            // CHÂN
            batch.draw(texChan, baseX + offChanX + wChan, baseY + offChanY, -wChan, hChan);

            // ĐUÔI
            batch.draw(texDuoi, baseX + offDuoiX + wDuoi, baseY + offDuoiY, -wDuoi, hDuoi);

            // ĐẦU
            batch.draw(texDau, baseX + offDauX + wDau, baseY + offDauY, -wDau, hDau);

            // CÁNH
            batch.draw(texCanh, baseX + offCanhX + wCanh, baseY + offCanhY, -wCanh, hCanh);

        } else {

            batch.draw(texChan, baseX + offChanX, baseY + offChanY, wChan, hChan);

            batch.draw(texDuoi, baseX + offDuoiX, baseY + offDuoiY, wDuoi, hDuoi);

            batch.draw(texDau, baseX + offDauX, baseY + offDauY, wDau, hDau);

            batch.draw(texCanh, baseX + offCanhX, baseY + offCanhY, wCanh, hCanh);
        }
    }
}
