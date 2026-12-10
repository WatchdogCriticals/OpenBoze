/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.event;

import dev.boze.api.event.EventTick;

public class EventTick$Post
extends EventTick {
    private static final EventTick$Post INSTANCE = new EventTick$Post();

    public static EventTick$Post get() {
        return INSTANCE;
    }
}

