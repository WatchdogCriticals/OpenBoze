/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.HitResult
 */
package dev.boze.client.utils.data;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;

public final class DataRecord18
extends Record {
    public final BlockPos a;
    public final HitResult b;
    public final double c;

    public DataRecord18(BlockPos blockPos, HitResult hitResult, double d) {
        this.a = blockPos;
        this.b = hitResult;
        this.c = d;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord18.class, "a;b;c", "a", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord18.class, "a;b;c", "a", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord18.class, "a;b;c", "a", "b", "c"}, this, object);
    }
}

