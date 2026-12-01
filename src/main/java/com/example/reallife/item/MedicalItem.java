package com.example.reallife.item;

import com.example.reallife.progress.CharacterState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class MedicalItem extends Item {
    public enum Kind { BANDAGE, MEDKIT, SPLINT, ALLERGY_PILLS, INHALER, GLASSES, ARM_PROSTHETIC, LEG_PROSTHETIC }
    private final Kind kind;
    public MedicalItem(Settings s, Kind k) { super(s); this.kind = k; }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient && user instanceof ServerPlayerEntity sp) {
            ItemStack stack = sp.getStackInHand(hand);
            switch (kind) {
                case BANDAGE -> CharacterState.useBandage(sp);
                case MEDKIT -> CharacterState.useMedkit(sp);
                case SPLINT -> CharacterState.useSplint(sp);
                case ALLERGY_PILLS -> CharacterState.useAllergyPills(sp);
                case INHALER -> CharacterState.useInhaler(sp);
                case GLASSES -> CharacterState.equipGlasses(sp);
                case ARM_PROSTHETIC -> CharacterState.equipArmProsthetic(sp);
                case LEG_PROSTHETIC -> CharacterState.equipLegProsthetic(sp);
            }
            stack.decrement(1);
        }
        return TypedActionResult.success(user.getStackInHand(hand));
    }
}
