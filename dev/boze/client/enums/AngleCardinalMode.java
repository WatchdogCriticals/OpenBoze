/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AngleCardinalMode
extends Enum {
    public static final AngleCardinalMode Off;
    public static final AngleCardinalMode Angle;
    public static final AngleCardinalMode Cardinal;
    public static final AngleCardinalMode InterCardinal;
    public static final AngleCardinalMode Waypoint;
    private static final AngleCardinalMode[] a;

    public static AngleCardinalMode[] values() {
        return (AngleCardinalMode[])a.clone();
    }

    public static AngleCardinalMode valueOf(String string) {
        return Enum.valueOf(AngleCardinalMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AngleCardinalMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AngleCardinalMode[] a(Object[] objectArray) {
        return new AngleCardinalMode[]{Off, Angle, Cardinal, InterCardinal, Waypoint};
    }

    static {
        long l = 0x3911B7B24B2CL ^ 0x1779FBFBF17CL;
        Off = new AngleCardinalMode("Off", 0);
        Angle = new AngleCardinalMode("Angle", 1);
        Cardinal = new AngleCardinalMode("Cardinal", 2);
        InterCardinal = new AngleCardinalMode("InterCardinal", 3);
        Waypoint = new AngleCardinalMode("Waypoint", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4668031214717262190L, (long)l);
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

