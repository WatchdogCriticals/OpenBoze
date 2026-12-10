/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class YawFOVMode
extends Enum {
    public static final YawFOVMode Yaw;
    public static final YawFOVMode FOV;
    public static final YawFOVMode Distance;
    private static final YawFOVMode[] a;

    public static YawFOVMode[] values() {
        return (YawFOVMode[])a.clone();
    }

    public static YawFOVMode valueOf(String string) {
        return Enum.valueOf(YawFOVMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private YawFOVMode() {
        void var2_-1;
        void var1_-1;
    }

    private static YawFOVMode[] a(Object[] objectArray) {
        return new YawFOVMode[]{Yaw, FOV, Distance};
    }

    static {
        long l = 0x6D94017795A3L ^ 0x7EAA5500EB9AL;
        Yaw = new YawFOVMode("Yaw", 0);
        FOV = new YawFOVMode("FOV", 1);
        Distance = new YawFOVMode("Distance", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)9062502668989979473L, (long)l);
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

