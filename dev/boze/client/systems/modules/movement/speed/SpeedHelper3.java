/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.WebBlock
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement.speed;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent64;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.systems.modules.movement.Speed;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.phys.Vec3;

public class SpeedHelper3
extends ClientComponent64 {
    private int b = 0;
    private double c = 0.0;
    private static final Map g = new HashMap(13);

    public SpeedHelper3(long l, Speed speed) {
        super(speed);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block6: {
            long l;
            block5: {
                SpeedHelper3 speedHelper3;
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x7482B8F779DAL;
                l = l3 ^ 0x444DDE9571C5L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5501999434920545858L, (long)l2);
                
                speedHelper3 = this;
                if (callSite != null) break block5;
            
                {
                    speedHelper3.b = 2;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    if (!ClientComponent80.a(objectArray2)) break block6;
                }
                speedHelper3 = this;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            speedHelper3.c = ClientComponent94.a(objectArray3);
        }
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x3EF1CED5EA3BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.a;
        objectArray2[0] = l2;
        ModuleHelper5.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] var1_1) {
        block101: {
            block98: {
                block100: {
                    block99: {
                        block97: {
                            block96: {
                                block95: {
                                    block94: {
                                        block93: {
                                            var4_2 = (ModuleState17)var1_1[0];
                                            var2_3 = (Long)var1_1[1];
                                            v0 = var2_3;
                                            var5_4 = v0 ^ 91784324726851L;
                                            var7_5 = v0 ^ 65473262095164L;
                                            var9_6 = v0 ^ 115606407472233L;
                                            var11_7 = v0 ^ 94849184296116L;
                                            var13_8 = ZkmStringPool.a("r", (long)3374861486858153167L, (long)var2_3);
                                            
                                            if (var4_2.f) {
                                                return;
                                            }
                                        
                                            
                                            
                                            if (this.a.D.a().booleanValue()) break block93;
                                        
                                        
                                            {
                                                if (!SpeedHelper3.l.player.isShiftKeyDown()) break block93;
                                            }
                                            return;
                                        }
                                        
                                        
                                        if (this.a.E.a().booleanValue()) break block94;
                                    
                                    
                                        {
                                            if (SpeedHelper3.l.player.isInWater() != false) return;
                                        }
                                        
                                        
                                        if (SpeedHelper3.l.player.isUnderWater() != false) return;
                                    
                                        v10 = SpeedHelper3.l.player.isInLava();
                                    
                                        
                                        if (v10) {
                                            return;
                                        }
                                    
                                    }
                                    
                                    
                                    if (this.a.F.a().booleanValue()) break block95;
                                
                                
                                    {
                                        v16 = new Object[2];
                                        v16[1] = WebBlock.class;
                                        v16[0] = var9_6;
                                        if (!ClientComponent94.o(v16)) break block95;
                                    }
                                    return;
                                }
                                v17 = new Object[1];
                                v17[0] = var5_4;
                                
                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)3321371412876038092L, (long)var2_3) != false) {
                                    return;
                                }
                            
                                
                                
                                if (SpeedHelper3.l.player.onGround()) break block96;
                            
                            
                                {
                                    if (this.b == 3) break block96;
                                    return;
                                }
                            }
                            
                            
                            if (SpeedHelper3.l.player.horizontalCollision) break block97;
                        
                        
                            {
                                if (SpeedHelper3.l.player.zza != 0.0f) ** GOTO lbl128
                            }
                        }
                        
                        if (SpeedHelper3.l.player.xxa == 0.0f) break block98;
lbl128:
                        // 2 sources

                        v28 = this.b;
                    
                        
                        v30 = 2;
                    
                        {
                            if (v28 != v30) break block99;
                            SpeedHelper3.l.player.setDeltaMovement(SpeedHelper3.l.player.getDeltaMovement().x, -0.5, SpeedHelper3.l.player.getDeltaMovement().z);
                            v34 = new Object[1];
                            v34[0] = var7_5;
                            v35(var4_2.e.x, ZkmStringPool.a("\u00fd", (Object)this, (Object)v34, (long)3345052123316162283L, (long)var2_3) != false ? 0.2 : 0.4, var4_2.e.z);
                            var4_2.e = v35;
                        }
                        this.c *= 2.149;
                        this.b = 3;
                        break block98;
                    }
                    
                    v36 = this.b;
                    v37 = 3;
                
                    if (v36 != v37) ** GOTO lbl-1000
                    v39 = new Object[1];
                    v39[0] = var11_7;
                    var14_9 = 0.66 * (this.c - ClientComponent94.a(v39));
                    
                    this.c -= var14_9;
                    this.b = 2;
                
lbl-1000:
                    // 1 sources

                    {
                        v42 = this;
                    }
                    v43 = new Object[1];
                    v43[0] = var7_5;
                    
                    if (ZkmStringPool.a("\u00fd", (Object)v42, (Object)v43, (long)3345052123316162283L, (long)var2_3) != false) break block100;
                
                    {
                        if (!SpeedHelper3.l.player.verticalCollision) break block98;
                    }
                }
                this.b = 1;
            }
            v47 = new Object[1];
            v47[0] = var11_7;
            this.c = Math.min(Math.max(this.c, ClientComponent94.a(v47)), (double)this.a.A.a(new Object[0]).floatValue());
            var14_10 = SpeedHelper3.l.player.zza;
            var15_11 = SpeedHelper3.l.player.xxa;
            
            v48 = var14_10;
            v49 = 0.0;
        
            {
                if (v48 == v49 || (double)var15_11 == 0.0) break block101;
            }
            var14_10 = (float)((double)var14_10 * Math.sin(0.7853981633974483));
            var15_11 = (float)((double)var15_11 * Math.cos(0.7853981633974483));
        }
        var16_12 = (double)var14_10 * this.c * -Math.sin(Math.toRadians(SpeedHelper3.l.player.getYRot())) + (double)var15_11 * this.c * Math.cos(Math.toRadians(SpeedHelper3.l.player.getYRot()));
        var18_13 = (double)var14_10 * this.c * Math.cos(Math.toRadians(SpeedHelper3.l.player.getYRot())) - (double)var15_11 * this.c * -Math.sin(Math.toRadians(SpeedHelper3.l.player.getYRot()));
        var4_2.e = new Vec3(var16_12, var4_2.e.y, var18_13);
        var4_2.f = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] var1_1) {
        var3_2 = (Long)var1_1[0];
        var2_3 = (ModuleState20)var1_1[1];
        v0 = var3_2;
        var5_4 = v0 ^ 43252727918048L;
        var7_5 = v0 ^ 60655324019312L;
        var9_6 = v0 ^ 91696793158030L;
        var11_7 = ZkmStringPool.a("r", (long)8323387219902984600L, (long)var3_2);
        
        v1 = new Object[1];
        v1[0] = var7_5;
        v2 = ClientComponent94.m(v1);
    
        {
            if (v2) ** GOTO lbl-1000
        }
        this.c = 0.0;
        SpeedHelper3.l.player.setDeltaMovement(0.0, SpeedHelper3.l.player.getDeltaMovement().y, 0.0);
        v7 = new Object[2];
        v7[1] = this.a;
        v7[0] = var5_4;
        ModuleHelper5.b(v7);
        return;
lbl-1000:
        // 1 sources

        {
            v8 = this.a.B.a();
        }
        
        if (v8) {
            v9 = new Object[4];
            v9[3] = var9_6;
            v9[2] = this.a.C.a(new Object[0]) + 5.0E-4;
            v9[1] = 69;
            v9[0] = this.a;
            ModuleHelper5.a(v9);
            return;
        }
    
        v12 = new Object[2];
        v12[1] = this.a;
        v12[0] = var5_4;
        ModuleHelper5.b(v12);
    }

    @Override
    public void e(Object[] objectArray) {
        ModuleState10 moduleState10 = (ModuleState10)objectArray[0];
    }

    @Override
    public void g(Object[] objectArray) {
        BooleanState2 booleanState2 = (BooleanState2)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    @Override
    public void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ModuleState15 moduleState15 = (ModuleState15)objectArray[1];
    }

    @Override
    public void h(Object[] objectArray) {
        BooleanState booleanState = (BooleanState)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }
}

