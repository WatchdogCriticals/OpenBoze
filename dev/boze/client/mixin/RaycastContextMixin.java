/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.Shapes
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.boze.client.mixininterfaces.IRaycastContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={ClipContext.class})
public class RaycastContextMixin
implements IRaycastContext {
    @Shadow
    @Final
    @Mutable
    private Vec3 from;
    @Shadow
    @Final
    @Mutable
    private Vec3 to;
    @Shadow
    @Final
    @Mutable
    private ClipContext.Block block;
    @Shadow
    @Final
    @Mutable
    private ClipContext.Fluid fluid;
    @Mutable
    @Shadow
    @Final
    private CollisionContext collisionContext;

    @Override
    public void boze$set(Vec3 vec3, Vec3 vec32, ClipContext.Block block, ClipContext.Fluid fluid, Entity entity) {
        this.from = vec3;
        this.to = vec32;
        this.block = block;
        this.fluid = fluid;
        this.collisionContext = CollisionContext.of((Entity)entity);
    }

    @ModifyReturnValue(method={"getBlockShape"}, at={@At(value="RETURN")})
    private VoxelShape boze$nonNullBlockShape(VoxelShape voxelShape) {
        return voxelShape == null ? Shapes.empty() : voxelShape;
    }
}

