/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class VanillaSteerMode
extends Enum {
    public static final VanillaSteerMode Off;
    public static final VanillaSteerMode Vanilla;
    public static final VanillaSteerMode Steer;
    public static final VanillaSteerMode Brake;
    public static final VanillaSteerMode Freeze;
    private static final VanillaSteerMode[] a;

    public static VanillaSteerMode[] values() {
        return (VanillaSteerMode[])a.clone();
    }

    public static VanillaSteerMode valueOf(String string) {
        return Enum.valueOf(VanillaSteerMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VanillaSteerMode() {
        void var2_-1;
        void var1_-1;
    }

    private static VanillaSteerMode[] a(Object[] objectArray) {
        return new VanillaSteerMode[]{Off, Vanilla, Steer, Brake, Freeze};
    }

    static {
        long l = 0x35D57C171691L ^ 0x3F1D651AAFBDL;
        Off = new VanillaSteerMode("Off", 0);
        Vanilla = new VanillaSteerMode("Vanilla", 1);
        Steer = new VanillaSteerMode("Steer", 2);
        Brake = new VanillaSteerMode("Brake", 3);
        Freeze = new VanillaSteerMode("Freeze", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4885028242745178138L, (long)l);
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

