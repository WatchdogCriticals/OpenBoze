/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class DoubleJumpBindMode
extends Enum {
    public static final DoubleJumpBindMode Off;
    public static final DoubleJumpBindMode DoubleJump;
    public static final DoubleJumpBindMode Bind;
    public static final DoubleJumpBindMode ElytraFly;
    public static final DoubleJumpBindMode Always;
    private static final DoubleJumpBindMode[] a;

    public static DoubleJumpBindMode[] values() {
        return (DoubleJumpBindMode[])a.clone();
    }

    public static DoubleJumpBindMode valueOf(String string) {
        return Enum.valueOf(DoubleJumpBindMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DoubleJumpBindMode() {
        void var2_-1;
        void var1_-1;
    }

    private static DoubleJumpBindMode[] a(Object[] objectArray) {
        return new DoubleJumpBindMode[]{Off, DoubleJump, Bind, ElytraFly, Always};
    }

    static {
        long l = 0x545E3A761660L ^ 0x2C2A0D4EFF65L;
        Off = new DoubleJumpBindMode("Off", 0);
        DoubleJump = new DoubleJumpBindMode("DoubleJump", 1);
        Bind = new DoubleJumpBindMode("Bind", 2);
        ElytraFly = new DoubleJumpBindMode("ElytraFly", 3);
        Always = new DoubleJumpBindMode("Always", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-1409597491288307507L, (long)l);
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

