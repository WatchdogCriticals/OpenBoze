/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AngleClosestMode2
extends Enum {
    public static final AngleClosestMode2 Angle;
    public static final AngleClosestMode2 Closest;
    public static final AngleClosestMode2 Clamped;
    public static final AngleClosestMode2 Center;
    public static final AngleClosestMode2 Head;
    private static final AngleClosestMode2[] a;

    public static AngleClosestMode2[] values() {
        return (AngleClosestMode2[])a.clone();
    }

    public static AngleClosestMode2 valueOf(String string) {
        return Enum.valueOf(AngleClosestMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AngleClosestMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static AngleClosestMode2[] a(Object[] objectArray) {
        return new AngleClosestMode2[]{Angle, Closest, Clamped, Center, Head};
    }

    static {
        long l = 0xD6D0942FC28L ^ 0x6C02A3573EF6L;
        Angle = new AngleClosestMode2("Angle", 0);
        Closest = new AngleClosestMode2("Closest", 1);
        Clamped = new AngleClosestMode2("Clamped", 2);
        Center = new AngleClosestMode2("Center", 3);
        Head = new AngleClosestMode2("Head", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4530098500258004911L, (long)l);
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

