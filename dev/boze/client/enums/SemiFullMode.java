/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SemiFullMode
extends Enum {
    public static final SemiFullMode Off;
    public static final SemiFullMode Semi;
    public static final SemiFullMode Full;
    private static final SemiFullMode[] a;

    public static SemiFullMode[] values() {
        return (SemiFullMode[])a.clone();
    }

    public static SemiFullMode valueOf(String string) {
        return Enum.valueOf(SemiFullMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SemiFullMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SemiFullMode[] a(Object[] objectArray) {
        return new SemiFullMode[]{Off, Semi, Full};
    }

    static {
        long l = 0x5DFCE69D4125L ^ 0x3B0A2A3D2DF2L;
        Off = new SemiFullMode("Off", 0);
        Semi = new SemiFullMode("Semi", 1);
        Full = new SemiFullMode("Full", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)7570345074075426003L, (long)l);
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

