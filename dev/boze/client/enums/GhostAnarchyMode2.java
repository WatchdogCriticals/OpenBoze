/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class GhostAnarchyMode2
extends Enum {
    public static final GhostAnarchyMode2 Ghost;
    public static final GhostAnarchyMode2 Anarchy;
    public static final GhostAnarchyMode2 Both;
    private static final GhostAnarchyMode2[] a;

    public static GhostAnarchyMode2[] values() {
        return (GhostAnarchyMode2[])a.clone();
    }

    public static GhostAnarchyMode2 valueOf(String string) {
        return Enum.valueOf(GhostAnarchyMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GhostAnarchyMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static GhostAnarchyMode2[] a(Object[] objectArray) {
        return new GhostAnarchyMode2[]{Ghost, Anarchy, Both};
    }

    static {
        long l = 0x9A3CA5D7BE8L ^ 0x747A16C0068EL;
        if (ZkmStringPool.a("r", (long)8761104806389024207L, (long)l) == false) {
            ZkmStringPool.a("r", (boolean)true, (long)8923672709709997404L, (long)l);
        }
        Ghost = new GhostAnarchyMode2("Ghost", 0);
        Anarchy = new GhostAnarchyMode2("Anarchy", 1);
        Both = new GhostAnarchyMode2("Both", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8668696842772153953L, (long)l);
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

