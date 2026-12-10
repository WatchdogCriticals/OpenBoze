/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AwaitSilentMode
extends Enum {
    public static final AwaitSilentMode Await;
    public static final AwaitSilentMode Auto;
    public static final AwaitSilentMode Silent;
    private static final AwaitSilentMode[] a;

    public static AwaitSilentMode[] values() {
        return (AwaitSilentMode[])a.clone();
    }

    public static AwaitSilentMode valueOf(String string) {
        return Enum.valueOf(AwaitSilentMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AwaitSilentMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AwaitSilentMode[] a(Object[] objectArray) {
        return new AwaitSilentMode[]{Await, Auto, Silent};
    }

    static {
        long l = 0x6739187EC920L ^ 0x15F9DC6B6732L;
        Await = new AwaitSilentMode("Await", 0);
        Auto = new AwaitSilentMode("Auto", 1);
        Silent = new AwaitSilentMode("Silent", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6167652643546439116L, (long)l);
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

