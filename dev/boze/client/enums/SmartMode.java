/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SmartMode
extends Enum {
    public static final SmartMode Off;
    public static final SmartMode On;
    public static final SmartMode Smart;
    private static final SmartMode[] a;

    public static SmartMode[] values() {
        return (SmartMode[])a.clone();
    }

    public static SmartMode valueOf(String string) {
        return Enum.valueOf(SmartMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SmartMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SmartMode[] a(Object[] objectArray) {
        return new SmartMode[]{Off, On, Smart};
    }

    static {
        long l = 0x27D63C7E5826L ^ 0x714FD906E229L;
        Off = new SmartMode("Off", 0);
        On = new SmartMode("On", 1);
        Smart = new SmartMode("Smart", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4819464387512051899L, (long)l);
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

