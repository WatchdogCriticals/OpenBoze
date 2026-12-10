/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StrictCountMode
extends Enum {
    public static final StrictCountMode Strict;
    public static final StrictCountMode Count;
    public static final StrictCountMode Check;
    public static final StrictCountMode Off;
    private static final StrictCountMode[] a;
    private static int[] b;

    public static StrictCountMode[] values() {
        return (StrictCountMode[])a.clone();
    }

    public static StrictCountMode valueOf(String string) {
        return Enum.valueOf(StrictCountMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StrictCountMode() {
        void var2_-1;
        void var1_-1;
    }

    private static StrictCountMode[] a(Object[] objectArray) {
        return new StrictCountMode[]{Strict, Count, Check, Off};
    }

    static {
        long l = 0x2F5013D00652L ^ 0x386C86983FB8L;
        if (ZkmStringPool.a("r", (long)4361338648594486998L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new int[3], (long)4338112278330964824L, (long)l);
        }
        Strict = new StrictCountMode("Strict", 0);
        Count = new StrictCountMode("Count", 1);
        Check = new StrictCountMode("Check", 2);
        Off = new StrictCountMode("Off", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)4379926314336522651L, (long)l);
    }

    public static void b(int[] nArray) {
        b = nArray;
    }

    public static int[] b() {
        return b;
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

