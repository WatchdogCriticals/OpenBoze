/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BreakerSequenceMode
extends Enum {
    public static final BreakerSequenceMode Off;
    public static final BreakerSequenceMode On;
    public static final BreakerSequenceMode Breaker;
    public static final BreakerSequenceMode Sequence;
    private static final BreakerSequenceMode[] a;

    public static BreakerSequenceMode[] values() {
        return (BreakerSequenceMode[])a.clone();
    }

    public static BreakerSequenceMode valueOf(String string) {
        return Enum.valueOf(BreakerSequenceMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BreakerSequenceMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BreakerSequenceMode[] a(Object[] objectArray) {
        return new BreakerSequenceMode[]{Off, On, Breaker, Sequence};
    }

    static {
        long l = 0x18E06DA76BD0L ^ 0x2CEDACD68D61L;
        Off = new BreakerSequenceMode("Off", 0);
        On = new BreakerSequenceMode("On", 1);
        Breaker = new BreakerSequenceMode("Breaker", 2);
        Sequence = new BreakerSequenceMode("Sequence", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2196955877275438296L, (long)l);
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

