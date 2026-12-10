/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.offline.mixin;

import dev.boze.client.utils.IRCCryptoHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={IRCCryptoHelper.class})
public class IrcOffMixin {
    @Inject(method={"d()V"}, at={@At(value="HEAD")}, cancellable=true)
    private void boze$noIrc(CallbackInfo callbackInfo) {
        callbackInfo.cancel();
    }
}

