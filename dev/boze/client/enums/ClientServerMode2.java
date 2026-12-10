/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ClientServerMode2
extends Enum {
    public static final ClientServerMode2 Client;
    public static final ClientServerMode2 Server;
    private static final ClientServerMode2[] a;

    public static ClientServerMode2[] values() {
        return (ClientServerMode2[])a.clone();
    }

    public static ClientServerMode2 valueOf(String string) {
        return Enum.valueOf(ClientServerMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ClientServerMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static ClientServerMode2[] a(Object[] objectArray) {
        return new ClientServerMode2[]{Client, Server};
    }

    static {
        long l = 0x4DCD03C8B005L ^ 0x70E443F2A00FL;
        Client = new ClientServerMode2("Client", 0);
        Server = new ClientServerMode2("Server", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)1489482869235521899L, (long)l);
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

