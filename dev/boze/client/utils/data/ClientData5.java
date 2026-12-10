/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SwitchCircleMode;
import java.lang.invoke.CallSite;

public class ClientData5 {
    public static final int[] a;

    static {
        long l = 0x4DCEDC72E0CCL ^ 0x31C851C9C11AL;
        a = new int[((CallSite)ZkmStringPool.a("r", (long)2669227486681890100L, (long)l)).length];
        try {
            ClientData5.a[SwitchCircleMode.Switch.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData5.a[SwitchCircleMode.Circle.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData5.a[SwitchCircleMode.Check.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

