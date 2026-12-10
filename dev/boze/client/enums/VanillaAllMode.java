/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class VanillaAllMode
extends Enum {
    public static final VanillaAllMode Off;
    public static final VanillaAllMode Vanilla;
    public static final VanillaAllMode All;
    private static final VanillaAllMode[] a;

    public static VanillaAllMode[] values() {
        return (VanillaAllMode[])a.clone();
    }

    public static VanillaAllMode valueOf(String string) {
        return Enum.valueOf(VanillaAllMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VanillaAllMode() {
        void var2_-1;
        void var1_-1;
    }

    private static VanillaAllMode[] a(Object[] objectArray) {
        return new VanillaAllMode[]{Off, Vanilla, All};
    }

    static {
        long l = 0x487E03DAB64FL ^ 0x72508FA170D6L;
        Off = new VanillaAllMode("Off", 0);
        Vanilla = new VanillaAllMode("Vanilla", 1);
        All = new VanillaAllMode("All", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4393797762557680331L, (long)l);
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

