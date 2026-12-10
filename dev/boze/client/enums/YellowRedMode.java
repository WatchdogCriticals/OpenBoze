/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class YellowRedMode
extends Enum {
    public static final YellowRedMode Normal = new YellowRedMode("Normal", 0);
    public static final YellowRedMode Yellow = new YellowRedMode("Yellow", 1);
    public static final YellowRedMode Red = new YellowRedMode("Red", 2);
    private static final YellowRedMode[] a = YellowRedMode.a(new Object[0]);

    public static YellowRedMode[] values() {
        return (YellowRedMode[])a.clone();
    }

    public static YellowRedMode valueOf(String string) {
        return Enum.valueOf(YellowRedMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private YellowRedMode() {
        void var2_-1;
        void var1_-1;
    }

    private static YellowRedMode[] a(Object[] objectArray) {
        return new YellowRedMode[]{Normal, Yellow, Red};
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

