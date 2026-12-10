/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class TickSecondMode2
extends Enum {
    public static final TickSecondMode2 Tick;
    public static final TickSecondMode2 Second;
    private static final TickSecondMode2[] a;
    private static String b;

    public static TickSecondMode2[] values() {
        return (TickSecondMode2[])a.clone();
    }

    public static TickSecondMode2 valueOf(String string) {
        return Enum.valueOf(TickSecondMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TickSecondMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static TickSecondMode2[] a(Object[] objectArray) {
        return new TickSecondMode2[]{Tick, Second};
    }

    static {
        long l = 0x207A95B51E96L ^ 0x2A6D786AAC4FL;
        if (ZkmStringPool.a("r", (long)-5252750691293980114L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)"KwAh7", (long)-5357984511615123522L, (long)l);
        }
        Tick = new TickSecondMode2("Tick", 0);
        Second = new TickSecondMode2("Second", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-5462311942117621970L, (long)l);
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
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

