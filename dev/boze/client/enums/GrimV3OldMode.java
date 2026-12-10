/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class GrimV3OldMode
extends Enum {
    public static final GrimV3OldMode Off;
    public static final GrimV3OldMode On;
    public static final GrimV3OldMode GrimV3;
    public static final GrimV3OldMode GrimV3Old;
    public static final GrimV3OldMode NCP;
    public static final GrimV3OldMode NCPStrict;
    public static final GrimV3OldMode GrimV2;
    public static final GrimV3OldMode GrimV2Old;
    public static final GrimV3OldMode Blink;
    private static final GrimV3OldMode[] a;
    private static final long b;

    public static GrimV3OldMode[] values() {
        return (GrimV3OldMode[])a.clone();
    }

    public static GrimV3OldMode valueOf(String string) {
        return Enum.valueOf(GrimV3OldMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GrimV3OldMode() {
        void var2_-1;
        void var1_-1;
    }

    private static GrimV3OldMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        GrimV3OldMode[] grimV3OldModeArray = new GrimV3OldMode[]{};
        grimV3OldModeArray[0] = Off;
        grimV3OldModeArray[1] = On;
        grimV3OldModeArray[2] = GrimV3;
        grimV3OldModeArray[3] = GrimV3Old;
        grimV3OldModeArray[4] = NCP;
        grimV3OldModeArray[5] = NCPStrict;
        grimV3OldModeArray[0] = GrimV2;
        grimV3OldModeArray[0] = GrimV2Old;
        grimV3OldModeArray[0] = Blink;
        return grimV3OldModeArray;
    }

    static {
        b = 64112749134400L;
        long l = b ^ 0x1E3967D113A1L;
        long l2 = l ^ 0x6CDAAD0A9C76L;
        Off = new GrimV3OldMode("Off", 0);
        On = new GrimV3OldMode("On", 1);
        GrimV3 = new GrimV3OldMode("GrimV3", 2);
        GrimV3Old = new GrimV3OldMode("GrimV3Old", 3);
        NCP = new GrimV3OldMode("NCP", 4);
        NCPStrict = new GrimV3OldMode("NCPStrict", 5);
        GrimV2 = new GrimV3OldMode("GrimV2", 6);
        GrimV2Old = new GrimV3OldMode("GrimV2Old", 7);
        Blink = new GrimV3OldMode("Blink", 8);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        a = ZkmStringPool.a("r", (Object)objectArray, (long)6297583588596524963L, (long)l);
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

