/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class VersionMode
extends Enum {
    public static final VersionMode V2;
    public static final VersionMode V3;
    public static final VersionMode Auto;
    private static final VersionMode[] a;

    public static VersionMode[] values() {
        return (VersionMode[])a.clone();
    }

    public static VersionMode valueOf(String string) {
        return Enum.valueOf(VersionMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VersionMode() {
        void var2_-1;
        void var1_-1;
    }

    private static VersionMode[] a(Object[] objectArray) {
        return new VersionMode[]{V2, V3, Auto};
    }

    static {
        long l = 0x5BE808D256F3L ^ 0x540F52519F9FL;
        V2 = new VersionMode("V2", 0);
        V3 = new VersionMode("V3", 1);
        Auto = new VersionMode("Auto", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-3518187628487140187L, (long)l);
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

