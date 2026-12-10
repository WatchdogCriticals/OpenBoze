/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StrongStrictMode3
extends Enum {
    public static final StrongStrictMode3 Off;
    public static final StrongStrictMode3 Strong;
    public static final StrongStrictMode3 Strict;
    public static final StrongStrictMode3 Toggle;
    private static final StrongStrictMode3[] a;

    public static StrongStrictMode3[] values() {
        return (StrongStrictMode3[])a.clone();
    }

    public static StrongStrictMode3 valueOf(String string) {
        return Enum.valueOf(StrongStrictMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StrongStrictMode3() {
        void var2_-1;
        void var1_-1;
    }

    private static StrongStrictMode3[] a(Object[] objectArray) {
        return new StrongStrictMode3[]{Off, Strong, Strict, Toggle};
    }

    static {
        long l = 0x4121392C507AL ^ 0x6A25F162D27EL;
        Off = new StrongStrictMode3("Off", 0);
        Strong = new StrongStrictMode3("Strong", 1);
        Strict = new StrongStrictMode3("Strict", 2);
        Toggle = new StrongStrictMode3("Toggle", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8736914304851464015L, (long)l);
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

