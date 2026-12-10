/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.vertex.PoseStack
 */
package dev.boze.api.internal.interfaces;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.api.render.ClientColor;

public interface IWorldRender {
    public void start();

    public void draw(PoseStack var1, RenderTarget var2);

    public void boxLines(ClientColor var1, float var2, double var3, double var5, double var7, double var9, double var11, double var13, float var15);

    public void boxSides(ClientColor var1, float var2, double var3, double var5, double var7, double var9, double var11, double var13, float var15);

    public void side(ClientColor var1, float var2, byte var3, double var4, double var6, double var8, double var10, double var12, double var14);

    public void line(ClientColor var1, float var2, double var3, double var5, double var7, double var9, double var11, double var13);

    public void triangle(ClientColor var1, float var2, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, double var19);

    public void shaderBoxSides(ClientColor var1, float var2, double var3, double var5, double var7, double var9, double var11, double var13, float var15);

    public void shaderSide(ClientColor var1, float var2, byte var3, double var4, double var6, double var8, double var10, double var12, double var14, float var16);
}

