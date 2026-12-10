/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ModColorMode
extends Enum {
    public static final ModColorMode Mod;
    public static final ModColorMode Color;
    private static final ModColorMode[] a;

    public static ModColorMode[] values() {
        return (ModColorMode[])a.clone();
    }

    public static ModColorMode valueOf(String string) {
        return Enum.valueOf(ModColorMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ModColorMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ModColorMode[] a(Object[] objectArray) {
        return new ModColorMode[]{Mod, Color};
    }

    static {
        long l = 0x20B8374DA20FL ^ 0xD1FDD14C239L;
        Mod = new ModColorMode("Mod", 0);
        Color = new ModColorMode("Color", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)7188557933602780651L, (long)l);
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

