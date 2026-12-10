/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class FiredSkippedMode
extends Enum {
    public static final FiredSkippedMode Fired = new FiredSkippedMode("Fired", 0);
    public static final FiredSkippedMode Skipped = new FiredSkippedMode("Skipped", 1);
    public static final FiredSkippedMode NoFireworks = new FiredSkippedMode("NoFireworks", 2);
    public static final FiredSkippedMode SwapFailed = new FiredSkippedMode("SwapFailed", 3);
    private static final FiredSkippedMode[] a = FiredSkippedMode.a(new Object[0]);

    public static FiredSkippedMode[] values() {
        return (FiredSkippedMode[])a.clone();
    }

    public static FiredSkippedMode valueOf(String string) {
        return Enum.valueOf(FiredSkippedMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FiredSkippedMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FiredSkippedMode[] a(Object[] objectArray) {
        return new FiredSkippedMode[]{Fired, Skipped, NoFireworks, SwapFailed};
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

