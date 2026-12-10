/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.utility;

import dev.boze.client.core.ZkmStringPool;

public final class ProfileHelper$ProfileCategory
extends Enum {
    public static final ProfileHelper$ProfileCategory MAIN;
    public static final ProfileHelper$ProfileCategory VISUALS;
    public static final ProfileHelper$ProfileCategory BINDS;
    public static final ProfileHelper$ProfileCategory CLIENT;
    private static final ProfileHelper$ProfileCategory[] $VALUES;

    public static ProfileHelper$ProfileCategory[] values() {
        return (ProfileHelper$ProfileCategory[])$VALUES.clone();
    }

    public static ProfileHelper$ProfileCategory valueOf(String string) {
        return Enum.valueOf(ProfileHelper$ProfileCategory.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ProfileHelper$ProfileCategory() {
        void var2_-1;
        void var1_-1;
    }

    private static ProfileHelper$ProfileCategory[] $values() {
        return new ProfileHelper$ProfileCategory[]{MAIN, VISUALS, BINDS, CLIENT};
    }

    static {
        long l = 0x76F55D6B7D58L ^ 0x193E3DADE2BCL;
        if (ZkmStringPool.a("r", (long)-7333690151134558371L, (long)l) == false) {
            ZkmStringPool.a("r", (boolean)true, (long)-7260337310159154089L, (long)l);
        }
        MAIN = new ProfileHelper$ProfileCategory("MAIN", 0);
        VISUALS = new ProfileHelper$ProfileCategory("VISUALS", 1);
        BINDS = new ProfileHelper$ProfileCategory("BINDS", 2);
        CLIENT = new ProfileHelper$ProfileCategory("CLIENT", 3);
        $VALUES = ProfileHelper$ProfileCategory.$values();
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

