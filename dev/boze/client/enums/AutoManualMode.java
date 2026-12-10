/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AutoManualMode
extends Enum {
    public static final AutoManualMode Auto;
    public static final AutoManualMode Manual;
    private static final AutoManualMode[] a;

    public static AutoManualMode[] values() {
        return (AutoManualMode[])a.clone();
    }

    public static AutoManualMode valueOf(String string) {
        return Enum.valueOf(AutoManualMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AutoManualMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AutoManualMode[] a(Object[] objectArray) {
        return new AutoManualMode[]{Auto, Manual};
    }

    static {
        long l = 0x3486CBD33DBEL ^ 0x4BC91ADBFA18L;
        Auto = new AutoManualMode("Auto", 0);
        Manual = new AutoManualMode("Manual", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-4411512797705014069L, (long)l);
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

