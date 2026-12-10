/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class SemiStrictMode
extends Enum {
    public static final SemiStrictMode Off = new SemiStrictMode("Off", 0);
    public static final SemiStrictMode Semi = new SemiStrictMode("Semi", 1);
    public static final SemiStrictMode Strict = new SemiStrictMode("Strict", 2);
    private static final SemiStrictMode[] a = SemiStrictMode.a(new Object[0]);

    public static SemiStrictMode[] values() {
        return (SemiStrictMode[])a.clone();
    }

    public static SemiStrictMode valueOf(String string) {
        return Enum.valueOf(SemiStrictMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SemiStrictMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SemiStrictMode[] a(Object[] objectArray) {
        return new SemiStrictMode[]{Off, Semi, Strict};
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

