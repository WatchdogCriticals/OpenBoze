/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AwaitSilentMode5
extends Enum {
    public static final AwaitSilentMode5 Await;
    public static final AwaitSilentMode5 Auto;
    public static final AwaitSilentMode5 Silent;
    private static final AwaitSilentMode5[] a;

    public static AwaitSilentMode5[] values() {
        return (AwaitSilentMode5[])a.clone();
    }

    public static AwaitSilentMode5 valueOf(String string) {
        return Enum.valueOf(AwaitSilentMode5.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AwaitSilentMode5() {
        void var2_-1;
        void var1_-1;
    }

    private static AwaitSilentMode5[] a(Object[] objectArray) {
        return new AwaitSilentMode5[]{Await, Auto, Silent};
    }

    static {
        long l = 0x73155A82AF33L ^ 0x8510FD6E723L;
        Await = new AwaitSilentMode5("Await", 0);
        Auto = new AwaitSilentMode5("Auto", 1);
        Silent = new AwaitSilentMode5("Silent", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5641046967919873556L, (long)l);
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

