/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OnlyFacingMode
extends Enum {
    public static final OnlyFacingMode Off;
    public static final OnlyFacingMode On;
    public static final OnlyFacingMode OnlyFacing;
    private static final OnlyFacingMode[] a;

    public static OnlyFacingMode[] values() {
        return (OnlyFacingMode[])a.clone();
    }

    public static OnlyFacingMode valueOf(String string) {
        return Enum.valueOf(OnlyFacingMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OnlyFacingMode() {
        void var2_-1;
        void var1_-1;
    }

    private static OnlyFacingMode[] a(Object[] objectArray) {
        return new OnlyFacingMode[]{Off, On, OnlyFacing};
    }

    static {
        long l = 0x15A6C1C7268DL ^ 0x584144B6BF73L;
        Off = new OnlyFacingMode("Off", 0);
        On = new OnlyFacingMode("On", 1);
        OnlyFacing = new OnlyFacingMode("OnlyFacing", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-7159717938586662629L, (long)l);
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

