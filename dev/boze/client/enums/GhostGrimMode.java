/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class GhostGrimMode
extends Enum {
    public static final GhostGrimMode Ghost;
    public static final GhostGrimMode Grim;
    public static final GhostGrimMode NCP;
    private static final GhostGrimMode[] a;

    public static GhostGrimMode[] values() {
        return (GhostGrimMode[])a.clone();
    }

    public static GhostGrimMode valueOf(String string) {
        return Enum.valueOf(GhostGrimMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GhostGrimMode() {
        void var2_-1;
        void var1_-1;
    }

    private static GhostGrimMode[] a(Object[] objectArray) {
        return new GhostGrimMode[]{Ghost, Grim, NCP};
    }

    static {
        long l = 0x2028B27932E2L ^ 0x42D7BAAC05BFL;
        Ghost = new GhostGrimMode("Ghost", 0);
        Grim = new GhostGrimMode("Grim", 1);
        NCP = new GhostGrimMode("NCP", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)3589734413889835503L, (long)l);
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

