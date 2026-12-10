/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.client.Minecraft
 *  net.minecraft.server.packs.DownloadQueue
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.legit.AntiTrack;
import java.nio.file.Path;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.DownloadQueue;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={DownloadQueue.class})
public abstract class MixinDownloader {
    @Shadow
    @Final
    private Path cacheDir;
    private static final long a = 40004128922979L;

    @ModifyExpressionValue(method={"lambda$runDownload$0"}, at={@At(value="INVOKE", target="Ljava/nio/file/Path;resolve(Ljava/lang/String;)Ljava/nio/file/Path;")})
    private Path method_55485$HEAD(Path path, @Local(argsOnly=true) UUID uUID) {
        block5: {
            long l = a ^ 0x3EA8B4058365L;
            try {
                if (ZkmStringPool.a("\u00fd", (Object)AntiTrack.x, (Object)new Object[0], (long)6384415352319471876L, (long)l) == false || Minecraft.getInstance().isLocalServer()) break block5;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)6430946724965173640L, (long)l);
            }
            UUID uUID2 = Minecraft.getInstance().getUser().getProfileId();
            try {
                if (uUID2 == null) {
                    throw new RuntimeException("Intentional crash - AntiTrack failed to patch");
                }
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)6430946724965173640L, (long)l);
            }
            return this.cacheDir.resolve(uUID2.toString()).resolve(uUID.toString());
        }
        return path;
    }
}

