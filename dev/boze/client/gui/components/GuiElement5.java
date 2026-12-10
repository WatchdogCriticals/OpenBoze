/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.gui.components.GuiElement2;
import dev.boze.client.gui.popups.HuePopup;
import dev.boze.client.utils.state.IntState5;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiElement5
extends GuiElement2 {
    public final IntState5 g;
    private static final Map o = new HashMap(13);

    public GuiElement5(HuePopup huePopup, String string, double d, double d2, double d3, double d4, IntState5 intState5) {
        this.g = intState5;
        Objects.requireNonNull(huePopup);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        this.g.f = n;
    }

    @Override
    public int a(Object[] objectArray) {
        return this.g.f;
    }

    @Override
    public int b(Object[] objectArray) {
        return 0;
    }

    @Override
    public int c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return 255;
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.g.f = 255;
    }
}

