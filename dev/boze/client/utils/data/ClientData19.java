/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.StrictMode2;
import java.lang.invoke.CallSite;

public class ClientData19 {
    public static final int[] a;

    static {
        long l = 0x6BC14A747319L ^ 0x5B511FA4752EL;
        a = new int[((CallSite)ZkmStringPool.a("r", (long)279073749829252335L, (long)l)).length];
        try {
            ClientData19.a[StrictMode2.On.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData19.a[StrictMode2.Off.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData19.a[StrictMode2.Strict.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

