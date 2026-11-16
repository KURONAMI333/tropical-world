package com.kuronami.oceanworld.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

/**
 * Shallow reef shelf: fills water columns in a disc so every reef block rests on the
 * seabed, with the top layer flush with the water surface.
 *
 * <p>Each column is handled on its own by reading the blocks at the sea surface and below, so
 * the fill follows a sloping seabed instead of sitting at one fixed Y like
 * {@code minecraft:disk}. A column is filled from the seabed up to the water surface; the
 * block below the lowest reef block is always the seabed, so no reef block can be left
 * floating over water. Columns deeper than {@code max_water_depth}, or whose surface block
 * is not open water (ice, land, ponds above the sea), are skipped.
 *
 * <p>JSON: {@code {"type":"ocean_world:reef_shelf","config":{"state_provider":{...},
 * "radius":{"type":"minecraft:uniform","min_inclusive":2,"max_inclusive":4},
 * "max_water_depth":8}}}.
 */
public class ReefShelfFeature extends Feature<ReefShelfFeature.Config> {

    public record Config(BlockStateProvider stateProvider, IntProvider radius,
                         int maxWaterDepth) implements FeatureConfiguration {
        public static final Codec<Config> CODEC = RecordCodecBuilder.create(i -> i.group(
                BlockStateProvider.CODEC.fieldOf("state_provider").forGetter(Config::stateProvider),
                IntProvider.codec(1, 16).fieldOf("radius").forGetter(Config::radius),
                Codec.intRange(1, 32).fieldOf("max_water_depth").forGetter(Config::maxWaterDepth)
        ).apply(i, Config::new));
    }

    public ReefShelfFeature() {
        this(Config.CODEC);
    }

    public ReefShelfFeature(Codec<Config> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<Config> context) {
        Config config = context.config();
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();

        int radius = config.radius().sample(random);
        int maxDepth = config.maxWaterDepth();
        int surfaceY = level.getSeaLevel();
        int minY = level.getMinBuildHeight();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int placed = 0;

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                if (dx * dx + dz * dz > radius * radius) {
                    continue;
                }
                int x = origin.getX() + dx;
                int z = origin.getZ() + dz;
                // Only columns whose top block at sea level is open water (skip land, ice, ponds
                // that do not reach the sea surface). The column is measured by reading blocks
                // instead of the *_WG heightmaps, which are not updated after the carver stage
                // and can point at water that a carver has since opened up.
                int top = surfaceY - 1;
                pos.set(x, top, z);
                if (!level.getBlockState(pos).is(Blocks.WATER)) {
                    continue;
                }
                int floor = top;
                while (floor > minY && level.getBlockState(pos.set(x, floor, z)).is(Blocks.WATER)) {
                    floor--;
                }
                floor++;
                if (top - floor + 1 > maxDepth) {
                    continue;
                }
                // Fill the whole water column so the lowest reef block always rests on the seabed.
                for (int y = floor; y <= top; y++) {
                    pos.set(x, y, z);
                    level.setBlock(pos, config.stateProvider().getState(random, pos), 2);
                    this.markAboveForPostProcessing(level, pos);
                    placed++;
                }
            }
        }

        return placed > 0;
    }
}
