/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.api.internal.interfaces;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public interface IWorld {
    public boolean isHole(BlockPos var1, boolean var2);

    public boolean isSafeHole(BlockPos var1, boolean var2);

    public boolean isUnsafeHole(BlockPos var1, boolean var2);

    public BlockPos findDoubleHole(BlockPos var1);

    public BlockPos findSafeDoubleHole(BlockPos var1);

    public BlockPos findUnsafeDoubleHole(BlockPos var1);

    public boolean isAir(BlockPos var1);

    public boolean isClear(BlockPos var1, int var2);

    public boolean isReplaceable(BlockPos var1);

    public boolean blocksMovement(BlockPos var1);

    public boolean isSolidBlock(BlockPos var1);

    public BlockState getBlockState(BlockPos var1);

    public Block getBlock(BlockPos var1);

    public double getBlastResistance(BlockPos var1);

    public boolean isUnbreakable(BlockPos var1);

    public boolean canBreak(BlockPos var1);

    public boolean canPlaceAt(BlockPos var1);

    public boolean isValidPlacement(BlockPos var1, Block var2);

    public boolean isInWorldBounds(BlockPos var1);

    public boolean isRegionLoaded(BlockPos var1);

    public int getRenderDistance();

    public boolean isInRenderDistance(BlockPos var1);

    public boolean canMine(BlockPos var1);

    public float getHardness(BlockPos var1);

    public boolean isBeingMined(BlockPos var1, boolean var2);

    public boolean hasBlockEntity(BlockPos var1);

    public BlockEntity getBlockEntity(BlockPos var1);

    public Iterable getBlockEntities();

    public Vec3 findVisiblePointOnBlock(BlockPos var1, Vec3 var2);
}

