/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class LogOutMacroMode
extends Enum {
    public static final LogOutMacroMode LogOut;
    public static final LogOutMacroMode Macro;
    public static final LogOutMacroMode Both;
    private static final LogOutMacroMode[] a;

    public static LogOutMacroMode[] values() {
        return (LogOutMacroMode[])a.clone();
    }

    public static LogOutMacroMode valueOf(String string) {
        return Enum.valueOf(LogOutMacroMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LogOutMacroMode() {
        void var2_-1;
        void var1_-1;
    }

    private static LogOutMacroMode[] a(Object[] objectArray) {
        return new LogOutMacroMode[]{LogOut, Macro, Both};
    }

    static {
        long l = 0x3FB33D778C2BL ^ 0x80672C0C95AL;
        LogOut = new LogOutMacroMode("LogOut", 0);
        Macro = new LogOutMacroMode("Macro", 1);
        Both = new LogOutMacroMode("Both", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)4875991116287679375L, (long)l);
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

