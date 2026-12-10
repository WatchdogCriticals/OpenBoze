/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.attributes.AttributeModifier$Operation
 */
package dev.boze.client.utils;

import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class EntityHelper9 {
    public static final int[] a = new int[AttributeModifier.Operation.values().length];

    static {
        try {
            EntityHelper9.a[AttributeModifier.Operation.ADD_VALUE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            EntityHelper9.a[AttributeModifier.Operation.ADD_MULTIPLIED_BASE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            EntityHelper9.a[AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

