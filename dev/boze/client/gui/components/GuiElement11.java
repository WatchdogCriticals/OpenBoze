/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.gui.components.TextDisplayElement;
import dev.boze.client.gui.popups.HSBPopup;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import java.util.Objects;

public class GuiElement11
extends TextDisplayElement {
    public final ISO88591CryptoHelper2 h;

    public GuiElement11(HSBPopup hSBPopup, String string, double d, double d2, double d3, double d4, ISO88591CryptoHelper2 iSO88591CryptoHelper2) {
        this.h = iSO88591CryptoHelper2;
        Objects.requireNonNull(hSBPopup);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        boolean bl = (Boolean)objectArray[1];
        this.h.e = bl;
    }

    @Override
    public boolean e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.h.e;
    }
}

