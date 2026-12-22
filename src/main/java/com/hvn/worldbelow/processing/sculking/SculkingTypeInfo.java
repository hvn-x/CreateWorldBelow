//package com.hvn.worldbelow.processing.sculking;
//
//import com.hvn.worldbelow.WorldBelow;
//import com.hvn.worldbelow.processing.soulinfusing.SoulInfusingTypeInfo;
//import com.hvn.worldbelow.registry.WorldBelowProcessing;
//import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.world.item.crafting.Recipe;
//import net.minecraft.world.item.crafting.RecipeInput;
//import net.minecraft.world.item.crafting.RecipeSerializer;
//import net.minecraft.world.item.crafting.RecipeType;
//
//public class SculkingTypeInfo implements IRecipeTypeInfo {
//    public static final SculkingTypeInfo INSTANCE = new SculkingTypeInfo();
//
//    @Override
//    public ResourceLocation getId() {
//        return ResourceLocation.fromNamespaceAndPath(WorldBelow.MODID, "sculking");
//    }
//
//    @SuppressWarnings("unchecked")
//    @Override
//    public <T extends RecipeSerializer<?>> T getSerializer() {
//        return (T) WorldBelowProcessing.SCULKING_SERIALIZER.get();
//    }
//
//    @SuppressWarnings("unchecked")
//    @Override
//    public <I extends RecipeInput, R extends Recipe<I>> RecipeType<R> getType() {
//        return (RecipeType<R>) WorldBelowProcessing.SCULKING_TYPE.get();
//    }
//}
