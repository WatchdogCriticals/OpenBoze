/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.enums.NCPGrimMode4;

public final class NCPGrimMode3
extends Enum {
    public static final NCPGrimMode3 NCP = new NCPGrimMode3("NCP", 0, NCPGrimMode4.NCP);
    public static final NCPGrimMode3 Grim = new NCPGrimMode3("Grim", 1, NCPGrimMode4.Grim);
    public static final NCPGrimMode3 Ghost = new NCPGrimMode3("Ghost", 2, NCPGrimMode4.Grim);
    public final NCPGrimMode4 interactMode;
    private static final /* synthetic */ NCPGrimMode3[] a;

    public static NCPGrimMode3[] values() {
        return (NCPGrimMode3[])a.clone();
    }

    public static NCPGrimMode3 valueOf(String string) {
        return Enum.valueOf(NCPGrimMode3.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NCPGrimMode3() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.interactMode = var3_2;
    }

    private static NCPGrimMode3[] a(Object[] objectArray) {
        return new NCPGrimMode3[]{NCP, Grim, Ghost};
    }

    static {
        a = NCPGrimMode3.a(new Object[0]);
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

