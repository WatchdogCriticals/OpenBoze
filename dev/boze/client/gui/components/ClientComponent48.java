/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundAddEntityPacket
 *  net.minecraft.world.entity.EntityTypes
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent141;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent86;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.misc.FastLatency;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.world.entity.EntityTypes;

public class ClientComponent48
implements MinecraftAccessor {
    public double a;
    private static final long b = 79495792606265L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=2000)
    public void a(ModuleState10 moduleState10) {
        CallSite callSite;
        ClientboundAddEntityPacket clientboundAddEntityPacket;
        Packet packet;
        long l;
        block17: {
            ClientboundAddEntityPacket clientboundAddEntityPacket2;
            Packet packet2;
            l = b ^ 0x84AFE6DDBC4L;
            packet = moduleState10.c;
            CallSite callSite2 = ZkmStringPool.a("r", (long)7051099806681212812L, (long)l);
            
            packet2 = packet;
        
            {
                if (!(packet2 instanceof ClientboundAddEntityPacket)) return;
            }
            clientboundAddEntityPacket = (ClientboundAddEntityPacket)packet;
            
        
            
            clientboundAddEntityPacket2 = clientboundAddEntityPacket;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket2, (long)6969333185913751455L, (long)l) == EntityTypes.END_CRYSTAL) break block17;
                return;
            }
        }
        packet = BlockPos.containing((double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket, (long)7168427512897338676L, (long)l), (double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket, (long)6983209727615240626L, (long)l), (double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket, (long)6982838519678009389L, (long)l)).below();
        
        callSite = ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x.ah, (Object)new Object[]{packet}, (long)7129931994998778066L, (long)l);
    
        {
            if (callSite == false) return;
        }
        ClientComponent86.a(new Object[]{(int)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket, (long)7055561765758760728L, (long)l)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=51)
    public void a(ClientComponent5 clientComponent5) {
        block16: {
            double d;
            block15: {
                float f;
                ClientComponent48 clientComponent48;
                CallSite callSite;
                long l;
                long l2;
                block17: {
                    Object object;
                    block13: {
                        block14: {
                            l2 = b ^ 0x788BDFBA93F1L;
                            l = l2 ^ 0x3A3536C2B718L;
                            callSite = ZkmStringPool.a("r", (long)3024415060186383025L, (long)l2);
                            
                            if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                                return;
                            }
                        
                            
                            clientComponent48 = this;
                            object = ZkmStringPool.a("\u00fd", (Object)FastLatency.x, (Object)new Object[0], (long)2979084852142014666L, (long)l2);
                            if (callSite != false) break block13;
                        
                            {
                                if (object == false) break block14;
                            }
                            f = (float)ClientComponent141.a.b + 100.0f * AutoCrystal.x.ah.b;
                            break block17;
                        }
                        object = ClientComponent141.a.b;
                    }
                    f = (float)object + 220.0f * AutoCrystal.x.ah.b;
                }
                
                d = f;
                if (callSite != false) break block15;
            
                {
                    clientComponent48.a = d;
                    if (ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)new Object[0], (long)2979084852142014666L, (long)l2) == false) break block16;
                }
                clientComponent48 = this;
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                d = (double)(ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x.ah, (Object)objectArray, (long)3042176582991598795L, (long)l2) + 50.0f);
            }
            clientComponent48.a = d;
        }
    }
}

