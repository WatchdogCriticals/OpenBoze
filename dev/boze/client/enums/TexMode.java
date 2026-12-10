/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class TexMode
extends Enum {
    public static final TexMode Off;
    public static final TexMode Tex;
    public static final TexMode On;
    private static final TexMode[] a;

    public static TexMode[] values() {
        return (TexMode[])a.clone();
    }

    public static TexMode valueOf(String string) {
        return Enum.valueOf(TexMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TexMode() {
        void var2_-1;
        void var1_-1;
    }

    private static TexMode[] a(Object[] objectArray) {
        return new TexMode[]{Off, Tex, On};
    }

    static {
        long l = 0x35A0957E387AL ^ 0x42251732992EL;
        Off = new TexMode("Off", 0);
        Tex = new TexMode("Tex", 1);
        On = new TexMode("On", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6551615671907420129L, (long)l);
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

