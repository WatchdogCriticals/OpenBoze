/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class FactorFastMode
extends Enum {
    public static final FactorFastMode Factor;
    public static final FactorFastMode Fast;
    public static final FactorFastMode Setback;
    public static final FactorFastMode Slow;
    private static final FactorFastMode[] a;

    public static FactorFastMode[] values() {
        return (FactorFastMode[])a.clone();
    }

    public static FactorFastMode valueOf(String string) {
        return Enum.valueOf(FactorFastMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FactorFastMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FactorFastMode[] a(Object[] objectArray) {
        return new FactorFastMode[]{Factor, Fast, Setback, Slow};
    }

    static {
        long l = 0x4C07BB9A9BEAL ^ 0x711C5DA0A8FBL;
        Factor = new FactorFastMode("Factor", 0);
        Fast = new FactorFastMode("Fast", 1);
        Setback = new FactorFastMode("Setback", 2);
        Slow = new FactorFastMode("Slow", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)4006346636671779197L, (long)l);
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

