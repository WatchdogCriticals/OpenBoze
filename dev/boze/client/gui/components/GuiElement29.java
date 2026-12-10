/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.gui.components.GuiElement26;
import dev.boze.client.gui.popups.HSBPopup;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import java.util.Objects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiElement29
extends GuiElement26 {
    public final ISO88591CryptoHelper2 g;

    public GuiElement29(HSBPopup hSBPopup, String string, double d, double d2, double d3, double d4, ISO88591CryptoHelper2 iSO88591CryptoHelper2) {
        this.g = iSO88591CryptoHelper2;
        Objects.requireNonNull(hSBPopup);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        float f = ((Float)objectArray[1]).floatValue();
        this.g.g = f;
    }

    @Override
    public float a(Object[] objectArray) {
        return this.g.g;
    }

    @Override
    public float b(Object[] objectArray) {
        return 0.01f;
    }

    @Override
    public float c(Object[] objectArray) {
        return 1.0f;
    }

    @Override
    public float d(Object[] objectArray) {
        return 0.01f;
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.g.g = 0.1f;
    }
}

