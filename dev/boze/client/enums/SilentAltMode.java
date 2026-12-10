/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.enums.AltMode;

public final class SilentAltMode
extends Enum {
    public static final SilentAltMode Normal = new SilentAltMode("Normal", 0, AltMode.Normal);
    public static final SilentAltMode Silent = new SilentAltMode("Silent", 1, AltMode.Normal);
    public static final SilentAltMode Alt = new SilentAltMode("Alt", 2, AltMode.Alt);
    public final AltMode a;
    private static final SilentAltMode[] b = SilentAltMode.a(new Object[0]);

    public static SilentAltMode[] values() {
        return (SilentAltMode[])b.clone();
    }

    public static SilentAltMode valueOf(String string) {
        return Enum.valueOf(SilentAltMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SilentAltMode() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.a = var3_2;
    }

    private static SilentAltMode[] a(Object[] objectArray) {
        return new SilentAltMode[]{Normal, Silent, Alt};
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

