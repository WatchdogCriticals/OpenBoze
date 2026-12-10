/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AverageLatestMode
extends Enum {
    public static final AverageLatestMode Average;
    public static final AverageLatestMode Latest;
    private static final AverageLatestMode[] a;

    public static AverageLatestMode[] values() {
        return (AverageLatestMode[])a.clone();
    }

    public static AverageLatestMode valueOf(String string) {
        return Enum.valueOf(AverageLatestMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AverageLatestMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AverageLatestMode[] a(Object[] objectArray) {
        return new AverageLatestMode[]{Average, Latest};
    }

    static {
        long l = 0x63A63DE06021L ^ 0x1C5C9E02422EL;
        Average = new AverageLatestMode("Average", 0);
        Latest = new AverageLatestMode("Latest", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)2672200980654996553L, (long)l);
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

