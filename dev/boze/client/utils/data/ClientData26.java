/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.enums.MicrosoftAlteningMode;

public class ClientData26 {
    public static final int[] a = new int[MicrosoftAlteningMode.values().length];

    static {
        try {
            ClientData26.a[MicrosoftAlteningMode.Cracked.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData26.a[MicrosoftAlteningMode.Altening.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData26.a[MicrosoftAlteningMode.Microsoft.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

