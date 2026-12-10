/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AwaitSilentMode3
extends Enum {
    public static final AwaitSilentMode3 Await;
    public static final AwaitSilentMode3 Auto;
    public static final AwaitSilentMode3 Silent;
    private static final AwaitSilentMode3[] a;

    public static AwaitSilentMode3[] values() {
        return (AwaitSilentMode3[])a.clone();
    }

    public static AwaitSilentMode3 valueOf(String string) {
        return Enum.valueOf(AwaitSilentMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AwaitSilentMode3() {
        void var2_-1;
        void var1_-1;
    }

    private static AwaitSilentMode3[] a(Object[] objectArray) {
        return new AwaitSilentMode3[]{Await, Auto, Silent};
    }

    static {
        long l = 0x7EEBC3C729B5L ^ 0x609455A4FC27L;
        Await = new AwaitSilentMode3("Await", 0);
        Auto = new AwaitSilentMode3("Auto", 1);
        Silent = new AwaitSilentMode3("Silent", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-3453146596124750351L, (long)l);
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

