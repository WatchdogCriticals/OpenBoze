/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class FullLineMode
extends Enum {
    public static final FullLineMode Off;
    public static final FullLineMode Full;
    public static final FullLineMode Line;
    private static final FullLineMode[] a;
    private static String b;

    public static FullLineMode[] values() {
        return (FullLineMode[])a.clone();
    }

    public static FullLineMode valueOf(String string) {
        return Enum.valueOf(FullLineMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FullLineMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FullLineMode[] a(Object[] objectArray) {
        return new FullLineMode[]{Off, Full, Line};
    }

    static {
        long l = 0x6872D2B9D6D6L ^ 0x3A2D6E7409BBL;
        if (ZkmStringPool.a("r", (long)-2776458693184455280L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"mWLn8", (long)-2664800884338018205L, (long)l);
        }
        Off = new FullLineMode("Off", 0);
        Full = new FullLineMode("Full", 1);
        Line = new FullLineMode("Line", 2);
        a = FullLineMode.a(new Object[0]);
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

