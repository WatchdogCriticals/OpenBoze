/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.utils.state.DoubleState3;
import java.util.LinkedHashMap;

public class ClientData16 {
    public static final DoubleState3 a = new DoubleState3();
    public static final LinkedHashMap b = new LinkedHashMap();

    public static DoubleState3 a(Object[] objectArray) {
        String string2 = (String)objectArray[0];
        return b.computeIfAbsent(string2, string -> new DoubleState3());
    }
}

