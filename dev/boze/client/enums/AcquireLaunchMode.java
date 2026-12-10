/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AcquireLaunchMode
extends Enum {
    public static final AcquireLaunchMode Acquire;
    public static final AcquireLaunchMode Launch;
    public static final AcquireLaunchMode Catch;
    public static final AcquireLaunchMode Glide;
    public static final AcquireLaunchMode Strike;
    private static final AcquireLaunchMode[] a;

    public static AcquireLaunchMode[] values() {
        return (AcquireLaunchMode[])a.clone();
    }

    public static AcquireLaunchMode valueOf(String string) {
        return Enum.valueOf(AcquireLaunchMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AcquireLaunchMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AcquireLaunchMode[] a(Object[] objectArray) {
        return new AcquireLaunchMode[]{Acquire, Launch, Catch, Glide, Strike};
    }

    static {
        long l = 0x4E1F0955B03FL ^ 0x4B3FDA947CD5L;
        Acquire = new AcquireLaunchMode("Acquire", 0);
        Launch = new AcquireLaunchMode("Launch", 1);
        Catch = new AcquireLaunchMode("Catch", 2);
        Glide = new AcquireLaunchMode("Glide", 3);
        Strike = new AcquireLaunchMode("Strike", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4011367002731435618L, (long)l);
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

