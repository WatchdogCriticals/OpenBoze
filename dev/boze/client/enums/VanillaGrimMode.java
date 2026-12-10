/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class VanillaGrimMode
extends Enum {
    public static final VanillaGrimMode Vanilla;
    public static final VanillaGrimMode Grim;
    public static final VanillaGrimMode Motion;
    public static final VanillaGrimMode Packet;
    public static final VanillaGrimMode PacketSpam;
    public static final VanillaGrimMode AirPlace;
    public static final VanillaGrimMode Ghost;
    private static final VanillaGrimMode[] a;
    private static final long b;

    public static VanillaGrimMode[] values() {
        return (VanillaGrimMode[])a.clone();
    }

    public static VanillaGrimMode valueOf(String string) {
        return Enum.valueOf(VanillaGrimMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VanillaGrimMode() {
        void var2_-1;
        void var1_-1;
    }

    private static VanillaGrimMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        VanillaGrimMode[] vanillaGrimModeArray = new VanillaGrimMode[]{};
        vanillaGrimModeArray[0] = Vanilla;
        vanillaGrimModeArray[1] = Grim;
        vanillaGrimModeArray[2] = Motion;
        vanillaGrimModeArray[3] = Packet;
        vanillaGrimModeArray[4] = PacketSpam;
        vanillaGrimModeArray[5] = AirPlace;
        vanillaGrimModeArray[0] = Ghost;
        return vanillaGrimModeArray;
    }

    static {
        b = 89597858554373L;
        long l = b ^ 0x4B513579DF09L;
        long l2 = l ^ 0x5EA0326D1DFBL;
        Vanilla = new VanillaGrimMode("Vanilla", 0);
        Grim = new VanillaGrimMode("Grim", 1);
        Motion = new VanillaGrimMode("Motion", 2);
        Packet = new VanillaGrimMode("Packet", 3);
        PacketSpam = new VanillaGrimMode("PacketSpam", 4);
        AirPlace = new VanillaGrimMode("AirPlace", 5);
        Ghost = new VanillaGrimMode("Ghost", 6);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        a = ZkmStringPool.a("r", (Object)objectArray, (long)-322502684218554139L, (long)l);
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

