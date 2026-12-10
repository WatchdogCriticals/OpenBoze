/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class NCPStrictMode
extends Enum {
    public static final NCPStrictMode Off;
    public static final NCPStrictMode NCP;
    public static final NCPStrictMode NCPStrict;
    public static final NCPStrictMode Grim;
    private static final NCPStrictMode[] a;

    public static NCPStrictMode[] values() {
        return (NCPStrictMode[])a.clone();
    }

    public static NCPStrictMode valueOf(String string) {
        return Enum.valueOf(NCPStrictMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NCPStrictMode() {
        void var2_-1;
        void var1_-1;
    }

    private static NCPStrictMode[] a(Object[] objectArray) {
        return new NCPStrictMode[]{Off, NCP, NCPStrict, Grim};
    }

    static {
        long l = 0x1AFC4AC8FF6FL ^ 0x69DB6242141L;
        Off = new NCPStrictMode("Off", 0);
        NCP = new NCPStrictMode("NCP", 1);
        NCPStrict = new NCPStrictMode("NCPStrict", 2);
        Grim = new NCPStrictMode("Grim", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2718358906144990847L, (long)l);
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

