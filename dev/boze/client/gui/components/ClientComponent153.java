/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.instances.impl.IteratorImpl;
import dev.boze.client.mixin.ClientPlayNetworkHandlerAccessor;
import dev.boze.client.utils.access.MinecraftAccessor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent153
implements MinecraftAccessor {
    public static Iterable a(Object[] objectArray) {
        return IteratorImpl::new;
    }

    public static int a(Object[] objectArray) {
        return Math.max((Integer)ClientComponent153.l.options.renderDistance().get(), ((ClientPlayNetworkHandlerAccessor)l.getConnection()).getChunkLoadDistance());
    }
}

