/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ArmorCrystalMode
extends Enum {
    public static final ArmorCrystalMode Off;
    public static final ArmorCrystalMode Armor;
    public static final ArmorCrystalMode Crystal;
    public static final ArmorCrystalMode Or;
    public static final ArmorCrystalMode Both;
    private static final ArmorCrystalMode[] a;

    public static ArmorCrystalMode[] values() {
        return (ArmorCrystalMode[])a.clone();
    }

    public static ArmorCrystalMode valueOf(String string) {
        return Enum.valueOf(ArmorCrystalMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ArmorCrystalMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ArmorCrystalMode[] a(Object[] objectArray) {
        return new ArmorCrystalMode[]{Off, Armor, Crystal, Or, Both};
    }

    static {
        long l = 0x2F2389347306L ^ 0x198B12B15B1AL;
        Off = new ArmorCrystalMode("Off", 0);
        Armor = new ArmorCrystalMode("Armor", 1);
        Crystal = new ArmorCrystalMode("Crystal", 2);
        Or = new ArmorCrystalMode("Or", 3);
        Both = new ArmorCrystalMode("Both", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)3397813299829634210L, (long)l);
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

