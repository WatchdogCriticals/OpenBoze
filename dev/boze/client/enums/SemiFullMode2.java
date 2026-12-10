/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SemiFullMode2
extends Enum {
    public static final SemiFullMode2 Off;
    public static final SemiFullMode2 Semi;
    public static final SemiFullMode2 Full;
    private static final SemiFullMode2[] a;

    public static SemiFullMode2[] values() {
        return (SemiFullMode2[])a.clone();
    }

    public static SemiFullMode2 valueOf(String string) {
        return Enum.valueOf(SemiFullMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SemiFullMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static SemiFullMode2[] a(Object[] objectArray) {
        return new SemiFullMode2[]{Off, Semi, Full};
    }

    static {
        long l = 0x79E4CD86B9AFL ^ 0x29759205D91EL;
        Off = new SemiFullMode2("Off", 0);
        Semi = new SemiFullMode2("Semi", 1);
        Full = new SemiFullMode2("Full", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)7333647677623204638L, (long)l);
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

