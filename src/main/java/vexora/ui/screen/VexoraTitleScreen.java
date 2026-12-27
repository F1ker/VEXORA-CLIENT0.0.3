package vexora.ui.screen;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.text.Text;
import vexora.VexoraClient;
import vexora.ui.Ui;
import vexora.ui.theme.Theme;

/** Original VEXORA main menu. Uses vanilla navigation screens, not vanilla title artwork. */
public final class VexoraTitleScreen extends Screen {
    private int bx, by, bw;
    public VexoraTitleScreen() { super(Text.literal("VEXORA")); }

    @Override public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        Theme t = VexoraClient.theme();
        ctx.fill(0, 0, width, height, 0xFF080B13);
        // Layered custom geometry creates the background glow without Minecraft textures.
        for (int i = 0; i < 18; i++) {
            int inset = i * 13;
            int alpha = Math.max(3, 23 - i);
            ctx.fill(inset, inset, width - inset, inset + 1, (alpha << 24) | (t.accent() & 0xFFFFFF));
        }
        String brand = "VEXORA";
        int brandW = textRenderer.getWidth(brand);
        ctx.drawText(textRenderer, brand, (width - brandW) / 2, height / 2 - 112, 0xFFFFFFFF, false);
        String sub = "CLIENT  /  0.0.3";
        ctx.drawText(textRenderer, sub, (width - textRenderer.getWidth(sub)) / 2, height / 2 - 92, t.accent(), false);
        bw = Math.min(260, Math.max(190, width / 3));
        bx = (width - bw) / 2;
        by = height / 2 - 48;
        button(ctx, "SINGLEPLAYER", 0, t);
        button(ctx, "MULTIPLAYER", 1, t);
        button(ctx, "OPTIONS", 2, t);
        button(ctx, "QUIT GAME", 3, t);
        ctx.drawText(textRenderer, "VEXORA  •  FABRIC  •  1.21.11", 12, height - 20, 0xFF777F91, false);
    }

    private void button(DrawContext ctx, String label, int row, Theme t) {
        int y = by + row * 39;
        Ui.round(ctx, bx, y, bw, 30, 9, Theme.alpha(t.raised(), 0.98));
        Ui.round(ctx, bx, y, 3, 30, 2, t.accent());
        int tw = textRenderer.getWidth(label);
        ctx.drawText(textRenderer, label, bx + (bw - tw) / 2, y + 10, 0xFFF1F3F8, false);
    }

    @Override public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0) return super.mouseClicked(click, doubled);
        int row = (int)((click.y() - by) / 39);
        int localY = (int)(click.y() - by) % 39;
        if (click.x() < bx || click.x() >= bx + bw || localY < 0 || localY >= 30 || row < 0 || row > 3) return true;
        switch (row) {
            case 0 -> client.setScreen(new SelectWorldScreen(this));
            case 1 -> client.setScreen(new MultiplayerScreen(this));
            case 2 -> client.setScreen(new OptionsScreen(this, client.options));
            case 3 -> client.scheduleStop();
        }
        return true;
    }

    @Override public boolean shouldPause() { return false; }
}
