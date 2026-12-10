/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.enums.FiredSkippedMode;

public class ClientData22 {
    public static final int[] a = new int[FiredSkippedMode.values().length];

    static {
        try {
            ClientData22.a[FiredSkippedMode.NoFireworks.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData22.a[FiredSkippedMode.SwapFailed.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

