/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.meteordev.starscript.Script;

public final class DataRecord11
extends Record {
    private final String a;
    private final Script br;
    private final String bs;
    private final int bt;

    public DataRecord11(String string, Script script, String string2, int n) {
        this.a = string;
        this.br = script;
        this.bs = string2;
        this.bt = n;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord11.class, "a;br;bs;bt", "a", "br", "bs", "bt"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord11.class, "a;br;bs;bt", "a", "br", "bs", "bt"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord11.class, "a;br;bs;bt", "a", "br", "bs", "bt"}, this, object);
    }

    public Script br() {
        return this.br;
    }

    public String bs() {
        return this.bs;
    }

    public int bt() {
        return this.bt;
    }
}

