/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OverlayTextMode
extends Enum {
    public static final OverlayTextMode Off;
    public static final OverlayTextMode Overlay;
    public static final OverlayTextMode Text;
    public static final OverlayTextMode Both;
    public static final OverlayTextMode Hybrid;
    private static final OverlayTextMode[] a;

    public static OverlayTextMode[] values() {
        return (OverlayTextMode[])a.clone();
    }

    public static OverlayTextMode valueOf(String string) {
        return Enum.valueOf(OverlayTextMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OverlayTextMode() {
        void var2_-1;
        void var1_-1;
    }

    private static OverlayTextMode[] a(Object[] objectArray) {
        return new OverlayTextMode[]{Off, Overlay, Text, Both, Hybrid};
    }

    static {
        long l = 0x3BA3D04A5F7EL ^ 0xE02553CA661L;
        Off = new OverlayTextMode("Off", 0);
        Overlay = new OverlayTextMode("Overlay", 1);
        Text = new OverlayTextMode("Text", 2);
        Both = new OverlayTextMode("Both", 3);
        Hybrid = new OverlayTextMode("Hybrid", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-137517614320984594L, (long)l);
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

