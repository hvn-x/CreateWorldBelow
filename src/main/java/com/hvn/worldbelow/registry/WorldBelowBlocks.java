package com.hvn.worldbelow.registry;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class WorldBelowBlocks {
    public static final String MODID = "worldbelow";

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);

    public static final DeferredBlock<Block> DEEPSLATE_CASING = BLOCKS.registerSimpleBlock("deepslate_casing", BlockBehaviour.Properties.of()
            .strength(3f, 12f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.NETHER_WOOD));
    public static final DeferredBlock<Block> DEEPSLATE_ALLOY_BLOCK = BLOCKS.registerSimpleBlock("deepslate_alloy_block", BlockBehaviour.Properties.of()
            .strength(3f, 12f)
            .requiresCorrectToolForDrops());
    public static final DeferredBlock<Block> VIBRACHIO_ORE = BLOCKS.register("vibrachio_ore", () -> new DropExperienceBlock(
            UniformInt.of(2, 5),
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));
    public static final DeferredBlock<LiquidBlock> ICHOR_BLOCK = BLOCKS.register("ichor", () ->
            new LiquidBlock(WorldBelowFluids.ICHOR.get(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)));
}
