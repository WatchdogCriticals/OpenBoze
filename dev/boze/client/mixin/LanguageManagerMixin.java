/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.language.LanguageManager
 *  net.minecraft.server.packs.resources.ResourceManager
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.settings.ItemListOption;
import dev.boze.client.settings.OptionBaseSubclass5;
import net.minecraft.client.resources.language.LanguageManager;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={LanguageManager.class})
public class LanguageManagerMixin {
    @Inject(method={"onResourceManagerReload"}, at={@At(value="TAIL")})
    private void onResourceManagerReload(ResourceManager resourceManager, CallbackInfo callbackInfo) {
        OptionBaseSubclass5.h(new Object[0]);
        ItemListOption.h(new Object[0]);
    }
}

