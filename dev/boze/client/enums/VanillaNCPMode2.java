/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class VanillaNCPMode2
extends Enum {
    public static final VanillaNCPMode2 Vanilla;
    public static final VanillaNCPMode2 NCP;
    public static final VanillaNCPMode2 NCPStrict;
    private static final VanillaNCPMode2[] a;

    public static VanillaNCPMode2[] values() {
        return (VanillaNCPMode2[])a.clone();
    }

    public static VanillaNCPMode2 valueOf(String string) {
        return Enum.valueOf(VanillaNCPMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VanillaNCPMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static VanillaNCPMode2[] a(Object[] objectArray) {
        return new VanillaNCPMode2[]{Vanilla, NCP, NCPStrict};
    }

    static {
        long l = 0x5E2C174AC6E5L ^ 0x711454CEA54DL;
        Vanilla = new VanillaNCPMode2("Vanilla", 0);
        NCP = new VanillaNCPMode2("NCP", 1);
        NCPStrict = new VanillaNCPMode2("NCPStrict", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)7283402714578192658L, (long)l);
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

