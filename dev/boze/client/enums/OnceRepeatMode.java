/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OnceRepeatMode
extends Enum {
    public static final OnceRepeatMode Off;
    public static final OnceRepeatMode Once;
    public static final OnceRepeatMode Repeat;
    private static final OnceRepeatMode[] a;

    public static OnceRepeatMode[] values() {
        return (OnceRepeatMode[])a.clone();
    }

    public static OnceRepeatMode valueOf(String string) {
        return Enum.valueOf(OnceRepeatMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OnceRepeatMode() {
        void var2_-1;
        void var1_-1;
    }

    private static OnceRepeatMode[] a(Object[] objectArray) {
        return new OnceRepeatMode[]{Off, Once, Repeat};
    }

    static {
        long l = 0x45B5C432DE5AL ^ 0x67F7ECEEA4D5L;
        Off = new OnceRepeatMode("Off", 0);
        Once = new OnceRepeatMode("Once", 1);
        Repeat = new OnceRepeatMode("Repeat", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)9007714932237693567L, (long)l);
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

