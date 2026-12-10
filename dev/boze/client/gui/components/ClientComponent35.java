/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Pose
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.misc.Timer;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState;
import java.lang.invoke.CallSite;
import net.minecraft.world.entity.Pose;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent35
implements MinecraftAccessor {
    private static final long a = 54665353108403L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static float a(Object[] objectArray) {
        boolean bl;
        long l;
        block7: {
            boolean bl2;
            block8: {
                l = (Long)objectArray[0];
                bl2 = (Boolean)objectArray[1];
                boolean bl3 = (Boolean)objectArray[2];
                l = a ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)97160378802086416L, (long)l);
                
                bl = bl2;
                if (callSite == null) break block7;
            
                if (bl != bl3) break block8;
                return 0.0f;
            }
            bl = bl2;
        }
        
        if (!bl) return -1.0f;
        return 1.0f;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        long l;
        block40: {
            boolean bl;
            block48: {
                block44: {
                    boolean bl2;
                    float f;
                    BooleanState booleanState;
                    block47: {
                        block43: {
                            boolean bl3;
                            block46: {
                                block42: {
                                    boolean bl4;
                                    float f2;
                                    block45: {
                                        block41: {
                                            double d;
                                            float f3;
                                            float f4;
                                            long l2;
                                            float f5;
                                            block38: {
                                                float f6;
                                                booleanState = (BooleanState)objectArray[0];
                                                l = (Long)objectArray[1];
                                                f5 = ((Float)objectArray[2]).floatValue();
                                                long l3 = l = a ^ l;
                                                long l4 = l3 ^ 0xC506755BB23L;
                                                l2 = l3 ^ 0x2FBD31561F5FL;
                                                Object[] objectArray2 = new Object[3];
                                                objectArray2[2] = booleanState.c;
                                                objectArray2[1] = booleanState.b;
                                                objectArray2[0] = l4;
                                                f4 = ClientComponent35.a(objectArray2);
                                                CallSite callSite = ZkmStringPool.a("r", (long)-6788873805552156032L, (long)l);
                                                Object[] objectArray3 = new Object[3];
                                                objectArray3[2] = booleanState.e;
                                                objectArray3[1] = booleanState.d;
                                                objectArray3[0] = l4;
                                                f3 = ClientComponent35.a(objectArray3);
                                                
                                                float f7 = f4 - 0.0f;
                                                f6 = f7 == 0.0f ? 0 : (f7 > 0.0f ? 1 : -1);
                                            
                                                {
                                                    if (f6 != false || f3 != 0.0f) break block38;
                                                }
                                                return;
                                            }
                                            if (!Timer.x.E.n) {
                                                return;
                                            }
                                            Object[] objectArray4 = new Object[1];
                                            objectArray4[0] = l2;
                                            float f8 = ClientComponent34.a.a(objectArray4);
                                            double d2 = (double)f3 * Math.cos(Math.toRadians(f5)) - (double)f4 * Math.sin(Math.toRadians(f5));
                                            double d3 = (double)f4 * Math.cos(Math.toRadians(f5)) + (double)f3 * Math.sin(Math.toRadians(f5));
                                            double[] dArray = null;
                                            
                                            d = ClientComponent35.l.player.getPose() == Pose.STANDING ? 1.0 : (double)Math.max(Math.abs(f4), Math.abs(f3));
                                        
                                            double d4 = d;
                                            for (double d5 = -d4; d5 <= d4; d5 += d4) {
                                                for (double d6 = -d4; d6 <= d4; d6 += d4) {
                                                    double d7;
                                                    block39: {
                                                        double d8;
                                                        void v16;
                                                        double[] dArray2;
                                                        double d9 = d6 * Math.cos(Math.toRadians(f8)) - d5 * Math.sin(Math.toRadians(f8));
                                                        double d10 = d5 * Math.cos(Math.toRadians(f8)) + d6 * Math.sin(Math.toRadians(f8));
                                                        double d11 = d9 - d2;
                                                        double d12 = d10 - d3;
                                                        d7 = Math.sqrt(d11 * d11 + d12 * d12);
                                                        
                                                        
                                                        dArray2 = dArray;
                                                    
                                                    
                                                        {
                                                            if (dArray2 == null) break block39;
                                                            v16 = dArray[0];
                                                            d8 = d7;
                                                        }
                                                        if (!(v16 > d8)) continue;
                                                    }
                                                    dArray = new double[]{d7, d5, d6};
                                                }
                                            }
                                            
                                            if (dArray == null) break block40;
                                        
                                            f2 = (float)dArray[1];
                                            f = (float)dArray[2];
                                            
                                            BooleanState booleanState2 = booleanState;
                                            if (!(f2 > 0.0f)) break block41;
                                        
                                            bl4 = true;
                                            break block45;
                                        }
                                        bl4 = false;
                                    }
                                    
                                    booleanState2.b = bl4;
                                    BooleanState booleanState3 = booleanState;
                                    if (!(f2 < 0.0f)) break block42;
                                
                                    bl3 = true;
                                    break block46;
                                }
                                bl3 = false;
                            }
                            
                            booleanState3.c = bl3;
                            BooleanState booleanState4 = booleanState;
                            if (!(f > 0.0f)) break block43;
                        
                            bl2 = true;
                            break block47;
                        }
                        bl2 = false;
                    }
                    
                    booleanState4.d = bl2;
                    BooleanState booleanState5 = booleanState;
                    if (!(f < 0.0f)) break block44;
                
                    bl = true;
                    break block48;
                }
                bl = false;
            }
            booleanState5.e = bl;
        }
        
        if (ZkmStringPool.a("r", (long)-6720965668497360590L, (long)l) == false) return;
        ZkmStringPool.a("r", (Object)new Module[3], (long)-6745709765032622996L, (long)l);
        return;
    
    }
}

