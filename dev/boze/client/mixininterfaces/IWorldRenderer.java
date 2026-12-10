/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 */
package dev.boze.client.mixininterfaces;

import com.mojang.blaze3d.pipeline.RenderTarget;

public interface IWorldRenderer {
    public void boze$setEntityFramebuffer(RenderTarget var1);

    public void boze$restoreEntityFramebuffer();
}

