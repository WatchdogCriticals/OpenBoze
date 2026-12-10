/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.StrictCountMode;
import java.lang.invoke.CallSite;

public class ClientData18 {
    public static final int[] a;

    static {
        long l = 0x7C16343F242L ^ 0x28CB8EB4F02FL;
        a = new int[((CallSite)ZkmStringPool.a("r", (long)316881102031635004L, (long)l)).length];
        try {
            ClientData18.a[StrictCountMode.Strict.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData18.a[StrictCountMode.Count.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData18.a[StrictCountMode.Check.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData18.a[StrictCountMode.Off.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

