/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AngleClosestMode3
extends Enum {
    public static final AngleClosestMode3 Angle;
    public static final AngleClosestMode3 Closest;
    public static final AngleClosestMode3 Clamped;
    public static final AngleClosestMode3 Center;
    public static final AngleClosestMode3 Head;
    private static final AngleClosestMode3[] a;

    public static AngleClosestMode3[] values() {
        return (AngleClosestMode3[])a.clone();
    }

    public static AngleClosestMode3 valueOf(String string) {
        return Enum.valueOf(AngleClosestMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AngleClosestMode3() {
        void var2_-1;
        void var1_-1;
    }

    private static AngleClosestMode3[] a(Object[] objectArray) {
        return new AngleClosestMode3[]{Angle, Closest, Clamped, Center, Head};
    }

    static {
        long l = 0x6B5043C342E8L ^ 0x7E3409D7AFF2L;
        Angle = new AngleClosestMode3("Angle", 0);
        Closest = new AngleClosestMode3("Closest", 1);
        Clamped = new AngleClosestMode3("Clamped", 2);
        Center = new AngleClosestMode3("Center", 3);
        Head = new AngleClosestMode3("Head", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-1673625055731894689L, (long)l);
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

