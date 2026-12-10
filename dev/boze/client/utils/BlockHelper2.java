/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package dev.boze.client.utils;

import dev.boze.client.enums.BlockFluidMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BlockHelper2 {
    private static final BlockHelper2 a = new BlockHelper2();
    public BlockState b;
    public BlockPos c;
    public VoxelShape d;
    public BlockFluidMode e;

    public static BlockHelper2 a(Object[] objectArray) {
        BlockState blockState = (BlockState)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        BlockFluidMode blockFluidMode = (BlockFluidMode)((Object)objectArray[2]);
        BlockHelper2.a.b = blockState;
        BlockHelper2.a.c = blockPos;
        BlockHelper2.a.d = null;
        BlockHelper2.a.e = blockFluidMode;
        return a;
    }
}

