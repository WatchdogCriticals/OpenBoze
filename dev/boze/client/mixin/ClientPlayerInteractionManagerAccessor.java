/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.MultiPlayerGameMode
 *  net.minecraft.core.BlockPos
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package dev.boze.client.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={MultiPlayerGameMode.class})
public interface ClientPlayerInteractionManagerAccessor {
    @Accessor
    public float getDestroyProgress();

    @Accessor
    public void setDestroyProgress(float var1);

    @Accessor
    public boolean isIsDestroying();

    @Accessor
    public void setIsDestroying(boolean var1);

    @Accessor
    public int getCarriedIndex();

    @Accessor
    public void setCarriedIndex(int var1);

    @Invoker
    public void callEnsureHasSentCarriedItem();

    @Accessor
    public BlockPos getDestroyBlockPos();
}

