/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FlatTallMode;

public final class CoverMode2
extends Enum {
    public static final CoverMode2 Open;
    public static final CoverMode2 Cover;
    public static final CoverMode2 Only;
    public final FlatTallMode a;
    private static final CoverMode2[] b;

    public static CoverMode2[] values() {
        return (CoverMode2[])b.clone();
    }

    public static CoverMode2 valueOf(String string) {
        return Enum.valueOf(CoverMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CoverMode2() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.a = var3_2;
    }

    private static CoverMode2[] a(Object[] objectArray) {
        return new CoverMode2[]{Open, Cover, Only};
    }

    static {
        long l = 0x7147D2B8021L ^ 0x477BAD29A919L;
        Open = new CoverMode2("Open", 0, FlatTallMode.Tall);
        Cover = new CoverMode2("Cover", 1, FlatTallMode.Top);
        Only = new CoverMode2("Only", 2, FlatTallMode.Head);
        b = ZkmStringPool.a("r", (Object)new Object[0], (long)3410257219255290198L, (long)l);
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

