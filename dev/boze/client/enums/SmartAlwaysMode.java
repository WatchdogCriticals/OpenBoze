/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class SmartAlwaysMode
extends Enum {
    public static final SmartAlwaysMode Smart;
    public static final SmartAlwaysMode Always;
    public static final SmartAlwaysMode Bind;
    private static final SmartAlwaysMode[] a;

    public static SmartAlwaysMode[] values() {
        return (SmartAlwaysMode[])a.clone();
    }

    public static SmartAlwaysMode valueOf(String string) {
        return Enum.valueOf(SmartAlwaysMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SmartAlwaysMode() {
        void var2_-1;
        void var1_-1;
    }

    private static SmartAlwaysMode[] a(Object[] objectArray) {
        return new SmartAlwaysMode[]{Smart, Always, Bind};
    }

    static {
        long l = 0xB9E6C793CC5L ^ 0x48D0E4A9500DL;
        Smart = new SmartAlwaysMode("Smart", 0);
        Always = new SmartAlwaysMode("Always", 1);
        Bind = new SmartAlwaysMode("Bind", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)7640980590914526415L, (long)l);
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

