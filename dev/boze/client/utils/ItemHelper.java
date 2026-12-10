/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.utils;

import net.minecraft.world.item.ItemStack;

public class ItemHelper {
    private static final ItemHelper a = new ItemHelper();
    public ItemStack b;

    public static ItemHelper a(Object[] objectArray) {
        ItemStack itemStack = (ItemStack)objectArray[0];
        ItemHelper.a.b = itemStack;
        return a;
    }
}

