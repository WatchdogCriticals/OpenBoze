/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SmartAlwaysMode2
extends Enum {
    public static final SmartAlwaysMode2 Off;
    public static final SmartAlwaysMode2 Smart;
    public static final SmartAlwaysMode2 Always;
    private static final SmartAlwaysMode2[] a;

    public static SmartAlwaysMode2[] values() {
        return (SmartAlwaysMode2[])a.clone();
    }

    public static SmartAlwaysMode2 valueOf(String string) {
        return Enum.valueOf(SmartAlwaysMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SmartAlwaysMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static SmartAlwaysMode2[] a(Object[] objectArray) {
        return new SmartAlwaysMode2[]{Off, Smart, Always};
    }

    static {
        long l = 0x5E823D03DC69L ^ 0x354884B6F864L;
        Off = new SmartAlwaysMode2("Off", 0);
        Smart = new SmartAlwaysMode2("Smart", 1);
        Always = new SmartAlwaysMode2("Always", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)2535972346623134668L, (long)l);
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

