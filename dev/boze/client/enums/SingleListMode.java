/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SingleListMode
extends Enum {
    public static final SingleListMode Single;
    public static final SingleListMode List;
    private static final SingleListMode[] a;

    public static SingleListMode[] values() {
        return (SingleListMode[])a.clone();
    }

    public static SingleListMode valueOf(String string) {
        return Enum.valueOf(SingleListMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SingleListMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SingleListMode[] a(Object[] objectArray) {
        return new SingleListMode[]{Single, List};
    }

    static {
        long l = 0xE06E1299670L ^ 0x1877C758D7F4L;
        Single = new SingleListMode("Single", 0);
        List = new SingleListMode("List", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5012172769639516953L, (long)l);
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

