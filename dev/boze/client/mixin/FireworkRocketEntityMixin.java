/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.projectile.FireworkRocketEntity
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.state.ModuleState15;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={FireworkRocketEntity.class})
public class FireworkRocketEntityMixin {
    private static final long a = 100194504806593L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapOperation(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;getLookAngle()Lnet/minecraft/world/phys/Vec3;")})
    private Vec3 tick$getRotationVector(LivingEntity livingEntity, Operation operation) {
        long l;
        block11: {
            long l2 = l = a ^ 0x48CC303572CL;
            long l3 = l2 ^ 0x793EB8881647L;
            long l4 = l2 ^ 0x684ED065FE0BL;
            
            if (livingEntity != Minecraft.getInstance().player) return (Vec3)operation.call(new Object[]{livingEntity});
        
            {
                if (!ClientComponent34.a.a(new Object[0])) break block11;
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                if (ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)objectArray, (long)4821426055757581826L, (long)l) != false) break block11;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            return livingEntity.calculateViewVector(livingEntity.getXRot(), ClientComponent34.a.a(objectArray));
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = Float.valueOf(livingEntity.getXRot());
        objectArray[0] = Float.valueOf(livingEntity.getYRot());
        ModuleState15 moduleState15 = ModuleState15.a(objectArray);
        
        Bootstrap.d.post(moduleState15);
        if (!moduleState15.a(new Object[0])) return (Vec3)operation.call(new Object[]{livingEntity});
        return livingEntity.calculateViewVector(moduleState15.e, moduleState15.d);
    
    }
}

