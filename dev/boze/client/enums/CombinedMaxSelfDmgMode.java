/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class CombinedMaxSelfDmgMode
extends Enum {
    public static final CombinedMaxSelfDmgMode Combined;
    public static final CombinedMaxSelfDmgMode MaxSelfDmg;
    public static final CombinedMaxSelfDmgMode Balance;
    private static final CombinedMaxSelfDmgMode[] a;

    public static CombinedMaxSelfDmgMode[] values() {
        return (CombinedMaxSelfDmgMode[])a.clone();
    }

    public static CombinedMaxSelfDmgMode valueOf(String string) {
        return Enum.valueOf(CombinedMaxSelfDmgMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CombinedMaxSelfDmgMode() {
        void var2_-1;
        void var1_-1;
    }

    private static CombinedMaxSelfDmgMode[] a(Object[] objectArray) {
        return new CombinedMaxSelfDmgMode[]{Combined, MaxSelfDmg, Balance};
    }

    static {
        long l = 0x5CC275BA07E2L ^ 0x4F852CC715B9L;
        Combined = new CombinedMaxSelfDmgMode("Combined", 0);
        MaxSelfDmg = new CombinedMaxSelfDmgMode("MaxSelfDmg", 1);
        Balance = new CombinedMaxSelfDmgMode("Balance", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)1465688596804741300L, (long)l);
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

