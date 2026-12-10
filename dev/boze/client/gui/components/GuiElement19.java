/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.gui.components.BkgXTElement;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.popups.BindPopup;
import dev.boze.client.systems.modules.Module;
import java.util.Objects;

public class GuiElement19
extends BkgXTElement {
    public final Module h;

    public GuiElement19(BindPopup bindPopup, String string, double d, double d2, double d3, double d4, Module module) {
        this.h = module;
        Objects.requireNonNull(bindPopup);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void c(Object[] objectArray) {
        ClientComponent113 clientComponent113 = (ClientComponent113)objectArray[0];
        ((Long)objectArray[1]).longValue();
        this.h.i.c(new Object[]{clientComponent113});
    }

    @Override
    public ClientComponent113 a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.h.i;
    }
}

