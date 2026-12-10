/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ForceMode2
extends Enum {
    public static final ForceMode2 Off;
    public static final ForceMode2 On;
    public static final ForceMode2 Force;
    private static final ForceMode2[] a;

    public static ForceMode2[] values() {
        return (ForceMode2[])a.clone();
    }

    public static ForceMode2 valueOf(String string) {
        return Enum.valueOf(ForceMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ForceMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static ForceMode2[] a(Object[] objectArray) {
        return new ForceMode2[]{Off, On, Force};
    }

    static {
        long l = 0x66CE61B0331EL ^ 0x39FF43F6AD1EL;
        Off = new ForceMode2("Off", 0);
        On = new ForceMode2("On", 1);
        Force = new ForceMode2("Force", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-7423485808242287769L, (long)l);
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

