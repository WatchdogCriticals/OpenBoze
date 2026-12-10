/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils.data;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.phys.Vec3;

public final class DataRecord
extends Record {
    public final Vec3 bD;
    public final Vec3 bE;

    public DataRecord(Vec3 vec3, Vec3 vec32) {
        this.bD = vec3;
        this.bE = vec32;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord.class, "bD;bE", "bD", "bE"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord.class, "bD;bE", "bD", "bE"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord.class, "bD;bE", "bD", "bE"}, this, object);
    }

    public Vec3 bD() {
        return this.bD;
    }

    public Vec3 bE() {
        return this.bE;
    }
}

