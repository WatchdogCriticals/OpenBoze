/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.utils;

import net.minecraft.world.item.ItemStack;

public class ItemHelper4 {
    public final int a;
    public final ItemStack b;
    public final int c;
    public final String d;
    public final int e;

    public ItemHelper4(int n, ItemStack itemStack, int n2, String string, int n3) {
        this.a = n;
        this.b = itemStack.copy();
        this.c = n2;
        this.d = string;
        this.e = n3;
    }
}

