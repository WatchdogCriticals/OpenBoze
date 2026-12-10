/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class WaterLavaMode
extends Enum {
    public static final WaterLavaMode Off;
    public static final WaterLavaMode Water;
    public static final WaterLavaMode Lava;
    public static final WaterLavaMode Both;
    private static final WaterLavaMode[] a;

    public static WaterLavaMode[] values() {
        return (WaterLavaMode[])a.clone();
    }

    public static WaterLavaMode valueOf(String string) {
        return Enum.valueOf(WaterLavaMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private WaterLavaMode() {
        void var2_-1;
        void var1_-1;
    }

    private static WaterLavaMode[] a(Object[] objectArray) {
        return new WaterLavaMode[]{Off, Water, Lava, Both};
    }

    static {
        long l = 0x6BB30BF6E48EL ^ 0x5CAAEDBE04DEL;
        Off = new WaterLavaMode("Off", 0);
        Water = new WaterLavaMode("Water", 1);
        Lava = new WaterLavaMode("Lava", 2);
        Both = new WaterLavaMode("Both", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-1940165917970802755L, (long)l);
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

