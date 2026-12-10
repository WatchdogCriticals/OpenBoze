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

public final class DataRecord19
extends Record {
    private final BlockPos c;
    private final BlockHitResult d;
    private final boolean e;
    private final boolean a;

    public DataRecord19(BlockPos blockPos, BlockHitResult blockHitResult, boolean bl, boolean bl2) {
        this.c = blockPos;
        this.d = blockHitResult;
        this.e = bl;
        this.a = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord19.class, "c;d;e;a", "c", "d", "e", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord19.class, "c;d;e;a", "c", "d", "e", "a"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord19.class, "c;d;e;a", "c", "d", "e", "a"}, this, object);
    }

    public BlockPos c() {
        return this.c;
    }

    public BlockHitResult d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }
}

