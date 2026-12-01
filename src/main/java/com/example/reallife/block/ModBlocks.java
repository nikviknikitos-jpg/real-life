package com.example.reallife.block;

import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static Block HOSPITAL_CROSS;

    public static void register() {
        HOSPITAL_CROSS = Registry.register(Registries.BLOCK,
                new Identifier("reallife", "hospital_cross"),
                new Block(FabricBlockSettings.create().strength(2f).luminance(s -> 8)));
        Registry.register(Registries.ITEM, new Identifier("reallife", "hospital_cross"),
                new BlockItem(HOSPITAL_CROSS, new Item.Settings()));
    }
}
