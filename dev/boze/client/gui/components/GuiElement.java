/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.gui.components.GuiElement35;
import dev.boze.client.gui.popups.HuePopup;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState11;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiElement
extends GuiElement35 {
    public final IntState5 i;
    private static final long m = 88632665683532L;
    private static final Map s = new HashMap(13);

    public GuiElement(HuePopup huePopup, String string, double d, double d2, double d3, long l, double d4, IntState5 intState5) {
        long l2 = (l = m ^ l) ^ 0x4590687A4215L;
        this.i = intState5;
        Objects.requireNonNull(huePopup);
        super(l2, string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        long l2 = l ^ 0x790FC51BD38DL;
        float[] fArray = Color.RGBtoHSB(this.i.d, this.i.e, this.i.f, null);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (double)fArray[2];
        objectArray2[2] = (double)fArray[1];
        objectArray2[1] = d * 360.0;
        objectArray2[0] = l2;
        int[] nArray = LongState11.a(objectArray2);
        this.i.d = nArray[0];
        this.i.e = nArray[1];
        this.i.f = nArray[2];
    }

    @Override
    public double a(Object[] objectArray) {
        float[] fArray = Color.RGBtoHSB(this.i.d, this.i.e, this.i.f, null);
        return fArray[0];
    }

    @Override
    public double b(Object[] objectArray) {
        return 0.001;
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.i.d = 148;
        this.i.e = 123;
        this.i.f = 211;
    }
}

