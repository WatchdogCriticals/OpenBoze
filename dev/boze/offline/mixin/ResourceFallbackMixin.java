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
package dev.boze.offline.mixin;

import dev.boze.client.instances.impl.PackResourcesImpl;
import dev.boze.offline.FontFallback;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;
import javax.imageio.ImageIO;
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
public class ResourceFallbackMixin {
    @Inject(method={"getResource"}, at={@At(value="HEAD")}, cancellable=true)
    private void boze$fallback(Identifier identifier, CallbackInfoReturnable<Optional<Resource>> callbackInfoReturnable) {
        Object object;
        if (identifier == null || !"boze".equals(identifier.getNamespace())) {
            return;
        }
        String string = identifier.getPath();
        try {
            object = Minecraft.class.getClassLoader();
            InputStream inputStream = ((ClassLoader)object).getResourceAsStream("assets/boze/" + string);
            if (inputStream != null) {
                inputStream.close();
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        System.out.println("[boze-offline] substituting missing asset: assets/boze/" + string);
        Object object2 = object = (Object)ResourceFallbackMixin.substitute(string);
        callbackInfoReturnable.setReturnValue(Optional.of(new Resource((PackResources)new PackResourcesImpl(), () -> ResourceFallbackMixin.lambda$boze$fallback$0((byte[])object2))));
    }

    private static byte[] substitute(String string) {
        String string2 = string.toLowerCase();
        if (string2.endsWith(".ttf") || string2.endsWith(".otf")) {
            return FontFallback.TTF;
        }
        if (string2.endsWith(".vert") || string2.endsWith(".frag") || string2.endsWith(".glsl") || string2.contains("/shaders/")) {
            return ("// boze-offline placeholder for " + string + "\n").getBytes();
        }
        return ResourceFallbackMixin.onePixelPng();
    }

    private static byte[] onePixelPng() {
        try {
            BufferedImage bufferedImage = new BufferedImage(1, 1, 2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ImageIO.write((RenderedImage)bufferedImage, "png", byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable) {
            return new byte[0];
        }
    }

    private static /* synthetic */ InputStream lambda$boze$fallback$0(byte[] byArray) throws IOException {
        return new ByteArrayInputStream(byArray);
    }
}

