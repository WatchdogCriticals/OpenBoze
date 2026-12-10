/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class HypixelSwordMode
extends Enum {
    public static final HypixelSwordMode Hypixel;
    public static final HypixelSwordMode Sword;
    public static final HypixelSwordMode Custom;
    private static final HypixelSwordMode[] a;

    public static HypixelSwordMode[] values() {
        return (HypixelSwordMode[])a.clone();
    }

    public static HypixelSwordMode valueOf(String string) {
        return Enum.valueOf(HypixelSwordMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HypixelSwordMode() {
        void var2_-1;
        void var1_-1;
    }

    private static HypixelSwordMode[] a(Object[] objectArray) {
        return new HypixelSwordMode[]{Hypixel, Sword, Custom};
    }

    static {
        long l = 0x26A891F109A3L ^ 0x2096CB43F149L;
        Hypixel = new HypixelSwordMode("Hypixel", 0);
        Sword = new HypixelSwordMode("Sword", 1);
        Custom = new HypixelSwordMode("Custom", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-277317425778987024L, (long)l);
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

