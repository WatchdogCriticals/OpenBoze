/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SilkTouchFortuneMode
extends Enum {
    public static final SilkTouchFortuneMode SilkTouch;
    public static final SilkTouchFortuneMode Fortune;
    public static final SilkTouchFortuneMode Both;
    private static final SilkTouchFortuneMode[] a;

    public static SilkTouchFortuneMode[] values() {
        return (SilkTouchFortuneMode[])a.clone();
    }

    public static SilkTouchFortuneMode valueOf(String string) {
        return Enum.valueOf(SilkTouchFortuneMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SilkTouchFortuneMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SilkTouchFortuneMode[] a(Object[] objectArray) {
        return new SilkTouchFortuneMode[]{SilkTouch, Fortune, Both};
    }

    static {
        long l = 0xE41AAB9EB8BL ^ 0x1425E9CB9160L;
        SilkTouch = new SilkTouchFortuneMode("SilkTouch", 0);
        Fortune = new SilkTouchFortuneMode("Fortune", 1);
        Both = new SilkTouchFortuneMode("Both", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)9167591937208093176L, (long)l);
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

