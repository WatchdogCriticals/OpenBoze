/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.PacketStateHelper;
import java.lang.invoke.CallSite;
import net.minecraft.network.protocol.Packet;

public class YC2wNbState
extends PacketStateHelper {
    private static final long e = 124862324396851L;

    public YC2wNbState(Packet packet, int n, short s, short s2) {
        long l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)s2 << 48 >>> 48) ^ e;
        CallSite callSite = ZkmStringPool.a("r", (long)-588943312788796969L, (long)l);
        this.c = packet;
        CallSite callSite2 = callSite;
        
        this.b(new Object[]{false});
        if (ZkmStringPool.a("r", (long)-622121031087815191L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)"YC2wNb", (long)-725320338095442755L, (long)l);
        }
    
    }
}

