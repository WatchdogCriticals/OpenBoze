/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.enums.QuickMoveThrowMode;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class DataRecord6
extends Record {
    public final int a;
    public final QuickMoveThrowMode b;

    public DataRecord6(int n, QuickMoveThrowMode quickMoveThrowMode) {
        this.a = n;
        this.b = quickMoveThrowMode;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord6.class, "a;b", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord6.class, "a;b", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord6.class, "a;b", "a", "b"}, this, object);
    }
}

