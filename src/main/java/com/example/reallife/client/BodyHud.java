package com.example.reallife.client;

import com.example.reallife.progress.CharacterState;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class BodyHud implements HudRenderCallback {
    @Override
    public void onHudRender(DrawContext ctx, float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        var body = CharacterState.getServerSafe(mc.player);
        if (body == null) return;
        int x = 10, y = 10;
        // Simple body silhouette — 6 segments
        drawSeg(ctx, x + 8, y, 8, 8, body.headHp);
        drawSeg(ctx, x + 8, y + 10, 8, 14, body.chestHp);
        drawSeg(ctx, x, y + 10, 6, 14, body.leftArmHp);
        drawSeg(ctx, x + 18, y + 10, 6, 14, body.rightArmHp);
        drawSeg(ctx, x + 8, y + 26, 8, 14, body.leftLegHp);
        drawSeg(ctx, x + 18, y + 26, 8, 14, body.rightLegHp);
        // Bleeding indicator
        if (body.bleedingLevel > 0) {
            ctx.drawText(mc.textRenderer, net.minecraft.text.Text.literal("§c✦ " + body.bleedingLevel),
                    x + 30, y + 4, 0xFFFFFF, true);
        }
    }

    private void drawSeg(DrawContext ctx, int x, int y, int w, int h, int hp) {
        int color;
        if (hp > 70) color = 0xFF30B030;
        else if (hp > 40) color = 0xFFD0B030;
        else color = 0xFFD03030;
        ctx.fill(x, y, x + w, y + h, color);
    }
}
