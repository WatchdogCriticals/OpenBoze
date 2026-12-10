/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.api.render.BloomMode;

public class ClientData23 {
    public static final int[] a = new int[BloomMode.values().length];

    static {
        try {
            ClientData23.a[BloomMode.Off.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData23.a[BloomMode.Keep.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData23.a[BloomMode.Add.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

