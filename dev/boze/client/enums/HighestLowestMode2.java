/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class HighestLowestMode2
extends Enum {
    public static final HighestLowestMode2 Highest;
    public static final HighestLowestMode2 Lowest;
    private static final HighestLowestMode2[] a;

    public static HighestLowestMode2[] values() {
        return (HighestLowestMode2[])a.clone();
    }

    public static HighestLowestMode2 valueOf(String string) {
        return Enum.valueOf(HighestLowestMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HighestLowestMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static HighestLowestMode2[] a(Object[] objectArray) {
        return new HighestLowestMode2[]{Highest, Lowest};
    }

    static {
        long l = 0x72D581826D91L ^ 0x6A37E6BB8FA6L;
        Highest = new HighestLowestMode2("Highest", 0);
        Lowest = new HighestLowestMode2("Lowest", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-1971804478872712376L, (long)l);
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

