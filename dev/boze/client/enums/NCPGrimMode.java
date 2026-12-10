/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class NCPGrimMode
extends Enum {
    public static final NCPGrimMode NCP;
    public static final NCPGrimMode Grim;
    public static final NCPGrimMode Ghost;
    private static final NCPGrimMode[] a;

    public static NCPGrimMode[] values() {
        return (NCPGrimMode[])a.clone();
    }

    public static NCPGrimMode valueOf(String string) {
        return Enum.valueOf(NCPGrimMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NCPGrimMode() {
        void var2_-1;
        void var1_-1;
    }

    private static NCPGrimMode[] a(Object[] objectArray) {
        return new NCPGrimMode[]{NCP, Grim, Ghost};
    }

    static {
        long l = 0x76E2623A45FDL ^ 0x2D53FA8FB897L;
        NCP = new NCPGrimMode("NCP", 0);
        Grim = new NCPGrimMode("Grim", 1);
        Ghost = new NCPGrimMode("Ghost", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-464962413419562863L, (long)l);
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

