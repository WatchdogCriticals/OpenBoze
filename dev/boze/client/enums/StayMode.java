/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StayMode
extends Enum {
    public static final StayMode Off;
    public static final StayMode On;
    public static final StayMode Stay;
    private static final StayMode[] a;

    public static StayMode[] values() {
        return (StayMode[])a.clone();
    }

    public static StayMode valueOf(String string) {
        return Enum.valueOf(StayMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StayMode() {
        void var2_-1;
        void var1_-1;
    }

    private static StayMode[] a(Object[] objectArray) {
        return new StayMode[]{Off, On, Stay};
    }

    static {
        long l = 0x5A5719D38E31L ^ 0x1CF414996A2CL;
        Off = new StayMode("Off", 0);
        On = new StayMode("On", 1);
        Stay = new StayMode("Stay", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2266191653049862405L, (long)l);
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

