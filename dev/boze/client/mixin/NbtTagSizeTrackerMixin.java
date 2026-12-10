/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NbtAccounter
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import net.minecraft.nbt.NbtAccounter;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={NbtAccounter.class})
public class NbtTagSizeTrackerMixin {
    @Shadow
    private int depth;
    @Shadow
    @Final
    private int maxDepth;

    @Inject(method={"pushDepth"}, at={@At(value="HEAD")})
    private void pushStack(CallbackInfo callbackInfo) {
        if (this.depth >= this.maxDepth) {
            Bootstrap.a.error("NBT Tag Size Tracker Overflow", (Throwable)new Exception("NBT Tag Size Tracker Overflow"));
        }
    }
}

