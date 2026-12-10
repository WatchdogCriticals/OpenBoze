/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  net.minecraft.world.entity.Mob
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.movement.RidingTweaks;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={Mob.class})
public abstract class MobEntityMixin {
    private static final long a = 20081638435034L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @ModifyReturnValue(method={"isSaddled"}, at={@At(value="RETURN")})
    public boolean hasSaddleEquipped$RETURN(boolean bl) {
        long l = a ^ 0x3D33E32F2652L;
        long l2 = l ^ 0x5B2169E2B76BL;
        
        if (bl) return true;
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)RidingTweaks.x, (Object)objectArray, (long)-3900598465754241271L, (long)l) == false) return false;
        return true;
    }
}

