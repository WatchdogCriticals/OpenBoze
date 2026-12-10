/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AnarchyGhostMode13
extends Enum {
    public static final AnarchyGhostMode13 Anarchy;
    public static final AnarchyGhostMode13 Ghost;
    private static final AnarchyGhostMode13[] a;

    public static AnarchyGhostMode13[] values() {
        return (AnarchyGhostMode13[])a.clone();
    }

    public static AnarchyGhostMode13 valueOf(String string) {
        return Enum.valueOf(AnarchyGhostMode13.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AnarchyGhostMode13() {
        void var2_-1;
        void var1_-1;
    }

    private static AnarchyGhostMode13[] a(Object[] objectArray) {
        return new AnarchyGhostMode13[]{Anarchy, Ghost};
    }

    static {
        long l = 0x1D5FCDA606CFL ^ 0x3A55FE31C0B8L;
        Anarchy = new AnarchyGhostMode13("Anarchy", 0);
        Ghost = new AnarchyGhostMode13("Ghost", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4522202059353303888L, (long)l);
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

