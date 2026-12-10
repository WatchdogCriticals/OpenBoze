/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BelowAboveMode
extends Enum {
    public static final BelowAboveMode Below;
    public static final BelowAboveMode Above;
    private static final BelowAboveMode[] a;

    public static BelowAboveMode[] values() {
        return (BelowAboveMode[])a.clone();
    }

    public static BelowAboveMode valueOf(String string) {
        return Enum.valueOf(BelowAboveMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BelowAboveMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BelowAboveMode[] a(Object[] objectArray) {
        return new BelowAboveMode[]{Below, Above};
    }

    static {
        long l = 0x2C4017E90732L ^ 0x6B07CDD555FDL;
        Below = new BelowAboveMode("Below", 0);
        Above = new BelowAboveMode("Above", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6250979000351679782L, (long)l);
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

