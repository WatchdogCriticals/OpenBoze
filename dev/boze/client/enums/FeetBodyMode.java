/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class FeetBodyMode
extends Enum {
    public static final FeetBodyMode Feet;
    public static final FeetBodyMode Body;
    private static final FeetBodyMode[] a;

    public static FeetBodyMode[] values() {
        return (FeetBodyMode[])a.clone();
    }

    public static FeetBodyMode valueOf(String string) {
        return Enum.valueOf(FeetBodyMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FeetBodyMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FeetBodyMode[] a(Object[] objectArray) {
        return new FeetBodyMode[]{Feet, Body};
    }

    static {
        long l = 0x5DA4B38460FEL ^ 0x6C2F17B7F11BL;
        Feet = new FeetBodyMode("Feet", 0);
        Body = new FeetBodyMode("Body", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-7609280414029353610L, (long)l);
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

