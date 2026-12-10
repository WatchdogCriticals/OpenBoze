/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OnlySurroundOSPlusMode
extends Enum {
    public static final OnlySurroundOSPlusMode Off;
    public static final OnlySurroundOSPlusMode On;
    public static final OnlySurroundOSPlusMode OnlySurround;
    public static final OnlySurroundOSPlusMode OSPlus;
    private static final OnlySurroundOSPlusMode[] a;

    public static OnlySurroundOSPlusMode[] values() {
        return (OnlySurroundOSPlusMode[])a.clone();
    }

    public static OnlySurroundOSPlusMode valueOf(String string) {
        return Enum.valueOf(OnlySurroundOSPlusMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OnlySurroundOSPlusMode() {
        void var2_-1;
        void var1_-1;
    }

    private static OnlySurroundOSPlusMode[] a(Object[] objectArray) {
        return new OnlySurroundOSPlusMode[]{Off, On, OnlySurround, OSPlus};
    }

    static {
        long l = 0x67B205773BF7L ^ 0x4FC47926DCC7L;
        Off = new OnlySurroundOSPlusMode("Off", 0);
        On = new OnlySurroundOSPlusMode("On", 1);
        OnlySurround = new OnlySurroundOSPlusMode("OnlySurround", 2);
        OSPlus = new OnlySurroundOSPlusMode("OSPlus", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2273166465784609484L, (long)l);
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

