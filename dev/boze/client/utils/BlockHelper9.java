/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 */
package dev.boze.client.utils;

import net.minecraft.core.BlockPos;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BlockHelper9 {
    public final int[] a = new int[3];
    private long b;

    public void a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        this.a[0] = blockPos.getX();
        this.a[1] = blockPos.getY();
        this.a[2] = blockPos.getZ();
        this.b = l;
    }

    public long a(Object[] objectArray) {
        return this.b;
    }
}

