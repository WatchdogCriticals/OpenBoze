/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl
 *  net.minecraft.client.resources.server.DownloadedPackSource
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.misc.ClientSpoof;
import dev.boze.client.systems.modules.misc.FastUse;
import java.net.URL;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.resources.server.DownloadedPackSource;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ClientCommonPacketListenerImpl.class})
public class ClientCommonNetworkHandlerMixin {
    private static final long a = 122625057063685L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"send"}, at={@At(value="HEAD")}, cancellable=true)
    public void onSendPacket(Packet packet, CallbackInfo callbackInfo) {
        long l = a ^ 0x48094814D3BBL;
        
        if (!(packet instanceof ServerboundMovePlayerPacket)) return;
    
        {
            if (!FastUse.y) return;
            if (ZkmStringPool.a("\u00fd", (Object)FastUse.x, (Object)new Object[0], (long)6206455800526766012L, (long)l) == false) return;
        }
        if (ZkmStringPool.a("\u00fd", (Object)FastUse.x, (long)6118446448652883676L, (long)l) == false) return;
        if (FastUse.x.A.a() == false) return;
        callbackInfo.cancel();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"handleResourcePackPush"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/resources/server/DownloadedPackSource;pushPack(Ljava/util/UUID;Ljava/net/URL;Ljava/lang/String;)V")})
    private void onResourcePackSend$addResourcePack(DownloadedPackSource downloadedPackSource, UUID uUID, URL uRL, String string, Operation operation) {
        block5: {
            long l = a ^ 0x4BA0F7C7E97L;
            
            if (ZkmStringPool.a("\u00fd", (Object)ClientSpoof.x, (Object)new Object[0], (long)-356472554784304496L, (long)l) == false) break block5;
        
            if (!ClientSpoof.x.A.a().booleanValue()) break block5;
            return;
        }
        operation.call(new Object[]{downloadedPackSource, uUID, uRL, string});
    }
}

