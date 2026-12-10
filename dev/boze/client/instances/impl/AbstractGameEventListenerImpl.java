/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.event.events.PathEvent
 *  baritone.api.event.listener.AbstractGameEventListener
 */
package dev.boze.client.instances.impl;

import baritone.api.event.events.PathEvent;
import baritone.api.event.listener.AbstractGameEventListener;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.BlockHelper8;
import dev.boze.client.utils.access.ClientAccessor26;
import java.lang.invoke.CallSite;

public class AbstractGameEventListenerImpl
implements AbstractGameEventListener {
    private static final long a = 14785241027953L;

    public void onPathEvent(PathEvent pathEvent) {
        block3: {
            ClientAccessor26 clientAccessor26;
            block2: {
                long l = a ^ 0x75AA2D9E5053L;
                ClientAccessor26 clientAccessor262 = BlockHelper8.b;
                CallSite callSite = ZkmStringPool.a("r", (long)4842107352445992761L, (long)l);
                
                clientAccessor26 = clientAccessor262;
                if (callSite == null) break block2;
                if (clientAccessor26 == null) break block3;
            
                clientAccessor26 = clientAccessor262;
            }
            clientAccessor26.a(BlockHelper8.a(new Object[]{pathEvent}));
        }
    }
}

