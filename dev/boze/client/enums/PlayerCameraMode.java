/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class PlayerCameraMode
extends Enum {
    public static final PlayerCameraMode Player;
    public static final PlayerCameraMode Camera;
    public static final PlayerCameraMode Dynamic;
    private static final PlayerCameraMode[] a;

    public static PlayerCameraMode[] values() {
        return (PlayerCameraMode[])a.clone();
    }

    public static PlayerCameraMode valueOf(String string) {
        return Enum.valueOf(PlayerCameraMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PlayerCameraMode() {
        void var2_-1;
        void var1_-1;
    }

    private static PlayerCameraMode[] a(Object[] objectArray) {
        return new PlayerCameraMode[]{Player, Camera, Dynamic};
    }

    static {
        long l = 0x1F864176DE49L ^ 0x22F2436005C5L;
        Player = new PlayerCameraMode("Player", 0);
        Camera = new PlayerCameraMode("Camera", 1);
        Dynamic = new PlayerCameraMode("Dynamic", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2434079935229571954L, (long)l);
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

