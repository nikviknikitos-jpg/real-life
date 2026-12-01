package com.example.reallife.world;

import com.example.reallife.block.ModBlocks;
import com.example.reallife.entity.ModEntities;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class HospitalSpawner {
    public static void spawn(PlayerEntity p) {
        if (!(p instanceof ServerPlayerEntity sp) || !(p.getWorld() instanceof ServerWorld sw)) return;
        BlockPos base = sp.getBlockPos();
        for (int x = -5; x <= 5; x++) for (int z = -5; z <= 5; z++) for (int y = 0; y < 5; y++) {
            boolean wall = Math.abs(x) == 5 || Math.abs(z) == 5 || y == 0 || y == 4;
            if (wall) {
                sw.setBlockState(base.add(x, y, z), Blocks.WHITE_CONCRETE.getDefaultState());
            } else {
                sw.setBlockState(base.add(x, y, z), Blocks.AIR.getDefaultState());
            }
        }
        sw.setBlockState(base.add(0, 5, 0), ModBlocks.HOSPITAL_CROSS.getDefaultState());
        var doc = ModEntities.DOCTOR.create(sw);
        if (doc != null) {
            doc.refreshPositionAndAngles(base.getX() + 0.5, base.getY() + 1, base.getZ() + 0.5, 0, 0);
            sw.spawnEntity(doc);
        }
        sp.sendMessage(net.minecraft.text.Text.literal("§aБольница создана рядом."), false);
    }
}
