/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class FocusedDistractedMode
extends Enum {
    public static final FocusedDistractedMode FOCUSED = new FocusedDistractedMode("FOCUSED", 0);
    public static final FocusedDistractedMode DISTRACTED = new FocusedDistractedMode("DISTRACTED", 1);
    public static final FocusedDistractedMode FATIGUED = new FocusedDistractedMode("FATIGUED", 2);
    public static final FocusedDistractedMode RECOVERING = new FocusedDistractedMode("RECOVERING", 3);
    public static final FocusedDistractedMode ERRATIC = new FocusedDistractedMode("ERRATIC", 4);
    private static final /* synthetic */ FocusedDistractedMode[] a;

    public static FocusedDistractedMode[] values() {
        return (FocusedDistractedMode[])a.clone();
    }

    public static FocusedDistractedMode valueOf(String string) {
        return Enum.valueOf(FocusedDistractedMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FocusedDistractedMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FocusedDistractedMode[] a(Object[] objectArray) {
        return new FocusedDistractedMode[]{FOCUSED, DISTRACTED, FATIGUED, RECOVERING, ERRATIC};
    }

    static {
        a = FocusedDistractedMode.a(new Object[0]);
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

