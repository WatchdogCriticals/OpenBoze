/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SwordAxeMode4
extends Enum {
    public static final SwordAxeMode4 Auto;
    public static final SwordAxeMode4 Sword;
    public static final SwordAxeMode4 Axe;
    public static final SwordAxeMode4 Mace;
    public static final SwordAxeMode4 Trident;
    private static final SwordAxeMode4[] a;

    public static SwordAxeMode4[] values() {
        return (SwordAxeMode4[])a.clone();
    }

    public static SwordAxeMode4 valueOf(String string) {
        return Enum.valueOf(SwordAxeMode4.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SwordAxeMode4() {
        void var2_-1;
        void var1_-1;
    }

    private static SwordAxeMode4[] a(Object[] objectArray) {
        return new SwordAxeMode4[]{Auto, Sword, Axe, Mace, Trident};
    }

    static {
        long l = 0x1864D62EA531L ^ 0x59198422D3FBL;
        Auto = new SwordAxeMode4("Auto", 0);
        Sword = new SwordAxeMode4("Sword", 1);
        Axe = new SwordAxeMode4("Axe", 2);
        Mace = new SwordAxeMode4("Mace", 3);
        Trident = new SwordAxeMode4("Trident", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8139570382434330500L, (long)l);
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

