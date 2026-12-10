/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class DataRecord16
extends Record {
    public final String a;
    public final int b;

    public DataRecord16(String string, int n) {
        this.a = string;
        this.b = n;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord16.class, "a;b", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord16.class, "a;b", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord16.class, "a;b", "a", "b"}, this, object);
    }
}

