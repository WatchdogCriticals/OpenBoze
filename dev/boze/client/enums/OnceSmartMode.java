/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OnceSmartMode
extends Enum {
    public static final OnceSmartMode Once;
    public static final OnceSmartMode Smart;
    private static final OnceSmartMode[] a;

    public static OnceSmartMode[] values() {
        return (OnceSmartMode[])a.clone();
    }

    public static OnceSmartMode valueOf(String string) {
        return Enum.valueOf(OnceSmartMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OnceSmartMode() {
        void var2_-1;
        void var1_-1;
    }

    private static OnceSmartMode[] a(Object[] objectArray) {
        return new OnceSmartMode[]{Once, Smart};
    }

    static {
        long l = 0x26A1A33CD4DFL ^ 0x179FE4CD8FDAL;
        Once = new OnceSmartMode("Once", 0);
        Smart = new OnceSmartMode("Smart", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6412207130002478129L, (long)l);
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

