package com.hvn.worldbelow.registry;

import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class WorldBelowFluids {
    public static final String MODID = "worldbelow";

    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, MODID);
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, MODID);

    public static final DeferredHolder<FluidType, FluidType> ICHOR_TYPE = FLUID_TYPES.register("ichor", id -> new FluidType(FluidType.Properties.create()
            .descriptionId(Util.makeDescriptionId("fluid",id))
            .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL_LAVA)
            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY_LAVA)
            .canDrown(true)
            .canSwim(true)
            .lightLevel(5)
    ));

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> ICHOR = FLUIDS.register("ichor", () -> new BaseFlowingFluid.Source(WorldBelowFluids.ICHOR_PROPERTIES));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_ICHOR = FLUIDS.register("flowing_ichor", () -> new BaseFlowingFluid.Flowing(WorldBelowFluids.ICHOR_PROPERTIES));
    public static final BaseFlowingFluid.Properties ICHOR_PROPERTIES = new BaseFlowingFluid.Properties(ICHOR_TYPE, ICHOR, FLOWING_ICHOR)
            .bucket(WorldBelowItems.ICHOR_BUCKET)
            .block(WorldBelowBlocks.ICHOR_BLOCK);
}
