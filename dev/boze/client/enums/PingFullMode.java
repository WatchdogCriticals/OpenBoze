/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class PingFullMode
extends Enum {
    public static final PingFullMode Ping;
    public static final PingFullMode Full;
    private static final PingFullMode[] a;

    public static PingFullMode[] values() {
        return (PingFullMode[])a.clone();
    }

    public static PingFullMode valueOf(String string) {
        return Enum.valueOf(PingFullMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PingFullMode() {
        void var2_-1;
        void var1_-1;
    }

    private static PingFullMode[] a(Object[] objectArray) {
        return new PingFullMode[]{Ping, Full};
    }

    static {
        long l = 0x7FF6DED8D487L ^ 0x6201EC7D784BL;
        Ping = new PingFullMode("Ping", 0);
        Full = new PingFullMode("Full", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6169614623324245143L, (long)l);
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

