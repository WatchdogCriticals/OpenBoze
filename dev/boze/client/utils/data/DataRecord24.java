/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class DataRecord24
extends Record {
    public final double a;
    public final double b;

    public DataRecord24(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord24.class, "a;b", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord24.class, "a;b", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord24.class, "a;b", "a", "b"}, this, object);
    }
}

