/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AnarchyGhostMode2
extends Enum {
    public static final AnarchyGhostMode2 Anarchy;
    public static final AnarchyGhostMode2 Ghost;
    private static final AnarchyGhostMode2[] a;

    public static AnarchyGhostMode2[] values() {
        return (AnarchyGhostMode2[])a.clone();
    }

    public static AnarchyGhostMode2 valueOf(String string) {
        return Enum.valueOf(AnarchyGhostMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AnarchyGhostMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static AnarchyGhostMode2[] a(Object[] objectArray) {
        return new AnarchyGhostMode2[]{Anarchy, Ghost};
    }

    static {
        long l = 0xF24A9D49AE6L ^ 0xB42303084B6L;
        Anarchy = new AnarchyGhostMode2("Anarchy", 0);
        Ghost = new AnarchyGhostMode2("Ghost", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)1777197992910721627L, (long)l);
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

