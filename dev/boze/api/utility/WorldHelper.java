/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.api.utility;

import dev.boze.api.internal.Instances;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class WorldHelper {
    public static boolean isHole(BlockPos blockPos) {
        return Instances.getWorld().isHole(blockPos, false);
    }

    public static boolean isHole(BlockPos blockPos, boolean bl) {
        return Instances.getWorld().isHole(blockPos, bl);
    }

    public static boolean isSafeHole(BlockPos blockPos) {
        return Instances.getWorld().isSafeHole(blockPos, false);
    }

    public static boolean isSafeHole(BlockPos blockPos, boolean bl) {
        return Instances.getWorld().isSafeHole(blockPos, bl);
    }

    public static boolean isUnsafeHole(BlockPos blockPos) {
        return Instances.getWorld().isUnsafeHole(blockPos, false);
    }

    public static boolean isUnsafeHole(BlockPos blockPos, boolean bl) {
        return Instances.getWorld().isUnsafeHole(blockPos, bl);
    }

    public static BlockPos findDoubleHole(BlockPos blockPos) {
        return Instances.getWorld().findDoubleHole(blockPos);
    }

    public static BlockPos findSafeDoubleHole(BlockPos blockPos) {
        return Instances.getWorld().findSafeDoubleHole(blockPos);
    }

    public static BlockPos findUnsafeDoubleHole(BlockPos blockPos) {
        return Instances.getWorld().findUnsafeDoubleHole(blockPos);
    }

    public static boolean isAir(BlockPos blockPos) {
        return Instances.getWorld().isAir(blockPos);
    }

    public static boolean isClear(BlockPos blockPos, int n) {
        return Instances.getWorld().isClear(blockPos, n);
    }

    public static boolean isReplaceable(BlockPos blockPos) {
        return Instances.getWorld().isReplaceable(blockPos);
    }

    public static boolean blocksMovement(BlockPos blockPos) {
        return Instances.getWorld().blocksMovement(blockPos);
    }

    public static boolean isSolidBlock(BlockPos blockPos) {
        return Instances.getWorld().isSolidBlock(blockPos);
    }

    public static BlockState getBlockState(BlockPos blockPos) {
        return Instances.getWorld().getBlockState(blockPos);
    }

    public static Block getBlock(BlockPos blockPos) {
        return Instances.getWorld().getBlock(blockPos);
    }

    public static double getBlastResistance(BlockPos blockPos) {
        return Instances.getWorld().getBlastResistance(blockPos);
    }

    public static boolean isUnbreakable(BlockPos blockPos) {
        return Instances.getWorld().isUnbreakable(blockPos);
    }

    public static boolean canBreak(BlockPos blockPos) {
        return Instances.getWorld().canBreak(blockPos);
    }

    public static boolean canPlaceAt(BlockPos blockPos) {
        return Instances.getWorld().canPlaceAt(blockPos);
    }

    public static boolean isValidPlacement(BlockPos blockPos, Block block) {
        return Instances.getWorld().isValidPlacement(blockPos, block);
    }

    public static boolean isInWorldBounds(BlockPos blockPos) {
        return Instances.getWorld().isInWorldBounds(blockPos);
    }

    public static boolean isRegionLoaded(BlockPos blockPos) {
        return Instances.getWorld().isRegionLoaded(blockPos);
    }

    public static int getRenderDistance() {
        return Instances.getWorld().getRenderDistance();
    }

    public static boolean isInRenderDistance(BlockPos blockPos) {
        return Instances.getWorld().isInRenderDistance(blockPos);
    }

    public static boolean canMine(BlockPos blockPos) {
        return Instances.getWorld().canMine(blockPos);
    }

    public static float getHardness(BlockPos blockPos) {
        return Instances.getWorld().getHardness(blockPos);
    }

    public static boolean isBeingMined(BlockPos blockPos) {
        return Instances.getWorld().isBeingMined(blockPos, false);
    }

    public static boolean isBeingMined(BlockPos blockPos, boolean bl) {
        return Instances.getWorld().isBeingMined(blockPos, bl);
    }

    public static boolean hasBlockEntity(BlockPos blockPos) {
        return Instances.getWorld().hasBlockEntity(blockPos);
    }

    public static BlockEntity getBlockEntity(BlockPos blockPos) {
        return Instances.getWorld().getBlockEntity(blockPos);
    }

    public static Iterable getBlockEntities() {
        return Instances.getWorld().getBlockEntities();
    }

    public static BlockHitResult raycast(Vec3 vec3, Vec3 vec32) {
        return Instances.getRayCasting().raycast(vec3, vec32);
    }

    public static Vec3 findVisiblePointOnBlock(BlockPos blockPos, Vec3 vec3) {
        return Instances.getWorld().findVisiblePointOnBlock(blockPos, vec3);
    }
}

