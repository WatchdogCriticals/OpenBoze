/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.caffeinemc.mods.sodium.client.model.light.data.LightDataAccess
 *  net.minecraft.client.renderer.block.BlockAndTintGetter
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 */
package dev.boze.client.mixin.sodium;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.FullBright;
import dev.boze.client.systems.modules.render.XRay;
import java.util.HashMap;
import java.util.Map;
import net.caffeinemc.mods.sodium.client.model.light.data.LightDataAccess;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value={LightDataAccess.class}, remap=false)
public class LightDataAccessMixin {
    @Unique
    private static final int FULL_BRIGHT;
    @Shadow
    public BlockAndTintGetter level;
    @Shadow
    @Final
    private BlockPos.MutableBlockPos pos;
    private static final long a;
    private static final Map d;

    @ModifyVariable(method={"compute"}, at=@At(value="TAIL"), name={"bl"})
    private int compute_modifyAO(int n) {
        long l = a ^ 0x543E3716865L;
        long l2 = l ^ 0x15354C8ED75AL;
        if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)66865762438883696L, (long)l) != false) {
            BlockState blockState = this.level.getBlockState((BlockPos)this.pos);
            
            Object[] objectArray = new Object[2];
            objectArray[1] = blockState.getBlock();
            objectArray[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)objectArray, (long)163987547121987086L, (long)l) != false) {
                return 0xF000F0;
            }
        
        }
        return n;
    }

    @ModifyVariable(method={"compute"}, at=@At(value="STORE"), name={"sl"})
    private int compute_assignSL(int n) {
        return Math.max(FullBright.C, n);
    }

    @ModifyVariable(method={"compute"}, at=@At(value="STORE"), name={"bl"})
    private int compute_assignBL(int n) {
        return Math.max(FullBright.C, n);
    }

    static {
        a = 121393707707927L;
        d = new HashMap(13);
    }
}

