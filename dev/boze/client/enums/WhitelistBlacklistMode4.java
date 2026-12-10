/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class WhitelistBlacklistMode4
extends Enum {
    public static final WhitelistBlacklistMode4 Off = new WhitelistBlacklistMode4("Off", 0);
    public static final WhitelistBlacklistMode4 Whitelist = new WhitelistBlacklistMode4("Whitelist", 1);
    public static final WhitelistBlacklistMode4 Blacklist = new WhitelistBlacklistMode4("Blacklist", 2);
    private static final /* synthetic */ WhitelistBlacklistMode4[] a;

    public static WhitelistBlacklistMode4[] values() {
        return (WhitelistBlacklistMode4[])a.clone();
    }

    public static WhitelistBlacklistMode4 valueOf(String string) {
        return Enum.valueOf(WhitelistBlacklistMode4.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private WhitelistBlacklistMode4() {
        void var2_-1;
        void var1_-1;
    }

    private static WhitelistBlacklistMode4[] a(Object[] objectArray) {
        return new WhitelistBlacklistMode4[]{Off, Whitelist, Blacklist};
    }

    static {
        a = WhitelistBlacklistMode4.a(new Object[0]);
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

