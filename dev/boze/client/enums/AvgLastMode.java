/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AvgLastMode
extends Enum {
    public static final AvgLastMode Off;
    public static final AvgLastMode Avg;
    public static final AvgLastMode Last;
    public static final AvgLastMode Min;
    private static final AvgLastMode[] a;

    public static AvgLastMode[] values() {
        return (AvgLastMode[])a.clone();
    }

    public static AvgLastMode valueOf(String string) {
        return Enum.valueOf(AvgLastMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AvgLastMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AvgLastMode[] a(Object[] objectArray) {
        return new AvgLastMode[]{Off, Avg, Last, Min};
    }

    static {
        long l = 0x537873925454L ^ 0x3FB6DA816378L;
        Off = new AvgLastMode("Off", 0);
        Avg = new AvgLastMode("Avg", 1);
        Last = new AvgLastMode("Last", 2);
        Min = new AvgLastMode("Min", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)3713069855921184863L, (long)l);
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

