/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.api.event;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class EventHudRender {
    private static final EventHudRender INSTANCE = new EventHudRender();
    public GuiGraphicsExtractor context;
    public float tickDelta;

    public static EventHudRender get(GuiGraphicsExtractor guiGraphicsExtractor, float f) {
        EventHudRender.INSTANCE.context = guiGraphicsExtractor;
        EventHudRender.INSTANCE.tickDelta = f;
        return INSTANCE;
    }
}

