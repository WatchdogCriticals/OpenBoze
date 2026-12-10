/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StrictMode
extends Enum {
    public static final StrictMode Off;
    public static final StrictMode On;
    public static final StrictMode Strict;
    private static final StrictMode[] a;

    public static StrictMode[] values() {
        return (StrictMode[])a.clone();
    }

    public static StrictMode valueOf(String string) {
        return Enum.valueOf(StrictMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StrictMode() {
        void var2_-1;
        void var1_-1;
    }

    private static StrictMode[] a(Object[] objectArray) {
        return new StrictMode[]{Off, On, Strict};
    }

    static {
        long l = 0x15BC00ED4245L ^ 0x7D0014D9BD43L;
        Off = new StrictMode("Off", 0);
        On = new StrictMode("On", 1);
        Strict = new StrictMode("Strict", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-538298269892369985L, (long)l);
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

