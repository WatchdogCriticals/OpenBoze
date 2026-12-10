/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class DistanceFOVMode2
extends Enum {
    public static final DistanceFOVMode2 Distance;
    public static final DistanceFOVMode2 FOV;
    public static final DistanceFOVMode2 Health;
    private static final DistanceFOVMode2[] a;

    public static DistanceFOVMode2[] values() {
        return (DistanceFOVMode2[])a.clone();
    }

    public static DistanceFOVMode2 valueOf(String string) {
        return Enum.valueOf(DistanceFOVMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DistanceFOVMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static DistanceFOVMode2[] a(Object[] objectArray) {
        return new DistanceFOVMode2[]{Distance, FOV, Health};
    }

    static {
        long l = 0x118D973B7105L ^ 0x4313909F332FL;
        Distance = new DistanceFOVMode2("Distance", 0);
        FOV = new DistanceFOVMode2("FOV", 1);
        Health = new DistanceFOVMode2("Health", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5086242357890292864L, (long)l);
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

