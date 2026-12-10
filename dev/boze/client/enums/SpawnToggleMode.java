/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SpawnToggleMode
extends Enum {
    public static final SpawnToggleMode Spawn;
    public static final SpawnToggleMode Toggle;
    private static final SpawnToggleMode[] a;

    public static SpawnToggleMode[] values() {
        return (SpawnToggleMode[])a.clone();
    }

    public static SpawnToggleMode valueOf(String string) {
        return Enum.valueOf(SpawnToggleMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SpawnToggleMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SpawnToggleMode[] a(Object[] objectArray) {
        return new SpawnToggleMode[]{Spawn, Toggle};
    }

    static {
        long l = 0x2680E9BC4B60L ^ 0x6F2C5A30CA07L;
        Spawn = new SpawnToggleMode("Spawn", 0);
        Toggle = new SpawnToggleMode("Toggle", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8812137954919142945L, (long)l);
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

