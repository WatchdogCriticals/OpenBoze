/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ConstantRandomMode
extends Enum {
    public static final ConstantRandomMode Constant;
    public static final ConstantRandomMode Random;
    private static final ConstantRandomMode[] a;

    public static ConstantRandomMode[] values() {
        return (ConstantRandomMode[])a.clone();
    }

    public static ConstantRandomMode valueOf(String string) {
        return Enum.valueOf(ConstantRandomMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ConstantRandomMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ConstantRandomMode[] a(Object[] objectArray) {
        return new ConstantRandomMode[]{Constant, Random};
    }

    static {
        long l = 0x6D107F4A1482L ^ 0x38769F23AB3BL;
        Constant = new ConstantRandomMode("Constant", 0);
        Random = new ConstantRandomMode("Random", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-5135894004973319696L, (long)l);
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

