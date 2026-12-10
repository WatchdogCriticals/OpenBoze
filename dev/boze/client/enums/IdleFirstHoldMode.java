/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class IdleFirstHoldMode
extends Enum {
    public static final IdleFirstHoldMode Idle = new IdleFirstHoldMode("Idle", 0);
    public static final IdleFirstHoldMode FirstHold = new IdleFirstHoldMode("FirstHold", 1);
    public static final IdleFirstHoldMode Gap = new IdleFirstHoldMode("Gap", 2);
    public static final IdleFirstHoldMode SecondHold = new IdleFirstHoldMode("SecondHold", 3);
    public static final IdleFirstHoldMode Retry = new IdleFirstHoldMode("Retry", 4);
    private static final IdleFirstHoldMode[] a = IdleFirstHoldMode.a(new Object[0]);

    public static IdleFirstHoldMode[] values() {
        return (IdleFirstHoldMode[])a.clone();
    }

    public static IdleFirstHoldMode valueOf(String string) {
        return Enum.valueOf(IdleFirstHoldMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IdleFirstHoldMode() {
        void var2_-1;
        void var1_-1;
    }

    private static IdleFirstHoldMode[] a(Object[] objectArray) {
        return new IdleFirstHoldMode[]{Idle, FirstHold, Gap, SecondHold, Retry};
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

