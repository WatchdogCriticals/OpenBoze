/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class OffhandMainhandMode
extends Enum {
    public static final OffhandMainhandMode Offhand;
    public static final OffhandMainhandMode Mainhand;
    public static final OffhandMainhandMode Opposite;
    public static final OffhandMainhandMode Shuffle;
    public static final OffhandMainhandMode None;
    private static final OffhandMainhandMode[] a;

    public static OffhandMainhandMode[] values() {
        return (OffhandMainhandMode[])a.clone();
    }

    public static OffhandMainhandMode valueOf(String string) {
        return Enum.valueOf(OffhandMainhandMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OffhandMainhandMode() {
        void var2_-1;
        void var1_-1;
    }

    private static OffhandMainhandMode[] a(Object[] objectArray) {
        return new OffhandMainhandMode[]{Offhand, Mainhand, Opposite, Shuffle, None};
    }

    static {
        long l = 0x6C4F59EC550CL ^ 0x780AA90CEFE5L;
        Offhand = new OffhandMainhandMode("Offhand", 0);
        Mainhand = new OffhandMainhandMode("Mainhand", 1);
        Opposite = new OffhandMainhandMode("Opposite", 2);
        Shuffle = new OffhandMainhandMode("Shuffle", 3);
        None = new OffhandMainhandMode("None", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4732086778619007908L, (long)l);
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

