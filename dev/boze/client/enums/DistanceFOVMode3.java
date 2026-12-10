/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class DistanceFOVMode3
extends Enum {
    public static final DistanceFOVMode3 Distance;
    public static final DistanceFOVMode3 FOV;
    private static final DistanceFOVMode3[] a;

    public static DistanceFOVMode3[] values() {
        return (DistanceFOVMode3[])a.clone();
    }

    public static DistanceFOVMode3 valueOf(String string) {
        return Enum.valueOf(DistanceFOVMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DistanceFOVMode3() {
        void var2_-1;
        void var1_-1;
    }

    private static DistanceFOVMode3[] a(Object[] objectArray) {
        return new DistanceFOVMode3[]{Distance, FOV};
    }

    static {
        long l = 0x18FB030B5BB1L ^ 0x6AE31DECB092L;
        Distance = new DistanceFOVMode3("Distance", 0);
        FOV = new DistanceFOVMode3("FOV", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-1246916654299761302L, (long)l);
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

