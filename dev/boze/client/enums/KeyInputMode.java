/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class KeyInputMode
extends Enum {
    public static final KeyInputMode Key;
    public static final KeyInputMode Input;
    public static final KeyInputMode Baritone;
    private static final KeyInputMode[] a;
    private static String b;

    public static KeyInputMode[] values() {
        return (KeyInputMode[])a.clone();
    }

    public static KeyInputMode valueOf(String string) {
        return Enum.valueOf(KeyInputMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private KeyInputMode() {
        void var2_-1;
        void var1_-1;
    }

    private static KeyInputMode[] a(Object[] objectArray) {
        return new KeyInputMode[]{Key, Input, Baritone};
    }

    static {
        long l = 0x6B63CAFB1B67L ^ 0x4395B5EBE806L;
        if (ZkmStringPool.a("r", (long)-788226113581180161L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"tQ5yoc", (long)-587904669152014366L, (long)l);
        }
        Key = new KeyInputMode("Key", 0);
        Input = new KeyInputMode("Input", 1);
        Baritone = new KeyInputMode("Baritone", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-864388660917552109L, (long)l);
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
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

