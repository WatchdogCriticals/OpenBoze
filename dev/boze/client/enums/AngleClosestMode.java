/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AngleClosestMode
extends Enum {
    public static final AngleClosestMode Angle;
    public static final AngleClosestMode Closest;
    public static final AngleClosestMode Clamped;
    public static final AngleClosestMode Center;
    private static final AngleClosestMode[] a;

    public static AngleClosestMode[] values() {
        return (AngleClosestMode[])a.clone();
    }

    public static AngleClosestMode valueOf(String string) {
        return Enum.valueOf(AngleClosestMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AngleClosestMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AngleClosestMode[] a(Object[] objectArray) {
        return new AngleClosestMode[]{Angle, Closest, Clamped, Center};
    }

    static {
        long l = 0x5C4B39543C07L ^ 0x2F9395B1CFEBL;
        Angle = new AngleClosestMode("Angle", 0);
        Closest = new AngleClosestMode("Closest", 1);
        Clamped = new AngleClosestMode("Clamped", 2);
        Center = new AngleClosestMode("Center", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-805787374088769732L, (long)l);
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

