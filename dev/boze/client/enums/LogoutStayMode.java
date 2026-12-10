/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class LogoutStayMode
extends Enum {
    public static final LogoutStayMode Logout;
    public static final LogoutStayMode Stay;
    public static final LogoutStayMode Return;
    public static final LogoutStayMode ReturnLog;
    private static final LogoutStayMode[] a;

    public static LogoutStayMode[] values() {
        return (LogoutStayMode[])a.clone();
    }

    public static LogoutStayMode valueOf(String string) {
        return Enum.valueOf(LogoutStayMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LogoutStayMode() {
        void var2_-1;
        void var1_-1;
    }

    private static LogoutStayMode[] a(Object[] objectArray) {
        return new LogoutStayMode[]{Logout, Stay, Return, ReturnLog};
    }

    static {
        long l = 0x51B7E93355ABL ^ 0x2838C0EEFD88L;
        Logout = new LogoutStayMode("Logout", 0);
        Stay = new LogoutStayMode("Stay", 1);
        Return = new LogoutStayMode("Return", 2);
        ReturnLog = new LogoutStayMode("ReturnLog", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-5825929370918934341L, (long)l);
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

