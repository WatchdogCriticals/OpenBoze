/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class EquipTakeoffMode
extends Enum {
    public static final EquipTakeoffMode None;
    public static final EquipTakeoffMode Equip;
    public static final EquipTakeoffMode Takeoff;
    public static final EquipTakeoffMode Done;
    private static final EquipTakeoffMode[] a;

    public static EquipTakeoffMode[] values() {
        return (EquipTakeoffMode[])a.clone();
    }

    public static EquipTakeoffMode valueOf(String string) {
        return Enum.valueOf(EquipTakeoffMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EquipTakeoffMode() {
        void var2_-1;
        void var1_-1;
    }

    private static EquipTakeoffMode[] a(Object[] objectArray) {
        return new EquipTakeoffMode[]{None, Equip, Takeoff, Done};
    }

    static {
        long l = 0x6F665B1FEE6BL ^ 0x7D52F810AD83L;
        None = new EquipTakeoffMode("None", 0);
        Equip = new EquipTakeoffMode("Equip", 1);
        Takeoff = new EquipTakeoffMode("Takeoff", 2);
        Done = new EquipTakeoffMode("Done", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5160912079579696540L, (long)l);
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

