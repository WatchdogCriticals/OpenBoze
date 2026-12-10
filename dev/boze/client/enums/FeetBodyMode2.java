/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class FeetBodyMode2
extends Enum {
    public static final FeetBodyMode2 Feet;
    public static final FeetBodyMode2 Body;
    public static final FeetBodyMode2 Eyes;
    private static final FeetBodyMode2[] a;

    public static FeetBodyMode2[] values() {
        return (FeetBodyMode2[])a.clone();
    }

    public static FeetBodyMode2 valueOf(String string) {
        return Enum.valueOf(FeetBodyMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FeetBodyMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static FeetBodyMode2[] a(Object[] objectArray) {
        return new FeetBodyMode2[]{Feet, Body, Eyes};
    }

    static {
        long l = 0x2EFEAB7B54DAL ^ 0x3F8FDFA6E0F7L;
        Feet = new FeetBodyMode2("Feet", 0);
        Body = new FeetBodyMode2("Body", 1);
        Eyes = new FeetBodyMode2("Eyes", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-5551073026989257917L, (long)l);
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

