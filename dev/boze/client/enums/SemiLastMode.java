/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SemiLastMode
extends Enum {
    public static final SemiLastMode Off;
    public static final SemiLastMode Semi;
    public static final SemiLastMode SemiLast;
    public static final SemiLastMode Full;
    private static final SemiLastMode[] a;

    public static SemiLastMode[] values() {
        return (SemiLastMode[])a.clone();
    }

    public static SemiLastMode valueOf(String string) {
        return Enum.valueOf(SemiLastMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SemiLastMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SemiLastMode[] a(Object[] objectArray) {
        return new SemiLastMode[]{Off, Semi, SemiLast, Full};
    }

    static {
        long l = 0x3371FE1D666BL ^ 0x78DCF44E213CL;
        Off = new SemiLastMode("Off", 0);
        Semi = new SemiLastMode("Semi", 1);
        SemiLast = new SemiLastMode("SemiLast", 2);
        Full = new SemiLastMode("Full", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)4889862005531234807L, (long)l);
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

