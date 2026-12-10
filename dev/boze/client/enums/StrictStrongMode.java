/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StrictStrongMode
extends Enum {
    public static final StrictStrongMode Off;
    public static final StrictStrongMode Strict;
    public static final StrictStrongMode Strong;
    public static final StrictStrongMode Bypass;
    private static final StrictStrongMode[] a;

    public static StrictStrongMode[] values() {
        return (StrictStrongMode[])a.clone();
    }

    public static StrictStrongMode valueOf(String string) {
        return Enum.valueOf(StrictStrongMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StrictStrongMode() {
        void var2_-1;
        void var1_-1;
    }

    private static StrictStrongMode[] a(Object[] objectArray) {
        return new StrictStrongMode[]{Off, Strict, Strong, Bypass};
    }

    static {
        long l = 0x33DF0D9687CDL ^ 0x431539B3F87DL;
        Off = new StrictStrongMode("Off", 0);
        Strict = new StrictStrongMode("Strict", 1);
        Strong = new StrictStrongMode("Strong", 2);
        Bypass = new StrictStrongMode("Bypass", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8828902836134073638L, (long)l);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

