/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.chunk.VisGraph
 *  net.minecraft.core.BlockPos
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.utils.state.ModuleState28;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={VisGraph.class})
public class ChunkOcclusionDataBuilderMixin {
    @Inject(method={"setOpaque"}, at={@At(value="HEAD")}, cancellable=true)
    private void onMarkClosed(BlockPos blockPos, CallbackInfo callbackInfo) {
        ModuleState28 moduleState28 = Bootstrap.d.post(ModuleState28.a(new Object[0]));
        if (moduleState28.a(new Object[0])) {
            callbackInfo.cancel();
        }
    }
}

