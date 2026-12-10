/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelPipeline
 *  net.minecraft.network.BandwidthDebugMonitor
 *  net.minecraft.network.ClientboundPacketListener
 *  net.minecraft.network.Connection
 *  net.minecraft.network.PacketListener
 *  net.minecraft.network.ProtocolInfo
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.PacketFlow
 *  net.minecraft.network.protocol.game.ClientboundBundlePacket
 *  net.minecraft.network.protocol.handshake.ClientIntent
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent132;
import dev.boze.client.gui.components.ClientComponent133;
import dev.boze.client.utils.data.SingletonHolder6;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.YC2wNbState;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.proxy.Socks5ProxyHandler;
import java.net.InetSocketAddress;
import java.util.Iterator;
import net.minecraft.network.BandwidthDebugMonitor;
import net.minecraft.network.ClientboundPacketListener;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.ProtocolInfo;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.handshake.ClientIntent;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Connection.class})
public abstract class ClientConnectionMixin {
    private static final long a = 1946903205814L;

    @Inject(method={"initiateServerboundConnection(Ljava/lang/String;ILnet/minecraft/network/ProtocolInfo;Lnet/minecraft/network/ProtocolInfo;Lnet/minecraft/network/ClientboundPacketListener;Lnet/minecraft/network/protocol/handshake/ClientIntent;)V"}, at={@At(value="HEAD")})
    private void onConnect(String string, int n, ProtocolInfo protocolInfo, ProtocolInfo protocolInfo2, ClientboundPacketListener clientboundPacketListener, ClientIntent clientIntent, CallbackInfo callbackInfo) {
        Bootstrap.d.post(SingletonHolder6.a(new Object[0]));
    }

    @Inject(method={"send(Lnet/minecraft/network/protocol/Packet;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSendPacketHead(Packet packet, CallbackInfo callbackInfo) {
        long l = a ^ 0x24236DB08D6CL;
        long l2 = l ^ 0x43D0F51E630EL;
        ModuleState11 moduleState11 = Bootstrap.d.post(new ModuleState11(packet, l2));
        
        if (moduleState11.a(new Object[0])) {
            callbackInfo.cancel();
        }
    
    }

    @Inject(method={"send(Lnet/minecraft/network/protocol/Packet;)V"}, at={@At(value="TAIL")}, cancellable=true)
    private void onSendPacketTail(Packet packet, CallbackInfo callbackInfo) {
        long l = a ^ 0x47C2AB8786C3L;
        long l2 = l ^ 0x1541DDC7F027L;
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        YC2wNbState yC2wNbState = Bootstrap.d.post(new YC2wNbState(packet, n, (short)n2, (short)n3));
        
        if (yC2wNbState.a(new Object[0])) {
            callbackInfo.cancel();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"configureSerialization"}, at={@At(value="RETURN")})
    private static void onAddHandlers(ChannelPipeline channelPipeline, PacketFlow packetFlow, boolean bl, @Nullable BandwidthDebugMonitor bandwidthDebugMonitor, CallbackInfo callbackInfo) {
        String string;
        String string2;
        InetSocketAddress inetSocketAddress;
        Socks5ProxyHandler socks5ProxyHandler;
        Socks5ProxyHandler socks5ProxyHandler2;
        ChannelHandler[] channelHandlerArray;
        ChannelPipeline channelPipeline2;
        InetSocketAddress inetSocketAddress2;
        ClientComponent133 clientComponent133;
        long l;
        block26: {
            block25: {
                long l2;
                block24: {
                    l = a ^ 0x18A7BFC20CAAL;
                    l2 = l ^ 0x3EEDF3726CADL;
                    
                    if (packetFlow != PacketFlow.CLIENTBOUND) return;
                
                    {
                        if (!bl) break block24;
                        return;
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                clientComponent133 = ((ClientComponent132)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)6801003014666094221L, (long)l))).a(objectArray);
                
                if (clientComponent133 == null) return;
            
                {
                    if (clientComponent133.a == null) return;
                    if (clientComponent133.a.isBlank()) return;
                }
                if (clientComponent133.b <= 0) {
                    return;
                }
                inetSocketAddress2 = new InetSocketAddress(clientComponent133.a, clientComponent133.b);
                
                if (clientComponent133.d == null) break block25;
            
                {
                    if (!clientComponent133.d.isBlank()) break block26;
                }
            }
            channelPipeline.addFirst(new ChannelHandler[]{new Socks5ProxyHandler(inetSocketAddress2)});
            return;
        }
        
        Socks5ProxyHandler socks5ProxyHandler3;
        channelPipeline2 = channelPipeline;
        ChannelHandler[] channelHandlerArray2 = new ChannelHandler[1];
        ChannelHandler[] channelHandlerArray3 = channelHandlerArray2;
        channelHandlerArray = channelHandlerArray2;
        int n = 0;
        socks5ProxyHandler2 = socks5ProxyHandler3;
        socks5ProxyHandler = socks5ProxyHandler3;
        inetSocketAddress = inetSocketAddress2;
        string2 = clientComponent133.d;
        string = clientComponent133.e == null ? "" : clientComponent133.e;
    
        socks5ProxyHandler2(inetSocketAddress, string2, string);
        channelHandlerArray3[n] = socks5ProxyHandler;
        channelPipeline2.addFirst(channelHandlerArray);
    }

    @Inject(method={"genericsFtw"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onHandlePacket(Packet packet, PacketListener packetListener, CallbackInfo callbackInfo) {
        long l = a ^ 0xE5494445AF9L;
        if (packet instanceof ClientboundBundlePacket) {
            ClientboundBundlePacket clientboundBundlePacket = (ClientboundBundlePacket)packet;
            Iterator iterator = ZkmStringPool.a("\u00fd", (Object)clientboundBundlePacket, (long)650354483009278754L, (long)l).iterator();
            while (true) {
                block8: {
                    
                    while (iterator.hasNext()) {
                        if (!Bootstrap.d.post(new ModuleState10((Packet)iterator.next())).a(new Object[0])) continue;
                        break block8;
                    }
                    break;
                
                }
                iterator.remove();
            }
            return;
        }
        ModuleState10 moduleState10 = Bootstrap.d.post(new ModuleState10(packet));
        
        if (moduleState10.a(new Object[0])) {
            callbackInfo.cancel();
        }
    
    }
}

