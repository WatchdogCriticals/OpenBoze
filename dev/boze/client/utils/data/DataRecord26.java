/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.utils.state.LongState5;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class DataRecord26
extends Record {
    private final double y;
    private final LongState5 z;
    private final LongState5 aa;
    private final LongState5 ab;
    private final double ac;
    private final double ad;

    public DataRecord26(double d, LongState5 longState5, LongState5 longState52, LongState5 longState53, double d2, double d3) {
        this.y = d;
        this.z = longState5;
        this.aa = longState52;
        this.ab = longState53;
        this.ac = d2;
        this.ad = d3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord26.class, "y;z;aa;ab;ac;ad", "y", "z", "aa", "ab", "ac", "ad"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord26.class, "y;z;aa;ab;ac;ad", "y", "z", "aa", "ab", "ac", "ad"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord26.class, "y;z;aa;ab;ac;ad", "y", "z", "aa", "ab", "ac", "ad"}, this, object);
    }

    public double Y() {
        return this.y;
    }

    public LongState5 z() {
        return this.z;
    }

    public LongState5 aa() {
        return this.aa;
    }

    public LongState5 ab() {
        return this.ab;
    }

    public double ac() {
        return this.ac;
    }

    public double ad() {
        return this.ad;
    }
}

