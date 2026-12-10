/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.server.DownloadedPackSource
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.systems.modules.misc.ClientSpoof;
import net.minecraft.client.resources.server.DownloadedPackSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={DownloadedPackSource.class})
public abstract class ServerResourcePackLoaderMixin {
    @Inject(method={"onReloadSuccess"}, at={@At(value="TAIL")})
    private void removeInactivePacksTail(CallbackInfo callbackInfo) {
        ClientSpoof.x.B = false;
    }
}

