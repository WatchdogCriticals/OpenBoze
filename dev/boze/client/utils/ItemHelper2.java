/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.inventory.tooltip.TooltipComponent
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.utils;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

public class ItemHelper2 {
    private static final ItemHelper2 a = new ItemHelper2();
    public TooltipComponent b;
    public ItemStack c;

    public static ItemHelper2 a(Object[] objectArray) {
        ItemStack itemStack = (ItemStack)objectArray[0];
        ItemHelper2.a.b = null;
        ItemHelper2.a.c = itemStack;
        return a;
    }
}

