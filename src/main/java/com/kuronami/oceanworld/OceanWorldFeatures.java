package com.kuronami.oceanworld;

import com.kuronami.oceanworld.feature.ReefShelfFeature;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

/** Feature types used by Ocean World's datapack (registered in {@code BuiltInRegistries.FEATURE}). */
public final class OceanWorldFeatures {

    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(BuiltInRegistries.FEATURE, OceanWorld.MODID);

    public static final Supplier<ReefShelfFeature> REEF_SHELF =
            FEATURES.register("reef_shelf", () -> new ReefShelfFeature());

    private OceanWorldFeatures() {}

    public static void register(IEventBus modBus) {
        FEATURES.register(modBus);
    }
}
