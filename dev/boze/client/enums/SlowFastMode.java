/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SlowFastMode
extends Enum {
    public static final SlowFastMode Off;
    public static final SlowFastMode Slow;
    public static final SlowFastMode Fast;
    private static final SlowFastMode[] a;

    public static SlowFastMode[] values() {
        return (SlowFastMode[])a.clone();
    }

    public static SlowFastMode valueOf(String string) {
        return Enum.valueOf(SlowFastMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SlowFastMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SlowFastMode[] a(Object[] objectArray) {
        return new SlowFastMode[]{Off, Slow, Fast};
    }

    static {
        long l = 0x2BBE9BADDBA0L ^ 0x60ACF350AA5DL;
        Off = new SlowFastMode("Off", 0);
        Slow = new SlowFastMode("Slow", 1);
        Fast = new SlowFastMode("Fast", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8371405333541195957L, (long)l);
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

