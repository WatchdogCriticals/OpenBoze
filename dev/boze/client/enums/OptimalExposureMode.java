/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OptimalExposureMode
extends Enum {
    public static final OptimalExposureMode Optimal;
    public static final OptimalExposureMode Exposure;
    public static final OptimalExposureMode Distance;
    public static final OptimalExposureMode Health;
    private static final OptimalExposureMode[] a;

    public static OptimalExposureMode[] values() {
        return (OptimalExposureMode[])a.clone();
    }

    public static OptimalExposureMode valueOf(String string) {
        return Enum.valueOf(OptimalExposureMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OptimalExposureMode() {
        void var2_-1;
        void var1_-1;
    }

    private static OptimalExposureMode[] a(Object[] objectArray) {
        return new OptimalExposureMode[]{Optimal, Exposure, Distance, Health};
    }

    static {
        long l = 0x7259BB039D54L ^ 0x27613838EA1EL;
        Optimal = new OptimalExposureMode("Optimal", 0);
        Exposure = new OptimalExposureMode("Exposure", 1);
        Distance = new OptimalExposureMode("Distance", 2);
        Health = new OptimalExposureMode("Health", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8353964407812081444L, (long)l);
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

