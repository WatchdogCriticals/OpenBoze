/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SlotType
extends Enum {
    public static final SlotType Slot;
    public static final SlotType Type;
    private static final SlotType[] a;

    public static SlotType[] values() {
        return (SlotType[])a.clone();
    }

    public static SlotType valueOf(String string) {
        return Enum.valueOf(SlotType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SlotType() {
        void var2_-1;
        void var1_-1;
    }

    private static SlotType[] a(Object[] objectArray) {
        return new SlotType[]{Slot, Type};
    }

    static {
        long l = 0x6B69BA49D019L ^ 0xF7EBE67E6DEL;
        Slot = new SlotType("Slot", 0);
        Type = new SlotType("Type", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)3690308532635357943L, (long)l);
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

