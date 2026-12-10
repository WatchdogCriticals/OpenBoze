/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent141;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.systems.modules.graph.FromZero;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class Latency
extends FromZero {
    public static final Latency U;
    private static final long V;
    private static final Map Y;

    public Latency() {
        long l = V ^ 0x4CD85A75DE7EL;
        long l2 = l ^ 0x7DC4BAD1A2A1L;
        super("Latency", l2, "Graphs your ping/latency");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        long l;
        long l2;
        block5: {
            l2 = V ^ 0x1F5ED6165C4EL;
            l = l2 ^ 0x5EBDC68B21ECL;
            CallSite callSite = ZkmStringPool.a("r", (long)2829954678198602354L, (long)l2);
            
            if (callSite != null) return;
        
            if (clientComponent5.a(new Object[0]) != NCPGrimMode4.Grim) break block5;
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = (double)ClientComponent141.a.b;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2744520956033462995L, (long)l2);
    }

    static {
        V = 117182009605835L;
        Y = new HashMap(13);
        U = new Latency();
    }

    private static String d(byte[] byArray) {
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

