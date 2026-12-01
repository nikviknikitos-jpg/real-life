package com.example.reallife.network;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public class RealLifeNetworking {
    public static final Identifier OPEN_EDITOR = new Identifier("reallife", "open_editor");
    public static final Identifier OPEN_DOCTOR = new Identifier("reallife", "open_doctor");
    public static final Identifier SUBMIT_CHAR = new Identifier("reallife", "submit_char");

    public static void registerCommon() {
        ServerPlayNetworking.registerGlobalReceiver(SUBMIT_CHAR, (server, player, handler, buf, sender) -> {
            int age = buf.readInt();
            int build = buf.readInt();
            int eye = buf.readInt();
            int mutation = buf.readInt();
            int profession = buf.readInt();
            server.execute(() -> {
                var body = com.example.reallife.progress.CharacterState.get(player);
                body.age = age;
                body.build = build;
                body.eyeColor = eye;
                body.mutation = mutation;
                body.profession = profession;
                player.sendMessage(net.minecraft.text.Text.literal("§aПерсонаж сохранён!"), false);
            });
        });
    }

    public static void openEditor(ServerPlayerEntity p) {
        if (!ServerPlayNetworking.canSend(p, OPEN_EDITOR)) return;
        PacketByteBuf buf = PacketByteBufs.create();
        ServerPlayNetworking.send(p, OPEN_EDITOR, buf);
    }
    public static void openDoctorShop(ServerPlayerEntity p) {
        if (!ServerPlayNetworking.canSend(p, OPEN_DOCTOR)) return;
        PacketByteBuf buf = PacketByteBufs.create();
        ServerPlayNetworking.send(p, OPEN_DOCTOR, buf);
    }
}
