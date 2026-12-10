/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.gui.components.GuiElement26;
import dev.boze.client.gui.popups.ChoosePopup2;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import java.util.Objects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiElement31
extends GuiElement26 {
    public final ClientColorBindingImpl g;

    public GuiElement31(ChoosePopup2 choosePopup2, String string, double d, double d2, double d3, double d4, ClientColorBindingImpl clientColorBindingImpl) {
        this.g = clientColorBindingImpl;
        Objects.requireNonNull(choosePopup2);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        float f = ((Float)objectArray[1]).floatValue();
        this.g.a((Object[])new Object[0]).d = f;
    }

    @Override
    public float a(Object[] objectArray) {
        return this.g.a((Object[])new Object[0]).d;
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
        this.g.a((Object[])new Object[0]).d = 1.0f;
    }
}

