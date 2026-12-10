/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AutoCrystalMode
extends Enum {
    public static final AutoCrystalMode Off;
    public static final AutoCrystalMode AutoCrystal;
    public static final AutoCrystalMode Custom;
    private static final AutoCrystalMode[] a;

    public static AutoCrystalMode[] values() {
        return (AutoCrystalMode[])a.clone();
    }

    public static AutoCrystalMode valueOf(String string) {
        return Enum.valueOf(AutoCrystalMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AutoCrystalMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AutoCrystalMode[] a(Object[] objectArray) {
        return new AutoCrystalMode[]{Off, AutoCrystal, Custom};
    }

    static {
        long l = 0x407C2B1C51CAL ^ 0x5FAAEDF3A315L;
        Off = new AutoCrystalMode("Off", 0);
        AutoCrystal = new AutoCrystalMode("AutoCrystal", 1);
        Custom = new AutoCrystalMode("Custom", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-685713986467726134L, (long)l);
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

