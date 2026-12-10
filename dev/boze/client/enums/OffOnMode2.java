/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OffOnMode2
extends Enum {
    public static final OffOnMode2 Off;
    public static final OffOnMode2 On;
    private static final OffOnMode2[] a;

    public static OffOnMode2[] values() {
        return (OffOnMode2[])a.clone();
    }

    public static OffOnMode2 valueOf(String string) {
        return Enum.valueOf(OffOnMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OffOnMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static OffOnMode2[] a(Object[] objectArray) {
        return new OffOnMode2[]{Off, On};
    }

    static {
        long l = 0x6E8C7D8EF0A3L ^ 0x3ED30D5B8274L;
        Off = new OffOnMode2("Off", 0);
        On = new OffOnMode2("On", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8372762416206159650L, (long)l);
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

