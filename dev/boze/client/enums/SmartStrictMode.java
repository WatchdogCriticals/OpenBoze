/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SmartStrictMode
extends Enum {
    public static final SmartStrictMode Off;
    public static final SmartStrictMode Smart;
    public static final SmartStrictMode Strict;
    private static final SmartStrictMode[] a;

    public static SmartStrictMode[] values() {
        return (SmartStrictMode[])a.clone();
    }

    public static SmartStrictMode valueOf(String string) {
        return Enum.valueOf(SmartStrictMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SmartStrictMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SmartStrictMode[] a(Object[] objectArray) {
        return new SmartStrictMode[]{Off, Smart, Strict};
    }

    static {
        long l = 0x27C8FA6D75C7L ^ 0x476A8B89F370L;
        Off = new SmartStrictMode("Off", 0);
        Smart = new SmartStrictMode("Smart", 1);
        Strict = new SmartStrictMode("Strict", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8945625251448347923L, (long)l);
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

