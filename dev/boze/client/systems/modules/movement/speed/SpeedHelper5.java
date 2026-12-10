/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.WebBlock
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement.speed;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.KeyInputMode;
import dev.boze.client.gui.components.ClientComponent64;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.mixin.EntityAccessor;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.systems.modules.movement.AutoWalk;
import dev.boze.client.systems.modules.movement.Speed;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.data.SingletonHolder3;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SpeedHelper5
extends ClientComponent64 {
    private int b = 0;
    private double c = 0.0;
    private double d = 0.0;
    private boolean e = false;
    private int f;
    private int g = 0;
    private double h = 0.0;
    private final LongState16 i = new LongState16();
    private double j;
    private static final long k = 25251620988583L;
    private static final Map p = new HashMap(13);

    public SpeedHelper5(long l, Speed speed) {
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
            double d;
            block5: {
                SpeedHelper5 speedHelper5;
                long l = (Long)objectArray[0];
                long l2 = l;
                long l3 = l2 ^ 0x7482B8F779DAL;
                long l4 = l2 ^ 0x444DDE9571C5L;
                this.b = 4;
                CallSite callSite = ZkmStringPool.a("r", (long)-5501999434920545858L, (long)l);
                
                speedHelper5 = this;
                d = 0.0;
                if (callSite != null) break block5;
            
                {
                    speedHelper5.d = d;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l3;
                    if (!ClientComponent80.a(objectArray2)) break block6;
                }
                speedHelper5 = this;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                d = ClientComponent94.a(objectArray3);
            }
            speedHelper5.c = d;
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

    private void i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x6007B367570EL;
        this.b = 4;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.c = ClientComponent94.a(objectArray2);
        this.d = 0.0;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] var1_1) {
        block360: {
            block367: {
                block363: {
                    block365: {
                        block371: {
                            block366: {
                                block370: {
                                    block364: {
                                        block362: {
                                            block361: {
                                                block357: {
                                                    block359: {
                                                        block358: {
                                                            block356: {
                                                                block355: {
                                                                    block351: {
                                                                        block353: {
                                                                            block369: {
                                                                                block354: {
                                                                                    block368: {
                                                                                        block352: {
                                                                                            block350: {
                                                                                                block349: {
                                                                                                    block346: {
                                                                                                        block348: {
                                                                                                            block347: {
                                                                                                                block345: {
                                                                                                                    block343: {
                                                                                                                        block344: {
                                                                                                                            block342: {
                                                                                                                                block340: {
                                                                                                                                    block341: {
                                                                                                                                        block339: {
                                                                                                                                            block338: {
                                                                                                                                                block337: {
                                                                                                                                                    block336: {
                                                                                                                                                        block335: {
                                                                                                                                                            block334: {
                                                                                                                                                                block333: {
                                                                                                                                                                    block332: {
                                                                                                                                                                        var4_2 = (ModuleState17)var1_1[0];
                                                                                                                                                                        var2_3 = (Long)var1_1[1];
                                                                                                                                                                        v0 = var2_3;
                                                                                                                                                                        var5_4 = v0 ^ 91784324726851L;
                                                                                                                                                                        var7_5 = v0 ^ 89479192768695L;
                                                                                                                                                                        var9_6 = v0 ^ 52492711134842L;
                                                                                                                                                                        var11_7 = v0 ^ 138988310067906L;
                                                                                                                                                                        var13_8 = v0 ^ 65473262095164L;
                                                                                                                                                                        var15_9 = v0 ^ 71595411302183L;
                                                                                                                                                                        var17_10 = v0 ^ 41034701397209L;
                                                                                                                                                                        var19_11 = v0 ^ 94849184296116L;
                                                                                                                                                                        var21_12 = v0 ^ 40755995115222L;
                                                                                                                                                                        var23_13 = v0 ^ 138992819102390L;
                                                                                                                                                                        var25_14 = v0 ^ 35953732132125L;
                                                                                                                                                                        var27_15 = v0 ^ 100428926442913L;
                                                                                                                                                                        var29_16 = v0 ^ 115606407472233L;
                                                                                                                                                                        var31_17 = v0 ^ 63656819524053L;
                                                                                                                                                                        var33_18 = ZkmStringPool.a("r", (long)3374861486858153167L, (long)var2_3);
                                                                                                                                                                        
                                                                                                                                                                        if (!var4_2.f) break block332;
                                                                                                                                                                        ** GOTO lbl27
                                                                                                                                                                    
                                                                                                                                                                    }
                                                                                                                                                                    
                                                                                                                                                                    
                                                                                                                                                                    if (this.a.D.a().booleanValue()) break block333;
                                                                                                                                                                
                                                                                                                                                                    v5 = SpeedHelper5.l.player.isShiftKeyDown();
                                                                                                                                                                    ** GOTO lbl47
                                                                                                                                                                
                                                                                                                                                                }
                                                                                                                                                                
                                                                                                                                                                
                                                                                                                                                                if (this.a.E.a().booleanValue()) break block334;
                                                                                                                                                            
                                                                                                                                                                v11 = SpeedHelper5.l.player.isInWater();
                                                                                                                                                                ** GOTO lbl73
                                                                                                                                                            
                                                                                                                                                                
                                                                                                                                                                
                                                                                                                                                                if (!v14) {
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl100
                                                                                                                                                            
                                                                                                                                                                v17 = SpeedHelper5.l.player.isInLava();
                                                                                                                                                            
                                                                                                                                                                
                                                                                                                                                                
                                                                                                                                                                if (!v17) break block334;
                                                                                                                                                            
lbl100:
                                                                                                                                                                // 3 sources

                                                                                                                                                                v20 = new Object[2];
                                                                                                                                                                v20[1] = "FB";
                                                                                                                                                                v20[0] = var23_13;
                                                                                                                                                                ZkmStringPool.a("r", (Object)v20, (long)3249678685090659303L, (long)var2_3);
                                                                                                                                                                return;
                                                                                                                                                            
                                                                                                                                                            }
                                                                                                                                                            
                                                                                                                                                            
                                                                                                                                                            if (this.a.F.a().booleanValue()) break block335;
                                                                                                                                                        
                                                                                                                                                            v23 = new Object[2];
                                                                                                                                                            v23[1] = WebBlock.class;
                                                                                                                                                            v23[0] = var29_16;
                                                                                                                                                            v24 = ClientComponent94.o(v23);
                                                                                                                                                            ** GOTO lbl124
                                                                                                                                                        
                                                                                                                                                        }
                                                                                                                                                        v29 = new Object[1];
                                                                                                                                                        v29[0] = var5_4;
                                                                                                                                                        
                                                                                                                                                        
                                                                                                                                                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)3321371412876038092L, (long)var2_3) == false) break block336;
                                                                                                                                                    
                                                                                                                                                        v31 = new Object[2];
                                                                                                                                                        v31[1] = "FL";
                                                                                                                                                        v31[0] = var23_13;
                                                                                                                                                        ZkmStringPool.a("r", (Object)v31, (long)3249678685090659303L, (long)var2_3);
                                                                                                                                                        return;
                                                                                                                                                    
                                                                                                                                                    }
                                                                                                                                                    
                                                                                                                                                    
                                                                                                                                                    if (!SpeedHelper5.l.player.onGround()) break block337;
                                                                                                                                                
                                                                                                                                                    this.j = SpeedHelper5.l.player.getY();
                                                                                                                                                
                                                                                                                                                }
                                                                                                                                                
                                                                                                                                                
                                                                                                                                                if (!(SpeedHelper5.l.player.fallDistance > 2.0)) break block338;
                                                                                                                                            
                                                                                                                                                v36 = new Object[2];
                                                                                                                                                v36[1] = "2F";
                                                                                                                                                v36[0] = var23_13;
                                                                                                                                                ZkmStringPool.a("r", (Object)v36, (long)3249678685090659303L, (long)var2_3);
                                                                                                                                                v37 = new Object[1];
                                                                                                                                                v37[0] = var25_14;
                                                                                                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)3124532014390861410L, (long)var2_3);
                                                                                                                                                return;
                                                                                                                                            
                                                                                                                                            }
                                                                                                                                            
                                                                                                                                            v39 = new Object[1];
                                                                                                                                            v39[0] = var9_6;
                                                                                                                                            v40 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)3369951501785458813L, (long)var2_3);
                                                                                                                                        
                                                                                                                                            
                                                                                                                                            if (v40 == false) break block339;
                                                                                                                                            v42 = new Object[2];
                                                                                                                                            v42[1] = "TB";
                                                                                                                                            v42[0] = var23_13;
                                                                                                                                            ZkmStringPool.a("r", (Object)v42, (long)3249678685090659303L, (long)var2_3);
                                                                                                                                            v43 = this;
                                                                                                                                        
                                                                                                                                            v45 = new Object[1];
                                                                                                                                            v45[0] = var25_14;
                                                                                                                                            ZkmStringPool.a("\u00fd", (Object)v43, (Object)v45, (long)3124532014390861410L, (long)var2_3);
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                        var34_19 = var4_2.e.x;
                                                                                                                                        var36_20 = var4_2.e.y;
                                                                                                                                        var38_21 = var4_2.e.z;
                                                                                                                                        
                                                                                                                                        if (ZkmStringPool.a("\u00fd", (Object)AutoWalk.x, (Object)new Object[0], (long)3327280398881195953L, (long)var2_3) == false) break block340;
                                                                                                                                        ** GOTO lbl221
                                                                                                                                    
                                                                                                                                        
                                                                                                                                        
                                                                                                                                        if (v47.z.a() == KeyInputMode.Baritone) break block340;
                                                                                                                                    
                                                                                                                                        v50 = AutoWalk.x;
                                                                                                                                    
                                                                                                                                        
                                                                                                                                        if (!v50.y.a().booleanValue()) break block341;
                                                                                                                                        v52 = -1.0f;
                                                                                                                                        break block342;
                                                                                                                                    
                                                                                                                                    }
                                                                                                                                    v52 = 1.0f;
                                                                                                                                    break block342;
                                                                                                                                }
                                                                                                                                v52 = SpeedHelper5.l.player.input.getMoveVector().y;
                                                                                                                            }
                                                                                                                            var40_22 = v52;
                                                                                                                            
                                                                                                                            if (!this.a.L.a().booleanValue()) ** GOTO lbl785
                                                                                                                            ** GOTO lbl254
                                                                                                                        
                                                                                                                            
                                                                                                                            
                                                                                                                            if (!v61) break block343;
                                                                                                                        
                                                                                                                            v64 = this.a;
                                                                                                                            ** GOTO lbl295
                                                                                                                        
                                                                                                                            v69 = new Object[4];
                                                                                                                            v69[3] = var17_10;
                                                                                                                            v69[2] = 1.440000057220459;
                                                                                                                            v69[1] = 10;
                                                                                                                            v69[0] = v67;
                                                                                                                            ModuleHelper5.a(v69);
                                                                                                                        }
                                                                                                                        SpeedHelper5.l.player.setDeltaMovement(SpeedHelper5.l.player.getDeltaMovement().x * 1.0199999809265137, SpeedHelper5.l.player.getDeltaMovement().y, SpeedHelper5.l.player.getDeltaMovement().z * 1.0199999809265137);
                                                                                                                    }
                                                                                                                    
                                                                                                                    
                                                                                                                    if (!SpeedHelper5.l.player.onGround()) break block345;
                                                                                                                
                                                                                                                    v71 = new Object[1];
                                                                                                                    v71[0] = var15_9;
                                                                                                                    v72 = ClientComponent94.m(v71);
                                                                                                                    ** GOTO lbl330
                                                                                                                
                                                                                                                }
                                                                                                                
                                                                                                                v77 = new Object[1];
                                                                                                                v77[0] = SpeedHelper5.l.player.getY() - (double)((int)SpeedHelper5.l.player.getY());
                                                                                                                v78 = new Object[1];
                                                                                                                v78[0] = 0.138;
                                                                                                                cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v77, (long)3222332964264747234L, (long)var2_3) - ZkmStringPool.a("\u00fd", (Object)this, (Object)v78, (long)3222332964264747234L, (long)var2_3);
                                                                                                                v79 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                                                                                            
                                                                                                                if (v79 == false) {
                                                                                                                    SpeedHelper5.l.player.setDeltaMovement(SpeedHelper5.l.player.getDeltaMovement().x, SpeedHelper5.l.player.getDeltaMovement().y - 0.08, SpeedHelper5.l.player.getDeltaMovement().z);
                                                                                                                    var36_20 -= 0.09316090325960147;
                                                                                                                    SpeedHelper5.l.player.setPosRaw(SpeedHelper5.l.player.getX(), SpeedHelper5.l.player.getY() - 0.09316090325960147, SpeedHelper5.l.player.getZ());
                                                                                                                    v81 = new Object[2];
                                                                                                                    v81[1] = "STCT";
                                                                                                                    v81[0] = var23_13;
                                                                                                                    ZkmStringPool.a("r", (Object)v81, (long)3249678685090659303L, (long)var2_3);
                                                                                                                }
                                                                                                                var41_23 = var36_20;
                                                                                                                var43_26 = false;
                                                                                                                
                                                                                                                if (this.b != 1) ** GOTO lbl414
                                                                                                                ** GOTO lbl375
                                                                                                            
                                                                                                                
                                                                                                                
                                                                                                                if (v86 != false) {
                                                                                                                }
                                                                                                                ** GOTO lbl414
                                                                                                            
lbl400:
                                                                                                                // 2 sources

                                                                                                                this.b = 2;
                                                                                                                v89 = new Object[1];
                                                                                                                v89[0] = var19_11;
                                                                                                                this.d = 1.38 * ClientComponent94.a(v89) - 0.01;
                                                                                                                v90 = new Object[2];
                                                                                                                v90[1] = "S1T2";
                                                                                                                v90[0] = var23_13;
                                                                                                                ZkmStringPool.a("r", (Object)v90, (long)3249678685090659303L, (long)var2_3);
                                                                                                                break block346;
                                                                                                            
                                                                                                                
                                                                                                                if (v92 == 2) {
                                                                                                                }
                                                                                                                ** GOTO lbl450
                                                                                                            
                                                                                                                this.b = 3;
                                                                                                                var43_26 = true;
                                                                                                                v95 = new Object[2];
                                                                                                                v95[1] = var11_7;
                                                                                                                v95[0] = 0.399399995803833;
                                                                                                                var36_20 = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v95, (long)3304299281121467478L, (long)var2_3);
                                                                                                                
                                                                                                                v96 = new Object[1];
                                                                                                                v96[0] = var13_8;
                                                                                                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v96, (long)3345052123316162283L, (long)var2_3) != false) break block347;
                                                                                                            
                                                                                                                var36_20 = 0.2;
                                                                                                            }
                                                                                                            
                                                                                                            this.d *= 2.149;
                                                                                                            v98 = new Object[2];
                                                                                                            v98[1] = "S2T3";
                                                                                                            v98[0] = var23_13;
                                                                                                            ZkmStringPool.a("r", (Object)v98, (long)3249678685090659303L, (long)var2_3);
                                                                                                            break block346;
lbl450:
                                                                                                            // 1 sources

                                                                                                            v99 = this.b;
                                                                                                            ** GOTO lbl455
                                                                                                        
                                                                                                            if (v99 != v101) ** GOTO lbl473
                                                                                                            this.b = 4;
                                                                                                            v103 = new Object[1];
                                                                                                            v103[0] = var19_11;
                                                                                                            var44_27 = 0.66 * (this.d - ClientComponent94.a(v103));
                                                                                                            
                                                                                                            this.d -= var44_27;
                                                                                                            v104 = new Object[2];
                                                                                                            v104[1] = "S3T4";
                                                                                                            v104[0] = var23_13;
                                                                                                            ZkmStringPool.a("r", (Object)v104, (long)3249678685090659303L, (long)var2_3);
                                                                                                            break block346;
lbl473:
                                                                                                            // 1 sources

                                                                                                            v105 = SpeedHelper5.l.level.noCollision(SpeedHelper5.l.player.getBoundingBox().move(0.0, SpeedHelper5.l.player.getDeltaMovement().y, 0.0));
                                                                                                        
                                                                                                            
                                                                                                            
                                                                                                            if (v105) {
                                                                                                            }
                                                                                                            ** GOTO lbl490
                                                                                                        
                                                                                                            v108 = SpeedHelper5.l.player.verticalCollision;
                                                                                                        
                                                                                                            
                                                                                                            if (!v108) break block348;
lbl490:
                                                                                                            // 2 sources

                                                                                                            this.b = 1;
                                                                                                            v110 = new Object[2];
                                                                                                            v110[1] = "S4T1";
                                                                                                            v110[0] = var23_13;
                                                                                                            ZkmStringPool.a("r", (Object)v110, (long)3249678685090659303L, (long)var2_3);
                                                                                                        
                                                                                                        }
                                                                                                        v112 = new Object[2];
                                                                                                        v112[1] = "S4";
                                                                                                        v112[0] = var23_13;
                                                                                                        ZkmStringPool.a("r", (Object)v112, (long)3249678685090659303L, (long)var2_3);
                                                                                                        this.d -= this.d / 159.0;
                                                                                                    }
                                                                                                    
                                                                                                    v113 = new Object[1];
                                                                                                    v113[0] = var19_11;
                                                                                                    this.d = Math.max(this.d, ClientComponent94.a(v113));
                                                                                                    v114 = this;
                                                                                                    if (!(v114.h > 0.0)) ** GOTO lbl552
                                                                                                    ** GOTO lbl518
                                                                                                
                                                                                                    
                                                                                                    v126 = this.d;
                                                                                                    v127 = this.g > 25 ? 0.449 : 0.433;
                                                                                                
                                                                                                    v124.d = Math.min(v126, v127);
                                                                                                }
                                                                                                var44_28 = var40_22;
                                                                                                var45_29 = SpeedHelper5.l.player.input.getMoveVector().x;
                                                                                                var46_30 = SpeedHelper5.l.player.getYRot();
                                                                                                
                                                                                                if (++this.g <= 50) break block350;
                                                                                                ** GOTO lbl572
                                                                                            
                                                                                            }
                                                                                            
                                                                                            
                                                                                            if (var44_28 == 0.0f) {
                                                                                            }
                                                                                            ** GOTO lbl599
                                                                                        
                                                                                            cfr_temp_3 = var45_29 - 0.0f;
                                                                                            v132 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
                                                                                            ** GOTO lbl590
                                                                                        
                                                                                            var34_19 = 0.0;
                                                                                            var38_21 = 0.0;
                                                                                            
                                                                                            break block351;
lbl599:
                                                                                            // 2 sources

                                                                                            v135 = var44_28;
                                                                                            v136 = 0.0f;
                                                                                            ** GOTO lbl605
                                                                                        
                                                                                            
                                                                                            if (v138 == false) break block351;
                                                                                            cfr_temp_5 = var45_29 - 1.0f;
                                                                                            v140 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 > 0.0f ? 1 : -1);
                                                                                            ** GOTO lbl618
                                                                                        
                                                                                            v147 = -45;
                                                                                            break block368;
                                                                                        }
                                                                                        v147 = 45;
                                                                                    }
                                                                                    var46_30 = v143 + (float)v147;
                                                                                    var45_29 = 0.0f;
                                                                                    
                                                                                    break block353;
lbl645:
                                                                                    // 1 sources

                                                                                    cfr_temp_7 = var45_29 - -1.0f;
                                                                                    v148 = cfr_temp_7 == 0.0f ? 0 : (cfr_temp_7 < 0.0f ? -1 : 1);
                                                                                
                                                                                    
                                                                                    
                                                                                    if (v148 > 0) break block353;
                                                                                
                                                                                    v151 = var46_30;
                                                                                    cfr_temp_8 = var44_28 - 0.0f;
                                                                                    v152 = cfr_temp_8 == 0.0f ? 0 : (cfr_temp_8 > 0.0f ? 1 : -1);
                                                                                    ** GOTO lbl663
                                                                                
                                                                                    v155 = 45;
                                                                                    break block369;
                                                                                }
                                                                                v155 = -45;
                                                                            }
                                                                            var46_30 = v151 + (float)v155;
                                                                            var45_29 = 0.0f;
                                                                        }
                                                                        
                                                                        if (var44_28 > 0.0f) {
                                                                        }
                                                                        ** GOTO lbl684
                                                                    
                                                                        var44_28 = 1.0f;
                                                                        
                                                                        break block351;
lbl684:
                                                                        // 1 sources

                                                                        v157 = var44_28;
                                                                        v158 = 0.0f;
                                                                        ** GOTO lbl690
                                                                    
                                                                        if (v160 < 0) {
                                                                            var44_28 = -1.0f;
                                                                        }
                                                                    }
                                                                    var47_31 = (float)Math.sqrt(var44_28 * var44_28 + var45_29 * var45_29);
                                                                    
                                                                    if (!(var47_31 > 1.0f)) break block355;
                                                                
                                                                    var44_28 /= var47_31;
                                                                    var45_29 /= var47_31;
                                                                }
                                                                var48_32 = Math.cos(Math.toRadians(var46_30 + 90.0f));
                                                                var50_33 = Math.sin(Math.toRadians(var46_30 + 90.0f));
                                                                var34_19 = (double)var44_28 * this.d * var48_32 + (double)var45_29 * this.d * var50_33;
                                                                var38_21 = (double)var44_28 * this.d * var50_33 - (double)var45_29 * this.d * var48_32;
                                                                
                                                                if (var44_28 != 0.0f) break block356;
                                                                ** GOTO lbl717
                                                            
                                                                var34_19 = 0.0;
                                                                var38_21 = 0.0;
                                                            }
                                                            v167 = new Object[2];
                                                            v167[1] = new Vec3(var34_19, var36_20, var38_21);
                                                            v167[0] = var31_17;
                                                            
                                                            
                                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v167, (long)3194780443916571626L, (long)var2_3) == false) break block357;
                                                        
                                                            v169 = var43_26;
                                                            ** GOTO lbl747
                                                        
                                                            var43_26 = false;
                                                            var36_20 = var41_23;
                                                            this.b = 4;
                                                        }
                                                        v172 = new Object[1];
                                                        v172[0] = var19_11;
                                                        var52_34 = ClientComponent94.a(v172);
                                                        var54_35 = Math.sqrt(var34_19 * var34_19 + var38_21 * var38_21);
                                                        
                                                        if (!(var54_35 > var52_34)) break block359;
                                                    
                                                        var34_19 *= var52_34 / var54_35;
                                                        var38_21 *= var52_34 / var54_35;
                                                    }
                                                    this.d = Math.min(this.d, var52_34);
                                                    v174 = new Object[2];
                                                    v174[1] = "STEP";
                                                    v174[0] = var23_13;
                                                    ZkmStringPool.a("r", (Object)v174, (long)3249678685090659303L, (long)var2_3);
                                                }
                                                
                                                if (var43_26) {
                                                    Bootstrap.d.post(SingletonHolder3.a(new Object[0]));
                                                    SpeedHelper5.l.player.setDeltaMovement(SpeedHelper5.l.player.getDeltaMovement().x, var36_20, SpeedHelper5.l.player.getDeltaMovement().z);
                                                }
                                            
                                                
                                                break block360;
