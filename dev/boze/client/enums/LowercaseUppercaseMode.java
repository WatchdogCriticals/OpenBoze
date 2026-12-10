/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class LowercaseUppercaseMode
extends Enum {
    public static final LowercaseUppercaseMode Normal;
    public static final LowercaseUppercaseMode lowercase;
    public static final LowercaseUppercaseMode UPPERCASE;
    private static final LowercaseUppercaseMode[] a;

    public static LowercaseUppercaseMode[] values() {
        return (LowercaseUppercaseMode[])a.clone();
    }

    public static LowercaseUppercaseMode valueOf(String string) {
        return Enum.valueOf(LowercaseUppercaseMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LowercaseUppercaseMode() {
        void var2_-1;
        void var1_-1;
    }

    private static LowercaseUppercaseMode[] a(Object[] objectArray) {
        return new LowercaseUppercaseMode[]{Normal, lowercase, UPPERCASE};
    }

    static {
        long l = 0xAD394355896L ^ 0x3C78F5426DAFL;
        Normal = new LowercaseUppercaseMode("Normal", 0);
        lowercase = new LowercaseUppercaseMode("lowercase", 1);
        UPPERCASE = new LowercaseUppercaseMode("UPPERCASE", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)3586507240224193745L, (long)l);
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

