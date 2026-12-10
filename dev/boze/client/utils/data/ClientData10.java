/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.api.utility.interaction.InteractionMode;

public class ClientData10 {
    public static final int[] a = new int[InteractionMode.values().length];

    static {
        try {
            ClientData10.a[InteractionMode.NCP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData10.a[InteractionMode.Grim.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

