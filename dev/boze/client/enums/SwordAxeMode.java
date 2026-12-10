/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SwordAxeMode
extends Enum {
    public static final SwordAxeMode Sword;
    public static final SwordAxeMode Axe;
    public static final SwordAxeMode Mace;
    public static final SwordAxeMode Spear;
    public static final SwordAxeMode Trident;
    private static final SwordAxeMode[] a;

    public static SwordAxeMode[] values() {
        return (SwordAxeMode[])a.clone();
    }

    public static SwordAxeMode valueOf(String string) {
        return Enum.valueOf(SwordAxeMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SwordAxeMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SwordAxeMode[] a(Object[] objectArray) {
        return new SwordAxeMode[]{Sword, Axe, Mace, Spear, Trident};
    }

    static {
        long l = 0xFDD2BFF72FBL ^ 0x56300124B326L;
        Sword = new SwordAxeMode("Sword", 0);
        Axe = new SwordAxeMode("Axe", 1);
        Mace = new SwordAxeMode("Mace", 2);
        Spear = new SwordAxeMode("Spear", 3);
        Trident = new SwordAxeMode("Trident", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158471772362745499L, (long)l);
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

