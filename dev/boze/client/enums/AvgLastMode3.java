/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AvgLastMode3
extends Enum {
    public static final AvgLastMode3 Off;
    public static final AvgLastMode3 Avg;
    public static final AvgLastMode3 Last;
    public static final AvgLastMode3 Min;
    private static final AvgLastMode3[] a;

    public static AvgLastMode3[] values() {
        return (AvgLastMode3[])a.clone();
    }

    public static AvgLastMode3 valueOf(String string) {
        return Enum.valueOf(AvgLastMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AvgLastMode3() {
        void var2_-1;
        void var1_-1;
    }

    private static AvgLastMode3[] a(Object[] objectArray) {
        return new AvgLastMode3[]{Off, Avg, Last, Min};
    }

    static {
        long l = 0x730255842412L ^ 0x2B6DA685570AL;
        Off = new AvgLastMode3("Off", 0);
        Avg = new AvgLastMode3("Avg", 1);
        Last = new AvgLastMode3("Last", 2);
        Min = new AvgLastMode3("Min", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8470048761727675743L, (long)l);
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

