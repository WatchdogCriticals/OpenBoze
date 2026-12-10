/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class TickSpeedMode
extends Enum {
    public static final TickSpeedMode Off;
    public static final TickSpeedMode Tick;
    public static final TickSpeedMode Speed;
    public static final TickSpeedMode Both;
    private static final TickSpeedMode[] a;

    public static TickSpeedMode[] values() {
        return (TickSpeedMode[])a.clone();
    }

    public static TickSpeedMode valueOf(String string) {
        return Enum.valueOf(TickSpeedMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TickSpeedMode() {
        void var2_-1;
        void var1_-1;
    }

    private static TickSpeedMode[] a(Object[] objectArray) {
        return new TickSpeedMode[]{Off, Tick, Speed, Both};
    }

    static {
        long l = 0x50E3D5AFDF8L ^ 0x44236912A70FL;
        Off = new TickSpeedMode("Off", 0);
        Tick = new TickSpeedMode("Tick", 1);
        Speed = new TickSpeedMode("Speed", 2);
        Both = new TickSpeedMode("Both", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6764554621686193209L, (long)l);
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

