/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Difficulty
 */
package dev.boze.client.utils.data;

import net.minecraft.world.Difficulty;

public class ClientData27 {
    public static final int[] a = new int[Difficulty.values().length];

    static {
        try {
            ClientData27.a[Difficulty.EASY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData27.a[Difficulty.HARD.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

