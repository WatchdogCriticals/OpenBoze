/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class DynamicAlwaysMode
extends Enum {
    public static final DynamicAlwaysMode Off;
    public static final DynamicAlwaysMode Dynamic;
    public static final DynamicAlwaysMode Always;
    private static final DynamicAlwaysMode[] a;

    public static DynamicAlwaysMode[] values() {
        return (DynamicAlwaysMode[])a.clone();
    }

    public static DynamicAlwaysMode valueOf(String string) {
        return Enum.valueOf(DynamicAlwaysMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DynamicAlwaysMode() {
        void var2_-1;
        void var1_-1;
    }

    private static DynamicAlwaysMode[] a(Object[] objectArray) {
        return new DynamicAlwaysMode[]{Off, Dynamic, Always};
    }

    static {
        long l = 0x2A28458678EBL ^ 0x6B67F3D0ABF4L;
        Off = new DynamicAlwaysMode("Off", 0);
        Dynamic = new DynamicAlwaysMode("Dynamic", 1);
        Always = new DynamicAlwaysMode("Always", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-3034595571200605837L, (long)l);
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

