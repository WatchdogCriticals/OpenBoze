/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.gui.components.TextDisplayElement;
import dev.boze.client.gui.popups.HSBPopup2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import java.util.Objects;

public class GuiElement14
extends TextDisplayElement {
    public final LYr4ZbCryptoHelper h;

    public GuiElement14(HSBPopup2 hSBPopup2, String string, double d, double d2, double d3, double d4, LYr4ZbCryptoHelper lYr4ZbCryptoHelper) {
        this.h = lYr4ZbCryptoHelper;
        Objects.requireNonNull(hSBPopup2);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        boolean bl = (Boolean)objectArray[1];
        this.h.h = bl;
    }

    @Override
    public boolean e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.h.h;
    }
}

