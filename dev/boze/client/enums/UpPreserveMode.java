/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class UpPreserveMode
extends Enum {
    public static final UpPreserveMode Up;
    public static final UpPreserveMode Preserve;
    public static final UpPreserveMode Down;
    public static final UpPreserveMode LimitJitter;
    private static final UpPreserveMode[] a;

    public static UpPreserveMode[] values() {
        return (UpPreserveMode[])a.clone();
    }

    public static UpPreserveMode valueOf(String string) {
        return Enum.valueOf(UpPreserveMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UpPreserveMode() {
        void var2_-1;
        void var1_-1;
    }

    private static UpPreserveMode[] a(Object[] objectArray) {
        return new UpPreserveMode[]{Up, Preserve, Down, LimitJitter};
    }

    static {
        long l = 0x250470A444E4L ^ 0x247B2EFF35B3L;
        Up = new UpPreserveMode("Up", 0);
        Preserve = new UpPreserveMode("Preserve", 1);
        Down = new UpPreserveMode("Down", 2);
        LimitJitter = new UpPreserveMode("LimitJitter", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8471187029167486062L, (long)l);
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

