/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BlocksDamageMode
extends Enum {
    public static final BlocksDamageMode Blocks;
    public static final BlocksDamageMode Damage;
    private static final BlocksDamageMode[] a;

    public static BlocksDamageMode[] values() {
        return (BlocksDamageMode[])a.clone();
    }

    public static BlocksDamageMode valueOf(String string) {
        return Enum.valueOf(BlocksDamageMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlocksDamageMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BlocksDamageMode[] a(Object[] objectArray) {
        return new BlocksDamageMode[]{Blocks, Damage};
    }

    static {
        long l = 0x707C863C939FL ^ 0x48EE55A4A655L;
        Blocks = new BlocksDamageMode("Blocks", 0);
        Damage = new BlocksDamageMode("Damage", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)3712695709876194050L, (long)l);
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

