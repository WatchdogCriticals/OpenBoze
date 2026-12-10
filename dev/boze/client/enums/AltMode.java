/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class AltMode
extends Enum {
    public static final AltMode Normal = new AltMode("Normal", 0);
    public static final AltMode Alt = new AltMode("Alt", 1);
    private static final AltMode[] a = AltMode.a(new Object[0]);

    public static AltMode[] values() {
        return (AltMode[])a.clone();
    }

    public static AltMode valueOf(String string) {
        return Enum.valueOf(AltMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AltMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AltMode[] a(Object[] objectArray) {
        return new AltMode[]{Normal, Alt};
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

