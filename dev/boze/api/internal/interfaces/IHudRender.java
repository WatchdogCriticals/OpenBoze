/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.internal.interfaces;

import dev.boze.api.render.ClientColor;

public interface IHudRender {
    public void start();

    public void draw();

    public void line(ClientColor var1, float var2, double var3, double var5, double var7, double var9);

    public void quad(ClientColor var1, float var2, double var3, double var5, double var7, double var9);

    public double getScale();
}

