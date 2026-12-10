/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LeftCenterMode;
import dev.boze.client.enums.SwitchCircleMode;
import java.lang.invoke.CallSite;

public class ClientData4 {
    public static final int[] a;
    public static final int[] b;

    static {
        long l = 0x34F2F19686F0L ^ 0x638BF2E54E4L;
        b = new int[((CallSite)ZkmStringPool.a("r", (long)-2969756111585800458L, (long)l)).length];
        try {
            ClientData4.b[SwitchCircleMode.Switch.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData4.b[SwitchCircleMode.Circle.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData4.b[SwitchCircleMode.Check.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        a = new int[((CallSite)ZkmStringPool.a("r", (long)-3065261205458010830L, (long)l)).length];
        try {
            ClientData4.a[LeftCenterMode.Left.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData4.a[LeftCenterMode.Center.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData4.a[LeftCenterMode.Right.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

