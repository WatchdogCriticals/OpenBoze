/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class JitterFOVJitterMode
extends Enum {
    public static final JitterFOVJitterMode Off;
    public static final JitterFOVJitterMode Jitter;
    public static final JitterFOVJitterMode FOVJitter;
    public static final JitterFOVJitterMode Random;
    public static final JitterFOVJitterMode Lock;
    public static final JitterFOVJitterMode Offset;
    public static final JitterFOVJitterMode Stare;
    public static final JitterFOVJitterMode Spin;
    private static final JitterFOVJitterMode[] a;
    private static final long b;

    public static JitterFOVJitterMode[] values() {
        return (JitterFOVJitterMode[])a.clone();
    }

    public static JitterFOVJitterMode valueOf(String string) {
        return Enum.valueOf(JitterFOVJitterMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private JitterFOVJitterMode() {
        void var2_-1;
        void var1_-1;
    }

    private static JitterFOVJitterMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        JitterFOVJitterMode[] jitterFOVJitterModeArray = new JitterFOVJitterMode[]{};
        jitterFOVJitterModeArray[0] = Off;
        jitterFOVJitterModeArray[1] = Jitter;
        jitterFOVJitterModeArray[2] = FOVJitter;
        jitterFOVJitterModeArray[3] = Random;
        jitterFOVJitterModeArray[4] = Lock;
        jitterFOVJitterModeArray[5] = Offset;
        jitterFOVJitterModeArray[0] = Stare;
        jitterFOVJitterModeArray[0] = Spin;
        return jitterFOVJitterModeArray;
    }

    static {
        b = 60778125544981L;
        long l = b ^ 0x53034BB46016L;
        long l2 = l ^ 0x7965E408CD42L;
        Off = new JitterFOVJitterMode("Off", 0);
        Jitter = new JitterFOVJitterMode("Jitter", 1);
        FOVJitter = new JitterFOVJitterMode("FOVJitter", 2);
        Random = new JitterFOVJitterMode("Random", 3);
        Lock = new JitterFOVJitterMode("Lock", 4);
        Offset = new JitterFOVJitterMode("Offset", 5);
        Stare = new JitterFOVJitterMode("Stare", 6);
        Spin = new JitterFOVJitterMode("Spin", 7);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        a = ZkmStringPool.a("r", (Object)objectArray, (long)2921765919105793771L, (long)l);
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

