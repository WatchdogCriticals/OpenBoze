/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.LerpingBossEvent
 *  net.minecraft.network.chat.Component
 */
package dev.boze.client.gui;

import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;

public class GuiHelper2 {
    private static final GuiHelper2 a = new GuiHelper2();
    public LerpingBossEvent b;
    public Component c;

    public static GuiHelper2 a(Object[] objectArray) {
        LerpingBossEvent lerpingBossEvent = (LerpingBossEvent)objectArray[0];
        Component component = (Component)objectArray[1];
        GuiHelper2.a.b = lerpingBossEvent;
        GuiHelper2.a.c = component;
        return a;
    }
}

