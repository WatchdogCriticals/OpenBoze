/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.ModuleHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModuleState29
extends ModuleHelper {
    public BlockPos c;
    public Direction d;
    public int e;
    public float f;

    public BlockPos a(Object[] objectArray) {
        return this.c;
    }

    public Direction a(Object[] objectArray) {
        return this.d;
    }

    public int a(Object[] objectArray) {
        return this.e;
    }

    public float a(Object[] objectArray) {
        return this.f;
    }

    static {
        long l = 0x8787B0E3F13L ^ 0x7898DACB4832L;
        if (ZkmStringPool.a("r", (long)8415021396011601337L, (long)l) != false) {
            ZkmStringPool.a("r", (int)17, (long)8282230884492390611L, (long)l);
        }
    }
}

