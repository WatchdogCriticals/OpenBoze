/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AlwaysMode2
extends Enum {
    public static final AlwaysMode2 Off;
    public static final AlwaysMode2 On;
    public static final AlwaysMode2 Always;
    private static final AlwaysMode2[] a;

    public static AlwaysMode2[] values() {
        return (AlwaysMode2[])a.clone();
    }

    public static AlwaysMode2 valueOf(String string) {
        return Enum.valueOf(AlwaysMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AlwaysMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static AlwaysMode2[] a(Object[] objectArray) {
        return new AlwaysMode2[]{Off, On, Always};
    }

    static {
        long l = 0x6D49546F4CL ^ 0x1E3AB2B8F92CL;
        Off = new AlwaysMode2("Off", 0);
        On = new AlwaysMode2("On", 1);
        Always = new AlwaysMode2("Always", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-7932779952168391685L, (long)l);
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

