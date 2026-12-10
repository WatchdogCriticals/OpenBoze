/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AwaitSilentMode4
extends Enum {
    public static final AwaitSilentMode4 Await;
    public static final AwaitSilentMode4 Auto;
    public static final AwaitSilentMode4 Silent;
    private static final AwaitSilentMode4[] a;

    public static AwaitSilentMode4[] values() {
        return (AwaitSilentMode4[])a.clone();
    }

    public static AwaitSilentMode4 valueOf(String string) {
        return Enum.valueOf(AwaitSilentMode4.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AwaitSilentMode4() {
        void var2_-1;
        void var1_-1;
    }

    private static AwaitSilentMode4[] a(Object[] objectArray) {
        return new AwaitSilentMode4[]{Await, Auto, Silent};
    }

    static {
        long l = 0x64BEFA8B45F2L ^ 0x3025F0DD1F9EL;
        Await = new AwaitSilentMode4("Await", 0);
        Auto = new AwaitSilentMode4("Auto", 1);
        Silent = new AwaitSilentMode4("Silent", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6843033132668366881L, (long)l);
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

