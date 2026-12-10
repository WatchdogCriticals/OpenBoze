/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ClickRecipeMode
extends Enum {
    public static final ClickRecipeMode Click;
    public static final ClickRecipeMode Recipe;
    private static final ClickRecipeMode[] a;

    public static ClickRecipeMode[] values() {
        return (ClickRecipeMode[])a.clone();
    }

    public static ClickRecipeMode valueOf(String string) {
        return Enum.valueOf(ClickRecipeMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ClickRecipeMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ClickRecipeMode[] a(Object[] objectArray) {
        return new ClickRecipeMode[]{Click, Recipe};
    }

    static {
        long l = 0x961237B10C7L ^ 0x2C7B4B7BBD57L;
        Click = new ClickRecipeMode("Click", 0);
        Recipe = new ClickRecipeMode("Recipe", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6082360009267627223L, (long)l);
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

