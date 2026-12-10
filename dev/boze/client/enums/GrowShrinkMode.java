/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class GrowShrinkMode
extends Enum {
    public static final GrowShrinkMode Grow;
    public static final GrowShrinkMode Shrink;
    public static final GrowShrinkMode Cross;
    public static final GrowShrinkMode Static;
    private static final GrowShrinkMode[] a;

    public static GrowShrinkMode[] values() {
        return (GrowShrinkMode[])a.clone();
    }

    public static GrowShrinkMode valueOf(String string) {
        return Enum.valueOf(GrowShrinkMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GrowShrinkMode() {
        void var2_-1;
        void var1_-1;
    }

    private static GrowShrinkMode[] a(Object[] objectArray) {
        return new GrowShrinkMode[]{Grow, Shrink, Cross, Static};
    }

    static {
        long l = 0x10074F672E42L ^ 0x2B9696775B86L;
        Grow = new GrowShrinkMode("Grow", 0);
        Shrink = new GrowShrinkMode("Shrink", 1);
        Cross = new GrowShrinkMode("Cross", 2);
        Static = new GrowShrinkMode("Static", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8262958977220124354L, (long)l);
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