lbl785:
                                                // 1 sources

                                                v176 = this.b;
                                            
                                                
                                                if (v176 != 1) ** GOTO lbl821
                                                ** GOTO lbl795
                                            
                                                
                                                
                                                if (v185 == 2) {
                                                }
                                                ** GOTO lbl891
                                            
                                                cfr_temp_13 = var40_22 - 0.0f;
                                                v188 = cfr_temp_13 == 0.0f ? 0 : (cfr_temp_13 > 0.0f ? 1 : -1);
                                                ** GOTO lbl838
                                            
                                                
                                                if (v191 != false) {
                                                }
                                                ** GOTO lbl891
                                            
                                            }
                                            v194 = new Object[2];
                                            v194[1] = var11_7;
                                            v194[0] = 0.3999;
                                            var41_24 = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v194, (long)3304299281121467478L, (long)var2_3);
                                            
                                            Bootstrap.d.post(SingletonHolder3.a(new Object[0]));
                                            v195 = new Object[1];
                                            v195[0] = var13_8;
                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v195, (long)3345052123316162283L, (long)var2_3) != false) break block362;
                                        
                                            var41_24 = 0.2;
                                        }
                                        SpeedHelper5.l.player.setDeltaMovement(new Vec3(SpeedHelper5.l.player.getDeltaMovement().x, var41_24, SpeedHelper5.l.player.getDeltaMovement().z));
                                        var36_20 = var41_24;
                                        v197 = this;
                                        
                                        v198 = v197;
                                        v199 = v197.c;
                                        v200 = this.e != false ? 1.6835 * (double)this.a.A.a(new Object[0]).floatValue() : 1.395 * (double)this.a.A.a(new Object[0]).floatValue();
                                    
                                        
                                        v198.c = v199 * v200;
                                        v202 = new Object[2];
                                        v202[1] = "X2";
                                        v202[0] = var23_13;
                                        ZkmStringPool.a("r", (Object)v202, (long)3249678685090659303L, (long)var2_3);
                                        break block363;
