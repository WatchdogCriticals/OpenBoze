/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LeftCenterMode;
import java.lang.invoke.CallSite;

public class ClientData7 {
    public static final int[] a;

    static {
        long l = 0x1541889A08D2L ^ 0x7C66FBF8B24FL;
        a = new int[((CallSite)ZkmStringPool.a("r", (long)-4755982893598517829L, (long)l)).length];
        try {
            ClientData7.a[LeftCenterMode.Left.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData7.a[LeftCenterMode.Center.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData7.a[LeftCenterMode.Right.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

