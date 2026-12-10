/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.api.utility.interaction.SwapType;

public class ClientData8 {
    public static final int[] a = new int[SwapType.values().length];

    static {
        try {
            ClientData8.a[SwapType.Normal.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData8.a[SwapType.Silent.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData8.a[SwapType.Alt.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

