package com.example.reallife;

import com.example.reallife.block.ModBlocks;
import com.example.reallife.entity.ModEntities;
import com.example.reallife.item.ModItems;
import com.example.reallife.network.RealLifeNetworking;
import com.example.reallife.progress.CharacterState;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RealLifeMod implements ModInitializer {
    public static final String MODID = "reallife";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    @Override
    public void onInitialize() {
        ModEntities.register();
        ModBlocks.register();
        ModItems.register();
        FabricDefaultAttributeRegistry.register(ModEntities.DOCTOR,
                com.example.reallife.entity.DoctorEntity.createAttributes());
        RealLifeNetworking.registerCommon();
        ServerTickEvents.END_WORLD_TICK.register(CharacterState::tickServer);
        ServerPlayConnectionEvents.JOIN.register((h, s, srv) -> CharacterState.onJoin(h.getPlayer()));

        CommandRegistrationCallback.EVENT.register((d, ra, e) -> {
            d.register(CommandManager.literal("char_editor").executes(ctx -> {
                var p = ctx.getSource().getPlayer();
                if (p != null) {
                    RealLifeNetworking.openEditor(p);
                }
                return 1;
            }));
            d.register(CommandManager.literal("spawn_hospital").executes(ctx -> {
                var p = ctx.getSource().getPlayer();
                if (p != null) {
                    com.example.reallife.world.HospitalSpawner.spawn(p);
                }
                return 1;
            }));
        });
        LOGGER.info("RealLifeMod initialized");
    }
}
