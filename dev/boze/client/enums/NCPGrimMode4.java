/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;

public final class NCPGrimMode4
extends Enum {
    public static final NCPGrimMode4 NCP;
    public static final NCPGrimMode4 Grim;
    private static final /* synthetic */ NCPGrimMode4[] a;

    public static NCPGrimMode4[] values() {
        return (NCPGrimMode4[])a.clone();
    }

    public static NCPGrimMode4 valueOf(String string) {
        return Enum.valueOf(NCPGrimMode4.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NCPGrimMode4() {
        void var2_-1;
        void var1_-1;
    }

    private static NCPGrimMode4[] a(Object[] objectArray) {
        return new NCPGrimMode4[]{NCP, Grim};
    }

    static {
        long l = 0x6415A290CCEFL ^ 0x331FC4663251L;
        if (ZkmStringPool.a("r", (long)-367689467741225972L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)new Module[5], (long)-415125616121007902L, (long)l);
        }
        NCP = new NCPGrimMode4("NCP", 0);
        Grim = new NCPGrimMode4("Grim", 1);
        a = NCPGrimMode4.a(new Object[0]);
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

