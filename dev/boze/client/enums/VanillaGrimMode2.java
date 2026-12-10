/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class VanillaGrimMode2
extends Enum {
    public static final VanillaGrimMode2 Off;
    public static final VanillaGrimMode2 Vanilla;
    public static final VanillaGrimMode2 Grim;
    public static final VanillaGrimMode2 GrimOld;
    public static final VanillaGrimMode2 WebTP;
    private static final VanillaGrimMode2[] a;

    public static VanillaGrimMode2[] values() {
        return (VanillaGrimMode2[])a.clone();
    }

    public static VanillaGrimMode2 valueOf(String string) {
        return Enum.valueOf(VanillaGrimMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VanillaGrimMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static VanillaGrimMode2[] a(Object[] objectArray) {
        return new VanillaGrimMode2[]{Off, Vanilla, Grim, GrimOld, WebTP};
    }

    static {
        long l = 0x7E823D8A69A3L ^ 0x2D3C2ADE444AL;
        Off = new VanillaGrimMode2("Off", 0);
        Vanilla = new VanillaGrimMode2("Vanilla", 1);
        Grim = new VanillaGrimMode2("Grim", 2);
        GrimOld = new VanillaGrimMode2("GrimOld", 3);
        WebTP = new VanillaGrimMode2("WebTP", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)2888077450754000555L, (long)l);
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

