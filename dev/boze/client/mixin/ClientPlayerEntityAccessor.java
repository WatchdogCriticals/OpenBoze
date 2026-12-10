/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package dev.boze.client.mixin;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={LocalPlayer.class})
public interface ClientPlayerEntityAccessor {
    @Accessor(value="autoJumpEnabled")
    public void setAutoJumpEnabled(boolean var1);

    @Accessor(value="lastHorizontalCollision")
    public boolean getLastHorizontalCollision();

    @Accessor(value="lastOnGround")
    public void setLastOnGround(boolean var1);

    @Accessor(value="lastOnGround")
    public boolean getLastOnGround();

    @Accessor(value="xLast")
    public void setLastXClient(double var1);

    @Accessor(value="xLast")
    public double getLastXClient();

    @Accessor(value="yLast")
    public void setLastYClient(double var1);

    @Accessor(value="yLast")
    public double getLastYClient();

    @Accessor(value="zLast")
    public void setLastZClient(double var1);

    @Accessor(value="zLast")
    public double getLastZClient();

    @Accessor(value="yRotLast")
    public void setLastYawClient(float var1);

    @Accessor(value="yRotLast")
    public float getLastYawClient();

    @Accessor(value="xRotLast")
    public void setLastPitchClient(float var1);

    @Accessor(value="xRotLast")
    public float getLastPitchClient();

    @Accessor(value="positionReminder")
    public void setTicksSinceLastPositionPacketSent(int var1);

    @Accessor(value="positionReminder")
    public int getTicksSinceLastPositionPacketSent();

    @Accessor(value="wasSprinting")
    public boolean getLastSprinting();

    @Accessor(value="wasSprinting")
    public void setLastSprinting(boolean var1);
}

