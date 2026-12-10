/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.util.Mth
 */
package dev.boze.client.utils;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.systems.modules.movement.ElytraBoost;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.util.Objects;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.util.Mth;

public class PacketHelper3 {
    private final LongState16 a;
    public boolean b;
    public final ElytraBoost c;
    private static final long d = 31566016204535L;

    public PacketHelper3(ElytraBoost elytraBoost) {
        ElytraBoost elytraBoost2 = elytraBoost;
        Objects.requireNonNull(elytraBoost2);
        this.c = elytraBoost2;
        this.a = new LongState16();
        this.b = false;
    }

    public void a(Object[] objectArray) {
        block7: {
            boolean bl;
            block5: {
                long l;
                block6: {
                    l = (Long)objectArray[0];
                    long l2 = (l = d ^ l) ^ 0x496B699EE4EBL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3359005096763343213L, (long)l);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    bl = ClientComponent80.a(objectArray2);
                    if (callSite == null) break block5;
                    if (bl) break block6;
                
                    return;
                }
                
                if (l < 0L) break block7;
                bl = this.b;
            
            }
            if (bl) {
                return;
            }
            Bootstrap.d.subscribe(this.c.I);
            this.b = true;
        }
    }

    public void b(Object[] objectArray) {
        Bootstrap.d.unsubscribe(this.c.I);
        this.b = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        block7: {
            double d;
            block6: {
                long l = (Long)objectArray[0];
                long l2 = (l = PacketHelper3.d ^ l) ^ 0x57B14FB367DAL;
                CallSite callSite = ZkmStringPool.a("r", (long)4022215917599610913L, (long)l);
                
                double d2 = Math.pow(MinecraftAccessor.l.player.getDeltaMovement().x(), 2.0) + Math.pow(MinecraftAccessor.l.player.getDeltaMovement().z(), 2.0) - Math.pow(this.c.D.a(new Object[0]), 2.0);
                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite == null) break block6;
            
                {
                    if (d > 0) break block7;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = 1000.0;
                objectArray2[0] = l2;
                d = (double)this.a.a(objectArray2);
            }
            if (d != false) {
                float f = (float)Math.toRadians(MinecraftAccessor.l.player.getYRot());
                MinecraftAccessor.l.player.push((double)Mth.sin((double)f) * -(this.c.C.a(new Object[0]) * 0.02), 0.0, (double)Mth.cos((double)f) * (this.c.C.a(new Object[0]) * 0.02));
                return;
            }
        }
    }

    @EventHandler(priority=50)
    public void a(ModuleState10 moduleState10) {
        boolean bl;
        long l;
        block5: {
            block6: {
                l = d ^ 0x369D28FD3F87L;
                long l2 = l ^ 0x7665A15D3D68L;
                CallSite callSite = ZkmStringPool.a("r", (long)-639886799966201618L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                bl = ClientComponent80.a(objectArray);
                if (callSite == null) break block5;
                if (bl) break block6;
            
                return;
            }
            bl = moduleState10.c instanceof ClientboundPlayerPositionPacket;
        }
        
        if (bl) {
            this.a.a(new Object[0]);
        }
    
    }
}

