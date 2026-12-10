/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.ClientRecipeBook
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.client.multiplayer.chat.ChatAbilities
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.stats.StatsCounter
 *  net.minecraft.world.entity.player.Input
 *  net.minecraft.world.level.block.state.BlockState
 */
package dev.boze.client.utils;

import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.chat.ChatAbilities;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.stats.StatsCounter;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.level.block.state.BlockState;

public class EntityHelper17
extends LocalPlayer {
    public EntityHelper17(Minecraft minecraft, ClientLevel clientLevel, ClientPacketListener clientPacketListener, StatsCounter statsCounter, ClientRecipeBook clientRecipeBook, Input input, boolean bl, ChatAbilities chatAbilities) {
        super(minecraft, clientLevel, clientPacketListener, statsCounter, clientRecipeBook, input, bl, chatAbilities);
    }

    public float getHealth() {
        return this.getMaxHealth();
    }

    public void aiStep() {
        this.fallDistance = 0.0;
        super.aiStep();
    }

    public void checkFallDamage(double d, boolean bl, BlockState blockState, BlockPos blockPos) {
    }

    public boolean isControlledCamera() {
        return true;
    }

    public void playSound(SoundEvent soundEvent, float f, float f2) {
    }
}

