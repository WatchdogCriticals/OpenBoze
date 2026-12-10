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
public class BlockHelper3 {
    private static final BlockHelper3 a = new BlockHelper3();
    private BlockPos b;
    private BlockState c;

    public static BlockHelper3 a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        BlockState blockState = (BlockState)objectArray[1];
        BlockHelper3.a.b = blockPos;
        BlockHelper3.a.c = blockState;
        return a;
    }

    public BlockPos a(Object[] objectArray) {
        return this.b;
    }

    public BlockState a(Object[] objectArray) {
        return this.c;
    }
}

