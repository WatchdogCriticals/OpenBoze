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

public class RenderRenderPass2
extends WorldESPsRenderPass {
    private static final long j = 73539277008821L;

    public RenderRenderPass2(long l, RenderPipeline renderPipeline) {
        long l2 = (l = j ^ l) ^ 0x4332F5B630BEL;
        super(l2, renderPipeline);
    }

    @Override
    public boolean a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return ModuleHelper4.q;
    }
}

