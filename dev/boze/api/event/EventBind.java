/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.event;

import dev.boze.api.event.CancellableEvent;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;

public class EventBind
extends CancellableEvent {
    private static final EventBind INSTANCE;
    public int bind;
    public int action;
    public boolean isButton;
    public int modifiers;
    private static final long a;

    public static EventBind get(int n, int n2, boolean bl, int n3) {
        EventBind eventBind;
        long l = a ^ 0x244E529D1E53L;
        INSTANCE.setCancelled(false);
        EventBind.INSTANCE.bind = n;
        CallSite callSite = ZkmStringPool.a("r", (long)-774860693247689024L, (long)l);
        
        EventBind.INSTANCE.action = n2;
        EventBind.INSTANCE.isButton = bl;
        EventBind.INSTANCE.modifiers = n3;
        eventBind = INSTANCE;
        if (ZkmStringPool.a("r", (long)-809118148605431987L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)new Module[3], (long)-698871886695244120L, (long)l);
        }
    
        return eventBind;
    }

    static {
        a = 6669813739157L;
        INSTANCE = new EventBind();
    }
}

