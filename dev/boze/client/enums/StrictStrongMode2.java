/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StrictStrongMode2
extends Enum {
    public static final StrictStrongMode2 Off;
    public static final StrictStrongMode2 Strict;
    public static final StrictStrongMode2 Strong;
    private static final StrictStrongMode2[] a;

    public static StrictStrongMode2[] values() {
        return (StrictStrongMode2[])a.clone();
    }

    public static StrictStrongMode2 valueOf(String string) {
        return Enum.valueOf(StrictStrongMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StrictStrongMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static StrictStrongMode2[] a(Object[] objectArray) {
        return new StrictStrongMode2[]{Off, Strict, Strong};
    }

    static {
        long l = 0x76D6A84E2679L ^ 0x65579D3E37E5L;
        Off = new StrictStrongMode2("Off", 0);
        Strict = new StrictStrongMode2("Strict", 1);
        Strong = new StrictStrongMode2("Strong", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)1468847173588390264L, (long)l);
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

