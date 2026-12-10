/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class DoubleMode
extends Enum {
    public static final DoubleMode Off;
    public static final DoubleMode On;
    public static final DoubleMode Double;
    private static final DoubleMode[] a;

    public static DoubleMode[] values() {
        return (DoubleMode[])a.clone();
    }

    public static DoubleMode valueOf(String string) {
        return Enum.valueOf(DoubleMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DoubleMode() {
        void var2_-1;
        void var1_-1;
    }

    private static DoubleMode[] a(Object[] objectArray) {
        return new DoubleMode[]{Off, On, Double};
    }

    static {
        long l = 0x63F79A3C21EL ^ 0x68A31FDE9E9AL;
        Off = new DoubleMode("Off", 0);
        On = new DoubleMode("On", 1);
        Double = new DoubleMode("Double", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6396336955762320160L, (long)l);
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

