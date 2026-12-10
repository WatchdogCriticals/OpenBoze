/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SwordAxeMode2
extends Enum {
    public static final SwordAxeMode2 Sword;
    public static final SwordAxeMode2 Axe;
    public static final SwordAxeMode2 Mace;
    public static final SwordAxeMode2 Any;
    private static final SwordAxeMode2[] a;

    public static SwordAxeMode2[] values() {
        return (SwordAxeMode2[])a.clone();
    }

    public static SwordAxeMode2 valueOf(String string) {
        return Enum.valueOf(SwordAxeMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SwordAxeMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static SwordAxeMode2[] a(Object[] objectArray) {
        return new SwordAxeMode2[]{Sword, Axe, Mace, Any};
    }

    static {
        long l = 0x71B91D434A58L ^ 0x2032F66A3095L;
        Sword = new SwordAxeMode2("Sword", 0);
        Axe = new SwordAxeMode2("Axe", 1);
        Mace = new SwordAxeMode2("Mace", 2);
        Any = new SwordAxeMode2("Any", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8972141889935318089L, (long)l);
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

