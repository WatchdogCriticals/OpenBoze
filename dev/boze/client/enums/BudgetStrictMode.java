/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BudgetStrictMode
extends Enum {
    public static final BudgetStrictMode Off;
    public static final BudgetStrictMode Budget;
    public static final BudgetStrictMode Strict;
    private static final BudgetStrictMode[] a;

    public static BudgetStrictMode[] values() {
        return (BudgetStrictMode[])a.clone();
    }

    public static BudgetStrictMode valueOf(String string) {
        return Enum.valueOf(BudgetStrictMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BudgetStrictMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BudgetStrictMode[] a(Object[] objectArray) {
        return new BudgetStrictMode[]{Off, Budget, Strict};
    }

    static {
        long l = 0x120444F792E4L ^ 0x4A6C84BB2545L;
        Off = new BudgetStrictMode("Off", 0);
        Budget = new BudgetStrictMode("Budget", 1);
        Strict = new BudgetStrictMode("Strict", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-5577756117278144148L, (long)l);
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

