package com.hvn.worldbelow.registry;

import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


public class WorldBelowItems {
    public static final String MODID = "worldbelow";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<SequencedAssemblyItem> INCOMPLETE_ECHO_SHARD = ITEMS.registerItem("incomplete_echo_shard", SequencedAssemblyItem::new);
    public static final DeferredItem<SequencedAssemblyItem> INCOMPLETE_DISC_FRAGMENT = ITEMS.registerItem("incomplete_disc_fragment", SequencedAssemblyItem::new);

    public static final DeferredItem<Item> DEEPSLATE_GRIT = ITEMS.registerSimpleItem("deepslate_grit");
    public static final DeferredItem<Item> DEEPSLATE_ALLOY = ITEMS.registerSimpleItem("deepslate_alloy");
    public static final DeferredItem<Item> RAW_VIBRACHIO = ITEMS.registerSimpleItem("raw_vibrachio");
    public static final DeferredItem<Item> VIBRACHIUM = ITEMS.registerSimpleItem("vibrachium");
    public static final DeferredItem<Item> RESONANCE = ITEMS.registerSimpleItem("resonance");
    public static final DeferredItem<BucketItem> ICHOR_BUCKET = ITEMS.registerItem("ichor_bucket", props -> new BucketItem(WorldBelowFluids.ICHOR.get(), props.craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<BlockItem> DEEPSLATE_ALLOY_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("deepslate_alloy_block", WorldBelowBlocks.DEEPSLATE_ALLOY_BLOCK);
    public static final DeferredItem<BlockItem> DEEPSLATE_CASING_ITEM = ITEMS.registerSimpleBlockItem("deepslate_casing", WorldBelowBlocks.DEEPSLATE_CASING);
    public static final DeferredItem<BlockItem> VIBRACHIO_ORE_ITEM = ITEMS.registerSimpleBlockItem("vibrachio_ore", WorldBelowBlocks.VIBRACHIO_ORE);
}
