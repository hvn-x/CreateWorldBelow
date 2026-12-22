//package com.hvn.worldbelow.processing.sculking;
//
//import com.hvn.worldbelow.processing.soulinfusing.SoulInfusingTypeInfo;
//import com.simibubi.create.content.processing.recipe.ProcessingRecipeParams;
//import com.simibubi.create.content.processing.recipe.StandardProcessingRecipe;
//import net.minecraft.world.item.crafting.SingleRecipeInput;
//import net.minecraft.world.level.Level;
//
//public class SculkingRecipe extends StandardProcessingRecipe<SingleRecipeInput> {
//    public SculkingRecipe(ProcessingRecipeParams params) {
//        super(SculkingTypeInfo.INSTANCE, params);
//    }
//
//    @Override
//    public boolean matches(SingleRecipeInput input, Level level) {
//        if (input.isEmpty()) return false;
//        return ingredients.get(0).test(input.getItem(0));
//    }
//
//    @Override
//    protected int getMaxInputCount() { return 1; }
//
//    @Override
//    protected int getMaxOutputCount() { return 12; }
//}
