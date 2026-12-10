/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class HotBarInvMode
extends Enum {
    public static final HotBarInvMode Off;
    public static final HotBarInvMode HotBar;
    public static final HotBarInvMode Inv;
    public static final HotBarInvMode Chest;
    public static final HotBarInvMode All;
    private static final HotBarInvMode[] a;

    public static HotBarInvMode[] values() {
        return (HotBarInvMode[])a.clone();
    }

    public static HotBarInvMode valueOf(String string) {
        return Enum.valueOf(HotBarInvMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HotBarInvMode() {
        void var2_-1;
        void var1_-1;
    }

    private static HotBarInvMode[] a(Object[] objectArray) {
        return new HotBarInvMode[]{Off, HotBar, Inv, Chest, All};
    }

    static {
        long l = 0xE658448766DL ^ 0x175CCAB63A81L;
        Off = new HotBarInvMode("Off", 0);
        HotBar = new HotBarInvMode("HotBar", 1);
        Inv = new HotBarInvMode("Inv", 2);
        Chest = new HotBarInvMode("Chest", 3);
        All = new HotBarInvMode("All", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5226319566716688696L, (long)l);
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

