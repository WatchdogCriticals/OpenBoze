/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.utility.cape;

public final class CapeLoadResult
extends Enum {
    public static final CapeLoadResult Success = new CapeLoadResult("Success", 0);
    public static final CapeLoadResult InvalidResponse = new CapeLoadResult("InvalidResponse", 1);
    public static final CapeLoadResult Error = new CapeLoadResult("Error", 2);
    private static final /* synthetic */ CapeLoadResult[] $VALUES;

    public static CapeLoadResult[] values() {
        return (CapeLoadResult[])$VALUES.clone();
    }

    public static CapeLoadResult valueOf(String string) {
        return Enum.valueOf(CapeLoadResult.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CapeLoadResult() {
        void var2_-1;
        void var1_-1;
    }

    private static CapeLoadResult[] $values() {
        return new CapeLoadResult[]{Success, InvalidResponse, Error};
    }

    static {
        $VALUES = CapeLoadResult.$values();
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

