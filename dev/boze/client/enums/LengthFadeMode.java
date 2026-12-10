/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class LengthFadeMode
extends Enum {
    public static final LengthFadeMode Off;
    public static final LengthFadeMode Length;
    public static final LengthFadeMode Fade;
    private static final LengthFadeMode[] a;

    public static LengthFadeMode[] values() {
        return (LengthFadeMode[])a.clone();
    }

    public static LengthFadeMode valueOf(String string) {
        return Enum.valueOf(LengthFadeMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LengthFadeMode() {
        void var2_-1;
        void var1_-1;
    }

    private static LengthFadeMode[] a(Object[] objectArray) {
        return new LengthFadeMode[]{Off, Length, Fade};
    }

    static {
        long l = 0x24B2830B069L ^ 0x312B7614738DL;
        Off = new LengthFadeMode("Off", 0);
        Length = new LengthFadeMode("Length", 1);
        Fade = new LengthFadeMode("Fade", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4118842684624273276L, (long)l);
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

