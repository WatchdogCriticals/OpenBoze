/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class LeftClickRightClickMode
extends Enum {
    public static final LeftClickRightClickMode Off;
    public static final LeftClickRightClickMode LeftClick;
    public static final LeftClickRightClickMode RightClick;
    private static final LeftClickRightClickMode[] a;

    public static LeftClickRightClickMode[] values() {
        return (LeftClickRightClickMode[])a.clone();
    }

    public static LeftClickRightClickMode valueOf(String string) {
        return Enum.valueOf(LeftClickRightClickMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LeftClickRightClickMode() {
        void var2_-1;
        void var1_-1;
    }

    private static LeftClickRightClickMode[] a(Object[] objectArray) {
        return new LeftClickRightClickMode[]{Off, LeftClick, RightClick};
    }

    static {
        long l = 0x34CABD368144L ^ 0x180EE7A21717L;
        Off = new LeftClickRightClickMode("Off", 0);
        LeftClick = new LeftClickRightClickMode("LeftClick", 1);
        RightClick = new LeftClickRightClickMode("RightClick", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8024462877118176444L, (long)l);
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

