/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.gui.components;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.MouseMode2;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.util.function.Supplier;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.Entity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ClientComponent10
implements MinecraftAccessor {
    private final Supplier a;
    private final Supplier b;
    private ClientComponent11 c;
    private static final long d = 101434031890478L;

    public ClientComponent10(Supplier supplier, Supplier supplier2) {
        this.a = supplier;
        this.b = supplier2;
    }

    public void a(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        this.c = clientComponent11;
    }

    public void b(Object[] objectArray) {
        this.c = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        ClientComponent11 clientComponent11;
        ClientComponent11 clientComponent112;
        long l;
        long l2;
        BooleanState2 booleanState2;
        long l3;
        block13: {
            l3 = (Long)objectArray[0];
            booleanState2 = (BooleanState2)objectArray[1];
            long l4 = l3 = d ^ l3;
            l2 = l4 ^ 0x203D55ABA393L;
            l = l4 ^ 0x7957BE5006BBL;
            CallSite callSite = ZkmStringPool.a("r", (long)1253285180839218559L, (long)l3);
            
            if (this.b.get() == MouseMode2.Mouse) return;
        
            {
                if (booleanState2.a(new Object[0])) return;
                clientComponent112 = this.c;
                if (callSite != null) break block13;
            }
            if (clientComponent112 == null) {
                return;
            }
            
            clientComponent112 = GhostRotations.x.O;
        
        }
        
        clientComponent11 = clientComponent112 == null ? new ClientComponent11((Entity)ClientComponent10.l.player) : GhostRotations.x.O;
    
        ClientComponent11 clientComponent113 = clientComponent11;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = this.c;
        objectArray2[0] = clientComponent113;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        booleanState2.a(new Object[]{this.a(objectArray2).b(objectArray3)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        ModuleState4 moduleState4;
        block25: {
            Screen screen;
            long l4;
            block24: {
                ClientComponent11 clientComponent11;
                CallSite callSite;
                block23: {
                    boolean bl;
                    block22: {
                        moduleState4 = (ModuleState4)objectArray[0];
                        l4 = (Long)objectArray[1];
                        long l5 = l4 = d ^ l4;
                        long l6 = l5 ^ 0x473A476FD39AL;
                        l3 = l5 ^ 0x3AA37AC6A8D9L;
                        l2 = l5 ^ 0x4A32DF201A45L;
                        l = l5 ^ 0x63C9913D0DF1L;
                        callSite = ZkmStringPool.a("r", (long)1886597737223538229L, (long)l4);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l6;
                        bl = ClientComponent80.a(objectArray2);
                        if (callSite != null) break block22;
                    
                        {
                            if (!bl) return;
                        }
                        bl = moduleState4.a(new Object[0]);
                    }
                    
                    if (bl) return;
                
                    {
                        clientComponent11 = this.c;
                        if (callSite != null) break block23;
                    }
                    if (clientComponent11 == null) {
                        return;
                    }
                    clientComponent11 = this.b.get();
                }
                
                if (clientComponent11 == MouseMode2.Normal) {
                    return;
                }
            
                
                screen = ClientComponent10.l.gui.screen();
                if (callSite != null) break block24;
            
                {
                    if (screen == null) break block25;
                }
                screen = ClientComponent10.l.gui.screen();
            }
            
            if (!(screen instanceof ClickGuiScreen)) {
                return;
            }
        
        }
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)ClientComponent10.l.player);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l;
        objectArray3[1] = this.c;
        objectArray3[0] = clientComponent11;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        ClientComponent11 clientComponent112 = this.a(objectArray3).b(objectArray4);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = clientComponent112.h(new Object[]{clientComponent11});
        objectArray5[0] = l2;
        Pair[] pairArray = ClientComponent11.a(objectArray5);
        Pair pair = pairArray[0];
        moduleState4.d += ((Double)pair.getFirst()).doubleValue();
        moduleState4.e += ((Double)pair.getSecond()).doubleValue();
        moduleState4.b(new Object[]{true});
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = d ^ l) ^ 0x7A2B6FE62DB0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return 1.5 * ClientComponent11.b(objectArray2);
    }

    public double b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = d ^ l) ^ 0x708B45DFEF74L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return 2.0 * ClientComponent11.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientComponent11 a(Object[] objectArray) {
        ClientComponent11 clientComponent11;
        ClientComponent11 clientComponent112;
        block17: {
            double d;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            ClientComponent11 clientComponent113;
            ClientComponent11 clientComponent114;
            block15: {
                block16: {
                    clientComponent114 = (ClientComponent11)objectArray[0];
                    clientComponent113 = (ClientComponent11)objectArray[1];
                    l3 = (Long)objectArray[2];
                    long l4 = l3 = ClientComponent10.d ^ l3;
                    l2 = l4 ^ 0x5578CD9CD3A6L;
                    l = l4 ^ 0x37D81119A148L;
                    long l5 = l4 ^ 0x11B38D8FECD6L;
                    callSite = ZkmStringPool.a("r", (long)8642888360937827306L, (long)l3);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    double d2 = (double)clientComponent114.c(new Object[]{clientComponent113}) - this.a(objectArray2);
                    d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                    if (callSite != null) break block15;
                
                    {
                        if (d > 0) break block16;
                        return clientComponent114;
                    }
                }
                
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l;
                double d3 = (double)clientComponent114.c(new Object[]{clientComponent113}) - 2.0 * ClientComponent11.b(objectArray3);
                d = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
            
            }
            
            if (d <= 0) {
                return clientComponent113;
            }
        
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = (double[])this.a.get();
            objectArray4[1] = l2;
            objectArray4[0] = clientComponent113;
            clientComponent112 = clientComponent114.e(objectArray4);
            
            clientComponent11 = clientComponent114;
            if (callSite != null) return clientComponent11;
        
            {
                Object[] objectArray5 = new Object[]{clientComponent112};
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l;
                if (!((double)clientComponent11.c(objectArray5) < ClientComponent11.b(objectArray6))) break block17;
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l;
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = ClientComponent11.b(objectArray7) / (double)clientComponent114.c(new Object[]{clientComponent113});
            objectArray8[0] = clientComponent113;
            return clientComponent114.f(objectArray8);
        }
        clientComponent11 = clientComponent112;
        return clientComponent11;
    }

    public boolean a(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
                long l = (Long)objectArray[1];
                long l2 = (l = ClientComponent10.d ^ l) ^ 0x4FE53506AEF4L;
                CallSite callSite = ZkmStringPool.a("r", (long)-641796093146944756L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                double d2 = (double)new ClientComponent11((Entity)ClientComponent10.l.player).c(new Object[]{clientComponent11}) - this.b(objectArray2);
                d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                if (callSite != null) break block2;
                if (d > 0) break block3;
            
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    public double c(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        return new ClientComponent11((Entity)ClientComponent10.l.player).c(new Object[]{clientComponent11});
    }
}

