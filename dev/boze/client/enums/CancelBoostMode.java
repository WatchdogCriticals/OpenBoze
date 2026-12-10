/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class CancelBoostMode
extends Enum {
    public static final CancelBoostMode Cancel;
    public static final CancelBoostMode Normal;
    public static final CancelBoostMode Boost;
    private static final CancelBoostMode[] a;

    public static CancelBoostMode[] values() {
        return (CancelBoostMode[])a.clone();
    }

    public static CancelBoostMode valueOf(String string) {
        return Enum.valueOf(CancelBoostMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CancelBoostMode() {
        void var2_-1;
        void var1_-1;
    }

    private static CancelBoostMode[] a(Object[] objectArray) {
        return new CancelBoostMode[]{Cancel, Normal, Boost};
    }

    static {
        long l = 0x4F6421D8F2F7L ^ 0x4713AD87CA98L;
        Cancel = new CancelBoostMode("Cancel", 0);
        Normal = new CancelBoostMode("Normal", 1);
        Boost = new CancelBoostMode("Boost", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)4413120285823056030L, (long)l);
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

