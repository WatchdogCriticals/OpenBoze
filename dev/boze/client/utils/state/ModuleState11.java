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

public class ModuleState11
extends PacketStateHelper {
    private static final long e = 78804347075378L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ModuleState11(Packet packet, long l) {
        block5: {
            l = e ^ l;
            this.c = packet;
            CallSite callSite = ZkmStringPool.a("r", (long)-8695144118098085552L, (long)l);
            
            this.b(new Object[]{false});
            if (callSite == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-8657383699564169874L, (long)l) == false ? 1 : 0) != 0, (long)-8774470946185313093L, (long)l);
            }
        }
    }
}

