/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.api.utility.ProfileHelper$ProfileCategory;

public class ClientData9 {
    public static final int[] a = new int[ProfileHelper$ProfileCategory.values().length];

    static {
        try {
            ClientData9.a[ProfileHelper$ProfileCategory.MAIN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData9.a[ProfileHelper$ProfileCategory.VISUALS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData9.a[ProfileHelper$ProfileCategory.BINDS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData9.a[ProfileHelper$ProfileCategory.CLIENT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

