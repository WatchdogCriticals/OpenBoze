/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 */
package dev.boze.client.utils.data;

import com.mojang.blaze3d.GpuFormat;

public class ClientData24 {
    public static final int[] a = new int[GpuFormat.values().length];

    static {
        try {
            ClientData24.a[GpuFormat.RGBA8_UNORM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData24.a[GpuFormat.R8_UNORM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

