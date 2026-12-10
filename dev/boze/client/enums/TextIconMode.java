/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class TextIconMode
extends Enum {
    public static final TextIconMode Text;
    public static final TextIconMode Icon;
    public static final TextIconMode Both;
    private static final TextIconMode[] a;

    public static TextIconMode[] values() {
        return (TextIconMode[])a.clone();
    }

    public static TextIconMode valueOf(String string) {
        return Enum.valueOf(TextIconMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TextIconMode() {
        void var2_-1;
        void var1_-1;
    }

    private static TextIconMode[] a(Object[] objectArray) {
        return new TextIconMode[]{Text, Icon, Both};
    }

    static {
        long l = 0x13F85A895BF9L ^ 0x45E5DFAD65DFL;
        Text = new TextIconMode("Text", 0);
        Icon = new TextIconMode("Icon", 1);
        Both = new TextIconMode("Both", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)4234449950534173775L, (long)l);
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

