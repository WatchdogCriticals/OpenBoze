/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.api.addon.AddonModule;
import dev.boze.client.gui.components.TextDisplayElement;
import dev.boze.client.gui.popups.BindPopup2;
import java.util.Objects;

public class GuiElement8
extends TextDisplayElement {
    public final AddonModule h;

    public GuiElement8(BindPopup2 bindPopup2, String string, double d, double d2, double d3, double d4, AddonModule addonModule) {
        this.h = addonModule;
        Objects.requireNonNull(bindPopup2);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        boolean bl = (Boolean)objectArray[1];
        this.h.setOnlyWhileHolding(bl);
    }

    @Override
    public boolean e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.h.isOnlyWhileHolding();
    }
}

