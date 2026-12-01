package com.example.reallife.progress;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class CharacterState {
    public static class Body {
        public int age = 2, build = 1, eyeColor = 0, scars = 0, mutation = 0, profession = 0;
        public int[] buffs = new int[3];
        public int disease = -1;
        public int headHp = 100, chestHp = 100, leftArmHp = 100, rightArmHp = 100, leftLegHp = 100, rightLegHp = 100;
        public int bleedingLevel = 0;
        public boolean brokenLegs = false;
        public boolean missingLeftArm = false, missingRightArm = false, missingLeftLeg = false, missingRightLeg = false;
        public boolean hasArmProsthetic = false, hasLegProsthetic = false;
        public boolean bandaged = false;
        public boolean wearingGlasses = false;
        public int allergyTicks = 0;
        public int asthmaTicks = 0;
    }

    public static final Map<UUID, Body> BODIES = new ConcurrentHashMap<>();

    public static Body get(ServerPlayerEntity p) {
        return BODIES.computeIfAbsent(p.getUuid(), k -> new Body());
    }

    public static Body getServerSafe(net.minecraft.entity.player.PlayerEntity p) {
        return BODIES.get(p.getUuid());
    }

    public static void onJoin(ServerPlayerEntity p) { get(p); }

    public static void tickServer(ServerWorld world) {
        for (ServerPlayerEntity p : world.getPlayers()) {
            Body b = get(p);
            if (b.bleedingLevel > 0 && p.age % 40 == 0) {
                p.damage(world.getDamageSources().generic(), b.bleedingLevel);
            }
            if (b.brokenLegs) {
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 40, 1, false, false));
            }
            if (b.allergyTicks > 0) {
                b.allergyTicks--;
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 20, 0, false, false));
            }
            if (b.wearingGlasses) {
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 40, 0, false, false));
            }
        }
    }

    public static void useBandage(ServerPlayerEntity p) {
        Body b = get(p);
        b.bleedingLevel = Math.max(0, b.bleedingLevel - 1);
        b.bandaged = true;
        p.heal(2f);
        p.sendMessage(Text.literal("§aБинт наложен."), true);
    }
    public static void useMedkit(ServerPlayerEntity p) {
        Body b = get(p);
        b.bleedingLevel = 0;
        b.headHp = Math.min(100, b.headHp + 40);
        b.chestHp = Math.min(100, b.chestHp + 40);
        b.leftArmHp = Math.min(100, b.leftArmHp + 40);
        b.rightArmHp = Math.min(100, b.rightArmHp + 40);
        p.heal(6f);
        p.sendMessage(Text.literal("§aАптечка использована."), true);
    }
    public static void useSplint(ServerPlayerEntity p) {
        get(p).brokenLegs = false;
        p.sendMessage(Text.literal("§aШина установлена."), true);
    }
    public static void useAllergyPills(ServerPlayerEntity p) {
        get(p).allergyTicks = 0;
        p.sendMessage(Text.literal("§aАллергия подавлена."), true);
    }
    public static void useInhaler(ServerPlayerEntity p) {
        get(p).asthmaTicks = 0;
        p.sendMessage(Text.literal("§aДыхание восстановлено."), true);
    }
    public static void equipGlasses(ServerPlayerEntity p) {
        get(p).wearingGlasses = true;
        p.sendMessage(Text.literal("§aОчки надеты."), true);
    }
    public static void equipArmProsthetic(ServerPlayerEntity p) {
        get(p).hasArmProsthetic = true;
        p.sendMessage(Text.literal("§aПротез руки установлен."), true);
    }
    public static void equipLegProsthetic(ServerPlayerEntity p) {
        get(p).hasLegProsthetic = true;
        p.sendMessage(Text.literal("§aПротез ноги установлен."), true);
    }
}
