/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SwitchCircleMode
extends Enum {
    public static final SwitchCircleMode Switch;
    public static final SwitchCircleMode Circle;
    public static final SwitchCircleMode Check;
    private static final SwitchCircleMode[] a;

    public static SwitchCircleMode[] values() {
        return (SwitchCircleMode[])a.clone();
    }

    public static SwitchCircleMode valueOf(String string) {
        return Enum.valueOf(SwitchCircleMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SwitchCircleMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SwitchCircleMode[] a(Object[] objectArray) {
        return new SwitchCircleMode[]{Switch, Circle, Check};
    }

    static {
        long l = 0xB3C94175BABL ^ 0x30CBC15BFB7DL;
        Switch = new SwitchCircleMode("Switch", 0);
        Circle = new SwitchCircleMode("Circle", 1);
        Check = new SwitchCircleMode("Check", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6419280108555374914L, (long)l);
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

