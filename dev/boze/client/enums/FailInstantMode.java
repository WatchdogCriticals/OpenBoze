/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class FailInstantMode
extends Enum {
    public static final FailInstantMode Fail;
    public static final FailInstantMode Normal;
    public static final FailInstantMode Instant;
    public static final FailInstantMode Retry;
    private static final FailInstantMode[] a;

    public static FailInstantMode[] values() {
        return (FailInstantMode[])a.clone();
    }

    public static FailInstantMode valueOf(String string) {
        return Enum.valueOf(FailInstantMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FailInstantMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FailInstantMode[] a(Object[] objectArray) {
        return new FailInstantMode[]{Fail, Normal, Instant, Retry};
    }

    static {
        long l = 0x6FDD75653672L ^ 0x66B972EA47D7L;
        Fail = new FailInstantMode("Fail", 0);
        Normal = new FailInstantMode("Normal", 1);
        Instant = new FailInstantMode("Instant", 2);
        Retry = new FailInstantMode("Retry", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8422144726717830336L, (long)l);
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

