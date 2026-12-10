/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.event;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;

public abstract class CancellableEvent {
    private boolean cancelled = false;

    public void cancel() {
        this.cancelled = true;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    static {
        long l = 0x70C2AD14F1F8L ^ 0x29A8A26F2C2DL;
        if (ZkmStringPool.a("r", (long)-2869813881754561581L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)new Module[4], (long)-2639566175167319109L, (long)l);
        }
    }
}

