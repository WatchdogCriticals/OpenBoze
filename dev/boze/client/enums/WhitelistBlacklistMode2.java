/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class WhitelistBlacklistMode2
extends Enum {
    public static final WhitelistBlacklistMode2 Off;
    public static final WhitelistBlacklistMode2 Whitelist;
    public static final WhitelistBlacklistMode2 Blacklist;
    private static final WhitelistBlacklistMode2[] a;

    public static WhitelistBlacklistMode2[] values() {
        return (WhitelistBlacklistMode2[])a.clone();
    }

    public static WhitelistBlacklistMode2 valueOf(String string) {
        return Enum.valueOf(WhitelistBlacklistMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private WhitelistBlacklistMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static WhitelistBlacklistMode2[] a(Object[] objectArray) {
        return new WhitelistBlacklistMode2[]{Off, Whitelist, Blacklist};
    }

    static {
        long l = 0x26C0C130ED78L ^ 0x156D0AEA325FL;
        Off = new WhitelistBlacklistMode2("Off", 0);
        Whitelist = new WhitelistBlacklistMode2("Whitelist", 1);
        Blacklist = new WhitelistBlacklistMode2("Blacklist", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2622970828014038251L, (long)l);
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

