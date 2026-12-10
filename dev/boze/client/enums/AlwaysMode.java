/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AlwaysMode
extends Enum {
    public static final AlwaysMode Off;
    public static final AlwaysMode On;
    public static final AlwaysMode Always;
    private static final AlwaysMode[] a;

    public static AlwaysMode[] values() {
        return (AlwaysMode[])a.clone();
    }

    public static AlwaysMode valueOf(String string) {
        return Enum.valueOf(AlwaysMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AlwaysMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AlwaysMode[] a(Object[] objectArray) {
        return new AlwaysMode[]{Off, On, Always};
    }

    static {
        long l = 0x3E888BF26095L ^ 0x50AF9DF204BL;
        Off = new AlwaysMode("Off", 0);
        On = new AlwaysMode("On", 1);
        Always = new AlwaysMode("Always", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5057138653912553343L, (long)l);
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

