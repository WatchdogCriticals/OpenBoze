/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.BlockHitResult
 */
package dev.boze.client.utils.data;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;

public final class DataRecord21
extends Record {
    public final BlockPos a;
    public final BlockHitResult b;
    public final double c;

    public DataRecord21(BlockPos blockPos, BlockHitResult blockHitResult, double d) {
        this.a = blockPos;
        this.b = blockHitResult;
        this.c = d;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord21.class, "a;b;c", "a", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord21.class, "a;b;c", "a", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord21.class, "a;b;c", "a", "b", "c"}, this, object);
    }
}

