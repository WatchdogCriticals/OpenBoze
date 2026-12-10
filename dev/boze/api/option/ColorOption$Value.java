/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.option;

import dev.boze.api.render.ClientColor;
import dev.boze.client.core.ZkmStringPool;

public class ColorOption$Value {
    public final String name;
    public final ClientColor color;
    public float fillOpacity;
    public float outlineOpacity;
    public final boolean singleOpacity;
    private static final long a = 55213962779705L;

    public ColorOption$Value(String string, ClientColor clientColor, float f) {
        this(string, clientColor, f, f, true);
    }

    public ColorOption$Value(String string, ClientColor clientColor, float f, float f2) {
        this(string, clientColor, f, f2, false);
    }

    public ColorOption$Value(String string, ClientColor clientColor, float f, float f2, boolean bl) {
        this.name = string;
        this.color = clientColor;
        this.fillOpacity = f;
        this.outlineOpacity = f2;
        this.singleOpacity = bl;
    }

    public ColorOption$Value copy() {
        ClientColor clientColor;
        String string;
        ColorOption$Value colorOption$Value;
        ColorOption$Value colorOption$Value2;
        long l = a ^ 0x153CE80D8E85L;
        
        ColorOption$Value colorOption$Value3;
        colorOption$Value2 = colorOption$Value3;
        colorOption$Value = colorOption$Value3;
        string = this.name;
        clientColor = this.color != null ? this.color.copy() : null;
    
        colorOption$Value2(string, clientColor, this.fillOpacity, this.outlineOpacity, this.singleOpacity);
        return colorOption$Value;
    }
}

