/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.enums.FiredSkippedMode;

public class ClientData21 {
    public static final int[] a = new int[FiredSkippedMode.values().length];

    static {
        try {
            ClientData21.a[FiredSkippedMode.Fired.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData21.a[FiredSkippedMode.NoFireworks.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

