//package com.hvn.worldbelow.processing.soulinfusing;
//
//import com.hvn.worldbelow.WorldBelow;
//import com.hvn.worldbelow.registry.WorldBelowProcessing;
//import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.world.item.crafting.Recipe;
//import net.minecraft.world.item.crafting.RecipeInput;
//import net.minecraft.world.item.crafting.RecipeSerializer;
//import net.minecraft.world.item.crafting.RecipeType;
//
//public class SoulInfusingTypeInfo implements IRecipeTypeInfo {
//    public static final SoulInfusingTypeInfo INSTANCE = new SoulInfusingTypeInfo();
//
//    @Override
//    public ResourceLocation getId() {
//        return ResourceLocation.fromNamespaceAndPath(WorldBelow.MODID, "soulinfusing");
//    }
//
//    @SuppressWarnings("unchecked")
//    @Override
//    public <T extends RecipeSerializer<?>> T getSerializer() {
//        return (T) WorldBelowProcessing.SOULINFUSING_SERIALIZER.get();
//    }
//
//    @SuppressWarnings("unchecked")
//    @Override
//    public <I extends RecipeInput, R extends Recipe<I>> RecipeType<R> getType() {
//        return (RecipeType<R>) WorldBelowProcessing.SOULINFUSING_TYPE.get();
//    }
//}
