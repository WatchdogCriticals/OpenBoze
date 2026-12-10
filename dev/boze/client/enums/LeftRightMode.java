/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class LeftRightMode
extends Enum {
    public static final LeftRightMode Left;
    public static final LeftRightMode Right;
    public static final LeftRightMode Random;
    private static final LeftRightMode[] a;

    public static LeftRightMode[] values() {
        return (LeftRightMode[])a.clone();
    }

    public static LeftRightMode valueOf(String string) {
        return Enum.valueOf(LeftRightMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LeftRightMode() {
        void var2_-1;
        void var1_-1;
    }

    private static LeftRightMode[] a(Object[] objectArray) {
        return new LeftRightMode[]{Left, Right, Random};
    }

    static {
        long l = 0x4DE72B810153L ^ 0x4F8D9FED6C0AL;
        Left = new LeftRightMode("Left", 0);
        Right = new LeftRightMode("Right", 1);
        Random = new LeftRightMode("Random", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)7587443222834346588L, (long)l);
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

