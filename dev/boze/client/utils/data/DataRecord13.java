/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class DataRecord13
extends Record {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;

    public DataRecord13(List list, List list2, List list3, List list4, List list5) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord13.class, "a;b;c;d;e", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord13.class, "a;b;c;d;e", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord13.class, "a;b;c;d;e", "a", "b", "c", "d", "e"}, this, object);
    }
}

