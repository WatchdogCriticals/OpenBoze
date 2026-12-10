/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.caffeinemc.mods.sodium.client.render.model.AbstractBlockRenderContext
 *  net.minecraft.client.renderer.block.BlockAndTintGetter
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin.sodium;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.XRay;
import net.caffeinemc.mods.sodium.client.render.model.AbstractBlockRenderContext;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={AbstractBlockRenderContext.class}, remap=false)
public class AbstractBlockRenderContextMixin {
    @Shadow
    public BlockAndTintGetter level;
    @Shadow
    public BlockState state;
    @Shadow
    public BlockPos pos;
    private static final long a = 59706133179222L;

    @Inject(method={"shouldDrawSide"}, at={@At(value="RETURN")}, cancellable=true)
    private void boze$xrayShouldDrawSide(Direction direction, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x24A3F4C2FC71L;
        long l2 = l ^ 0x1A6226C0B85BL;
        if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)1277042949107300389L, (long)l) != false) {
            BlockState blockState = this.level.getBlockState(this.pos.relative(direction));
            Object[] objectArray = new Object[5];
            objectArray[4] = callbackInfoReturnable.getReturnValueZ();
            objectArray[3] = l2;
            objectArray[2] = direction;
            objectArray[1] = blockState;
            objectArray[0] = this.state;
            callbackInfoReturnable.setReturnValue((Object)((boolean)ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)objectArray, (long)1280175387526777924L, (long)l)));
        }
    }
}

