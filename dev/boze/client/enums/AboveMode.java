/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AboveMode
extends Enum {
    public static final AboveMode Off;
    public static final AboveMode On;
    public static final AboveMode Above;
    private static final AboveMode[] a;

    public static AboveMode[] values() {
        return (AboveMode[])a.clone();
    }

    public static AboveMode valueOf(String string) {
        return Enum.valueOf(AboveMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AboveMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AboveMode[] a(Object[] objectArray) {
        return new AboveMode[]{Off, On, Above};
    }

    static {
        long l = 0x55501CE04E0EL ^ 0x644E8BBF428BL;
        Off = new AboveMode("Off", 0);
        On = new AboveMode("On", 1);
        Above = new AboveMode("Above", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)690205859068041557L, (long)l);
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

