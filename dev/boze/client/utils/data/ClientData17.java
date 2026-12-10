/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.enums.NCPGrimMode4;

public class ClientData17 {
    public static final int[] a = new int[NCPGrimMode4.values().length];

    static {
        try {
            ClientData17.a[NCPGrimMode4.NCP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData17.a[NCPGrimMode4.Grim.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

