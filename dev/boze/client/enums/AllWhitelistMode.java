/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AllWhitelistMode
extends Enum {
    public static final AllWhitelistMode Off;
    public static final AllWhitelistMode All;
    public static final AllWhitelistMode Whitelist;
    public static final AllWhitelistMode Blacklist;
    private static final AllWhitelistMode[] a;

    public static AllWhitelistMode[] values() {
        return (AllWhitelistMode[])a.clone();
    }

    public static AllWhitelistMode valueOf(String string) {
        return Enum.valueOf(AllWhitelistMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AllWhitelistMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AllWhitelistMode[] a(Object[] objectArray) {
        return new AllWhitelistMode[]{Off, All, Whitelist, Blacklist};
    }

    static {
        long l = 0x675B08482107L ^ 0x2B65AC710AADL;
        Off = new AllWhitelistMode("Off", 0);
        All = new AllWhitelistMode("All", 1);
        Whitelist = new AllWhitelistMode("Whitelist", 2);
        Blacklist = new AllWhitelistMode("Blacklist", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)3406979474727923746L, (long)l);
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

