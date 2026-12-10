/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.utils.data;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.item.ItemStack;

public final class DataRecord15
extends Record {
    public final int a;
    public final ItemStack b;
    public final long c;
    public final String d;

    public DataRecord15(int n, ItemStack itemStack, long l, String string) {
        this.a = n;
        this.b = itemStack;
        this.c = l;
        this.d = string;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord15.class, "a;b;c;d", "a", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord15.class, "a;b;c;d", "a", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord15.class, "a;b;c;d", "a", "b", "c", "d"}, this, object);
    }
}

