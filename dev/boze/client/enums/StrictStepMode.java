/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StrictStepMode
extends Enum {
    public static final StrictStepMode Normal;
    public static final StrictStepMode Strict;
    public static final StrictStepMode Step;
    private static final StrictStepMode[] a;

    public static StrictStepMode[] values() {
        return (StrictStepMode[])a.clone();
    }

    public static StrictStepMode valueOf(String string) {
        return Enum.valueOf(StrictStepMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StrictStepMode() {
        void var2_-1;
        void var1_-1;
    }

    private static StrictStepMode[] a(Object[] objectArray) {
        return new StrictStepMode[]{Normal, Strict, Step};
    }

    static {
        long l = 0xC1297C8572FL ^ 0x28F93F8BC868L;
        Normal = new StrictStepMode("Normal", 0);
        Strict = new StrictStepMode("Strict", 1);
        Step = new StrictStepMode("Step", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-7272298240746908503L, (long)l);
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

