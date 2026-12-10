/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class PacketFloatMode
extends Enum {
    public static final PacketFloatMode Packet;
    public static final PacketFloatMode PacketFloat;
    public static final PacketFloatMode Hover;
    public static final PacketFloatMode Motion;
    public static final PacketFloatMode Flight;
    private static final PacketFloatMode[] a;

    public static PacketFloatMode[] values() {
        return (PacketFloatMode[])a.clone();
    }

    public static PacketFloatMode valueOf(String string) {
        return Enum.valueOf(PacketFloatMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PacketFloatMode() {
        void var2_-1;
        void var1_-1;
    }

    private static PacketFloatMode[] a(Object[] objectArray) {
        return new PacketFloatMode[]{Packet, PacketFloat, Hover, Motion, Flight};
    }

    static {
        long l = 0x4DB11AB2D8A6L ^ 0x26A0A707070EL;
        Packet = new PacketFloatMode("Packet", 0);
        PacketFloat = new PacketFloatMode("PacketFloat", 1);
        Hover = new PacketFloatMode("Hover", 2);
        Motion = new PacketFloatMode("Motion", 3);
        Flight = new PacketFloatMode("Flight", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2696801302409604826L, (long)l);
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

