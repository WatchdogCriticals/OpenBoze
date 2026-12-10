/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.LevelLoadingScreen
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundLoginPacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;

public class ClientComponent135
implements MinecraftAccessor {
    public ServerData a;
    public int b;
    private final LongState16 c;
    private final LongState16 d;
    private static final long f = 123882042825885L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent135() {
        block5: {
            long l = f ^ 0x79B3C49BA901L;
            this.b = -1;
            this.c = new LongState16();
            CallSite callSite = ZkmStringPool.a("r", (long)-5701545283958209368L, (long)l);
            
            this.d = new LongState16();
            if (callSite != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-5647720562059679209L, (long)l) == false ? 1 : 0) != 0, (long)-5674261015892937791L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState10 moduleState10) {
        Packet packet;
        long l;
        block12: {
            Packet packet2;
            l = f ^ 0x7DFC08EF8D1L;
            CallSite callSite = ZkmStringPool.a("r", (long)-2220146344095689352L, (long)l);
            
            packet2 = moduleState10.c;
        
            {
                if (!(packet2 instanceof ClientboundLoginPacket)) break block12;
            }
            this.d.a(new Object[0]);
            this.b = -1;
            return;
        }
        Packet packet3 = moduleState10.c;
        
        packet = packet3;
    
        {
            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
        }
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet3;
        this.b = Math.max(this.b, (int)ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-2198720874873523792L, (long)l));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder singletonHolder) {
        ServerData serverData;
        block7: {
            Minecraft minecraft;
            block5: {
                block6: {
                    long l = f ^ 0x2BC58E96B0F6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6262439226771301025L, (long)l);
                    
                    ClientComponent135 clientComponent135 = this;
                    minecraft = ClientComponent135.l;
                    if (callSite == null) break block5;
                
                    {
                        if (!minecraft.isLocalServer()) break block6;
                    }
                    serverData = null;
                    break block7;
                }
                minecraft = l;
            }
            serverData = minecraft.getCurrentServer();
        }
        clientComponent135.a = serverData;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 playerHelper2) {
        block13: {
            boolean bl;
            boolean bl2;
            long l = f ^ 0x3B5B947D38ABL;
            long l2 = l ^ 0x54208ECA7253L;
            CallSite callSite = ZkmStringPool.a("r", (long)2398809113501406466L, (long)l);
            
            bl2 = ClientComponent135.l.gui.screen() instanceof LevelLoadingScreen;
        
            {
                if (!bl2) break block13;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = 1000.0;
            objectArray[0] = l2;
            
            
            if (!this.c.a(objectArray)) return;
        
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = 20000.0;
            objectArray2[0] = l2;
            bl = this.d.a(objectArray2);
        
            
            if (bl) return;
            ClientComponent135.l.gui.setScreen(null);
            return;
        
        }
        this.c.a(new Object[0]);
    }

    static {
        long l = f ^ 0x5184861B228BL;
        if (ZkmStringPool.a("r", (long)4281272822646345506L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)new Module[4], (long)4463585166631151901L, (long)l);
        }
    }
}