lbl891:
                                        // 2 sources

                                        v203 = this.b;
                                    
                                        
                                        v205 = 3;
                                    
                                        if (v203 != v205) ** GOTO lbl925
                                        v207 = new Object[1];
                                        v207[0] = var19_11;
                                        var41_24 = 0.66 * (this.d - ClientComponent94.a(v207));
                                        
                                        this.c = this.d - var41_24;
                                        v208 = this;
                                        if (this.e) break block364;
                                    
                                        v210 = true;
                                        break block370;
                                    }
                                    v210 = false;
                                }
                                
                                v208.e = v210;
                                v211 = new Object[2];
                                v211[1] = "X3";
                                v211[0] = var23_13;
                                ZkmStringPool.a("r", (Object)v211, (long)3249678685090659303L, (long)var2_3);
                                break block363;
lbl925:
                                // 1 sources

                                v212 = SpeedHelper5.l.level.noCollision(SpeedHelper5.l.player.getBoundingBox().move(0.0, SpeedHelper5.l.player.getDeltaMovement().y, 0.0));
                            
                                
                                
                                if (v212) {
                                }
                                ** GOTO lbl947
                            
                                v215 = SpeedHelper5.l.player.verticalCollision;
                                ** GOTO lbl941
                            
                                
                                if (v220 <= 0) break block365;
                                v222 = this;
                                cfr_temp_15 = var40_22 - 0.0f;
                                v223 = cfr_temp_15 == 0.0f ? 0 : (cfr_temp_15 > 0.0f ? 1 : -1);
                                ** GOTO lbl966
                            
                                
                                if (v226 != false) break block366;
                            
                                v229 = 0;
                                break block371;
                            }
                            v229 = 1;
                        }
                        v222.b = v229;
                    }
                    
                    this.c = this.d - this.d / 159.0;
                    v230 = new Object[2];
                    v230[1] = "X1";
                    v230[0] = var23_13;
                    ZkmStringPool.a("r", (Object)v230, (long)3249678685090659303L, (long)var2_3);
                    break block363;
