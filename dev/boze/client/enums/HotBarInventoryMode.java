/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class HotBarInventoryMode
extends Enum {
    public static final HotBarInventoryMode HotBar;
    public static final HotBarInventoryMode Inventory;
    public static final HotBarInventoryMode Both;
    private static final HotBarInventoryMode[] a;

    public static HotBarInventoryMode[] values() {
        return (HotBarInventoryMode[])a.clone();
    }

    public static HotBarInventoryMode valueOf(String string) {
        return Enum.valueOf(HotBarInventoryMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HotBarInventoryMode() {
        void var2_-1;
        void var1_-1;
    }

    private static HotBarInventoryMode[] a(Object[] objectArray) {
        return new HotBarInventoryMode[]{HotBar, Inventory, Both};
    }

    static {
        long l = 0x108C5D651253L ^ 0x51BB15626DFFL;
        HotBar = new HotBarInventoryMode("HotBar", 0);
        Inventory = new HotBarInventoryMode("Inventory", 1);
        Both = new HotBarInventoryMode("Both", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8804163023591960240L, (long)l);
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

