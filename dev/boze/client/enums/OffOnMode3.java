/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OffOnMode3
extends Enum {
    public static final OffOnMode3 Off;
    public static final OffOnMode3 On;
    public static final OffOnMode3 Auto;
    private static final OffOnMode3[] a;

    public static OffOnMode3[] values() {
        return (OffOnMode3[])a.clone();
    }

    public static OffOnMode3 valueOf(String string) {
        return Enum.valueOf(OffOnMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OffOnMode3() {
        void var2_-1;
        void var1_-1;
    }

    private static OffOnMode3[] a(Object[] objectArray) {
        return new OffOnMode3[]{Off, On, Auto};
    }

    static {
        long l = 0x5C3EC5A55EA1L ^ 0x6761FBFC6D16L;
        Off = new OffOnMode3("Off", 0);
        On = new OffOnMode3("On", 1);
        Auto = new OffOnMode3("Auto", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)3915562194138309483L, (long)l);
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

