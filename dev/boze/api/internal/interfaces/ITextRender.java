/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.api.internal.interfaces;

import dev.boze.api.render.BloomMode;
import dev.boze.api.render.ClientColor;
import dev.boze.api.render.TextType;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface ITextRender {
    public void start(TextType var1, double var2);

    public void start(TextType var1, double var2, boolean var4);

    public void draw(GuiGraphicsExtractor var1);

    public double render(String var1, double var2, double var4, ClientColor var6, float var7, boolean var8);

    public double getWidth(String var1, boolean var2);

    public double getHeight(boolean var1);

    public void bloomStart(int var1, float var2, BloomMode var3);

    public void bloomStop();
}

