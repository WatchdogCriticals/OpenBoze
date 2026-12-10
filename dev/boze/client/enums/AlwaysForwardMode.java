/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AlwaysForwardMode
extends Enum {
    public static final AlwaysForwardMode Always;
    public static final AlwaysForwardMode Forward;
    public static final AlwaysForwardMode Omni;
    private static final AlwaysForwardMode[] a;

    public static AlwaysForwardMode[] values() {
        return (AlwaysForwardMode[])a.clone();
    }

    public static AlwaysForwardMode valueOf(String string) {
        return Enum.valueOf(AlwaysForwardMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AlwaysForwardMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AlwaysForwardMode[] a(Object[] objectArray) {
        return new AlwaysForwardMode[]{Always, Forward, Omni};
    }

    static {
        long l = 0x643451AD5E78L ^ 0x4E41DB0AFF81L;
        Always = new AlwaysForwardMode("Always", 0);
        Forward = new AlwaysForwardMode("Forward", 1);
        Omni = new AlwaysForwardMode("Omni", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6433078180425308613L, (long)l);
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

