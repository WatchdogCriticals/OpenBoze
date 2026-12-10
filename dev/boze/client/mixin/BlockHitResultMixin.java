/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 */
package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IBlockHitResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={BlockHitResult.class})
public class BlockHitResultMixin
implements IBlockHitResult {
    @Unique
    private Vec3 crystal = null;

    @Override
    public void boze$setAttack(Vec3 vec3) {
        this.crystal = vec3;
    }

    @Override
    public Vec3 boze$getAttack() {
        return this.crystal;
    }
}

