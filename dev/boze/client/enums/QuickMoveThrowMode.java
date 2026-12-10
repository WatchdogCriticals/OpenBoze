/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class QuickMoveThrowMode
extends Enum {
    public static final QuickMoveThrowMode QuickMove;
    public static final QuickMoveThrowMode Throw;
    public static final QuickMoveThrowMode Pickup;
    private static final QuickMoveThrowMode[] a;

    public static QuickMoveThrowMode[] values() {
        return (QuickMoveThrowMode[])a.clone();
    }

    public static QuickMoveThrowMode valueOf(String string) {
        return Enum.valueOf(QuickMoveThrowMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private QuickMoveThrowMode() {
        void var2_-1;
        void var1_-1;
    }

    private static QuickMoveThrowMode[] a(Object[] objectArray) {
        return new QuickMoveThrowMode[]{QuickMove, Throw, Pickup};
    }

    static {
        long l = 0x240A01B937E9L ^ 0xA307E140AEAL;
        QuickMove = new QuickMoveThrowMode("QuickMove", 0);
        Throw = new QuickMoveThrowMode("Throw", 1);
        Pickup = new QuickMoveThrowMode("Pickup", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)4186179444166663604L, (long)l);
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

