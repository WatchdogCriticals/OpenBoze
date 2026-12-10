/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SuccessFailureMode
extends Enum {
    public static final SuccessFailureMode Success;
    public static final SuccessFailureMode Failure;
    public static final SuccessFailureMode NotSurrounding;
    private static final SuccessFailureMode[] a;

    public static SuccessFailureMode[] values() {
        return (SuccessFailureMode[])a.clone();
    }

    public static SuccessFailureMode valueOf(String string) {
        return Enum.valueOf(SuccessFailureMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SuccessFailureMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SuccessFailureMode[] a(Object[] objectArray) {
        return new SuccessFailureMode[]{Success, Failure, NotSurrounding};
    }

    static {
        long l = 0x7CB57DBDB7C1L ^ 0x3C2CF90E3C83L;
        Success = new SuccessFailureMode("Success", 0);
        Failure = new SuccessFailureMode("Failure", 1);
        NotSurrounding = new SuccessFailureMode("NotSurrounding", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8247973955054393073L, (long)l);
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

