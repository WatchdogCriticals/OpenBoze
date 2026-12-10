/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundEntityEventPacket
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.PacketHelper8;
import dev.boze.client.utils.PoppedPlayerUuidHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PopChams
extends Module
implements ClientAccessor9 {
    public static final PopChams x;
    private final ToggleOption y;
    public final ToggleOption z;
    public final ToggleOption A;
    public final ClientColorBindingImpl B;
    public final ClientComponent71 C;
    public final SliderOption D;
    public final SliderOption E;
    public final ValueSetting2 F;
    private final List G;
    private static final long H;
    private static final Map K;

    public PopChams() {
        long l = H ^ 0x5E404694EAE2L;
        long l2 = l ^ 0x7266DC87DC0L;
        super("PopChams", "Shows chams where players popped", HudGraphMode.Render, l2);
        this.y = new ToggleOption("Unique", false, "Only render one pop per player");
        this.z = new ToggleOption("Match", false, "Match player bodies");
        this.A = new ToggleOption("HideOuterLayer", false, "Hide outer skin layer for players");
        this.B = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.t, "Color for pop chams");
        this.C = new ClientComponent71();
        this.D = new SliderOption("Fade", 1.0, 0.1, 10.0, 0.1, "Fade popped players");
        this.E = new SliderOption("Rise", 0.0, 0.0, 10.0, 0.1, "Rise popped players");
        this.F = new ValueSetting2("Range", 250, 10, 500, 10, "Range for pop chams");
        this.G = new ArrayList();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void l() {
        List list = this.G;
        synchronized (list) {
            this.G.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        CallSite callSite;
        ClientboundEntityEventPacket clientboundEntityEventPacket;
        long l;
        long l2;
        block26: {
            Packet packet;
            l2 = H ^ 0x3FB8894C22F3L;
            l = l2 ^ 0x1A59F5349D46L;
            Packet packet2 = moduleState10.c;
            CallSite callSite2 = ZkmStringPool.a("r", (long)8259985970266863930L, (long)l2);
            Packet packet3 = packet2;
            {
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)8240138596276793515L, (long)l2);
                }
            }
            
            if (!(packet3 instanceof ClientboundEntityEventPacket)) return;
            packet = packet2;
        
            clientboundEntityEventPacket = (ClientboundEntityEventPacket)packet;
            
        
            
            if (PopChams.l.level == null) {
                return;
            }
        
            ClientboundEntityEventPacket clientboundEntityEventPacket2 = clientboundEntityEventPacket;
            {
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)8240138596276793515L, (long)l2);
                }
            }
            
            if (ZkmStringPool.a("\u00fd", (Object)clientboundEntityEventPacket2, (long)8100845934504051555L, (long)l2) == 35) break block26;
            return;
        
        }
        CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)clientboundEntityEventPacket, (Object)PopChams.l.level, (long)8160583767549619527L, (long)l2);
        CallSite callSite4 = callSite3;
        {
            catch (MatchException matchException) {
                throw ZkmStringPool.a("r", (Object)matchException, (long)8240138596276793515L, (long)l2);
            }
        }
        
        if (!(callSite4 instanceof Player)) return;
        callSite = callSite3;
    
        Player player = (Player)callSite;
        
        if (player == PopChams.l.player) {
            return;
        }
    
        List list = this.G;
        synchronized (list) {
            
            if (this.y.a().booleanValue()) {
                CallSite callSite5 = callSite3;
                this.G.removeIf(arg_0 -> PopChams.lambda$onReceivePacket$0((Entity)callSite5, arg_0));
            }
        
            this.G.add(new PoppedPlayerUuidHelper(this, l, player));
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public void a(Object[] objectArray) {
        PacketHelper8 packetHelper8 = (PacketHelper8)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = H ^ l) ^ 0x4295510D9F8AL;
        List list = this.G;
        synchronized (list) {
            block7: {
                boolean bl;
                block8: {
                    CallSite callSite = ZkmStringPool.a("r", (long)8271079644138450580L, (long)l);
                    bl = this.y.a();
                    if (callSite != false) break block7;
                    {
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)8112815443517469287L, (long)l);
                        }
                    }
                    
                    if (!bl) break block8;
                    PacketHelper8 packetHelper82 = packetHelper8;
                    this.G.removeIf(poppedPlayerUuidHelper -> poppedPlayerUuidHelper.c.equals(packetHelper82.getUUID()));
                
                }
                bl = this.G.add(new PoppedPlayerUuidHelper(this, l2, (Player)packetHelper8));
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        long l = H ^ 0x653E006D8F7EL;
        List list = this.G;
        synchronized (list) {
            block8: {
                List list2;
                block9: {
                    CallSite callSite = ZkmStringPool.a("r", (long)-2483236740239818283L, (long)l);
                    
                    list2 = this.G;
                    if (callSite != false) break block8;
                    if (!list2.isEmpty()) break block9;
                
                    return;
                }
                list2 = list;
            }
            // ** MonitorExit[v0] (shouldn't be in output)
            list = this.G;
            synchronized (list) {
                RenderHelper renderHelper2 = renderHelper;
                this.G.removeIf(poppedPlayerUuidHelper -> {
                    long l = H ^ 0x4D01BC16AF9L;
                    long l2 = l ^ 0x65863EBE7003L;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = Float.valueOf(renderHelper.e);
                    objectArray[1] = renderHelper.d;
                    objectArray[0] = l2;
                    return (boolean)ZkmStringPool.a("\u00fd", (Object)poppedPlayerUuidHelper, (Object)objectArray, (long)4051132191605230417L, (long)l);
                });
                return;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x460BEEF122CEL;
        List list = this.G;
        synchronized (list) {
            Object object;
            block21: {
                block18: {
                    CallSite callSite;
                    block20: {
                        block19: {
                            block17: {
                                callSite = ZkmStringPool.a("r", (long)-5809378482974493892L, (long)l);
                                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                                if (callSite != false) break block17;
                                {
                                    catch (MatchException matchException) {
                                        throw ZkmStringPool.a("r", (Object)matchException, (long)-5963130152706723889L, (long)l);
                                    }
                                }
                                
                                if (object == false) break block18;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l2;
                                object = this.C.a(objectArray2);
                            
                            }
                            if (callSite != false) break block19;
                            {
                                catch (MatchException matchException) {
                                    throw ZkmStringPool.a("r", (Object)matchException, (long)-5963130152706723889L, (long)l);
                                }
                            }
                            
                            if (object == false) break block18;
                            object = this.G.isEmpty();
                        
                        }
                        if (callSite != false) break block20;
                        {
                            catch (MatchException matchException) {
                                throw ZkmStringPool.a("r", (Object)matchException, (long)-5963130152706723889L, (long)l);
                            }
                        }
                        
                        if (object != false) break block18;
                        object = this.B.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                    
                    }
                    
                    if (callSite != false) break block21;
                    if (object != false) break block18;
                
                    object = true;
                    break block21;
                }
                object = false;
            }
            return (boolean)object;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x4905FFD882D5L;
        List list = this.G;
        synchronized (list) {
            Object object;
            block21: {
                block18: {
                    CallSite callSite;
                    block20: {
                        block19: {
                            block17: {
                                callSite = ZkmStringPool.a("r", (long)999302865601168965L, (long)l);
                                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                                if (callSite == false) break block17;
                                {
                                    catch (MatchException matchException) {
                                        throw ZkmStringPool.a("r", (Object)matchException, (long)947369688253796308L, (long)l);
                                    }
                                }
                                
                                if (object == false) break block18;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l2;
                                object = this.C.a(objectArray2);
                            
                            }
                            if (callSite == false) break block19;
                            {
                                catch (MatchException matchException) {
                                    throw ZkmStringPool.a("r", (Object)matchException, (long)947369688253796308L, (long)l);
                                }
                            }
                            
                            if (object == false) break block18;
                            object = this.G.isEmpty();
                        
                        }
                        if (callSite == false) break block20;
                        {
                            catch (MatchException matchException) {
                                throw ZkmStringPool.a("r", (Object)matchException, (long)947369688253796308L, (long)l);
                            }
                        }
                        
                        if (object != false) break block18;
                        object = this.B.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                    
                    }
                    
                    if (callSite == false) break block21;
                    if (object == false) break block18;
                
                    object = true;
                    break block21;
                }
                object = false;
            }
            return (boolean)object;
        }
    }

    private static /* synthetic */ boolean lambda$onReceivePacket$0(Entity entity, PoppedPlayerUuidHelper poppedPlayerUuidHelper) {
        return poppedPlayerUuidHelper.c.equals(entity.getUUID());
    }

    static {
        H = 51271069816558L;
        K = new HashMap(13);
        x = new PopChams();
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

