/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class TickSpawnMode
extends Enum {
    public static final TickSpawnMode Tick;
    public static final TickSpawnMode Spawn;
    public static final TickSpawnMode Packet;
    private static final TickSpawnMode[] a;

    public static TickSpawnMode[] values() {
        return (TickSpawnMode[])a.clone();
    }

    public static TickSpawnMode valueOf(String string) {
        return Enum.valueOf(TickSpawnMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TickSpawnMode() {
        void var2_-1;
        void var1_-1;
    }

    private static TickSpawnMode[] a(Object[] objectArray) {
        return new TickSpawnMode[]{Tick, Spawn, Packet};
    }

    static {
        long l = 0x277317F613D3L ^ 0x5BD65F22951BL;
        Tick = new TickSpawnMode("Tick", 0);
        Spawn = new TickSpawnMode("Spawn", 1);
        Packet = new TickSpawnMode("Packet", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-9037636580649949314L, (long)l);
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

