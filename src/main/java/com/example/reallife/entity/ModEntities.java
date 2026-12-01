package com.example.reallife.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static EntityType<DoctorEntity> DOCTOR = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier("reallife", "doctor"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, DoctorEntity::new)
                    .dimensions(EntityDimensions.fixed(0.6f, 1.95f))
                    .build()
    );

    public static void register() {
    }
}
