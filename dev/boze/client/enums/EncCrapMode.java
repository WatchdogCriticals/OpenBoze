/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class EncCrapMode
extends Enum {
    public static final EncCrapMode Enc;
    public static final EncCrapMode Crap;
    public static final EncCrapMode Both;
    private static final EncCrapMode[] a;

    public static EncCrapMode[] values() {
        return (EncCrapMode[])a.clone();
    }

    public static EncCrapMode valueOf(String string) {
        return Enum.valueOf(EncCrapMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EncCrapMode() {
        void var2_-1;
        void var1_-1;
    }

    private static EncCrapMode[] a(Object[] objectArray) {
        return new EncCrapMode[]{Enc, Crap, Both};
    }

    static {
        long l = 0x7B70D42AB7F2L ^ 0x4214DA84EB0AL;
        Enc = new EncCrapMode("Enc", 0);
        Crap = new EncCrapMode("Crap", 1);
        Both = new EncCrapMode("Both", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6440797539790578679L, (long)l);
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

