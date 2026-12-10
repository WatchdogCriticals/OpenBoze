/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class TimerMode
extends Enum {
    public static final TimerMode Off;
    public static final TimerMode On;
    public static final TimerMode Timer;
    private static final TimerMode[] a;

    public static TimerMode[] values() {
        return (TimerMode[])a.clone();
    }

    public static TimerMode valueOf(String string) {
        return Enum.valueOf(TimerMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TimerMode() {
        void var2_-1;
        void var1_-1;
    }

    private static TimerMode[] a(Object[] objectArray) {
        return new TimerMode[]{Off, On, Timer};
    }

    static {
        long l = 0x9D0E5E6D4DEL ^ 0x1A5931E405DCL;
        Off = new TimerMode("Off", 0);
        On = new TimerMode("On", 1);
        Timer = new TimerMode("Timer", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2913407234959954895L, (long)l);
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

