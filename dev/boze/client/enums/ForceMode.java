/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ForceMode
extends Enum {
    public static final ForceMode Off;
    public static final ForceMode Auto;
    public static final ForceMode Force;
    private static final ForceMode[] a;

    public static ForceMode[] values() {
        return (ForceMode[])a.clone();
    }

    public static ForceMode valueOf(String string) {
        return Enum.valueOf(ForceMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ForceMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ForceMode[] a(Object[] objectArray) {
        return new ForceMode[]{Off, Auto, Force};
    }

    static {
        long l = 0x76F386B93F8CL ^ 0x78C98D5E35FAL;
        Off = new ForceMode("Off", 0);
        Auto = new ForceMode("Auto", 1);
        Force = new ForceMode("Force", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)1128342444742935177L, (long)l);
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

