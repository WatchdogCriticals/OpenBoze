/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SwitchCircleMode;
import java.lang.invoke.CallSite;

public class ClientData14 {
    public static final int[] a;

    static {
        long l = 0x2DA970A66B5EL ^ 0x6D89A6625EB4L;
        a = new int[((CallSite)ZkmStringPool.a("r", (long)3546369647125129480L, (long)l)).length];
        try {
            ClientData14.a[SwitchCircleMode.Switch.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData14.a[SwitchCircleMode.Circle.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData14.a[SwitchCircleMode.Check.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

