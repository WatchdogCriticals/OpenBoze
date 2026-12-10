/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.boze.client.renderer.WorldESPsRenderPass;
import dev.boze.client.utils.ModuleHelper4;

public class RenderRenderPass
extends WorldESPsRenderPass {
    private static final long j = 98751835105192L;

    public RenderRenderPass(RenderPipeline renderPipeline, long l) {
        long l2 = (l = j ^ l) ^ 0x76D616988E8AL;
        super(l2, renderPipeline);
    }

    @Override
    public boolean a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return ModuleHelper4.p;
    }
}

