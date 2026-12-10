/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.gui.components.ClientComponent116;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={BlockBehaviour.BlockStateBase.class})
public class AbstractBlockStateMixin {
    private static final long a = 100331653556890L;

    @Inject(method={"useWithoutItem"}, at={@At(value="HEAD")})
    public void onUse(Level level, Player player, BlockHitResult blockHitResult, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x378E3D06A027L;
        long l2 = l ^ 0x11EB3B58F5F7L;
        AbstractBlockStateMixin abstractBlockStateMixin = this;
        if (abstractBlockStateMixin instanceof BlockState) {
            BlockState blockState = (BlockState)abstractBlockStateMixin;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = blockState;
            ClientComponent116.a(objectArray);
        }
    }
}

