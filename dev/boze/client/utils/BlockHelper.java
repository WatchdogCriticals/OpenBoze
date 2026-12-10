/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.state.BlockState
 */
package dev.boze.client.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BlockHelper {
    private static final BlockHelper a = new BlockHelper();
    private BlockPos b;
    private BlockState c;

    public static BlockHelper a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        BlockState blockState = (BlockState)objectArray[1];
        BlockHelper.a.b = blockPos;
        BlockHelper.a.c = blockState;
        return a;
    }

    public BlockPos a(Object[] objectArray) {
        return this.b;
    }

    public BlockState a(Object[] objectArray) {
        return this.c;
    }
}

