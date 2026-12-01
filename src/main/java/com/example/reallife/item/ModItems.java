package com.example.reallife.item;

import com.example.reallife.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItems {
    public static Item BANDAGE, MEDKIT, SPLINT, ALLERGY_PILLS, INHALER, GLASSES,
            ARM_PROSTHETIC, LEG_PROSTHETIC;
    public static ItemGroup TAB;

    public static void register() {
        BANDAGE = reg("bandage", new MedicalItem(new Item.Settings(), MedicalItem.Kind.BANDAGE));
        MEDKIT = reg("medkit", new MedicalItem(new Item.Settings(), MedicalItem.Kind.MEDKIT));
        SPLINT = reg("splint", new MedicalItem(new Item.Settings(), MedicalItem.Kind.SPLINT));
        ALLERGY_PILLS = reg("allergy_pills", new MedicalItem(new Item.Settings(), MedicalItem.Kind.ALLERGY_PILLS));
        INHALER = reg("inhaler", new MedicalItem(new Item.Settings(), MedicalItem.Kind.INHALER));
        GLASSES = reg("glasses", new MedicalItem(new Item.Settings(), MedicalItem.Kind.GLASSES));
        ARM_PROSTHETIC = reg("arm_prosthetic", new MedicalItem(new Item.Settings(), MedicalItem.Kind.ARM_PROSTHETIC));
        LEG_PROSTHETIC = reg("leg_prosthetic", new MedicalItem(new Item.Settings(), MedicalItem.Kind.LEG_PROSTHETIC));

        TAB = Registry.register(Registries.ITEM_GROUP, new Identifier("reallife", "reallife_tab"),
                FabricItemGroup.builder()
                        .displayName(Text.translatable("itemGroup.reallife.reallife_tab"))
                        .icon(() -> new ItemStack(MEDKIT))
                        .entries((ctx, entries) -> {
                            entries.add(BANDAGE);
                            entries.add(MEDKIT);
                            entries.add(SPLINT);
                            entries.add(ALLERGY_PILLS);
                            entries.add(INHALER);
                            entries.add(GLASSES);
                            entries.add(ARM_PROSTHETIC);
                            entries.add(LEG_PROSTHETIC);
                            entries.add(ModBlocks.HOSPITAL_CROSS.asItem());
                        }).build());
    }

    private static Item reg(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier("reallife", name), item);
    }
}
