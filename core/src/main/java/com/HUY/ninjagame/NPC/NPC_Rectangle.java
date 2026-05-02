package com.HUY.ninjagame.NPC;

import com.badlogic.gdx.math.Rectangle;

public class NPC_Rectangle {
    private final Rectangle clickBox;
    private final Rectangle focusBox;
    private final Rectangle enterBox;
    private final Rectangle maxBox;

    private final float CLICK_W = 50f;
    private final float CLICK_H = 70f;

    private final float FOCUS_W = 400f;
    private final float FOCUS_H = 250f;

    private final float ENTER_W = 200f;
    private final float ENTER_H = 150f;

    private final float MAX_W = 500f;
    private final float MAX_H = 500f;

    public NPC_Rectangle() {
        clickBox = new Rectangle();
        focusBox = new Rectangle();
        enterBox = new Rectangle();
        maxBox = new Rectangle();
    }

    // set vị trí theo NPC
    public void taoRect(float npcX, float npcY) {
        clickBox.set(npcX, npcY, CLICK_W, CLICK_H);

        focusBox.set(npcX - FOCUS_W / 2f + 20f, npcY, FOCUS_W, FOCUS_H);

        enterBox.set(npcX - ENTER_W / 2f + 20f, npcY - ENTER_H / 2f + 10f, ENTER_W, ENTER_H);

        maxBox.set(npcX - MAX_W / 2f + 20f, npcY - MAX_H / 2f + 20f, MAX_W, MAX_H);
    }

    public boolean isClicked(int mouseX, int mouseY) {
        return clickBox.contains(mouseX, mouseY);
    }

    public boolean isInFocusRange(float playerX, float playerY) {
        return focusBox.contains(playerX, playerY);
    }

    public boolean isInEnterBox(float playerX, float playerY) {
        return enterBox.contains(playerX, playerY);
    }

    public boolean isInBox(float playerX, float playerY) {
        return maxBox.contains(playerX, playerY);
    }
}
