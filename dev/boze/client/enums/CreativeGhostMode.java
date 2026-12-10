/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class CreativeGhostMode
extends Enum {
    public static final CreativeGhostMode Normal;
    public static final CreativeGhostMode Creative;
    public static final CreativeGhostMode Ghost;
    private static final CreativeGhostMode[] a;

    public static CreativeGhostMode[] values() {
        return (CreativeGhostMode[])a.clone();
    }

    public static CreativeGhostMode valueOf(String string) {
        return Enum.valueOf(CreativeGhostMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CreativeGhostMode() {
        void var2_-1;
        void var1_-1;
    }

    private static CreativeGhostMode[] a(Object[] objectArray) {
        return new CreativeGhostMode[]{Normal, Creative, Ghost};
    }

    static {
        long l = 0x7557C8AE3ECBL ^ 0x417E0C59E885L;
        Normal = new CreativeGhostMode("Normal", 0);
        Creative = new CreativeGhostMode("Creative", 1);
        Ghost = new CreativeGhostMode("Ghost", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-3236538808033543129L, (long)l);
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

