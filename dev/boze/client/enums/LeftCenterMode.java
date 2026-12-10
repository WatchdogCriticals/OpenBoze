/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class LeftCenterMode
extends Enum {
    public static final LeftCenterMode Left;
    public static final LeftCenterMode Center;
    public static final LeftCenterMode Right;
    private static final LeftCenterMode[] a;

    public static LeftCenterMode[] values() {
        return (LeftCenterMode[])a.clone();
    }

    public static LeftCenterMode valueOf(String string) {
        return Enum.valueOf(LeftCenterMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LeftCenterMode() {
        void var2_-1;
        void var1_-1;
    }

    private static LeftCenterMode[] a(Object[] objectArray) {
        return new LeftCenterMode[]{Left, Center, Right};
    }

    static {
        long l = 0xB630885E013L ^ 0x53A3D1E79EE0L;
        Left = new LeftCenterMode("Left", 0);
        Center = new LeftCenterMode("Center", 1);
        Right = new LeftCenterMode("Right", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8908789614847475931L, (long)l);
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

