/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.event;

import dev.boze.api.utility.interaction.Interaction;
import dev.boze.api.utility.interaction.InteractionMode;
import java.util.ArrayList;
import java.util.List;

public class EventInteract {
    private static final EventInteract INSTANCE = new EventInteract();
    private InteractionMode mode;
    private final List interactions = new ArrayList();

    public static EventInteract get(InteractionMode interactionMode) {
        EventInteract.INSTANCE.mode = interactionMode;
        EventInteract.INSTANCE.interactions.clear();
        return INSTANCE;
    }

    public InteractionMode getMode() {
        return this.mode;
    }

    public void addInteraction(Interaction interaction) {
        this.interactions.add(interaction);
    }

    public List getInteractions() {
        return this.interactions;
    }

    public boolean hasRotatingInteractions() {
        return this.interactions.stream().anyMatch(Interaction::shouldRotate);
    }
}

