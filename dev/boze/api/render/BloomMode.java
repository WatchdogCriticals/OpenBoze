/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.render;

public final class BloomMode
extends Enum {
    public static final BloomMode Off = new BloomMode("Off", 0);
    public static final BloomMode Keep = new BloomMode("Keep", 1);
    public static final BloomMode Add = new BloomMode("Add", 2);
    private static final /* synthetic */ BloomMode[] $VALUES;

    public static BloomMode[] values() {
        return (BloomMode[])$VALUES.clone();
    }

    public static BloomMode valueOf(String string) {
        return Enum.valueOf(BloomMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BloomMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BloomMode[] $values() {
        return new BloomMode[]{Off, Keep, Add};
    }

    static {
        $VALUES = BloomMode.$values();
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

