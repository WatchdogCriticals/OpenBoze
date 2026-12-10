/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import java.util.Iterator;

public class ClientData3 {
    private static final ClientData3 a = new ClientData3();
    public Iterator b;

    public static ClientData3 a(Object[] objectArray) {
        Iterator iterator = (Iterator)objectArray[0];
        ClientData3.a.b = iterator;
        return a;
    }
}

