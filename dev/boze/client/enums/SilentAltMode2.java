/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.enums.SilentAltMode;

public final class SilentAltMode2
extends Enum {
    public static final SilentAltMode2 Off = new SilentAltMode2("Off", 0, null, false);
    public static final SilentAltMode2 Normal = new SilentAltMode2("Normal", 1, SilentAltMode.Normal, false);
    public static final SilentAltMode2 Silent = new SilentAltMode2("Silent", 2, SilentAltMode.Silent, true);
    public static final SilentAltMode2 Alt = new SilentAltMode2("Alt", 3, SilentAltMode.Alt, true);
    public final SilentAltMode swapMode;
    public final boolean swapBack;
    private static final SilentAltMode2[] a = SilentAltMode2.a(new Object[0]);

    public static SilentAltMode2[] values() {
        return (SilentAltMode2[])a.clone();
    }

    public static SilentAltMode2 valueOf(String string) {
        return Enum.valueOf(SilentAltMode2.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SilentAltMode2() {
        void var4_1;
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.swapMode = var3_2;
        this.swapBack = var4_1;
    }

    private static SilentAltMode2[] a(Object[] objectArray) {
        return new SilentAltMode2[]{Off, Normal, Silent, Alt};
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

