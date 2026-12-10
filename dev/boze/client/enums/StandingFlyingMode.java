/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StandingFlyingMode
extends Enum {
    public static final StandingFlyingMode Standing;
    public static final StandingFlyingMode Flying;
    private static final StandingFlyingMode[] a;

    public static StandingFlyingMode[] values() {
        return (StandingFlyingMode[])a.clone();
    }

    public static StandingFlyingMode valueOf(String string) {
        return Enum.valueOf(StandingFlyingMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StandingFlyingMode() {
        void var2_-1;
        void var1_-1;
    }

    private static StandingFlyingMode[] a(Object[] objectArray) {
        return new StandingFlyingMode[]{Standing, Flying};
    }

    static {
        long l = 0x4363375F8A8AL ^ 0x6B2F9CB08034L;
        Standing = new StandingFlyingMode("Standing", 0);
        Flying = new StandingFlyingMode("Flying", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)950577866767596968L, (long)l);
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

