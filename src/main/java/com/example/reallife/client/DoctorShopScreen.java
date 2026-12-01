package com.example.reallife.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class DoctorShopScreen extends Screen {
    public DoctorShopScreen() { super(Text.literal("Врач")); }

    @Override
    protected void init() {
        super.init();
        int cx = width / 2;
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Купить Бинт (2 изумруда)"), b -> {})
                .dimensions(cx - 100, height / 2 - 40, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Купить Аптечку (5 изумрудов)"), b -> {})
                .dimensions(cx - 100, height / 2 - 15, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Купить Шину (3 изумруда)"), b -> {})
                .dimensions(cx - 100, height / 2 + 10, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Протез руки (20 изумрудов)"), b -> {})
                .dimensions(cx - 100, height / 2 + 35, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Протез ноги (20 изумрудов)"), b -> {})
                .dimensions(cx - 100, height / 2 + 60, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);
        int cx = width / 2, cy = height / 2;
        context.fill(cx - 200, cy - 100, cx + 200, cy + 110, 0xFFF4E2C0);
        context.drawBorder(cx - 200, cy - 100, 400, 210, 0xFF603020);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("§cДеревенский Врач"), cx, cy - 90, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
