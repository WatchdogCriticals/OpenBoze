/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.LevelLoadingScreen
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.common.ServerboundKeepAlivePacket
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.PingFullMode;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PacketHelper7;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PingSpoof
extends Module {
    public static final PingSpoof x;
    private final ModeOption y;
    private final ValueSetting2 z;
    private final ConcurrentHashMap A;
    private final ConcurrentLinkedQueue B;
    private final ConcurrentLinkedQueue C;
    private final AtomicBoolean D;
    private final AtomicBoolean E;
    private static final long F;
    private static final Map I;

    public PingSpoof() {
        long l = F ^ 0x6B95CC023F50L;
        long l2 = l ^ 0x37080F6C9CD9L;
        super("PingSpoof", "Spoof your server ping (latency)", HudGraphMode.Misc, l2);
        this.y = new ModeOption("Mode", PingFullMode.Ping, "Mode for PingSpoof\n - Ping: Only delay KeepAlive C2S packets\n - Full: Continuously delay all S2C and C2S packets by Delay ms\n");
        this.z = new ValueSetting2("Delay", 200, 1, 2000, 1, "Delay in ms");
        this.A = new ConcurrentHashMap();
        this.B = new ConcurrentLinkedQueue();
        this.C = new ConcurrentLinkedQueue();
        this.D = new AtomicBoolean(false);
        this.E = new AtomicBoolean(false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        PingSpoof pingSpoof;
        long l = (Long)objectArray[0];
        CallSite callSite = ZkmStringPool.a("r", (long)-4902002927470577193L, (long)l);
        
        pingSpoof = this;
        if (callSite == null) return pingSpoof.B.size() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mO.b>" + this.C.size() + "\u2193";
    
        {
            if (pingSpoof.y.a() != PingFullMode.Full) return "";
        }
        pingSpoof = this;
        return pingSpoof.B.size() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mO.b>" + this.C.size() + "\u2193";
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block22: {
            block21: {
                block20: {
                    l = (Long)objectArray[0];
                    long l2 = (l = F ^ l) ^ 0x767B62FC5613L;
                    callSite = ZkmStringPool.a("r", (long)-7117140217256943851L, (long)l);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    n = ClientComponent80.a(objectArray2);
                    if (callSite == null) break block20;
                
                    {
                        if (n == 0) return 0 != 0;
                    }
                    n = PingSpoof.l.gui.screen() instanceof LevelLoadingScreen;
                }
                
                if (callSite == null) break block21;
            
                {
                    if (n != 0) return 0 != 0;
                }
                n = PingSpoof.l.player.isAlive();
            }
            
            if (callSite == null) break block22;
        
            {
                if (n == 0) return 0 != 0;
            }
            n = PingSpoof.l.player.tickCount;
        }
        
        if (callSite == null) return n != 0;
    
        {
            if (n <= 20) return 0 != 0;
        }
        return 1 != 0;
    }

    @Override
    public void l() {
        long l = F ^ 0x5FDBB4A563C5L;
        long l2 = l ^ 0x79C02D7AA2DAL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)437362467270371270L, (long)l);
        this.A.clear();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(Object[] objectArray) {
        ClientPacketListener clientPacketListener;
        CallSite callSite;
        long l;
        block26: {
            block25: {
                boolean bl;
                block24: {
                    l = (Long)objectArray[0];
                    l = F ^ l;
                    callSite = ZkmStringPool.a("r", (long)-4166152345766493183L, (long)l);
                    bl = this.B.isEmpty();
                    if (callSite == null) break block24;
                    {
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)-4224307740653374990L, (long)l);
                        }
                    }
                    
                    if (!bl) break block25;
                    bl = this.C.isEmpty();
                
                }
                if (bl) {
                    return;
                }
            }
            clientPacketListener = PingSpoof.l.getConnection();
            if (callSite == null) return;
            {
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)-4224307740653374990L, (long)l);
                }
            }
            
            if (clientPacketListener != null) break block26;
            this.B.clear();
            this.C.clear();
            return;
        
        }
        this.E.set(true);
        try {
            PacketHelper7 packetHelper7;
            block15: while ((packetHelper7 = (PacketHelper7)this.B.poll()) != null) {
                
                clientPacketListener.send((Packet)ZkmStringPool.a("\u00fd", (Object)packetHelper7, (long)-4089766116839782849L, (long)l));
                do {
                    CallSite callSite2 = callSite;
                    if (l > 0L) {
                        if (callSite2 == null) return;
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block15;
                } while (l < 0L);
                break;
            
            }
            block17: while ((packetHelper7 = (PacketHelper7)this.C.poll()) != null) {
                CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)packetHelper7, (long)-4089766116839782849L, (long)l);
                
                ZkmStringPool.a("\u00fd", (Object)callSite3, (Object)clientPacketListener, (long)-4069742494568112601L, (long)l);
                do {
                    CallSite callSite4 = callSite;
                    if (l > 0L) {
                        if (callSite4 == null) return;
                        callSite4 = callSite;
                    }
                    if (callSite4 != null) continue block17;
                } while (l <= 0L);
                return;
            
            }
        }
        finally {
            this.E.set(false);
        }
    }

    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        long l3 = F ^ 0x7D3E1541F903L;
        
        if (this.y.a() != PingFullMode.Ping) {
            return;
        }
    
        
        if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
            return;
        }
    
        this.A.forEach((l, l2) -> {
            block6: {
                block5: {
                    long l3 = F ^ 0x70881ACB3ED3L;
                    CallSite callSite = ZkmStringPool.a("r", (long)6604431318399588744L, (long)l3);
                    
                    if (callSite == null) break block5;
                
                    {
                        if (System.currentTimeMillis() - l2 < (long)this.z.a(new Object[0]).intValue()) break block6;
                    }
                    PingSpoof.l.player.connection.send((Packet)new ServerboundKeepAlivePacket(l.longValue()));
                }
                this.A.remove(l);
            }
        });
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        PacketHelper7 packetHelper7;
        CallSite callSite;
        long l;
        long l2;
        long l3;
        block16: {
            long l4 = l3 = F ^ 0x5C6F282579BEL;
            l2 = l4 ^ 0x7A74B1FAB8A1L;
            long l5 = l4 ^ 0x2B78B97ED7E3L;
            l = l4 ^ 0x76594A57E3B5L;
            CallSite callSite2 = ZkmStringPool.a("r", (long)2074624157366247141L, (long)l3);
            
            if (this.y.a() != PingFullMode.Full) {
                return;
            }
        
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l5;
            if (ClientComponent80.a(objectArray)) break block16;
        
            return;
        }
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2080947039203149445L, (long)l3);
    
        if (callSite == false) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2047679243977833917L, (long)l3);
            return;
        }
        long l6 = System.currentTimeMillis();
        long l7 = this.z.a(new Object[0]).intValue();
        while ((packetHelper7 = (PacketHelper7)this.B.peek()) != null) {
            
            if (l6 - ZkmStringPool.a("\u00fd", (Object)packetHelper7, (long)2302016534027544181L, (long)l3) < l7) {
                break;
            }
        
            this.B.poll();
            this.D.set(true);
            try {
                PingSpoof.l.player.connection.send((Packet)ZkmStringPool.a("\u00fd", (Object)packetHelper7, (long)2151148649885326555L, (long)l3));
            }
            finally {
                this.D.set(false);
            }
        }
        while ((packetHelper7 = (PacketHelper7)this.C.peek()) != null && l6 - ZkmStringPool.a("\u00fd", (Object)packetHelper7, (long)2302016534027544181L, (long)l3) >= l7) {
            this.C.poll();
            CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)packetHelper7, (long)2151148649885326555L, (long)l3);
            ZkmStringPool.a("\u00fd", (Object)callSite3, (Object)PingSpoof.l.player.connection, (long)2116990811963606211L, (long)l3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState11 moduleState11) {
        Object object;
        PingFullMode pingFullMode;
        PingFullMode pingFullMode2;
        CallSite callSite;
        long l;
        long l2;
        block28: {
            PingFullMode pingFullMode3;
            block29: {
                Long l3;
                ConcurrentHashMap concurrentHashMap;
                Packet packet;
                boolean bl;
                block27: {
                    l2 = F ^ 0x10D3EE062C14L;
                    l = l2 ^ 0x3AE58C74B61FL;
                    callSite = ZkmStringPool.a("r", (long)5287444838904564559L, (long)l2);
                    
                    bl = this.D.get();
                    if (callSite == null) break block27;
                
                    {
                        if (bl) return;
                        bl = this.E.get();
                    }
                }
                if (bl) {
                    return;
                }
                pingFullMode3 = (PingFullMode)this.y.a();
                
                pingFullMode2 = pingFullMode3;
                pingFullMode = PingFullMode.Ping;
                if (callSite == null) break block28;
                if (pingFullMode2 != pingFullMode) break block29;
            
                Packet packet2 = moduleState11.c;
                
                packet = packet2;
            
                {
                    if (!(packet instanceof ServerboundKeepAlivePacket)) return;
                }
                ServerboundKeepAlivePacket serverboundKeepAlivePacket = (ServerboundKeepAlivePacket)packet2;
                
                concurrentHashMap = this.A;
                l3 = (long)ZkmStringPool.a("\u00fd", (Object)serverboundKeepAlivePacket, (long)5439404632374379214L, (long)l2);
            
                {
                    if (concurrentHashMap.containsKey(l3)) return;
                }
                this.A.put((long)ZkmStringPool.a("\u00fd", (Object)serverboundKeepAlivePacket, (long)5439404632374379214L, (long)l2), System.currentTimeMillis());
                moduleState11.a(new Object[0]);
                return;
            }
            pingFullMode2 = pingFullMode3;
            pingFullMode = PingFullMode.Full;
        }
        
        if (pingFullMode2 != pingFullMode) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5281401790556377903L, (long)l2);
            if (callSite == null) return;
        }
        if (object == false) {
            return;
        }
        moduleState11.a(new Object[0]);
        object = this.B.add(new PacketHelper7(moduleState11.c, System.currentTimeMillis()));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(ModuleState10 moduleState10) {
        Object object;
        block16: {
            PingSpoof pingSpoof;
            CallSite callSite;
            long l;
            long l2;
            block14: {
                block15: {
                    block12: {
                        block13: {
                            l2 = F ^ 0x79FEADF314CFL;
                            l = l2 ^ 0x53C8CF818EC4L;
                            callSite = ZkmStringPool.a("r", (long)8195335521322677140L, (long)l2);
                            
                            pingSpoof = this;
                            if (callSite == null) break block12;
                        
                            if (!pingSpoof.E.get()) break block13;
                            return;
                        }
                        pingSpoof = this;
                    }
                    
                    if (callSite == null) break block14;
                
                    if (pingSpoof.y.a() == PingFullMode.Full) break block15;
                    return;
                }
                pingSpoof = this;
            }
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            object = ZkmStringPool.a("\u00fd", (Object)pingSpoof, (Object)objectArray, (long)8183084361827789812L, (long)l2);
            if (callSite == null) return;
            if (object != false) break block16;
            return;
        
        }
        moduleState10.a(new Object[0]);
        object = this.C.add(new PacketHelper7(moduleState10.c, System.currentTimeMillis()));
    }

    static {
        F = 47667993731653L;
        I = new HashMap(13);
        x = new PingSpoof();
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

