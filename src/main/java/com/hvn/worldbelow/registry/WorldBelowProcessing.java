//package com.hvn.worldbelow.registry;
//
//import com.hvn.worldbelow.processing.sculking.SculkingRecipe;
//import com.hvn.worldbelow.processing.sculking.SculkingType;
//import com.hvn.worldbelow.processing.soulinfusing.SoulInfusingRecipe;
//import com.hvn.worldbelow.processing.soulinfusing.SoulInfusingType;
//import com.simibubi.create.api.registry.CreateRegistries;
//import com.simibubi.create.content.kinetics.fan.processing.FanProcessingType;
//import com.simibubi.create.content.processing.recipe.StandardProcessingRecipe;
//import net.minecraft.core.registries.Registries;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.world.item.crafting.RecipeSerializer;
//import net.minecraft.world.item.crafting.RecipeType;
//import net.neoforged.neoforge.registries.DeferredHolder;
//import net.neoforged.neoforge.registries.DeferredRegister;
//
//public class WorldBelowProcessing {
//    public static final String MODID = "worldbelow";
//
//    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
//            DeferredRegister.create(Registries.RECIPE_TYPE, MODID);
//    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZER =
//            DeferredRegister.create(Registries.RECIPE_SERIALIZER, MODID);
//
//    public static final DeferredHolder<RecipeType<?>, RecipeType<SoulInfusingRecipe>> SOULINFUSING_TYPE =
//        RECIPE_TYPES.register("soulinfusing", () ->
//            RecipeType.simple(ResourceLocation.fromNamespaceAndPath(MODID, "soulinfusing")));
//    public static final DeferredHolder<RecipeSerializer<?>, StandardProcessingRecipe.Serializer<SoulInfusingRecipe>> SOULINFUSING_SERIALIZER =
//            RECIPE_SERIALIZER.register("soulinfusing", () ->
//                    new StandardProcessingRecipe.Serializer<>(SoulInfusingRecipe::new));
//
//    public static final DeferredHolder<RecipeType<?>, RecipeType<SculkingRecipe>> SCULKING_TYPE =
//            RECIPE_TYPES.register("sculking", () ->
//                    RecipeType.simple(ResourceLocation.fromNamespaceAndPath(MODID, "sculking")));
//    public static final DeferredHolder<RecipeSerializer<?>, StandardProcessingRecipe.Serializer<SculkingRecipe>> SCULKING_SERIALIZER =
//            RECIPE_SERIALIZER.register("sculking", () ->
//                    new StandardProcessingRecipe.Serializer<>(SculkingRecipe::new));
//
//    public static final DeferredRegister<FanProcessingType> FAN_TYPES = DeferredRegister.create(CreateRegistries.FAN_PROCESSING_TYPE, MODID);
//
//    public static final DeferredHolder<FanProcessingType, SoulInfusingType> SOUL_INFUSING = FAN_TYPES.register("soul_infusing", SoulInfusingType::new);
//    public static final DeferredHolder<FanProcessingType, SculkingType> SCULKING = FAN_TYPES.register("sculking", SculkingType::new);
//}
