/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.TextDisplayElement;
import dev.boze.client.gui.popups.BindPopup;
import dev.boze.client.systems.modules.Module;
import java.util.Objects;

public class GuiElement15
extends TextDisplayElement {
    public final Module h;

    public GuiElement15(BindPopup bindPopup, String string, double d, double d2, double d3, double d4, Module module) {
        this.h = module;
        Objects.requireNonNull(bindPopup);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        ZkmStringPool.a("\u00fd", (Object)this.h, (Object)new Object[]{bl}, (long)-2981862278691904825L, (long)l);
    }

    @Override
    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.h, (Object)new Object[0], (long)4056467984130269966L, (long)l);
    }
}

