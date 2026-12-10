/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class TopLeftTopRightMode
extends Enum {
    public static final TopLeftTopRightMode TopLeft;
    public static final TopLeftTopRightMode TopRight;
    public static final TopLeftTopRightMode BottomRight;
    public static final TopLeftTopRightMode BottomLeft;
    private static final TopLeftTopRightMode[] a;

    public static TopLeftTopRightMode[] values() {
        return (TopLeftTopRightMode[])a.clone();
    }

    public static TopLeftTopRightMode valueOf(String string) {
        return Enum.valueOf(TopLeftTopRightMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TopLeftTopRightMode() {
        void var2_-1;
        void var1_-1;
    }

    private static TopLeftTopRightMode[] a(Object[] objectArray) {
        return new TopLeftTopRightMode[]{TopLeft, TopRight, BottomRight, BottomLeft};
    }

    static {
        long l = 0x144C367176DCL ^ 0x4D71E32ADD37L;
        TopLeft = new TopLeftTopRightMode("TopLeft", 0);
        TopRight = new TopLeftTopRightMode("TopRight", 1);
        BottomRight = new TopLeftTopRightMode("BottomRight", 2);
        BottomLeft = new TopLeftTopRightMode("BottomLeft", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-5893070674160681095L, (long)l);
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

