/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.resources.DefaultPlayerSkin
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.PlayerEntityMixin;
import dev.boze.client.systems.modules.client.Media;
import java.util.Locale;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={AbstractClientPlayer.class})
public abstract class AbstractClientPlayerEntityMixin
extends PlayerEntityMixin {
    private static final long a = 24232711467184L;

    @Shadow
    @Nullable
    public abstract PlayerInfo getPlayerInfo();

    @Shadow
    public abstract void tick();

    @Shadow
    public abstract void addWalkedDistance(float var1);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getSkin"}, at={@At(value="HEAD")}, cancellable=true)
    public void onGetSkinTextures(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x4E189D42A551L;
        
        if (this.getPlayerInfo() == null) return;
    
        {
            if (ZkmStringPool.a("\u00fd", (Object)Media.x, (Object)new Object[0], (long)1404768181146761955L, (long)l) == false) return;
            if (Media.x.z.a() == false) return;
        }
        if (!Media.x.A.a(new Object[0]).containsKey(this.getPlayerInfo().getProfile().name().toLowerCase(Locale.ROOT))) return;
        callbackInfoReturnable.setReturnValue((Object)DefaultPlayerSkin.getDefaultSkin());
    }
}

