/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OnceMode
extends Enum {
    public static final OnceMode Normal;
    public static final OnceMode Once;
    public static final OnceMode OnceAuto;
    private static final OnceMode[] a;

    public static OnceMode[] values() {
        return (OnceMode[])a.clone();
    }

    public static OnceMode valueOf(String string) {
        return Enum.valueOf(OnceMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OnceMode() {
        void var2_-1;
        void var1_-1;
    }

    private static OnceMode[] a(Object[] objectArray) {
        return new OnceMode[]{Normal, Once, OnceAuto};
    }

    static {
        long l = 0x4BD06BB49AA1L ^ 0x2070344EE735L;
        Normal = new OnceMode("Normal", 0);
        Once = new OnceMode("Once", 1);
        OnceAuto = new OnceMode("OnceAuto", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8794836525358688685L, (long)l);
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

