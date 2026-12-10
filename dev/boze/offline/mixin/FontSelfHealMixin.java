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

import dev.boze.client.gui.components.TextComponent2;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={TextComponent2.class})
public class FontSelfHealMixin {
    @Inject(method={"<init>(SILjava/io/File;I)V"}, at={@At(value="HEAD")})
    private static void boze$ensureFont(short s, int n, File file, int n2, CallbackInfo callbackInfo) {
        if (file == null) {
            return;
        }
        try {
            if (file.exists() && file.length() > 0L) {
                return;
            }
            InputStream inputStream = FontSelfHealMixin.class.getResourceAsStream("/assets/boze/fonts/lexend.ttf");
            try {
                if (inputStream == null) {
                    return;
                }
                File file2 = file.getParentFile();
                if (file2 != null) {
                    file2.mkdirs();
                }
                try (FileOutputStream fileOutputStream = new FileOutputStream(file);){
                    ((OutputStream)fileOutputStream).write(inputStream.readAllBytes());
                }
                System.out.println("[boze-offline] restored font from jar -> " + String.valueOf(file));
            }
            catch (Throwable throwable) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    }
                    catch (Throwable throwable2) {
                        throwable.addSuppressed(throwable2);
                    }
                }
                throw throwable;
            }
            inputStream.close();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

