/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ClosestFurthestMode
extends Enum {
    public static final ClosestFurthestMode Closest;
    public static final ClosestFurthestMode Furthest;
    public static final ClosestFurthestMode Highest;
    public static final ClosestFurthestMode Random;
    private static final ClosestFurthestMode[] a;

    public static ClosestFurthestMode[] values() {
        return (ClosestFurthestMode[])a.clone();
    }

    public static ClosestFurthestMode valueOf(String string) {
        return Enum.valueOf(ClosestFurthestMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ClosestFurthestMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ClosestFurthestMode[] a(Object[] objectArray) {
        return new ClosestFurthestMode[]{Closest, Furthest, Highest, Random};
    }

    static {
        long l = 0xC110B3CA20DL ^ 0x2E6ACA0B9D83L;
        Closest = new ClosestFurthestMode("Closest", 0);
        Furthest = new ClosestFurthestMode("Furthest", 1);
        Highest = new ClosestFurthestMode("Highest", 2);
        Random = new ClosestFurthestMode("Random", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)4225044336672496571L, (long)l);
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

