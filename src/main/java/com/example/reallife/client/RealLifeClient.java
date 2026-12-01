package com.example.reallife.client;

import com.example.reallife.entity.ModEntities;
import com.example.reallife.network.RealLifeNetworking;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.util.Identifier;

public class RealLifeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.DOCTOR, ctx ->
                new BipedEntityRenderer<com.example.reallife.entity.DoctorEntity,
                        BipedEntityModel<com.example.reallife.entity.DoctorEntity>>(
                        ctx,
                        new BipedEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER)),
                        0.5f) {
                    @Override
                    public Identifier getTexture(com.example.reallife.entity.DoctorEntity e) {
                        return new Identifier("reallife", "textures/entity/doctor.png");
                    }
                });

        ClientPlayNetworking.registerGlobalReceiver(RealLifeNetworking.OPEN_EDITOR,
                (client, handler, buf, sender) -> client.execute(() -> client.setScreen(new CharacterCreatorScreen())));
        ClientPlayNetworking.registerGlobalReceiver(RealLifeNetworking.OPEN_DOCTOR,
                (client, handler, buf, sender) -> client.execute(() -> client.setScreen(new DoctorShopScreen())));

        HudRenderCallback.EVENT.register(new BodyHud());
    }
}
