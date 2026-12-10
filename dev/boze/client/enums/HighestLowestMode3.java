/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class HighestLowestMode3
extends Enum {
    public static final HighestLowestMode3 Highest;
    public static final HighestLowestMode3 Lowest;
    private static final HighestLowestMode3[] a;

    public static HighestLowestMode3[] values() {
        return (HighestLowestMode3[])a.clone();
    }

    public static HighestLowestMode3 valueOf(String string) {
        return Enum.valueOf(HighestLowestMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HighestLowestMode3() {
        void var2_-1;
        void var1_-1;
    }

    private static HighestLowestMode3[] a(Object[] objectArray) {
        return new HighestLowestMode3[]{Highest, Lowest};
    }

    static {
        long l = 0x291B64B8F470L ^ 0x771512784C2AL;
        Highest = new HighestLowestMode3("Highest", 0);
        Lowest = new HighestLowestMode3("Lowest", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4922235310467263625L, (long)l);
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

