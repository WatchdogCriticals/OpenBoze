/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StrictMode3
extends Enum {
    public static final StrictMode3 Off;
    public static final StrictMode3 Normal;
    public static final StrictMode3 Strict;
    private static final StrictMode3[] a;

    public static StrictMode3[] values() {
        return (StrictMode3[])a.clone();
    }

    public static StrictMode3 valueOf(String string) {
        return Enum.valueOf(StrictMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StrictMode3() {
        void var2_-1;
        void var1_-1;
    }

    private static StrictMode3[] a(Object[] objectArray) {
        return new StrictMode3[]{Off, Normal, Strict};
    }

    static {
        long l = 0x789ACB5C254CL ^ 0x7DA5646E453AL;
        Off = new StrictMode3("Off", 0);
        Normal = new StrictMode3("Normal", 1);
        Strict = new StrictMode3("Strict", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)7288927620611229434L, (long)l);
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

