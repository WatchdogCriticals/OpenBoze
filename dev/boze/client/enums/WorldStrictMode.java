/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class WorldStrictMode
extends Enum {
    public static final WorldStrictMode Normal;
    public static final WorldStrictMode World;
    public static final WorldStrictMode Strict;
    private static final WorldStrictMode[] a;

    public static WorldStrictMode[] values() {
        return (WorldStrictMode[])a.clone();
    }

    public static WorldStrictMode valueOf(String string) {
        return Enum.valueOf(WorldStrictMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private WorldStrictMode() {
        void var2_-1;
        void var1_-1;
    }

    private static WorldStrictMode[] a(Object[] objectArray) {
        return new WorldStrictMode[]{Normal, World, Strict};
    }

    static {
        long l = 0x7B8941E87927L ^ 0x1BADB115D5E3L;
        Normal = new WorldStrictMode("Normal", 0);
        World = new WorldStrictMode("World", 1);
        Strict = new WorldStrictMode("Strict", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6230992545128058370L, (long)l);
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

