/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class PlayersLivingMode
extends Enum {
    public static final PlayersLivingMode Off;
    public static final PlayersLivingMode Players;
    public static final PlayersLivingMode Living;
    public static final PlayersLivingMode All;
    private static final PlayersLivingMode[] a;

    public static PlayersLivingMode[] values() {
        return (PlayersLivingMode[])a.clone();
    }

    public static PlayersLivingMode valueOf(String string) {
        return Enum.valueOf(PlayersLivingMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PlayersLivingMode() {
        void var2_-1;
        void var1_-1;
    }

    private static PlayersLivingMode[] a(Object[] objectArray) {
        return new PlayersLivingMode[]{Off, Players, Living, All};
    }

    static {
        long l = 0x4130CF7931D2L ^ 0x79E2F78B4C65L;
        if (ZkmStringPool.a("r", (long)8933369306754033463L, (long)l) == false) {
            ZkmStringPool.a("r", (int)31, (long)8698830886384230140L, (long)l);
        }
        Off = new PlayersLivingMode("Off", 0);
        Players = new PlayersLivingMode("Players", 1);
        Living = new PlayersLivingMode("Living", 2);
        All = new PlayersLivingMode("All", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)9102107027871259515L, (long)l);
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

