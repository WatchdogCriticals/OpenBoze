/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AbsoluteRelativeMode
extends Enum {
    public static final AbsoluteRelativeMode Absolute;
    public static final AbsoluteRelativeMode Relative;
    private static final AbsoluteRelativeMode[] a;

    public static AbsoluteRelativeMode[] values() {
        return (AbsoluteRelativeMode[])a.clone();
    }

    public static AbsoluteRelativeMode valueOf(String string) {
        return Enum.valueOf(AbsoluteRelativeMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AbsoluteRelativeMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AbsoluteRelativeMode[] a(Object[] objectArray) {
        return new AbsoluteRelativeMode[]{Absolute, Relative};
    }

    static {
        long l = 0x7E2FCFA67E1CL ^ 0x23730098908AL;
        Absolute = new AbsoluteRelativeMode("Absolute", 0);
        Relative = new AbsoluteRelativeMode("Relative", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-1722023004736907629L, (long)l);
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

