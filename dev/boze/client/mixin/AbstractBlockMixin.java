/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockBehaviour
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.enums.BlockFluidMode;
import dev.boze.client.utils.BlockHelper2;
import dev.boze.client.utils.state.FloatState3;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={BlockBehaviour.class})
public abstract class AbstractBlockMixin {
    @Shadow
    @Final
    public float friction;

    @Inject(method={"getShadeBrightness"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetAmbientOcclusionLightLevel(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CallbackInfoReturnable callbackInfoReturnable) {
        FloatState3 floatState3 = Bootstrap.d.post(FloatState3.a(new Object[0]));
        if (floatState3.b != -1.0f) {
            callbackInfoReturnable.setReturnValue((Object)Float.valueOf(floatState3.b));
        }
    }

    @Inject(method={"getCollisionShape"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetCollisionShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext, CallbackInfoReturnable callbackInfoReturnable) {
        if (!blockState.getFluidState().isEmpty()) {
            Object[] objectArray = new Object[3];
            objectArray[2] = BlockFluidMode.FLUID;
            objectArray[1] = blockPos;
            objectArray[0] = blockState.getFluidState().createLegacyBlock();
            BlockHelper2 blockHelper2 = Bootstrap.d.post(BlockHelper2.a(objectArray));
            if (blockHelper2.d != null) {
                callbackInfoReturnable.setReturnValue((Object)blockHelper2.d);
            }
        } else {
            Object[] objectArray = new Object[3];
            objectArray[2] = BlockFluidMode.BLOCK;
            objectArray[1] = blockPos;
            objectArray[0] = blockState;
            BlockHelper2 blockHelper2 = Bootstrap.d.post(BlockHelper2.a(objectArray));
            if (blockHelper2.d != null) {
                callbackInfoReturnable.setReturnValue((Object)blockHelper2.d);
            }
        }
    }
}

