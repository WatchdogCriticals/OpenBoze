/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class FlatComplexMode
extends Enum {
    public static final FlatComplexMode Normal;
    public static final FlatComplexMode Flat;
    public static final FlatComplexMode Complex;
    private static final FlatComplexMode[] a;

    public static FlatComplexMode[] values() {
        return (FlatComplexMode[])a.clone();
    }

    public static FlatComplexMode valueOf(String string) {
        return Enum.valueOf(FlatComplexMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FlatComplexMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FlatComplexMode[] a(Object[] objectArray) {
        return new FlatComplexMode[]{Normal, Flat, Complex};
    }

    static {
        long l = 0x6852AC1101B6L ^ 0x28DC941568B6L;
        Normal = new FlatComplexMode("Normal", 0);
        Flat = new FlatComplexMode("Flat", 1);
        Complex = new FlatComplexMode("Complex", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)7938204100135543192L, (long)l);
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

