/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class FireLiquidMode
extends Enum {
    public static final FireLiquidMode Fire = new FireLiquidMode("Fire", 0);
    public static final FireLiquidMode Liquid = new FireLiquidMode("Liquid", 1);
    public static final FireLiquidMode Wall = new FireLiquidMode("Wall", 2);
    public static final FireLiquidMode Pumpkin = new FireLiquidMode("Pumpkin", 3);
    private static final FireLiquidMode[] a = FireLiquidMode.a(new Object[0]);

    public static FireLiquidMode[] values() {
        return (FireLiquidMode[])a.clone();
    }

    public static FireLiquidMode valueOf(String string) {
        return Enum.valueOf(FireLiquidMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FireLiquidMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FireLiquidMode[] a(Object[] objectArray) {
        return new FireLiquidMode[]{Fire, Liquid, Wall, Pumpkin};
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

