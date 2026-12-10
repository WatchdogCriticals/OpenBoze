/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class HorizontalStrictMode
extends Enum {
    public static final HorizontalStrictMode Normal;
    public static final HorizontalStrictMode Horizontal;
    public static final HorizontalStrictMode Strict;
    private static final HorizontalStrictMode[] a;

    public static HorizontalStrictMode[] values() {
        return (HorizontalStrictMode[])a.clone();
    }

    public static HorizontalStrictMode valueOf(String string) {
        return Enum.valueOf(HorizontalStrictMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HorizontalStrictMode() {
        void var2_-1;
        void var1_-1;
    }

    private static HorizontalStrictMode[] a(Object[] objectArray) {
        return new HorizontalStrictMode[]{Normal, Horizontal, Strict};
    }

    static {
        long l = 0x850AABE8E56L ^ 0x4A9D9EBB901DL;
        Normal = new HorizontalStrictMode("Normal", 0);
        Horizontal = new HorizontalStrictMode("Horizontal", 1);
        Strict = new HorizontalStrictMode("Strict", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)1891498604341926857L, (long)l);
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

