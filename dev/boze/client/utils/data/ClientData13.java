/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LeftCenterMode;
import dev.boze.client.enums.SwitchCircleMode;
import java.lang.invoke.CallSite;

public class ClientData13 {
    public static final int[] a;
    public static final int[] b;

    static {
        long l = 0x5587F9ACB74L ^ 0x4B82A7ABA166L;
        b = new int[((CallSite)ZkmStringPool.a("r", (long)7984656316891903728L, (long)l)).length];
        try {
            ClientData13.b[SwitchCircleMode.Switch.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData13.b[SwitchCircleMode.Circle.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData13.b[SwitchCircleMode.Check.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        a = new int[((CallSite)ZkmStringPool.a("r", (long)7885940644284859700L, (long)l)).length];
        try {
            ClientData13.a[LeftCenterMode.Left.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData13.a[LeftCenterMode.Center.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData13.a[LeftCenterMode.Right.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

