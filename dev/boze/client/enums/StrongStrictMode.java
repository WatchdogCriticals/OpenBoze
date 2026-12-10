/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StrongStrictMode
extends Enum {
    public static final StrongStrictMode Off;
    public static final StrongStrictMode Strong;
    public static final StrongStrictMode Strict;
    private static final StrongStrictMode[] a;

    public static StrongStrictMode[] values() {
        return (StrongStrictMode[])a.clone();
    }

    public static StrongStrictMode valueOf(String string) {
        return Enum.valueOf(StrongStrictMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StrongStrictMode() {
        void var2_-1;
        void var1_-1;
    }

    private static StrongStrictMode[] a(Object[] objectArray) {
        return new StrongStrictMode[]{Off, Strong, Strict};
    }

    static {
        long l = 0x6A72C457145CL ^ 0x7AD5A56D19B3L;
        Off = new StrongStrictMode("Off", 0);
        Strong = new StrongStrictMode("Strong", 1);
        Strict = new StrongStrictMode("Strict", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)603876371504066404L, (long)l);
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

