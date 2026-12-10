/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class DistanceHealthMode2
extends Enum {
    public static final DistanceHealthMode2 Distance;
    public static final DistanceHealthMode2 Health;
    public static final DistanceHealthMode2 FOV;
    private static final DistanceHealthMode2[] a;

    public static DistanceHealthMode2[] values() {
        return (DistanceHealthMode2[])a.clone();
    }

    public static DistanceHealthMode2 valueOf(String string) {
        return Enum.valueOf(DistanceHealthMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DistanceHealthMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static DistanceHealthMode2[] a(Object[] objectArray) {
        return new DistanceHealthMode2[]{Distance, Health, FOV};
    }

    static {
        long l = 0x223FBFDB0853L ^ 0x365CEED575CAL;
        Distance = new DistanceHealthMode2("Distance", 0);
        Health = new DistanceHealthMode2("Health", 1);
        FOV = new DistanceHealthMode2("FOV", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8740762220356416917L, (long)l);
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

