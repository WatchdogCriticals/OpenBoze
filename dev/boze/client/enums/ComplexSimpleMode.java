/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ComplexSimpleMode
extends Enum {
    public static final ComplexSimpleMode Complex;
    public static final ComplexSimpleMode Simple;
    public static final ComplexSimpleMode Flat;
    private static final ComplexSimpleMode[] a;

    public static ComplexSimpleMode[] values() {
        return (ComplexSimpleMode[])a.clone();
    }

    public static ComplexSimpleMode valueOf(String string) {
        return Enum.valueOf(ComplexSimpleMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ComplexSimpleMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ComplexSimpleMode[] a(Object[] objectArray) {
        return new ComplexSimpleMode[]{Complex, Simple, Flat};
    }

    static {
        long l = 0x162F5B974165L ^ 0x2347B7BEC256L;
        Complex = new ComplexSimpleMode("Complex", 0);
        Simple = new ComplexSimpleMode("Simple", 1);
        Flat = new ComplexSimpleMode("Flat", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8885561079435751741L, (long)l);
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

