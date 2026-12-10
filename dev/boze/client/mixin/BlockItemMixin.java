/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.misc.NoGhostBlocks;
import dev.boze.client.utils.state.BooleanState4;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={BlockItem.class})
public class BlockItemMixin {
    private static final long a = 80268789379567L;

    @Redirect(method={"canPlace"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/level/Level;isUnobstructed(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Z"))
    private boolean redirectCanPlace(Level level, BlockState blockState, BlockPos blockPos, CollisionContext collisionContext) {
        List list;
        VoxelShape voxelShape = blockState.getCollisionShape((BlockGetter)level, blockPos, collisionContext);
        Entity entity2 = null;
        if (BooleanState4.b && !(list = level.getEntities((Entity)null, new AABB(blockPos), entity -> entity instanceof EndCrystal)).isEmpty()) {
            entity2 = (Entity)list.get(0);
        }
        return voxelShape.isEmpty() || level.isUnobstructed(entity2, voxelShape.move((double)blockPos.getX(), (double)blockPos.getY(), (double)blockPos.getZ()));
    }

    @Inject(method={"place(Lnet/minecraft/world/item/context/BlockPlaceContext;)Lnet/minecraft/world/InteractionResult;"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/context/BlockPlaceContext;getClickedPos()Lnet/minecraft/core/BlockPos;")}, cancellable=true)
    private void onPlace(BlockPlaceContext blockPlaceContext, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x30F8E75B0604L;
        
        if (ZkmStringPool.a("\u00fd", (Object)NoGhostBlocks.x, (Object)new Object[0], (long)8175331695002278121L, (long)l) != false) {
            callbackInfoReturnable.setReturnValue((Object)InteractionResult.SUCCESS);
        }
    
    }
}

