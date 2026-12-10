/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundSystemChatPacket
 *  net.minecraft.network.protocol.game.ServerboundChatCommandPacket
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PingBypass
extends Module {
    public static final PingBypass x;
    public final ToggleOption y;
    private final LongState16 z;
    private boolean A;
    private BlockPos B;
    private static final long C;
    private static final Map F;

    private PingBypass() {
        long l = C ^ 0x56EAC1C588D3L;
        long l2 = l ^ 0x7FA1C447E2D0L;
        super("PingBypass", "Toggles ZenithProxy PingBypass addon\nBreaks the crystals AutoCrystal places, with zero server latency\nRequires you to be connected to a Boze+Zenith proxy\n", HudGraphMode.Combat, l2);
        this.y = new ToggleOption("Visible", false, "Show PingBypass in GUI");
        this.z = new LongState16();
        this.A = false;
        this.B = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block5: {
            long l;
            long l2;
            block6: {
                l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x6DC56EF633CEL;
                long l5 = l3 ^ 0x3D997572FDFCL;
                l = l3 ^ 0x1177FF9F5BDL;
                CallSite callSite = ZkmStringPool.a("r", (long)-420752907446079221L, (long)l2);
                
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    if (ClientComponent80.a(objectArray2)) break block6;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l5;
                objectArray3[0] = false;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l2);
                return;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l;
            objectArray4[0] = "connect";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-527482877581917943L, (long)l2);
            this.z.a(new Object[0]);
            this.A = false;
            this.B = null;
        }
    }

    @Override
    public void l() {
        boolean bl;
        long l;
        long l2;
        block7: {
            block8: {
                long l3 = l2 = C ^ 0x2A0D7249AA4FL;
                long l4 = l3 ^ 0x28CC25FECD98L;
                l = l3 ^ 0x441E34F10BEBL;
                CallSite callSite = ZkmStringPool.a("r", (long)324094783137927005L, (long)l2);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                bl = ClientComponent80.a(objectArray);
                if (callSite != null) break block7;
                if (bl) break block8;
            
                return;
            }
            
            bl = this.A;
        
        }
        
        if (bl) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = "ac:disable";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)502226225430396767L, (long)l2);
        }
    
        this.B = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        long l;
        block20: {
            Object object;
            CallSite callSite;
            long l2;
            long l3;
            block19: {
                block17: {
                    long l4;
                    block18: {
                        long l5 = l = C ^ 0x59EE7CD96FBAL;
                        long l6 = l5 ^ 0x5B2F2B6E086DL;
                        l3 = l5 ^ 0xB7330EAC65FL;
                        l4 = l5 ^ 0x18B2B87F9210L;
                        l2 = l5 ^ 0x7FF64199C51EL;
                        callSite = ZkmStringPool.a("r", (long)-4500756702736512344L, (long)l);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l6;
                        object = ClientComponent80.a(objectArray);
                        if (callSite != null) break block17;
                    
                        {
                            if (object) break block18;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l3;
                        objectArray[0] = false;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4468939346936925281L, (long)l);
                        return;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = 5000.0;
                    objectArray[0] = l4;
                    object = this.z.a(objectArray);
                }
                
                if (callSite != null) break block19;
            
                {
                    if (!object) break block20;
                }
                object = this.A;
            }
            
            if (callSite != null) break block20;
        
            {
                if (object) break block20;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)-4360027133077024482L, (long)l)), "Failed to connect", GuiIcon.WARNING, YellowRedMode.Red);
            ClientComponent145.a(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l3;
            objectArray2[0] = false;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4468939346936925281L, (long)l);
        }
        
        if (ZkmStringPool.a("r", (long)-4578390159605621762L, (long)l) == false) return;
        ZkmStringPool.a("r", (Object)"WDCsIb", (long)-4504587037027847486L, (long)l);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        block16: {
            block18: {
                Object object;
                CallSite callSite;
                long l;
                block17: {
                    Packet packet;
                    Object object2;
                    block15: {
                        l = C ^ 0x3332C04CC671L;
                        object2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)7512412386179621731L, (long)l);
                        
                        packet = object2;
                        if (callSite != null) break block15;
                    
                        {
                            if (!(packet instanceof ClientboundSystemChatPacket)) break block16;
                        }
                        packet = object2;
                    }
                    ClientboundSystemChatPacket clientboundSystemChatPacket = (ClientboundSystemChatPacket)packet;
                    object2 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)clientboundSystemChatPacket, (long)7777722227557967914L, (long)l), (long)7574123038390578219L, (long)l);
                    
                    object = object2;
                    if (callSite != null) break block17;
                
                    {
                        if (!((String)object).startsWith("boze:")) break block16;
                    }
                    moduleState10.a(new Object[0]);
                    object = ((String)object2).substring(5);
                }
                Object object3 = object;
                
                if (callSite != null) break block18;
            
                {
                    if (!((String)object3).equals("pong")) break block16;
                }
                this.A = true;
            }
            System.out.println("[PB] RECV pong (handshake ok)");
        }
    }

    @EventHandler
    public void a(SingletonHolder singletonHolder) {
        this.B = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = C ^ l;
                callSite = ZkmStringPool.a("r", (long)4423226458451572288L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)4468290872030467999L, (long)l);
                if (callSite != null) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = this.A;
            }
            
            if (callSite != null) return (boolean)object;
            if (object == false) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    public void a(Object[] objectArray) {
        Object object;
        long l;
        BlockPos blockPos;
        long l2;
        block3: {
            block4: {
                l2 = (Long)objectArray[0];
                blockPos = (BlockPos)objectArray[1];
                long l3 = l2 = C ^ l2;
                l = l3 ^ 0x6DC63FA41D8L;
                long l4 = l3 ^ 0x335AF51D8E1L;
                CallSite callSite = ZkmStringPool.a("r", (long)5641929232406087022L, (long)l2);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)5737802319877011880L, (long)l2);
                if (callSite != null) break block3;
                if (object != false) break block4;
            
                return;
            }
            object = blockPos.equals((Object)this.B);
        }
        if (object != false) {
            return;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lN.a>".formatted(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)5533524079130359148L, (long)l2);
        this.B = blockPos;
    }

    public void b(Object[] objectArray) {
        this.B = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        block5: {
            String string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = C ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-6603560258592379015L, (long)l);
            System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lN.c>" + string);
            PingBypass.l.player.connection.send((Packet)new ServerboundChatCommandPacket("<UNRESOLVED_ZKM_STRING:dev/boze/client/lN.c>" + string));
            CallSite callSite2 = callSite;
            
            if (callSite2 == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-6586368300038859220L, (long)l) == false ? 1 : 0) != 0, (long)-6523289648539523079L, (long)l);
            }
        }
    }

    static {
        C = 103956851829711L;
        F = new HashMap(13);
        x = new PingBypass();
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

