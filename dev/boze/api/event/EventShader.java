/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.event;

import dev.boze.api.render.ClientColor;
import java.util.HashSet;

public class EventShader {
    private static final EventShader INSTANCE = new EventShader();
    private final HashSet colors = new HashSet();

    private EventShader() {
    }

    public static EventShader get() {
        EventShader.INSTANCE.colors.clear();
        return INSTANCE;
    }

    public void prepare(ClientColor clientColor) {
        this.colors.add(clientColor);
    }

    public HashSet getColors() {
        return this.colors;
    }
}

