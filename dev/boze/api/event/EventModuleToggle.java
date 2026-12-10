/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.event;

import dev.boze.api.client.module.BaseModule;

public class EventModuleToggle {
    private static final EventModuleToggle INSTANCE = new EventModuleToggle();
    private BaseModule module;

    public static EventModuleToggle get(BaseModule baseModule) {
        EventModuleToggle.INSTANCE.module = baseModule;
        return INSTANCE;
    }

    public BaseModule getModule() {
        return this.module;
    }
}

