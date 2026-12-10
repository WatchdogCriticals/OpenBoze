/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OffOnMode4
extends Enum {
    public static final OffOnMode4 Off;
    public static final OffOnMode4 On;
    public static final OffOnMode4 Auto;
    private static final OffOnMode4[] a;

    public static OffOnMode4[] values() {
        return (OffOnMode4[])a.clone();
    }

    public static OffOnMode4 valueOf(String string) {
        return Enum.valueOf(OffOnMode4.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OffOnMode4() {
        void var2_-1;
        void var1_-1;
    }

    private static OffOnMode4[] a(Object[] objectArray) {
        return new OffOnMode4[]{Off, On, Auto};
    }

    static {
        long l = 0x59167719D4BAL ^ 0x822C218561FL;
        Off = new OffOnMode4("Off", 0);
        On = new OffOnMode4("On", 1);
        Auto = new OffOnMode4("Auto", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8908464784998387686L, (long)l);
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

