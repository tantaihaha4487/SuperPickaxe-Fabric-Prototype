package net.thanachot.superpickaxeFabricPrototype.event;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.thanachot.superpickaxeFabricPrototype.item.custom.SuperPickaxeItem;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;

public class SuperPickaxeUsageEvent implements PlayerBlockBreakEvents.Before {

    private static final Set<BlockPos> HARVESTED_BLOCK = new HashSet<>();

    @Override
    public boolean beforeBlockBreak(World world, PlayerEntity playerEntity, BlockPos blockPos, BlockState blockState,
                                    @Nullable BlockEntity blockEntity) {
        ItemStack itemInMainHand = playerEntity.getMainHandStack();

        if (itemInMainHand.getItem() instanceof SuperPickaxeItem superPickaxeItem
                && playerEntity instanceof ServerPlayerEntity serverPlayer) {
            if (HARVESTED_BLOCK.contains(blockPos))
                return true;

            for (BlockPos pos : SuperPickaxeItem.getBlocksToBeDestroyed(1, blockPos, serverPlayer)) {
                if (blockPos.equals(pos)
                        || !superPickaxeItem.isCorrectForDrops(itemInMainHand, world.getBlockState(pos)))
                    continue;

                HARVESTED_BLOCK.add(pos);
                serverPlayer.interactionManager.tryBreakBlock(pos);
                HARVESTED_BLOCK.remove(pos);
            }
        }
        return true;
    }
}
