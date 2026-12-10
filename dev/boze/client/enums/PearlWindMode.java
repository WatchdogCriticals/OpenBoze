/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class PearlWindMode
extends Enum {
    public static final PearlWindMode Pearl;
    public static final PearlWindMode Wind;
    public static final PearlWindMode Watch;
    private static final PearlWindMode[] a;

    public static PearlWindMode[] values() {
        return (PearlWindMode[])a.clone();
    }

    public static PearlWindMode valueOf(String string) {
        return Enum.valueOf(PearlWindMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PearlWindMode() {
        void var2_-1;
        void var1_-1;
    }

    private static PearlWindMode[] a(Object[] objectArray) {
        return new PearlWindMode[]{Pearl, Wind, Watch};
    }

    static {
        long l = 0x2A323BA24D27L ^ 0x5EE0B2B99ABAL;
        Pearl = new PearlWindMode("Pearl", 0);
        Wind = new PearlWindMode("Wind", 1);
        Watch = new PearlWindMode("Watch", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-3230713084948738131L, (long)l);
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

