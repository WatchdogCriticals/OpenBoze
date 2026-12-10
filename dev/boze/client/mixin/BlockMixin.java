/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.AbstractBlockMixin;
import dev.boze.client.systems.modules.movement.IceSpeed;
import dev.boze.client.systems.modules.render.XRay;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Block.class})
public abstract class BlockMixin
extends AbstractBlockMixin {
    private static final long a = 48771912984699L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getFriction"}, at={@At(value="RETURN")}, cancellable=true)
    public void onGetSlipperiness(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x7DD6679CA6A8L;
        Block block = (Block)this;
        
        if (ZkmStringPool.a("\u00fd", (Object)IceSpeed.x, (Object)new Object[0], (long)-4013634531268697647L, (long)l) == false) return;
    
        if (block != Blocks.ICE && block != Blocks.BLUE_ICE && block != Blocks.FROSTED_ICE) {
            if (block != Blocks.PACKED_ICE) return;
        }
        callbackInfoReturnable.setReturnValue((Object)Float.valueOf(this.friction * IceSpeed.x.y.a(new Object[0]).floatValue()));
    }

    @ModifyReturnValue(method={"shouldRenderFace"}, at={@At(value="RETURN")})
    private static boolean onShouldDrawSide(boolean bl, BlockState blockState, BlockState blockState2, Direction direction) {
        long l = a ^ 0x32A8F70E355BL;
        long l2 = l ^ 0x167FD75BF25CL;
        
        if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)6611279675114025506L, (long)l) != false) {
            Object[] objectArray = new Object[5];
            objectArray[4] = bl;
            objectArray[3] = l2;
            objectArray[2] = direction;
            objectArray[1] = blockState2;
            objectArray[0] = blockState;
            return (boolean)ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)objectArray, (long)6612151383357392451L, (long)l);
        }
    
        return bl;
    }
}

