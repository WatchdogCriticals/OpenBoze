/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OnceRightClickMode
extends Enum {
    public static final OnceRightClickMode Once;
    public static final OnceRightClickMode RightClick;
    public static final OnceRightClickMode Bind;
    private static final OnceRightClickMode[] a;

    public static OnceRightClickMode[] values() {
        return (OnceRightClickMode[])a.clone();
    }

    public static OnceRightClickMode valueOf(String string) {
        return Enum.valueOf(OnceRightClickMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OnceRightClickMode() {
        void var2_-1;
        void var1_-1;
    }

    private static OnceRightClickMode[] a(Object[] objectArray) {
        return new OnceRightClickMode[]{Once, RightClick, Bind};
    }

    static {
        long l = 0x304E33BE3894L ^ 0x7517E2023F2FL;
        Once = new OnceRightClickMode("Once", 0);
        RightClick = new OnceRightClickMode("RightClick", 1);
        Bind = new OnceRightClickMode("Bind", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)17811999470974492L, (long)l);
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

