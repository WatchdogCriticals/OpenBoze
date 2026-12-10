/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.utility.interaction;

public final class SwapType
extends Enum {
    public static final SwapType Normal = new SwapType("Normal", 0);
    public static final SwapType Silent = new SwapType("Silent", 1);
    public static final SwapType Alt = new SwapType("Alt", 2);
    private static final /* synthetic */ SwapType[] $VALUES;

    public static SwapType[] values() {
        return (SwapType[])$VALUES.clone();
    }

    public static SwapType valueOf(String string) {
        return Enum.valueOf(SwapType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SwapType() {
        void var2_-1;
        void var1_-1;
    }

    private static SwapType[] $values() {
        return new SwapType[]{Normal, Silent, Alt};
    }

    static {
        $VALUES = SwapType.$values();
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

