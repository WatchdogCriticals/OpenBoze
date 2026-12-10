/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SingleMultiMode
extends Enum {
    public static final SingleMultiMode Single;
    public static final SingleMultiMode Multi;
    private static final SingleMultiMode[] a;

    public static SingleMultiMode[] values() {
        return (SingleMultiMode[])a.clone();
    }

    public static SingleMultiMode valueOf(String string) {
        return Enum.valueOf(SingleMultiMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SingleMultiMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SingleMultiMode[] a(Object[] objectArray) {
        return new SingleMultiMode[]{Single, Multi};
    }

    static {
        long l = 0x4E0E78119347L ^ 0x48832DC1497L;
        Single = new SingleMultiMode("Single", 0);
        Multi = new SingleMultiMode("Multi", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-9028690212449699500L, (long)l);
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

