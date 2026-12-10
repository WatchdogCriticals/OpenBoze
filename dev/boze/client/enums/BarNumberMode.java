/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BarNumberMode
extends Enum {
    public static final BarNumberMode Bar;
    public static final BarNumberMode Number;
    public static final BarNumberMode Both;
    private static final BarNumberMode[] a;

    public static BarNumberMode[] values() {
        return (BarNumberMode[])a.clone();
    }

    public static BarNumberMode valueOf(String string) {
        return Enum.valueOf(BarNumberMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BarNumberMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BarNumberMode[] a(Object[] objectArray) {
        return new BarNumberMode[]{Bar, Number, Both};
    }

    static {
        long l = 0x25848C1E6C4BL ^ 0x822DD8DF0DEL;
        Bar = new BarNumberMode("Bar", 0);
        Number = new BarNumberMode("Number", 1);
        Both = new BarNumberMode("Both", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-7363433022072906294L, (long)l);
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

