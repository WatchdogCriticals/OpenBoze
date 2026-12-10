/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.AABB
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.combat.Hitboxes;
import java.lang.invoke.CallSite;
import net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={EntityHitboxDebugRenderer.class})
public class EntityHitboxDebugRendererMixin {
    private static final long a = 5610624043554L;

    @WrapOperation(method={"showHitboxes"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;getBoundingBox()Lnet/minecraft/world/phys/AABB;")})
    private AABB onGetBoundingBox(Entity entity, Operation operation) {
        long l = a ^ 0x53A1719A7482L;
        long l2 = l ^ 0x17B45B9FAB26L;
        AABB aABB = (AABB)operation.call(new Object[]{entity});
        Object[] objectArray = new Object[2];
        objectArray[1] = entity;
        objectArray[0] = l2;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)Hitboxes.x, (Object)objectArray, (long)-5048012102031408038L, (long)l);
        if (callSite != 0.0) {
            aABB = aABB.inflate((double)callSite);
        }
        return aABB;
    }
}

