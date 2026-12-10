/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ServerClientMode
extends Enum {
    public static final ServerClientMode Server;
    public static final ServerClientMode Client;
    private static final ServerClientMode[] a;

    public static ServerClientMode[] values() {
        return (ServerClientMode[])a.clone();
    }

    public static ServerClientMode valueOf(String string) {
        return Enum.valueOf(ServerClientMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ServerClientMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ServerClientMode[] a(Object[] objectArray) {
        return new ServerClientMode[]{Server, Client};
    }

    static {
        long l = 0x7DE61DD07F3DL ^ 0x46BA19EBF9EEL;
        Server = new ServerClientMode("Server", 0);
        Client = new ServerClientMode("Client", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8980626334617880293L, (long)l);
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

