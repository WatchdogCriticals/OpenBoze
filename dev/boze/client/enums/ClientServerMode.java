/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ClientServerMode
extends Enum {
    public static final ClientServerMode Client;
    public static final ClientServerMode Server;
    private static final ClientServerMode[] a;

    public static ClientServerMode[] values() {
        return (ClientServerMode[])a.clone();
    }

    public static ClientServerMode valueOf(String string) {
        return Enum.valueOf(ClientServerMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ClientServerMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ClientServerMode[] a(Object[] objectArray) {
        return new ClientServerMode[]{Client, Server};
    }

    static {
        long l = 0x52BE4A8A9739L ^ 0x29831FC3ABA4L;
        Client = new ClientServerMode("Client", 0);
        Server = new ClientServerMode("Server", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)4242546001236330844L, (long)l);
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

