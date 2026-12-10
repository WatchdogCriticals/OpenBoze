/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class DistanceFOVMode
extends Enum {
    public static final DistanceFOVMode Distance;
    public static final DistanceFOVMode FOV;
    public static final DistanceFOVMode Health;
    private static final DistanceFOVMode[] a;

    public static DistanceFOVMode[] values() {
        return (DistanceFOVMode[])a.clone();
    }

    public static DistanceFOVMode valueOf(String string) {
        return Enum.valueOf(DistanceFOVMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DistanceFOVMode() {
        void var2_-1;
        void var1_-1;
    }

    private static DistanceFOVMode[] a(Object[] objectArray) {
        return new DistanceFOVMode[]{Distance, FOV, Health};
    }

    static {
        long l = 0x7C8A81BA4E70L ^ 0x4DFCF9272955L;
        Distance = new DistanceFOVMode("Distance", 0);
        FOV = new DistanceFOVMode("FOV", 1);
        Health = new DistanceFOVMode("Health", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6918699355673387287L, (long)l);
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

