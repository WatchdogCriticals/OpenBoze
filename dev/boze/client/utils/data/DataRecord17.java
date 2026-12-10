/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package dev.boze.client.utils.data;

import com.google.gson.JsonObject;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Function;

public final class DataRecord17
extends Record {
    public final String a;
    public final String b;
    public final boolean c;
    public final JsonObject d;
    public final Function e;

    public DataRecord17(String string, String string2, boolean bl, JsonObject jsonObject, Function function) {
        this.a = string;
        this.b = string2;
        this.c = bl;
        this.d = jsonObject;
        this.e = function;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord17.class, "a;b;c;d;e", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord17.class, "a;b;c;d;e", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord17.class, "a;b;c;d;e", "a", "b", "c", "d", "e"}, this, object);
    }
}

