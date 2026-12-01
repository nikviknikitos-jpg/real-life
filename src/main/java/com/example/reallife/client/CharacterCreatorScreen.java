package com.example.reallife.client;

import com.example.reallife.network.RealLifeNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.text.Text;

public class CharacterCreatorScreen extends Screen {
    private int page = 0;
    private int age = 2, build = 1, eye = 0, mutation = 0, profession = 0;

    public CharacterCreatorScreen() { super(Text.literal("Конструктор Персонажа")); }

    @Override
    protected void init() {
        super.init();
        int cx = width / 2;
        this.addDrawableChild(ButtonWidget.builder(Text.literal("< Назад"), b -> {
            if (page > 0) page--;
        }).dimensions(cx - 170, height - 40, 80, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Далее >"), b -> {
            if (page < 4) page++;
        }).dimensions(cx + 90, height - 40, 80, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Случайный"), b -> {
            age = (int)(Math.random() * 4);
            build = (int)(Math.random() * 3);
            eye = (int)(Math.random() * 5);
            mutation = (int)(Math.random() * 8);
            profession = (int)(Math.random() * 6);
        }).dimensions(cx - 40, height - 40, 80, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Начать жизнь!"), b -> {
            PacketByteBuf buf = PacketByteBufs.create();
            buf.writeInt(age);
            buf.writeInt(build);
            buf.writeInt(eye);
            buf.writeInt(mutation);
            buf.writeInt(profession);
            ClientPlayNetworking.send(RealLifeNetworking.SUBMIT_CHAR, buf);
            this.close();
        }).dimensions(cx + 10, height - 65, 80, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);
        int w = 350, h = 240;
        int left = (width - w) / 2, top = (height - h) / 2;
        context.fill(left, top, left + w, top + h, 0xFFF4E2C0);
        context.drawBorder(left, top, w, h, 0xFF603020);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Стр. " + (page + 1) + "/5"), left + w / 2, top + 10, 0xFF603020);
        String[] headers = {"§6Возраст, Тело, Глаза, Шрамы", "§6Внешние Особенности", "§6Профессия", "§6Черты", "§6Болезни"};
        context.drawText(textRenderer, Text.literal(headers[page]), left + 15, top + 30, 0xFFFFFF, false);
        int y = top + 50;
        if (page == 0) {
            String[] ages = {"Ребёнок", "Подросток", "Взрослый", "Пожилой"};
            for (int i = 0; i < ages.length; i++) {
                int bi = i;
                this.addDrawableChild(ButtonWidget.builder(Text.literal((age == i ? "§a> " : "") + ages[i]),
                        b -> age = bi).dimensions(left + 15, y, 200, 20).build());
                y += 22;
            }
        } else if (page == 1) {
            String[] muts = {"Обычный", "Эльф", "Сиамские близнецы", "Демон", "Кот", "Крылья", "Великан", "Карлик"};
            for (int i = 0; i < muts.length; i++) {
                int bi = i;
                this.addDrawableChild(ButtonWidget.builder(Text.literal((mutation == i ? "§a> " : "") + muts[i]),
                        b -> mutation = bi).dimensions(left + 15, y, 240, 20).build());
                y += 22;
            }
        } else if (page == 2) {
            String[] pro = {"Военный", "Хирург", "Охотник", "Шахтёр", "Бродяга", "Наследник"};
            for (int i = 0; i < pro.length; i++) {
                int bi = i;
                this.addDrawableChild(ButtonWidget.builder(Text.literal((profession == i ? "§a> " : "") + pro[i]),
                        b -> profession = bi).dimensions(left + 15, y, 240, 20).build());
                y += 22;
            }
        } else if (page == 3) {
            context.drawText(textRenderer, Text.literal("§7Выберите до 3 черт (кнопки ниже — в разработке, выберите вручную в игре)"),
                    left + 15, y, 0xAAAAAA, false);
        } else if (page == 4) {
            context.drawText(textRenderer, Text.literal("§7Обычные и возрастные болезни — открываются по ходу игры."),
                    left + 15, y, 0xAAAAAA, false);
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
