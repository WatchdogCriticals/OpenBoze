/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SwordAxeMode3
extends Enum {
    public static final SwordAxeMode3 Sword;
    public static final SwordAxeMode3 Axe;
    public static final SwordAxeMode3 Mace;
    public static final SwordAxeMode3 Any;
    private static final SwordAxeMode3[] a;

    public static SwordAxeMode3[] values() {
        return (SwordAxeMode3[])a.clone();
    }

    public static SwordAxeMode3 valueOf(String string) {
        return Enum.valueOf(SwordAxeMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SwordAxeMode3() {
        void var2_-1;
        void var1_-1;
    }

    private static SwordAxeMode3[] a(Object[] objectArray) {
        return new SwordAxeMode3[]{Sword, Axe, Mace, Any};
    }

    static {
        long l = 0x53CEAA4272EAL ^ 0x4FC25C7532FFL;
        Sword = new SwordAxeMode3("Sword", 0);
        Axe = new SwordAxeMode3("Axe", 1);
        Mace = new SwordAxeMode3("Mace", 2);
        Any = new SwordAxeMode3("Any", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5126788619337240818L, (long)l);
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

