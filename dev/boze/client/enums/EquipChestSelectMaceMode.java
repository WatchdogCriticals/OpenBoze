/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class EquipChestSelectMaceMode
extends Enum {
    public static final EquipChestSelectMaceMode None;
    public static final EquipChestSelectMaceMode EquipChest;
    public static final EquipChestSelectMaceMode SelectMace;
    public static final EquipChestSelectMaceMode EquipElytra;
    private static final EquipChestSelectMaceMode[] a;

    public static EquipChestSelectMaceMode[] values() {
        return (EquipChestSelectMaceMode[])a.clone();
    }

    public static EquipChestSelectMaceMode valueOf(String string) {
        return Enum.valueOf(EquipChestSelectMaceMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EquipChestSelectMaceMode() {
        void var2_-1;
        void var1_-1;
    }

    private static EquipChestSelectMaceMode[] a(Object[] objectArray) {
        return new EquipChestSelectMaceMode[]{None, EquipChest, SelectMace, EquipElytra};
    }

    static {
        long l = 0x539205DB3CA1L ^ 0xF1D6C9A9128L;
        None = new EquipChestSelectMaceMode("None", 0);
        EquipChest = new EquipChestSelectMaceMode("EquipChest", 1);
        SelectMace = new EquipChestSelectMaceMode("SelectMace", 2);
        EquipElytra = new EquipChestSelectMaceMode("EquipElytra", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6306990895294474594L, (long)l);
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

