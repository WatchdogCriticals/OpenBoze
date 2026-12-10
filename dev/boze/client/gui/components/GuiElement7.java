/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.gui.components.GuiElement6;
import dev.boze.client.gui.popups.HuePopup;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState11;
import java.awt.Color;
import java.util.Objects;

public class GuiElement7
extends GuiElement6 {
    public final IntState5 g;

    public GuiElement7(HuePopup huePopup, String string, double d, double d2, double d3, double d4, IntState5 intState5) {
        this.g = intState5;
        Objects.requireNonNull(huePopup);
        super(string, d, d2, d3, d4);
    }

    @Override
    public float[] a(Object[] objectArray) {
        return Color.RGBtoHSB(this.g.d, this.g.e, this.g.f, null);
    }

    @Override
    public void b(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        float f2 = ((Float)objectArray[2]).floatValue();
        float f3 = ((Float)objectArray[3]).floatValue();
        long l2 = l ^ 0x4A03E2B805B8L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (double)f3;
        objectArray2[2] = (double)f2;
        objectArray2[1] = (double)f * 360.0;
        objectArray2[0] = l2;
        int[] nArray = LongState11.a(objectArray2);
        this.g.d = nArray[0];
        this.g.e = nArray[1];
        this.g.f = nArray[2];
    }
}

