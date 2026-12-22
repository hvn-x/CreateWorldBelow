//package com.hvn.worldbelow.processing.sculking;
//
//import com.hvn.worldbelow.processing.soulinfusing.SoulInfusingRecipe;
//import com.hvn.worldbelow.registry.WorldBelowFluids;
//import com.hvn.worldbelow.registry.WorldBelowProcessing;
//import com.simibubi.create.content.kinetics.fan.processing.FanProcessingType;
//import com.simibubi.create.foundation.recipe.RecipeApplier;
//import net.minecraft.core.BlockPos;
//import net.minecraft.core.particles.ParticleTypes;
//import net.minecraft.util.RandomSource;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.crafting.RecipeHolder;
//import net.minecraft.world.item.crafting.SingleRecipeInput;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.level.block.Blocks;
//import net.minecraft.world.level.block.state.BlockState;
//import net.minecraft.world.phys.Vec3;
//
//import javax.annotation.Nullable;
//import java.util.List;
//import java.util.Optional;
//
//public class SculkingType implements FanProcessingType {
//    private Optional<RecipeHolder<SculkingRecipe>> findRecipe(ItemStack stack, Level level) {
//        return level.getRecipeManager().getRecipeFor(
//                WorldBelowProcessing.SCULKING_TYPE.get(),
//                new SingleRecipeInput(stack),
//                level);
//    }
//
//    @Override
//    public boolean isValidAt(Level level, BlockPos pos) {
//        BlockState state = level.getBlockState(pos);
//        return state.is(Blocks.SCULK_SENSOR);
//    }
//
//    @Override
//    public int getPriority() {
//        return 350;
//    }
//
//    @Override
//    public boolean canProcess(ItemStack stack, Level level) {
//        return findRecipe(stack, level).isPresent();
//    }
//
//    @Override
//    public @Nullable List<ItemStack> process(ItemStack stack, Level level) {
//        return findRecipe(stack, level)
//                .map(holder -> RecipeApplier.applyRecipeOn(level, stack, holder.value(), true))
//                .orElse(null);
//    }
//
//    @Override
//    public void spawnProcessingParticles(Level level, Vec3 pos) {
//        if (level.random.nextInt(8) != 0) return;
//        level.addParticle(ParticleTypes.SCULK_SOUL, pos.x, pos.y + 0.25, pos.z, 0, 1 / 16f, 0);
//    }
//
//    @Override
//    public void morphAirFlow(AirFlowParticleAccess particleAccess, RandomSource random) {
//        particleAccess.setColor(0x0E5A66);
//        particleAccess.setAlpha(1f);
//        if (random.nextFloat() < 1 / 32f) {
//            particleAccess.spawnExtraParticle(ParticleTypes.SCULK_SOUL, 0.125f);
//        }
//    }
//
//    @Override
//    public void affectEntity(Entity entity, Level level) {
//    }
//}
