/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AwaitMode
extends Enum {
    public static final AwaitMode Off;
    public static final AwaitMode Await;
    public static final AwaitMode Auto;
    private static final AwaitMode[] a;

    public static AwaitMode[] values() {
        return (AwaitMode[])a.clone();
    }

    public static AwaitMode valueOf(String string) {
        return Enum.valueOf(AwaitMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AwaitMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AwaitMode[] a(Object[] objectArray) {
        return new AwaitMode[]{Off, Await, Auto};
    }

    static {
        long l = 0x215651C62CABL ^ 0x7534F26DF6C5L;
        Off = new AwaitMode("Off", 0);
        Await = new AwaitMode("Await", 1);
        Auto = new AwaitMode("Auto", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2507410703774335359L, (long)l);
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

