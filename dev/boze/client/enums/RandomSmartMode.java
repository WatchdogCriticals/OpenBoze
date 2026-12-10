/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class RandomSmartMode
extends Enum {
    public static final RandomSmartMode Off;
    public static final RandomSmartMode Random;
    public static final RandomSmartMode Smart;
    private static final RandomSmartMode[] a;

    public static RandomSmartMode[] values() {
        return (RandomSmartMode[])a.clone();
    }

    public static RandomSmartMode valueOf(String string) {
        return Enum.valueOf(RandomSmartMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RandomSmartMode() {
        void var2_-1;
        void var1_-1;
    }

    private static RandomSmartMode[] a(Object[] objectArray) {
        return new RandomSmartMode[]{Off, Random, Smart};
    }

    static {
        long l = 0x526D0928C259L ^ 0x2A72EE1C8A53L;
        Off = new RandomSmartMode("Off", 0);
        Random = new RandomSmartMode("Random", 1);
        Smart = new RandomSmartMode("Smart", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5508129364807042889L, (long)l);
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

