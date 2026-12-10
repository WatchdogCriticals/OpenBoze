/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AirJumpMode
extends Enum {
    public static final AirJumpMode Normal;
    public static final AirJumpMode AirJump;
    private static final AirJumpMode[] a;

    public static AirJumpMode[] values() {
        return (AirJumpMode[])a.clone();
    }

    public static AirJumpMode valueOf(String string) {
        return Enum.valueOf(AirJumpMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AirJumpMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AirJumpMode[] a(Object[] objectArray) {
        return new AirJumpMode[]{Normal, AirJump};
    }

    static {
        long l = 0x1C6573D00073L ^ 0x5280A312BC91L;
        Normal = new AirJumpMode("Normal", 0);
        AirJump = new AirJumpMode("AirJump", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4976710814554190836L, (long)l);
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

