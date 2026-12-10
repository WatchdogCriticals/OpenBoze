/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.resources.Identifier
 *  net.minecraft.server.packs.PackResources
 *  net.minecraft.server.packs.resources.ReloadableResourceManager
 *  net.minecraft.server.packs.resources.Resource
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.instances.impl.PackResourcesImpl;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.server.packs.resources.Resource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ReloadableResourceManager.class})
public class ReloadableResourceManagerImplMixin {
    @Inject(method={"getResource"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetResource(Identifier identifier, CallbackInfoReturnable callbackInfoReturnable) {
        if (identifier.getNamespace().equals("boze")) {
            Identifier identifier2 = identifier;
            callbackInfoReturnable.setReturnValue(Optional.of(new Resource((PackResources)new PackResourcesImpl(), () -> Minecraft.class.getClassLoader().getResourceAsStream("assets/boze/" + identifier2.getPath()))));
        }
    }
}

