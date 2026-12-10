/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class IdleBreakCrystalMode
extends Enum {
    public static final IdleBreakCrystalMode IDLE;
    public static final IdleBreakCrystalMode BREAK_CRYSTAL;
    public static final IdleBreakCrystalMode PLACE_CRYSTAL;
    public static final IdleBreakCrystalMode BASE_PLACE;
    private static final IdleBreakCrystalMode[] a;

    public static IdleBreakCrystalMode[] values() {
        return (IdleBreakCrystalMode[])a.clone();
    }

    public static IdleBreakCrystalMode valueOf(String string) {
        return Enum.valueOf(IdleBreakCrystalMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IdleBreakCrystalMode() {
        void var2_-1;
        void var1_-1;
    }

    private static IdleBreakCrystalMode[] a(Object[] objectArray) {
        return new IdleBreakCrystalMode[]{IDLE, BREAK_CRYSTAL, PLACE_CRYSTAL, BASE_PLACE};
    }

    static {
        long l = 0x1084CFBC4652L ^ 0x54A4CE77477BL;
        IDLE = new IdleBreakCrystalMode("IDLE", 0);
        BREAK_CRYSTAL = new IdleBreakCrystalMode("BREAK_CRYSTAL", 1);
        PLACE_CRYSTAL = new IdleBreakCrystalMode("PLACE_CRYSTAL", 2);
        BASE_PLACE = new IdleBreakCrystalMode("BASE_PLACE", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)561185190317974286L, (long)l);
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

