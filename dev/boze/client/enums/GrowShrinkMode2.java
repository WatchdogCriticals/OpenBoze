/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class GrowShrinkMode2
extends Enum {
    public static final GrowShrinkMode2 Grow;
    public static final GrowShrinkMode2 Shrink;
    public static final GrowShrinkMode2 Cross;
    public static final GrowShrinkMode2 Static;
    private static final GrowShrinkMode2[] a;

    public static GrowShrinkMode2[] values() {
        return (GrowShrinkMode2[])a.clone();
    }

    public static GrowShrinkMode2 valueOf(String string) {
        return Enum.valueOf(GrowShrinkMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GrowShrinkMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static GrowShrinkMode2[] a(Object[] objectArray) {
        return new GrowShrinkMode2[]{Grow, Shrink, Cross, Static};
    }

    static {
        long l = 0x2954B74219C1L ^ 0x545D443E8142L;
        Grow = new GrowShrinkMode2("Grow", 0);
        Shrink = new GrowShrinkMode2("Shrink", 1);
        Cross = new GrowShrinkMode2("Cross", 2);
        Static = new GrowShrinkMode2("Static", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-7051581630657403186L, (long)l);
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

