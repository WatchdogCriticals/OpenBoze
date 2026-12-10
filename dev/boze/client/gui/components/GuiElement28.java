/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.api.option.ColorOption;
import dev.boze.api.option.ColorOption$Value;
import dev.boze.client.gui.components.GuiElement26;
import dev.boze.client.gui.popups.ChoosePopup;
import java.util.Objects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiElement28
extends GuiElement26 {
    public final ColorOption g;

    public GuiElement28(ChoosePopup choosePopup, String string, double d, double d2, double d3, double d4, ColorOption colorOption) {
        this.g = colorOption;
        Objects.requireNonNull(choosePopup);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        float f = ((Float)objectArray[1]).floatValue();
        this.g.getValue().outlineOpacity = f;
    }

    @Override
    public float a(Object[] objectArray) {
        return this.g.getValue().outlineOpacity;
    }

    @Override
    public float b(Object[] objectArray) {
        return 0.0f;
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
        ColorOption$Value colorOption$Value = this.g.getDefaultValue();
        this.g.getValue().outlineOpacity = colorOption$Value.outlineOpacity;
    }
}

