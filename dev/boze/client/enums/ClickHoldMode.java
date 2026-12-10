/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ClickHoldMode
extends Enum {
    public static final ClickHoldMode Click;
    public static final ClickHoldMode Hold;
    public static final ClickHoldMode Burst;
    private static final ClickHoldMode[] a;

    public static ClickHoldMode[] values() {
        return (ClickHoldMode[])a.clone();
    }

    public static ClickHoldMode valueOf(String string) {
        return Enum.valueOf(ClickHoldMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ClickHoldMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ClickHoldMode[] a(Object[] objectArray) {
        return new ClickHoldMode[]{Click, Hold, Burst};
    }

    static {
        long l = 0x500A43F52011L ^ 0xD4F8778004L;
        Click = new ClickHoldMode("Click", 0);
        Hold = new ClickHoldMode("Hold", 1);
        Burst = new ClickHoldMode("Burst", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6534597084753337234L, (long)l);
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

