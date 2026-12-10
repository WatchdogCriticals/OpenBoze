/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BomberSurroundPPMode
extends Enum {
    public static final BomberSurroundPPMode Bomber;
    public static final BomberSurroundPPMode SurroundPP;
    public static final BomberSurroundPPMode Surround;
    private static final BomberSurroundPPMode[] a;

    public static BomberSurroundPPMode[] values() {
        return (BomberSurroundPPMode[])a.clone();
    }

    public static BomberSurroundPPMode valueOf(String string) {
        return Enum.valueOf(BomberSurroundPPMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BomberSurroundPPMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BomberSurroundPPMode[] a(Object[] objectArray) {
        return new BomberSurroundPPMode[]{Bomber, SurroundPP, Surround};
    }

    static {
        long l = 0x253BE4CF8761L ^ 0x7A6E102741B1L;
        Bomber = new BomberSurroundPPMode("Bomber", 0);
        SurroundPP = new BomberSurroundPPMode("SurroundPP", 1);
        Surround = new BomberSurroundPPMode("Surround", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4366752775443230287L, (long)l);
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

