/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ThrowSwapBackMode
extends Enum {
    public static final ThrowSwapBackMode Throw;
    public static final ThrowSwapBackMode SwapBack;
    private static final ThrowSwapBackMode[] a;

    public static ThrowSwapBackMode[] values() {
        return (ThrowSwapBackMode[])a.clone();
    }

    public static ThrowSwapBackMode valueOf(String string) {
        return Enum.valueOf(ThrowSwapBackMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ThrowSwapBackMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ThrowSwapBackMode[] a(Object[] objectArray) {
        return new ThrowSwapBackMode[]{Throw, SwapBack};
    }

    static {
        long l = 0x27EADFE77AFFL ^ 0x562D9D022156L;
        Throw = new ThrowSwapBackMode("Throw", 0);
        SwapBack = new ThrowSwapBackMode("SwapBack", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6723903286309521228L, (long)l);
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

