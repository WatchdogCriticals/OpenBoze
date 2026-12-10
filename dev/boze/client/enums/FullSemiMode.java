/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class FullSemiMode
extends Enum {
    public static final FullSemiMode Off;
    public static final FullSemiMode Full;
    public static final FullSemiMode Semi;
    private static final FullSemiMode[] a;

    public static FullSemiMode[] values() {
        return (FullSemiMode[])a.clone();
    }

    public static FullSemiMode valueOf(String string) {
        return Enum.valueOf(FullSemiMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FullSemiMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FullSemiMode[] a(Object[] objectArray) {
        return new FullSemiMode[]{Off, Full, Semi};
    }

    static {
        long l = 0x4CC57B72AE1EL ^ 0x241782AB37E4L;
        Off = new FullSemiMode("Off", 0);
        Full = new FullSemiMode("Full", 1);
        Semi = new FullSemiMode("Semi", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-7197671558750036605L, (long)l);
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

