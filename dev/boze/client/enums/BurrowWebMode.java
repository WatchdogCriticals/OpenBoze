/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BurrowWebMode
extends Enum {
    public static final BurrowWebMode Burrow;
    public static final BurrowWebMode Web;
    private static final BurrowWebMode[] a;

    public static BurrowWebMode[] values() {
        return (BurrowWebMode[])a.clone();
    }

    public static BurrowWebMode valueOf(String string) {
        return Enum.valueOf(BurrowWebMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BurrowWebMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BurrowWebMode[] a(Object[] objectArray) {
        return new BurrowWebMode[]{Burrow, Web};
    }

    static {
        long l = 0xADB305C33BBL ^ 0x5D1A0BC36C5CL;
        Burrow = new BurrowWebMode("Burrow", 0);
        Web = new BurrowWebMode("Web", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6518963206920044892L, (long)l);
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

