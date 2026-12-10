/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BasicEyeMode
extends Enum {
    public static final BasicEyeMode Off;
    public static final BasicEyeMode Basic;
    public static final BasicEyeMode Eye;
    public static final BasicEyeMode Feet;
    private static final BasicEyeMode[] a;

    public static BasicEyeMode[] values() {
        return (BasicEyeMode[])a.clone();
    }

    public static BasicEyeMode valueOf(String string) {
        return Enum.valueOf(BasicEyeMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BasicEyeMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BasicEyeMode[] a(Object[] objectArray) {
        return new BasicEyeMode[]{Off, Basic, Eye, Feet};
    }

    static {
        long l = 0x16C7F21CA650L ^ 0x6830579BB496L;
        Off = new BasicEyeMode("Off", 0);
        Basic = new BasicEyeMode("Basic", 1);
        Eye = new BasicEyeMode("Eye", 2);
        Feet = new BasicEyeMode("Feet", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)1561115205846065956L, (long)l);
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

