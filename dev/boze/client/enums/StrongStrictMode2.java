/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StrongStrictMode2
extends Enum {
    public static final StrongStrictMode2 Off;
    public static final StrongStrictMode2 Strong;
    public static final StrongStrictMode2 Strict;
    private static final StrongStrictMode2[] a;

    public static StrongStrictMode2[] values() {
        return (StrongStrictMode2[])a.clone();
    }

    public static StrongStrictMode2 valueOf(String string) {
        return Enum.valueOf(StrongStrictMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StrongStrictMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static StrongStrictMode2[] a(Object[] objectArray) {
        return new StrongStrictMode2[]{Off, Strong, Strict};
    }

    static {
        long l = 0x18189BB7FB0DL ^ 0x52BF10FDE3D6L;
        Off = new StrongStrictMode2("Off", 0);
        Strong = new StrongStrictMode2("Strong", 1);
        Strict = new StrongStrictMode2("Strict", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)2065690020675139091L, (long)l);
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

