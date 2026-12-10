/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.gui.components.GuiElement26;
import dev.boze.client.gui.popups.HSBPopup2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import java.util.Objects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiElement34
extends GuiElement26 {
    public final LYr4ZbCryptoHelper g;

    public GuiElement34(HSBPopup2 hSBPopup2, String string, double d, double d2, double d3, double d4, LYr4ZbCryptoHelper lYr4ZbCryptoHelper) {
        this.g = lYr4ZbCryptoHelper;
        Objects.requireNonNull(hSBPopup2);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        float f = ((Float)objectArray[1]).floatValue();
        this.g.l = f;
    }

    @Override
    public float a(Object[] objectArray) {
        return this.g.l;
    }

    @Override
    public float b(Object[] objectArray) {
        return -10.0f;
    }

    @Override
    public float c(Object[] objectArray) {
        return 10.0f;
    }

    @Override
    public float d(Object[] objectArray) {
        return 0.1f;
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.g.l = 0.0f;
    }
}

