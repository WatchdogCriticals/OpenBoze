/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class FastStrictMode
extends Enum {
    public static final FastStrictMode Off;
    public static final FastStrictMode Normal;
    public static final FastStrictMode Fast;
    public static final FastStrictMode Strict;
    private static final FastStrictMode[] a;

    public static FastStrictMode[] values() {
        return (FastStrictMode[])a.clone();
    }

    public static FastStrictMode valueOf(String string) {
        return Enum.valueOf(FastStrictMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FastStrictMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FastStrictMode[] a(Object[] objectArray) {
        return new FastStrictMode[]{Off, Normal, Fast, Strict};
    }

    static {
        long l = 0x4A10EF0FA9F8L ^ 0x126A2C65F22DL;
        Off = new FastStrictMode("Off", 0);
        Normal = new FastStrictMode("Normal", 1);
        Fast = new FastStrictMode("Fast", 2);
        Strict = new FastStrictMode("Strict", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6678501895531405852L, (long)l);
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

