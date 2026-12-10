/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OnceRightClickMode2
extends Enum {
    public static final OnceRightClickMode2 Once;
    public static final OnceRightClickMode2 RightClick;
    public static final OnceRightClickMode2 Bind;
    private static final OnceRightClickMode2[] a;

    public static OnceRightClickMode2[] values() {
        return (OnceRightClickMode2[])a.clone();
    }

    public static OnceRightClickMode2 valueOf(String string) {
        return Enum.valueOf(OnceRightClickMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OnceRightClickMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static OnceRightClickMode2[] a(Object[] objectArray) {
        return new OnceRightClickMode2[]{Once, RightClick, Bind};
    }

    static {
        long l = 0x70F678423856L ^ 0x2D425AE72098L;
        Once = new OnceRightClickMode2("Once", 0);
        RightClick = new OnceRightClickMode2("RightClick", 1);
        Bind = new OnceRightClickMode2("Bind", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)2287510327605161657L, (long)l);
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

