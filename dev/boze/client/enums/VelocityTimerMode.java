/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class VelocityTimerMode
extends Enum {
    public static final VelocityTimerMode Velocity;
    public static final VelocityTimerMode Timer;
    private static final VelocityTimerMode[] a;

    public static VelocityTimerMode[] values() {
        return (VelocityTimerMode[])a.clone();
    }

    public static VelocityTimerMode valueOf(String string) {
        return Enum.valueOf(VelocityTimerMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VelocityTimerMode() {
        void var2_-1;
        void var1_-1;
    }

    private static VelocityTimerMode[] a(Object[] objectArray) {
        return new VelocityTimerMode[]{Velocity, Timer};
    }

    static {
        long l = 0x3BEF12FFC600L ^ 0x494B6E2A2617L;
        Velocity = new VelocityTimerMode("Velocity", 0);
        Timer = new VelocityTimerMode("Timer", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-1881475416268737958L, (long)l);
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

