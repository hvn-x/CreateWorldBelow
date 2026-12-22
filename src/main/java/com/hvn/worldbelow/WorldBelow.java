package com.hvn.worldbelow;

import com.hvn.worldbelow.registry.WorldBelowBlocks;
import com.hvn.worldbelow.registry.WorldBelowFluids;
import com.hvn.worldbelow.registry.WorldBelowItems;
// import com.hvn.worldbelow.registry.WorldBelowProcessing;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(WorldBelow.MODID)
public class WorldBelow {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "worldbelow";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    // Create a Deferred Register to hold Blocks which will all be registered under the "worldbelow" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "worldbelow" namespace
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "worldbelow" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Creates a creative tab with the id "worldbelow:example_tab" for the example item, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("world_below", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.worldbelow")) //The language key for the title of your CreativeModeTab
            .icon(() -> WorldBelowItems.DEEPSLATE_CASING_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                WorldBelowItems.ITEMS.getEntries().forEach(item -> {
                            if (!(item.get() instanceof SequencedAssemblyItem)) {
                                output.accept(item.get());
                            }
                }
                );
            }).build());


    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public WorldBelow(IEventBus modEventBus, ModContainer modContainer) {
        // Register the Deferred Register to the mod event bus so blocks get registered
        BLOCKS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ITEMS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so tabs get registered
        CREATIVE_MODE_TABS.register(modEventBus);

        WorldBelowItems.ITEMS.register(modEventBus);
        WorldBelowBlocks.BLOCKS.register(modEventBus);
        WorldBelowFluids.FLUIDS.register(modEventBus);
        WorldBelowFluids.FLUID_TYPES.register(modEventBus);
//        WorldBelowProcessing.FAN_TYPES.register(modEventBus);
//        WorldBelowProcessing.RECIPE_TYPES.register(modEventBus);
//        WorldBelowProcessing.RECIPE_SERIALIZER.register(modEventBus);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (WorldBelow) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        // NeoForge.EVENT_BUS.register(this);
    }
}
