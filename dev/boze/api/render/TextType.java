/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.render;

public final class TextType
extends Enum {
    public static final TextType GUI = new TextType("GUI", 0);
    public static final TextType HUD = new TextType("HUD", 1);
    public static final TextType WORLD = new TextType("WORLD", 2);
    private static final /* synthetic */ TextType[] $VALUES;

    public static TextType[] values() {
        return (TextType[])$VALUES.clone();
    }

    public static TextType valueOf(String string) {
        return Enum.valueOf(TextType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TextType() {
        void var2_-1;
        void var1_-1;
    }

    private static TextType[] $values() {
        return new TextType[]{GUI, HUD, WORLD};
    }

    static {
        $VALUES = TextType.$values();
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

