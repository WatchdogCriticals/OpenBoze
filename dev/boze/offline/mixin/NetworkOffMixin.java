/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.offline.mixin;

import dev.boze.client.utils.GETFileHelper;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={GETFileHelper.class})
public class NetworkOffMixin {
    @Inject(method={"e()V"}, at={@At(value="HEAD")}, cancellable=true)
    private static void boze$offDiscordLinked(CallbackInfo callbackInfo) {
        callbackInfo.cancel();
    }

    @Inject(method={"f([Ljava/lang/Object;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private static void boze$offUploadHelper(Object[] objectArray, CallbackInfo callbackInfo) {
        callbackInfo.cancel();
    }

    @Inject(method={"a([Ljava/lang/Object;)Ljava/lang/String;"}, at={@At(value="HEAD")}, cancellable=true)
    private static void boze$offUpload(Object[] objectArray, CallbackInfoReturnable<String> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue(null);
    }

    @Inject(method={"b([Ljava/lang/Object;)Lnet/minecraft/nbt/CompoundTag;"}, at={@At(value="HEAD")}, cancellable=true)
    private static void boze$offDownload(Object[] objectArray, CallbackInfoReturnable<CompoundTag> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue(null);
    }

    @Inject(method={"a([Ljava/lang/Object;)[Ljava/lang/String;"}, at={@At(value="HEAD")}, cancellable=true)
    private static void boze$offList(Object[] objectArray, CallbackInfoReturnable<String[]> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue((Object)new String[0]);
    }
}

