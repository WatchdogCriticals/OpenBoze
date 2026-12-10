/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.AABB
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 */
package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IBox;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={AABB.class})
public class BoxMixin
implements IBox {
    @Shadow
    @Final
    @Mutable
    public double minX;
    @Shadow
    @Final
    @Mutable
    public double minY;
    @Shadow
    @Final
    @Mutable
    public double minZ;
    @Shadow
    @Final
    @Mutable
    public double maxX;
    @Shadow
    @Final
    @Mutable
    public double maxY;
    @Shadow
    @Final
    @Mutable
    public double maxZ;

    @Override
    public void boze$expand(double d) {
        this.minX -= d;
        this.minY -= d;
        this.minZ -= d;
        this.maxX += d;
        this.maxY += d;
        this.maxZ += d;
    }
}

