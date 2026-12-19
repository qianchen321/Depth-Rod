package dev.depthrod;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;

public class DepthRodItem extends Item {
    public DepthRodItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient()) {
            boolean bottomMode = user.getStackInHand(hand)
                    .getOrDefault(DepthRodMod.BOTTOM_MODE, false);

            BlockHitResult hit = raycast(world, user, bottomMode
                    ? RaycastContext.FluidHandling.NONE
                    : RaycastContext.FluidHandling.WATER);

            BlockPos pos = hit.getBlockPos();
            if (hit.getType() == HitResult.Type.BLOCK && !bottomMode) {
                int depth = countDownWaterDepth(world, pos);
                if (depth > 0) {
                    user.sendMessage(Text.translatable("message.depth_rod.depth", depth), false);
                }
            }else if(hit.getType() == HitResult.Type.BLOCK && bottomMode) {
                int depth = countUpWaterDepth(world, pos);
                if (depth > 0) {
                    user.sendMessage(Text.translatable("message.depth_rod.depth", depth), false);
                }
            }
        }
        return TypedActionResult.success(user.getStackInHand(hand), world.isClient());
    }

    private static int countDownWaterDepth(World world, BlockPos surface){
        int depth = 0;
        while (surface.getY() >= world.getBottomY()
                && world.getFluidState(surface).isIn(FluidTags.WATER)) {
            depth++;
            surface = surface.down();
        }
        return depth;
    }

    private static int countUpWaterDepth(World world, BlockPos bottom){
        int depth = 0;
        while (bottom.getY() + 1 < world.getTopY()
                && world.getFluidState(bottom.up()).isIn(FluidTags.WATER)) {
            depth++;
            bottom = bottom.up();
        }
        return depth;
    }
}