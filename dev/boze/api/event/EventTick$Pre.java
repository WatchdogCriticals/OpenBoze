/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.event;

import dev.boze.api.event.EventTick;

public class EventTick$Pre
extends EventTick {
    private static final EventTick$Pre INSTANCE = new EventTick$Pre();

    public static EventTick$Pre get() {
        return INSTANCE;
    }
}

