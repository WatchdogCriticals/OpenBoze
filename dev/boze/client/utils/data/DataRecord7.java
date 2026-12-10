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

public final class DataRecord7
extends Record {
    public final int a;
    public final ItemStack b;
    public final boolean c;
    public final boolean d;

    public DataRecord7(int n, ItemStack itemStack, boolean bl, boolean bl2) {
        this.a = n;
        this.b = itemStack;
        this.c = bl;
        this.d = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord7.class, "a;b;c;d", "a", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord7.class, "a;b;c;d", "a", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord7.class, "a;b;c;d", "a", "b", "c", "d"}, this, object);
    }
}

