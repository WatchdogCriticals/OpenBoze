/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class ModuleCategoryMode
extends Enum {
    public static final ModuleCategoryMode Module = new ModuleCategoryMode("Module", 0);
    public static final ModuleCategoryMode Category = new ModuleCategoryMode("Category", 1);
    public static final ModuleCategoryMode Full = new ModuleCategoryMode("Full", 2);
    private static final ModuleCategoryMode[] a = ModuleCategoryMode.a(new Object[0]);

    public static ModuleCategoryMode[] values() {
        return (ModuleCategoryMode[])a.clone();
    }

    public static ModuleCategoryMode valueOf(String string) {
        return Enum.valueOf(ModuleCategoryMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ModuleCategoryMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ModuleCategoryMode[] a(Object[] objectArray) {
        return new ModuleCategoryMode[]{Module, Category, Full};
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

