/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class HitCommandMode
extends Enum {
    public static final HitCommandMode Hit;
    public static final HitCommandMode Command;
    public static final HitCommandMode Both;
    private static final HitCommandMode[] a;

    public static HitCommandMode[] values() {
        return (HitCommandMode[])a.clone();
    }

    public static HitCommandMode valueOf(String string) {
        return Enum.valueOf(HitCommandMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HitCommandMode() {
        void var2_-1;
        void var1_-1;
    }

    private static HitCommandMode[] a(Object[] objectArray) {
        return new HitCommandMode[]{Hit, Command, Both};
    }

    static {
        long l = 0x5A2F29AC93E2L ^ 0x3E667F478FA2L;
        Hit = new HitCommandMode("Hit", 0);
        Command = new HitCommandMode("Command", 1);
        Both = new HitCommandMode("Both", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)1749642094603815806L, (long)l);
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

