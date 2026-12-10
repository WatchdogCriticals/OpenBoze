/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SmartMode2
extends Enum {
    public static final SmartMode2 Off;
    public static final SmartMode2 On;
    public static final SmartMode2 Smart;
    private static final SmartMode2[] a;

    public static SmartMode2[] values() {
        return (SmartMode2[])a.clone();
    }

    public static SmartMode2 valueOf(String string) {
        return Enum.valueOf(SmartMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SmartMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static SmartMode2[] a(Object[] objectArray) {
        return new SmartMode2[]{Off, On, Smart};
    }

    static {
        long l = 0x683D1DF51018L ^ 0x7AFAE45B9629L;
        Off = new SmartMode2("Off", 0);
        On = new SmartMode2("On", 1);
        Smart = new SmartMode2("Smart", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-9204135185077729385L, (long)l);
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

