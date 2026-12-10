/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class FeetBodyMode3
extends Enum {
    public static final FeetBodyMode3 Feet;
    public static final FeetBodyMode3 Body;
    public static final FeetBodyMode3 Head;
    private static final FeetBodyMode3[] a;

    public static FeetBodyMode3[] values() {
        return (FeetBodyMode3[])a.clone();
    }

    public static FeetBodyMode3 valueOf(String string) {
        return Enum.valueOf(FeetBodyMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FeetBodyMode3() {
        void var2_-1;
        void var1_-1;
    }

    private static FeetBodyMode3[] a(Object[] objectArray) {
        return new FeetBodyMode3[]{Feet, Body, Head};
    }

    static {
        long l = 0x24E42819CA5L ^ 0x5262FBFB4C62L;
        Feet = new FeetBodyMode3("Feet", 0);
        Body = new FeetBodyMode3("Body", 1);
        Head = new FeetBodyMode3("Head", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-3002928321175669655L, (long)l);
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

