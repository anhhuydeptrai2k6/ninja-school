package com.HUY.ninjagame.lwjgl3;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.HUY.ninjagame.He_thong.MainGame;

public class Lwjgl3Launcher {
    public static void main(String[] args) {
        if (StartupHelper.startNewJvmIfRequired()) return;
        taoUngDung();
    }

    private static Lwjgl3Application taoUngDung() {
        return new Lwjgl3Application(new MainGame(), layCauHinh());
    }

    private static Lwjgl3ApplicationConfiguration layCauHinh() {
        Lwjgl3ApplicationConfiguration cauHinh = new Lwjgl3ApplicationConfiguration();
        cauHinh.setTitle("Ninja School Online");
        cauHinh.useVsync(true);
        cauHinh.setForegroundFPS(Lwjgl3ApplicationConfiguration.getDisplayMode().refreshRate + 1);
        cauHinh.setWindowedMode(1020, 610);
        cauHinh.setWindowIcon("anh_nen/logo_game.png");
        cauHinh.setResizable(false);   // Không cho kéo giãn cửa sổ
        cauHinh.setMaximized(false);   // Không cho phóng to toàn màn hình
        return cauHinh;
    }
}
