/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class TickSecondMode
extends Enum {
    public static final TickSecondMode Tick;
    public static final TickSecondMode Second;
    private static final TickSecondMode[] a;

    public static TickSecondMode[] values() {
        return (TickSecondMode[])a.clone();
    }

    public static TickSecondMode valueOf(String string) {
        return Enum.valueOf(TickSecondMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TickSecondMode() {
        void var2_-1;
        void var1_-1;
    }

    private static TickSecondMode[] a(Object[] objectArray) {
        return new TickSecondMode[]{Tick, Second};
    }

    static {
        long l = 0x32993D4B2380L ^ 0x373526F84A8BL;
        Tick = new TickSecondMode("Tick", 0);
        Second = new TickSecondMode("Second", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)7930782966236362106L, (long)l);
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

