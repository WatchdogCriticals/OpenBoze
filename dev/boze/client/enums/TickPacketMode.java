/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class TickPacketMode
extends Enum {
    public static final TickPacketMode Tick;
    public static final TickPacketMode Packet;
    private static final TickPacketMode[] a;

    public static TickPacketMode[] values() {
        return (TickPacketMode[])a.clone();
    }

    public static TickPacketMode valueOf(String string) {
        return Enum.valueOf(TickPacketMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TickPacketMode() {
        void var2_-1;
        void var1_-1;
    }

    private static TickPacketMode[] a(Object[] objectArray) {
        return new TickPacketMode[]{Tick, Packet};
    }

    static {
        long l = 0x11BF15848BD3L ^ 0x3220CAA75096L;
        Tick = new TickPacketMode("Tick", 0);
        Packet = new TickPacketMode("Packet", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2386380470094175863L, (long)l);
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

