/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LeftCenterMode;
import java.lang.invoke.CallSite;

public class ClientData6 {
    public static final int[] a;

    static {
        long l = 0x5B013E8F37B8L ^ 0x38BECAF897E0L;
        a = new int[((CallSite)ZkmStringPool.a("r", (long)-6396711976836477058L, (long)l)).length];
        try {
            ClientData6.a[LeftCenterMode.Left.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData6.a[LeftCenterMode.Center.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData6.a[LeftCenterMode.Right.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

