/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class DistanceHealthMode
extends Enum {
    public static final DistanceHealthMode Distance;
    public static final DistanceHealthMode Health;
    private static final DistanceHealthMode[] a;

    public static DistanceHealthMode[] values() {
        return (DistanceHealthMode[])a.clone();
    }

    public static DistanceHealthMode valueOf(String string) {
        return Enum.valueOf(DistanceHealthMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DistanceHealthMode() {
        void var2_-1;
        void var1_-1;
    }

    private static DistanceHealthMode[] a(Object[] objectArray) {
        return new DistanceHealthMode[]{Distance, Health};
    }

    static {
        long l = 0xC35CBE3144DL ^ 0x4A56A02029A0L;
        Distance = new DistanceHealthMode("Distance", 0);
        Health = new DistanceHealthMode("Health", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)4248342716979127957L, (long)l);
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

