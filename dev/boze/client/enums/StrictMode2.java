/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StrictMode2
extends Enum {
    public static final StrictMode2 On;
    public static final StrictMode2 Off;
    public static final StrictMode2 Strict;
    private static final StrictMode2[] a;
    private static String b;

    public static StrictMode2[] values() {
        return (StrictMode2[])a.clone();
    }

    public static StrictMode2 valueOf(String string) {
        return Enum.valueOf(StrictMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StrictMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static StrictMode2[] a(Object[] objectArray) {
        return new StrictMode2[]{On, Off, Strict};
    }

    static {
        long l = 0x3F772B9D3E3L ^ 0x1D3D334754B1L;
        if (ZkmStringPool.a("r", (long)-9136450489411566802L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)"El2NU", (long)-9006491871255924495L, (long)l);
        }
        On = new StrictMode2("On", 0);
        Off = new StrictMode2("Off", 1);
        Strict = new StrictMode2("Strict", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-9002701195100783432L, (long)l);
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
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

