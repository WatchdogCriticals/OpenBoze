/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BreakFullMode
extends Enum {
    public static final BreakFullMode Off;
    public static final BreakFullMode Break;
    public static final BreakFullMode Full;
    private static final BreakFullMode[] a;

    public static BreakFullMode[] values() {
        return (BreakFullMode[])a.clone();
    }

    public static BreakFullMode valueOf(String string) {
        return Enum.valueOf(BreakFullMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BreakFullMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BreakFullMode[] a(Object[] objectArray) {
        return new BreakFullMode[]{Off, Break, Full};
    }

    static {
        long l = 0x622A28A5104AL ^ 0x76BE012745E0L;
        Off = new BreakFullMode("Off", 0);
        Break = new BreakFullMode("Break", 1);
        Full = new BreakFullMode("Full", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5992523799022029040L, (long)l);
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

