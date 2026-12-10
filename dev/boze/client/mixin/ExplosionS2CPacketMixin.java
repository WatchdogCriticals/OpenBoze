/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ClientboundExplodePacket
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 */
package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IExplosionS2CPacket;
import java.util.Optional;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={ClientboundExplodePacket.class})
public abstract class ExplosionS2CPacketMixin
implements IExplosionS2CPacket {
    @Shadow
    @Final
    @Mutable
    private Optional playerKnockback;

    @Override
    public void boze$setVelocity(Vec3 vec3) {
        if (this.playerKnockback.isPresent()) {
            this.playerKnockback = Optional.of(vec3);
        }
    }
}

