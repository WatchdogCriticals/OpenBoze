/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BomberMode
extends Enum {
    public static final BomberMode Auto;
    public static final BomberMode Manual;
    public static final BomberMode Bomber;
    private static final BomberMode[] a;

    public static BomberMode[] values() {
        return (BomberMode[])a.clone();
    }

    public static BomberMode valueOf(String string) {
        return Enum.valueOf(BomberMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BomberMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BomberMode[] a(Object[] objectArray) {
        return new BomberMode[]{Auto, Manual, Bomber};
    }

    static {
        long l = 0x7CFB7C6BD582L ^ 0x6F8270537711L;
        Auto = new BomberMode("Auto", 0);
        Manual = new BomberMode("Manual", 1);
        Bomber = new BomberMode("Bomber", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6560275327386144136L, (long)l);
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

