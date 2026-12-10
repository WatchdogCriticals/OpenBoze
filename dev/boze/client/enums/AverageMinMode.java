/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AverageMinMode
extends Enum {
    public static final AverageMinMode Average;
    public static final AverageMinMode Min;
    public static final AverageMinMode Max;
    public static final AverageMinMode Latest;
    private static final AverageMinMode[] a;

    public static AverageMinMode[] values() {
        return (AverageMinMode[])a.clone();
    }

    public static AverageMinMode valueOf(String string) {
        return Enum.valueOf(AverageMinMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AverageMinMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AverageMinMode[] a(Object[] objectArray) {
        return new AverageMinMode[]{Average, Min, Max, Latest};
    }

    static {
        long l = 0x190EA8FA892AL ^ 0x23AAB6643CC1L;
        Average = new AverageMinMode("Average", 0);
        Min = new AverageMinMode("Min", 1);
        Max = new AverageMinMode("Max", 2);
        Latest = new AverageMinMode("Latest", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-5640529334390153055L, (long)l);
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

