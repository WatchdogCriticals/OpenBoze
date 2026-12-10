/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class LeftClickRightClickMode2
extends Enum {
    public static final LeftClickRightClickMode2 Off;
    public static final LeftClickRightClickMode2 LeftClick;
    public static final LeftClickRightClickMode2 RightClick;
    private static final LeftClickRightClickMode2[] a;

    public static LeftClickRightClickMode2[] values() {
        return (LeftClickRightClickMode2[])a.clone();
    }

    public static LeftClickRightClickMode2 valueOf(String string) {
        return Enum.valueOf(LeftClickRightClickMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LeftClickRightClickMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static LeftClickRightClickMode2[] a(Object[] objectArray) {
        return new LeftClickRightClickMode2[]{Off, LeftClick, RightClick};
    }

    static {
        long l = 0x4B8ACA055829L ^ 0xD69C2DB4471L;
        Off = new LeftClickRightClickMode2("Off", 0);
        LeftClick = new LeftClickRightClickMode2("LeftClick", 1);
        RightClick = new LeftClickRightClickMode2("RightClick", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)2280567630915338944L, (long)l);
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

