/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OpacityDownMode
extends Enum {
    public static final OpacityDownMode Off;
    public static final OpacityDownMode Opacity;
    public static final OpacityDownMode Down;
    public static final OpacityDownMode Up;
    private static final OpacityDownMode[] a;

    public static OpacityDownMode[] values() {
        return (OpacityDownMode[])a.clone();
    }

    public static OpacityDownMode valueOf(String string) {
        return Enum.valueOf(OpacityDownMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OpacityDownMode() {
        void var2_-1;
        void var1_-1;
    }

    private static OpacityDownMode[] a(Object[] objectArray) {
        return new OpacityDownMode[]{Off, Opacity, Down, Up};
    }

    static {
        long l = 0x4A26716E9017L ^ 0x4CA7B3E5FD3EL;
        Off = new OpacityDownMode("Off", 0);
        Opacity = new OpacityDownMode("Opacity", 1);
        Down = new OpacityDownMode("Down", 2);
        Up = new OpacityDownMode("Up", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)7543556931797816256L, (long)l);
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