lbl997:
                    // 1 sources

                    v231 = new Object[2];
                    v231[1] = "X4";
                    v231[0] = var23_13;
                    ZkmStringPool.a("r", (Object)v231, (long)3249678685090659303L, (long)var2_3);
                    v232 = new Object[1];
                    v232[0] = var19_11;
                    this.c = 1.35 * ClientComponent94.a(v232) - 0.01;
                
                }
                
                v234 = new Object[1];
                v234[0] = var19_11;
                this.c = Math.max(this.c, ClientComponent94.a(v234));
                v235 = this.h;
                if (!(v235 > 0.0)) break block367;
                ** GOTO lbl1021
            
            }
            v245 = new Object[2];
            v245[1] = var27_15;
            v245[0] = this.c;
            var41_25 = ClientComponent94.a(v245);
            var34_19 = var41_25.x;
            var38_21 = var41_25.z;
            
            if (var40_22 != 0.0f) ** GOTO lbl1076
            ** GOTO lbl1069
        
            
            if (v247 == false) break block360;
lbl1076:
            // 2 sources

            ++this.b;
        
        }
        var4_2.e = new Vec3(var34_19, var36_20, var38_21);
        var4_2.f = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] objectArray) {
        block17: {
            long l;
            long l2;
            long l3;
            block16: {
                boolean bl;
                long l4;
                block15: {
                    boolean bl2;
                    l3 = (Long)objectArray[0];
                    ModuleState20 moduleState20 = (ModuleState20)objectArray[1];
                    long l5 = l3;
                    l2 = l5 ^ 0x27568F7BADE0L;
                    l = l5 ^ 0x85E399FBFE1L;
                    long l6 = l5 ^ 0x372A6B0ABA70L;
                    l4 = l5 ^ 0x5365D2C8818EL;
                    CallSite callSite = ZkmStringPool.a("r", (long)8323387219902984600L, (long)l3);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    bl2 = ClientComponent94.m(objectArray2);
                
                    {
                        if (bl2) break block15;
                    }
                    this.c = 0.0;
                    SpeedHelper5.l.player.setDeltaMovement(0.0, SpeedHelper5.l.player.getDeltaMovement().y, 0.0);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = this.a;
                    objectArray3[0] = l2;
                    ModuleHelper5.b(objectArray3);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = "Z1";
                    objectArray4[0] = l;
                    ZkmStringPool.a("r", (Object)objectArray4, (long)8092506443895858864L, (long)l3);
                    break block17;
                }
                
                bl = this.a.B.a();
            
                
                if (!bl) break block16;
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = l4;
                objectArray5[2] = this.a.C.a(new Object[0]) + 5.0E-4;
                objectArray5[1] = 69;
                objectArray5[0] = this.a;
                ModuleHelper5.a(objectArray5);
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = "Z2";
                objectArray6[0] = l;
                ZkmStringPool.a("r", (Object)objectArray6, (long)8092506443895858864L, (long)l3);
                break block17;
            
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = this.a;
            objectArray7[0] = l2;
            ModuleHelper5.b(objectArray7);
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = "Z3";
            objectArray8[0] = l;
            ZkmStringPool.a("r", (Object)objectArray8, (long)8092506443895858864L, (long)l3);
        }
        double d = SpeedHelper5.l.player.getX() - SpeedHelper5.l.player.xo;
        double d2 = SpeedHelper5.l.player.getZ() - SpeedHelper5.l.player.zo;
        this.d = Math.sqrt(d * d + d2 * d2);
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void h(Object[] objectArray) {
        Object object;
        long l;
        long l2;
        block7: {
            BooleanState booleanState = (BooleanState)objectArray[0];
            l2 = (Long)objectArray[1];
            long l3 = l2;
            long l4 = l3 ^ 0x7BA014687A2CL;
            l = l3 ^ 0x2A7434951EE0L;
            long l5 = l3 ^ 0x150066001B71L;
            CallSite callSite = ZkmStringPool.a("r", (long)-3277566398672580455L, (long)l2);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3273504411947002837L, (long)l2);
            if (callSite != null) break block7;
        
            {
                if (object == false) return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l5;
            object = ClientComponent94.m(objectArray3);
        }
        
        if (object == false) return;
        booleanState.f = true;
        SpeedHelper5.l.player.setSprinting(true);
        ((LivingEntityAccessor)SpeedHelper5.l.player).setJumpCooldown(0);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = "M2B";
        objectArray4[0] = l;
        ZkmStringPool.a("r", (Object)objectArray4, (long)-3364336711068661839L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = k ^ l;
            callSite = ZkmStringPool.a("r", (long)-8212080899025335278L, (long)l);
            
            bl = SpeedHelper5.l.level.noCollision(SpeedHelper5.l.player.getBoundingBox().setMinY(this.j + 2.0).setMaxY(this.j + 2.21));
            if (callSite != null) break block7;
        
            {
                if (bl) return false;
            }
            bl = SpeedHelper5.l.level.noCollision(SpeedHelper5.l.player.getBoundingBox().setMinY(this.j).setMaxY(this.j + 1.8));
        }
        
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        Vec3 vec3;
        long l;
        block10: {
            double d;
            CallSite callSite;
            block9: {
                l = (Long)objectArray[0];
                vec3 = (Vec3)objectArray[1];
                l = k ^ l;
                callSite = ZkmStringPool.a("r", (long)-8527629983363363907L, (long)l);
                
                double d2 = vec3.x - 0.0;
                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite != null) break block9;
            
                {
                    if (d != false) break block10;
                }
                double d3 = vec3.z - 0.0;
                d = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
            }
            
            if (callSite != null) return (boolean)d;
            if (d != false) break block10;
        
            d = 0.0;
            return (boolean)d;
        }
        AABB aABB = SpeedHelper5.l.player.getBoundingBox();
        Vec3 vec32 = Entity.collideBoundingBox((Entity)SpeedHelper5.l.player, (Vec3)vec3, (AABB)aABB, (Level)SpeedHelper5.l.level, (List)SpeedHelper5.l.level.getEntityCollisions((Entity)SpeedHelper5.l.player, aABB.expandTowards(vec3)));
        Vec3 vec33 = ((EntityAccessor)SpeedHelper5.l.player).callCollide(vec3);
        
        if (!(vec33.y - vec32.y > 1.0E-7)) return false;
        return true;
    
    }

    private double b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BigDecimal bigDecimal = new BigDecimal(d);
        bigDecimal = bigDecimal.setScale(3, RoundingMode.HALF_UP);
        return bigDecimal.doubleValue();
    }

    private static String a(byte[] byArray) {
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

