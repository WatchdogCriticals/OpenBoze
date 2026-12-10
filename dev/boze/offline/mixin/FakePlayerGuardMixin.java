/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.world.entity.Entity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.offline.mixin;

import com.mojang.authlib.GameProfile;
import dev.boze.client.instances.impl.OtherClientPlayerEntityImpl;
import dev.boze.client.systems.modules.misc.FakePlayer;
import dev.boze.client.utils.PacketHelper8;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={FakePlayer.class})
public class FakePlayerGuardMixin {
    @Shadow
    public OtherClientPlayerEntityImpl E;

    @Inject(method={"k"}, at={@At(value="TAIL")})
    private void boze$spawnOnEnable(Object[] objectArray, CallbackInfo callbackInfo) {
        this.boze$ensureEntity();
    }

    @Inject(method={"l"}, at={@At(value="HEAD")}, cancellable=true)
    private void boze$guardRemove(CallbackInfo callbackInfo) {
        if (this.E == null) {
            this.boze$ensureEntity();
        }
        if (this.E == null) {
            callbackInfo.cancel();
        }
    }

    private void boze$ensureEntity() {
        if (this.E != null) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel clientLevel = minecraft.level;
        if (clientLevel == null || minecraft.player == null) {
            return;
        }
        try {
            int n;
            GameProfile gameProfile = new GameProfile(new UUID(1L, 1L), "FakePlayer");
            PacketHelper8 packetHelper8 = new PacketHelper8(clientLevel, gameProfile);
            while (clientLevel.getEntity(n = ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE)) != null) {
            }
            packetHelper8.setId(n);
            clientLevel.addEntity((Entity)packetHelper8);
            this.E = packetHelper8;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

