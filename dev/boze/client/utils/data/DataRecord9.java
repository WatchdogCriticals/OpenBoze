/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 */
package dev.boze.client.utils.data;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public final class DataRecord9
extends Record {
    public final BlockPos bo;
    public final Direction a;

    public DataRecord9(BlockPos blockPos, Direction direction) {
        this.bo = blockPos;
        this.a = direction;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord9.class, "bo;a", "bo", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord9.class, "bo;a", "bo", "a"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord9.class, "bo;a", "bo", "a"}, this, object);
    }

    public BlockPos bo() {
        return this.bo;
    }
}

