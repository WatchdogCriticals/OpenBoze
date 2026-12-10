/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.HitResult$Type
 */
package dev.boze.client.utils.data;

import net.minecraft.world.phys.HitResult;

public class ClientData28 {
    public static final int[] a = new int[HitResult.Type.values().length];

    static {
        try {
            ClientData28.a[HitResult.Type.MISS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData28.a[HitResult.Type.BLOCK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData28.a[HitResult.Type.ENTITY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

