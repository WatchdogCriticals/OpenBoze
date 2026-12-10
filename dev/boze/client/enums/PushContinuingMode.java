/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class PushContinuingMode
extends Enum {
    public static final PushContinuingMode PUSH = new PushContinuingMode("PUSH", 0);
    public static final PushContinuingMode CONTINUING = new PushContinuingMode("CONTINUING", 1);
    public static final PushContinuingMode SWAP_BACK = new PushContinuingMode("SWAP_BACK", 2);
    public static final PushContinuingMode IDLE = new PushContinuingMode("IDLE", 3);
    private static final PushContinuingMode[] a = PushContinuingMode.a(new Object[0]);

    public static PushContinuingMode[] values() {
        return (PushContinuingMode[])a.clone();
    }

    public static PushContinuingMode valueOf(String string) {
        return Enum.valueOf(PushContinuingMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PushContinuingMode() {
        void var2_-1;
        void var1_-1;
    }

    private static PushContinuingMode[] a(Object[] objectArray) {
        return new PushContinuingMode[]{PUSH, CONTINUING, SWAP_BACK, IDLE};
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

