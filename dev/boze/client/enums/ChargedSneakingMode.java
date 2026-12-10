/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ChargedSneakingMode
extends Enum {
    public static final ChargedSneakingMode None;
    public static final ChargedSneakingMode Charged;
    public static final ChargedSneakingMode Sneaking;
    public static final ChargedSneakingMode Unsneaking;
    public static final ChargedSneakingMode Protected;
    private static final ChargedSneakingMode[] a;

    public static ChargedSneakingMode[] values() {
        return (ChargedSneakingMode[])a.clone();
    }

    public static ChargedSneakingMode valueOf(String string) {
        return Enum.valueOf(ChargedSneakingMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ChargedSneakingMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ChargedSneakingMode[] a(Object[] objectArray) {
        return new ChargedSneakingMode[]{None, Charged, Sneaking, Unsneaking, Protected};
    }

    static {
        long l = 0x58E3C72468F9L ^ 0x16D8CCC7EBA1L;
        None = new ChargedSneakingMode("None", 0);
        Charged = new ChargedSneakingMode("Charged", 1);
        Sneaking = new ChargedSneakingMode("Sneaking", 2);
        Unsneaking = new ChargedSneakingMode("Unsneaking", 3);
        Protected = new ChargedSneakingMode("Protected", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8841257400382424724L, (long)l);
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

