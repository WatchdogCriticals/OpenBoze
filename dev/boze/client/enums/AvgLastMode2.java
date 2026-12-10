/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AvgLastMode2
extends Enum {
    public static final AvgLastMode2 Off;
    public static final AvgLastMode2 Avg;
    public static final AvgLastMode2 Last;
    public static final AvgLastMode2 Min;
    private static final AvgLastMode2[] a;
    private static String b;

    public static AvgLastMode2[] values() {
        return (AvgLastMode2[])a.clone();
    }

    public static AvgLastMode2 valueOf(String string) {
        return Enum.valueOf(AvgLastMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AvgLastMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static AvgLastMode2[] a(Object[] objectArray) {
        return new AvgLastMode2[]{Off, Avg, Last, Min};
    }

    static {
        long l = 0x49F95FBC1487L ^ 0x68654E55364FL;
        if (ZkmStringPool.a("r", (long)2736461259168507862L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"fVnmK", (long)2625754387030555769L, (long)l);
        }
        Off = new AvgLastMode2("Off", 0);
        Avg = new AvgLastMode2("Avg", 1);
        Last = new AvgLastMode2("Last", 2);
        Min = new AvgLastMode2("Min", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)2666050652237751747L, (long)l);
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

