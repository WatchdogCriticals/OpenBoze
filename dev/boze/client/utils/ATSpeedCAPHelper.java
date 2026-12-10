/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.enums.VanillaSteerMode;
import dev.boze.client.gui.components.ClientComponent107;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent97;
import dev.boze.client.gui.components.ClientComponent98;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.ElytraHelper3;
import dev.boze.client.utils.EntityHelper10;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.VectorHelper7;
import dev.boze.client.utils.data.ClientData45;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ATSpeedCAPHelper
extends ElytraHelper3 {
    private final ClientComponent97 q;
    private float r;
    private float s;
    private boolean t;
    private float u;
    private float v;
    private boolean w;
    private boolean x;
    private boolean y;
    private int z;
    private VanillaSteerMode A;
    private Vec3 B;
    private boolean C;
    private float D;
    private float E;
    private boolean F;
    private int G;
    private float H;
    private boolean I;
    private boolean J;
    private int K;
    private double L;
    private int M;
    private float N;
    private int O;
    private final double[] P;
    private final float[] Q;
    private final double[] R;
    private final double[] S;
    private final float[] T;
    private int U;
    private int V;
    private static final long X = 53083618043599L;
    private static final Map eb = new HashMap(13);

    public ATSpeedCAPHelper(ElytraFly elytraFly, long l) {
        long l2 = (l = X ^ l) ^ 0x66A7E79CE7E2L;
        super(elytraFly);
        this.q = new ClientComponent97(ElytraFly::a, l2);
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = -1;
        this.A = VanillaSteerMode.Off;
        this.M = -1;
        this.O = -100;
        this.P = new double[8];
        this.Q = new float[8];
        this.R = new double[8];
        this.S = new double[8];
        this.T = new float[8];
        this.U = 0;
        this.V = 0;
    }

    @Override
    public boolean f(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        
        bl = this.a.y.a() == CreativeControlMode.GrimRocket;
    
        return bl;
    }

    @Override
    public int a(Object[] objectArray) {
        return this.a.am.a(new Object[0]);
    }

    @Override
    public boolean h(Object[] objectArray) {
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] var1_1) {
        block36: {
            block38: {
                block37: {
                    block35: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2;
                        var4_3 = v0 ^ 67956266646133L;
                        var6_4 = v0 ^ 18027330168015L;
                        var8_5 = ZkmStringPool.a("r", (long)-8280274112511074136L, (long)var2_2);
                        
                        v1 = new Object[1];
                        v1[0] = var6_4;
                        v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-8137800304190766163L, (long)var2_2);
                        if (var8_5 != false) return (boolean)v2 /* !! */ ;
                    
                        {
                            if (v2 /* !! */  == false) break block35;
                            v2 /* !! */  = (CallSite)this.z;
                        }
                        if (var2_2 <= 0L) return (boolean)v2 /* !! */ ;
                        if (v2 /* !! */  != ATSpeedCAPHelper.l.player.tickCount) break block35;
                        if (this.A == VanillaSteerMode.Brake) break block37;
                        v11 = this;
                        if (var2_2 < 0L) break block38;
                        if (v11.A == VanillaSteerMode.Freeze) break block37;
                    }
                    v2 /* !! */  = (CallSite)true;
                    return (boolean)v2 /* !! */ ;
                }
                v11 = this;
            }
            
            v12 = v11.F;
            v13 = var8_5;
            if (var2_2 > 0L) {
                if (v13 != false) break block36;
            }
            ** GOTO lbl72
        
            {
                if (v12 == false) return false;
            }
            v16 = new Object[1];
            v16[0] = var4_3;
            v12 = this.q.d(v16);
        }
        
        v13 = var8_5;
lbl72:
        // 2 sources

        if (v13 != false) return v12;
        if (v12 == false) return false;
        return true;
    
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x3CDD82AD90E1L;
        long l4 = l2 ^ 0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        super.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)7851060568251820346L, (long)l);
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x4971B0CCF951L;
        long l4 = l2 ^ 0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        super.b(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)379679306405150858L, (long)l);
    }

    private void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = X ^ l) ^ 0x6F0EDD72FAE8L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.q.a(objectArray2);
        this.t = false;
        this.k = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = -1;
        this.A = VanillaSteerMode.Off;
        this.B = null;
        this.C = false;
        this.F = false;
        this.I = false;
        this.O = -100;
        this.M = -1;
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
        block62: {
            block63: {
                block59: {
                    block60: {
                        block61: {
                            block57: {
                                block58: {
                                    block55: {
                                        block56: {
                                            block52: {
                                                block53: {
                                                    block54: {
                                                        var3_2 = (Long)var1_1[0];
                                                        var2_3 = (PlayerHelper3)var1_1[1];
                                                        v0 = var3_2;
                                                        var5_4 = v0 ^ 93187985559859L;
                                                        var7_5 = v0 ^ 119680100782536L;
                                                        var9_6 = v0 ^ 39625176904291L;
                                                        v1 = v0 ^ 91817456330323L;
                                                        var11_7 = v1 >>> 32;
                                                        var13_8 = (int)(v1 << 32 >>> 32);
                                                        var14_9 = v0 ^ 126640105814446L;
                                                        var16_10 = ZkmStringPool.a("r", (long)1998114977879275012L, (long)var3_2);
                                                        
                                                        v2 = this;
                                                        if (var16_10 != false) break block52;
                                                    
                                                        {
                                                            v7 = new Object[1];
                                                            v7[0] = var9_6;
                                                            if (ZkmStringPool.a("\u00fd", (Object)v2, (Object)v7, (long)1854513077969442049L, (long)var3_2) == false) break block53;
                                                            v8 = new Object[1];
                                                            v8[0] = var5_4;
                                                            v9 = ClientComponent80.a(v8);
                                                            v10 = var16_10;
                                                            if (var3_2 <= 0L) ** GOTO lbl46
                                                            if (v10 != false) break block54;
                                                        }
                                                        if (v9 == false) break block53;
                                                        v9 = ATSpeedCAPHelper.l.player.isFallFlying();
                                                    }
                                                    
                                                    v10 = var16_10;
lbl46:
                                                    // 2 sources

                                                    if (var3_2 >= 0L) {
                                                        if (v10 != false) break block55;
                                                    }
                                                    ** GOTO lbl76
                                                
                                                    {
                                                        if (v9 != false) break block56;
                                                    }
                                                }
                                                v13 = new Object[1];
                                                v13[0] = var14_9;
                                                this.q.a(v13);
                                                this.C = false;
                                                v2 = this;
                                            }
                                            v2.F = false;
                                            return;
                                        }
                                        v14 = new Object[2];
                                        v14[1] = var13_8;
                                        v14[0] = var11_7;
                                        this.q.b(v14);
                                        v9 = this.k;
                                    }
                                    
                                    v10 = var16_10;
lbl76:
                                    // 2 sources

                                    if (v10 != false) break block57;
                                
                                    {
                                        if (v9 == false) break block58;
                                        if (this.x) break block58;
                                    }
                                    v23 = new Object[1];
                                    v23[0] = var7_5;
                                    if (this.q.a(v23)) break block58;
                                    cfr_temp_0 = this.q.a(new Object[0]).length() - 1.7;
                                    v9 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var3_2 <= 0L) break block57;
                                    if (v9 < 0) {
                                        v24 = new Object[2];
                                        v24[1] = Float.valueOf(ATSpeedCAPHelper.l.player.getYRot());
                                        v24[0] = Float.valueOf(ATSpeedCAPHelper.l.player.getXRot());
                                        this.q.c(new Object[]{VectorHelper7.a(v24).scale(1.7)});
                                    }
                                }
                                
                                this.x = this.k;
                                v25 = this;
                                v26 /* !! */  = var16_10;
                                if (var3_2 < 0L) break block59;
                                if (v26 /* !! */  != false) break block60;
                                v9 = v25.t;
                            
                            }
                            
                            if (var3_2 > 0L) {
                                if (v9 == false) break block61;
                            }
                            ** GOTO lbl141
                        
                            {
                                this.u = this.r;
                                this.v = this.s;
                                if (var3_2 <= 0L) break block62;
                                v9 = var16_10;
lbl141:
                                // 2 sources

                                if (v9 == false) break block63;
                            }
                        }
                        this.u = ClientComponent98.a(new Object[0]);
                        v25 = this;
                    }
                    v26 /* !! */  = (CallSite)false;
                }
                v25.v = ClientComponent98.b(new Object[v26 /* !! */ ]);
            }
            this.w = true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float a(Object[] var1_1) {
        block51: {
            block48: {
                block49: {
                    block45: {
                        block47: {
                            block46: {
                                block50: {
                                    var2_2 = (Long)var1_1[0];
                                    var2_2 = ATSpeedCAPHelper.X ^ var2_2;
                                    var5_3 = ATSpeedCAPHelper.l.player.getYRot();
                                    var4_4 = ZkmStringPool.a("r", (long)3837544981510985983L, (long)var2_2);
                                    
                                    cfr_temp_0 = this.i - 0.0f;
                                    v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                    if (var4_4 != false) break block45;
                                
                                    {
                                        if (v0 == false) ** GOTO lbl77
                                        cfr_temp_1 = this.j - 1.0f;
                                        v7 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                        v8 = var4_4;
                                        if (var2_2 <= 0L) ** GOTO lbl48
                                    }
                                    if (v8 != false || var2_2 <= 0L) break block50;
                                    if (v7 < 0) ** GOTO lbl40
                                    var5_3 = var5_3 + (this.i > 0.0f ? -45.0f : 45.0f);
                                    
                                    if (var2_2 >= 0L) {
                                        // empty if block
                                    }
                                    break block46;
lbl40:
                                    // 1 sources

                                    cfr_temp_2 = this.j - -1.0f;
                                    v7 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                
                                }
                                
                                v8 = var4_4;
lbl48:
                                // 2 sources

                                if (v8 != false) break block47;
                            
                                {
                                    if (v7 > 0) break block46;
                                    var5_3 = var5_3 + (this.i > 0.0f ? 45.0f : -45.0f);
                                }
                            }
                            
                            cfr_temp_3 = this.i - 0.0f;
                            v7 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                        
                        }
                        if (v7 >= 0) break block48;
                        v15 = var5_3 + 180.0f;
                        if (var2_2 <= 0L) break block51;
                        var5_3 = v15;
                        
                        break block48;
lbl77:
                        // 1 sources

                        cfr_temp_4 = this.j - 1.0f;
                        v0 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 > 0.0f ? 1 : -1);
                    
                    }
                    
                    if (var4_4 != false) break block49;
                    if (v0 >= 0) {
                    }
                    ** GOTO lbl-1000
                
                    v15 = var5_3 + -90.0f;
                    if (var2_2 >= 0L) {
                        var5_3 = v15;
                        
                        break block48;
                    
                    }
                    break block51;
lbl-1000:
                    // 1 sources

                    {
                        cfr_temp_5 = this.j - -1.0f;
                        v0 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 < 0.0f ? -1 : 1);
                    }
                }
                if (v0 <= 0) {
                    var5_3 += 90.0f;
                }
            }
            v15 = var5_3;
        }
        return Mth.wrapDegrees((float)v15);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float b(Object[] var1_1) {
        block134: {
            block132: {
                block133: {
                    block131: {
                        block128: {
                            block129: {
                                block130: {
                                    block126: {
                                        block127: {
                                            block125: {
                                                block124: {
                                                    block122: {
                                                        block123: {
                                                            block121: {
                                                                block136: {
                                                                    block118: {
                                                                        block119: {
                                                                            block120: {
                                                                                block117: {
                                                                                    block114: {
                                                                                        block135: {
                                                                                            block115: {
                                                                                                block116: {
                                                                                                    block113: {
                                                                                                        block111: {
                                                                                                            block112: {
                                                                                                                var4_2 = ((Float)var1_1[0]).floatValue();
                                                                                                                var2_3 = (Long)var1_1[1];
                                                                                                                v0 = var2_3 = ATSpeedCAPHelper.X ^ var2_3;
                                                                                                                var5_4 = v0 ^ 133837901707897L;
                                                                                                                var7_5 = v0 ^ 31985813167655L;
                                                                                                                var9_6 = ZkmStringPool.a("r", (long)-2682586007855827037L, (long)var2_3);
                                                                                                                
                                                                                                                v1 = this.M;
                                                                                                                if (var9_6 == false) break block111;
                                                                                                            
                                                                                                                {
                                                                                                                    if (v1 != ATSpeedCAPHelper.l.player.tickCount) break block112;
                                                                                                                    return this.N;
                                                                                                                }
                                                                                                            }
                                                                                                            this.M = ATSpeedCAPHelper.l.player.tickCount;
                                                                                                            v1 = (int)ATSpeedCAPHelper.l.options.keyJump.isDown();
                                                                                                        }
                                                                                                        var10_7 = v1;
                                                                                                        var11_8 = ATSpeedCAPHelper.l.options.keyShift.isDown();
                                                                                                        
                                                                                                        v4 = this;
                                                                                                        v5 /* !! */  = var9_6;
                                                                                                        if (var2_3 >= 0L) {
                                                                                                            if (v5 /* !! */  == false) break block113;
                                                                                                        }
                                                                                                        ** GOTO lbl44
                                                                                                    
                                                                                                        {
                                                                                                            if (v4.a.ah.a().booleanValue()) break block114;
                                                                                                        }
                                                                                                        this.I = false;
                                                                                                        v4 = this;
                                                                                                    }
                                                                                                    
                                                                                                    v5 /* !! */  = (CallSite)var10_7;
lbl44:
                                                                                                    // 2 sources

                                                                                                    if (var2_3 < 0L || var9_6 == false) break block115;
                                                                                                
                                                                                                    {
                                                                                                        if (v5 /* !! */  == false) break block116;
                                                                                                    }
                                                                                                    v10 = -this.a.H.a(new Object[0]).floatValue();
                                                                                                    break block135;
                                                                                                }
                                                                                                v5 /* !! */  = (CallSite)var11_8;
                                                                                            }
                                                                                            
                                                                                            v10 = v5 /* !! */  != false ? this.a.H.a(new Object[0]).floatValue() : 0.0f;
                                                                                        
                                                                                        }
                                                                                        v4.N = v10;
                                                                                        return this.N;
                                                                                    }
                                                                                    var12_9 = ATSpeedCAPHelper.l.player.getY();
                                                                                    var14_10 = (double)this.a.ai.a(new Object[0]).intValue() / 2.0;
                                                                                    
                                                                                    v12 = ATSpeedCAPHelper.l.player.tickCount - this.O;
                                                                                    v13 /* !! */  = var9_6;
                                                                                    if (var2_3 >= 0L) {
                                                                                        if (v13 /* !! */  == false) break block117;
                                                                                    }
                                                                                    ** GOTO lbl80
                                                                                
                                                                                    {
                                                                                        v13 /* !! */  = (CallSite)true;
lbl80:
                                                                                        // 2 sources

                                                                                        v12 = v12 > v13 /* !! */  ? 1 : 0;
                                                                                    }
                                                                                }
                                                                                var16_11 = v12;
                                                                                
                                                                                this.O = ATSpeedCAPHelper.l.player.tickCount;
                                                                                v16 = this;
                                                                                v17 /* !! */  = var9_6;
                                                                                if (var2_3 <= 0L) break block118;
                                                                                if (v17 /* !! */  == false) break block119;
                                                                            
                                                                                {
                                                                                    if (!v16.I) break block120;
                                                                                    v22 = var16_11;
                                                                                    v23 = var9_6;
                                                                                    if (var2_3 < 0L) ** GOTO lbl121
                                                                                    if (v23 == false) break block121;
                                                                                }
                                                                                if (v22 == 0) break block136;
                                                                            }
                                                                            this.I = true;
                                                                            this.L = var12_9;
                                                                            this.J = true;
                                                                            v16 = this;
                                                                        }
                                                                        v17 /* !! */  = (CallSite)false;
                                                                    }
                                                                    v16.K = (int)v17 /* !! */ ;
                                                                }
                                                                v22 = this.K;
                                                            }
                                                            
                                                            v23 = var9_6;
lbl121:
                                                            // 2 sources

                                                            if (var2_3 >= 0L) {
                                                                if (v23 == false) break block122;
                                                            }
                                                            ** GOTO lbl137
                                                        
                                                            {
                                                                if (v22 <= 0) break block123;
                                                            }
                                                            --this.K;
                                                        }
                                                        v22 = var10_7;
                                                    }
                                                    
                                                    v23 = var9_6;
lbl137:
                                                    // 2 sources

                                                    if (var2_3 > 0L) {
                                                        if (v23 == false) break block124;
                                                        if (v22 != 0) break block125;
                                                    }
                                                    ** GOTO lbl149
                                                
                                                    v22 = var11_8;
                                                }
                                                
                                                if (var2_3 <= 0L) break block126;
                                                v23 = var9_6;
lbl149:
                                                // 2 sources

                                                if (v23 == false) break block126;
                                                if (v22 == 0) break block127;
                                            
                                            }
                                            this.J = var11_8;
                                            this.L = var12_9;
                                            var17_12 = this.a.H.a(new Object[0]).floatValue();
                                            
                                            v28 = this;
                                            v29 = this.J != false ? var17_12 : -var17_12;
                                        
                                            v28.N = v29;
                                            return this.N;
                                        }
                                        
                                        v31 = this;
                                        if (var9_6 == false) break block128;
                                        v22 = v31.K;
                                    
                                    }
                                    
                                    if (var2_3 > 0L) {
                                        if (v22 != 0) break block129;
                                    }
                                    ** GOTO lbl200
                                
                                    {
                                        v22 = (int)this.J;
lbl200:
                                        // 2 sources

                                        if (var9_6 == false) break block130;
                                        if (v22 == 0) ** GOTO lbl-1000
                                    }
                                    cfr_temp_0 = var12_9 - (this.L - var14_10);
                                    v22 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var2_3 <= 0L) break block130;
                                    if (v22 > 0) ** GOTO lbl-1000
                                    this.J = false;
                                    break block129;
lbl-1000:
                                    // 2 sources

                                    {
                                        v31 = this;
                                        v40 /* !! */  = (int)var9_6;
                                        if (var2_3 <= 0L) break block131;
                                        if (v40 /* !! */  == 0) break block128;
                                    }
                                    v22 = (int)v31.J;
                                }
                                
                                if (var2_3 > 0L) {
                                    if (v22 != 0) break block129;
                                }
                                ** GOTO lbl226
                            
                                {
                                    cfr_temp_1 = var12_9 - (this.L + var14_10);
                                    v22 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
lbl226:
                                    // 2 sources

                                    if (v22 < 0) break block129;
                                }
                                this.J = true;
                            }
                            v31 = this;
                        }
                        v40 /* !! */  = this.a.ai.a(new Object[0]);
                    }
                    v43 = new Object[5];
                    v43[4] = 1.7;
                    v43[3] = (double)this.a.aj.a(new Object[0]);
                    v43[2] = Float.valueOf(var4_2);
                    v43[1] = (double)v40 /* !! */ ;
                    v43[0] = var5_4;
                    var17_13 = ZkmStringPool.a("\u00fd", (Object)v31, (Object)v43, (long)-2755575369925745652L, (long)var2_3);
                    
                    v44 = this.J != false ? var17_13 : -var17_13;
                
                    var18_14 = v44;
                    
                    v46 /* !! */  = var9_6;
                    if (var2_3 >= 0L) {
                        if (v46 /* !! */  == false) return (float)var18_14;
                    }
                    ** GOTO lbl271
                
                    {
                        v46 /* !! */  = (CallSite)var10_7;
lbl271:
                        // 2 sources

                        if (v46 /* !! */  != false) break block132;
                        v52 = var11_8;
                        if (var2_3 < 0L || var9_6 == false) break block133;
                    }
                    if (v52 != 0) break block132;
                    v52 = this.K;
                }
                
                if (v52 != 0) break block132;
            
                {
                    v57 = this;
                    v58 /* !! */  = (CallSite)var4_2;
                    if (var9_6 == false) break block134;
                    v59 = new Object[3];
                    v59[2] = Float.valueOf((float)var18_14);
                    v59[1] = Float.valueOf((float)v58 /* !! */ );
                    v59[0] = var7_5;
                    if (ZkmStringPool.a("\u00fd", (Object)v57, (Object)v59, (long)-2848207994875125801L, (long)var2_3) == false) break block132;
                }
                this.J = this.J == false;
                var18_14 = -var18_14;
                this.K = 0;
            }
            v57 = this;
            v58 /* !! */  = var18_14;
        }
        v57.N = (float)v58 /* !! */ ;
        return (float)var18_14;
    }

    private boolean j(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        float f2 = ((Float)objectArray[2]).floatValue();
        l = X ^ l;
        Vec3 vec3 = ATSpeedCAPHelper.l.player.getEyePosition();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(f);
        objectArray2[0] = Float.valueOf(f2);
        Vec3 vec32 = vec3.add(VectorHelper7.a(objectArray2).scale(40.0));
        ClipContext clipContext = new ClipContext(vec3, vec32, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)ATSpeedCAPHelper.l.player);
        
        bl = ATSpeedCAPHelper.l.level.clip(clipContext).getType() != HitResult.Type.MISS;
    
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float c(Object[] var1_1) {
        block60: {
            block61: {
                block62: {
                    block59: {
                        block54: {
                            block48: {
                                var7_2 = (Long)var1_1[0];
                                var9_3 = (Double)var1_1[1];
                                var2_4 = ((Float)var1_1[2]).floatValue();
                                var3_5 = (Double)var1_1[3];
                                var5_6 = (Double)var1_1[4];
                                v0 = var7_2 = ATSpeedCAPHelper.X ^ var7_2;
                                var11_7 = v0 ^ 26739145123489L;
                                var13_8 = v0 ^ 87707849711941L;
                                v1 = new Object[3];
                                v1[2] = Float.valueOf(90.0f);
                                v1[1] = Float.valueOf(var2_4);
                                v1[0] = var11_7;
                                var16_9 = ZkmStringPool.a("r", (Object)v1, (long)521945580307321966L, (long)var7_2);
                                var15_10 = ZkmStringPool.a("r", (long)319429794106878416L, (long)var7_2);
                                var17_11 = 0;
                                while (var17_11 < this.U) {
                                    block50: {
                                        block51: {
                                            block53: {
                                                block52: {
                                                    block49: {
                                                        
                                                        v2 = var9_3;
                                                        v3 = this.P[var17_11];
                                                        if (var7_2 < 0L) ** GOTO lbl37
                                                        v2 = Math.abs(v2 - v3);
lbl25:
                                                        // 2 sources

                                                        while (var15_10 == false) {
                                                            ** GOTO lbl-1000
                                                        }
                                                        break block48;
                                                    
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            v3 = 0.5;
lbl37:
                                                            // 2 sources

                                                            v7 = (cfr_temp_0 = v2 - v3) == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                            v8 = var15_10;
                                                            if (var7_2 <= 0L) ** GOTO lbl48
                                                            if (v8 != false) break block49;
                                                            if (var7_2 < 0L) break block50;
                                                            if (v7 >= 0) break block51;
                                                        }
                                                        cfr_temp_1 = Math.abs((float)(var16_9 - this.Q[var17_11])) - 5.625f;
                                                        v7 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                                                    }
                                                    
                                                    v8 = var15_10;
lbl48:
                                                    // 2 sources

                                                    if (var7_2 > 0L) {
                                                        if (v8 != false) break block52;
                                                    }
                                                    ** GOTO lbl64
                                                
                                                    {
                                                        if (v7 >= 0) break block51;
                                                    }
                                                    cfr_temp_2 = Math.abs(var3_5 - this.R[var17_11]) - 0.5;
                                                    v7 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                }
                                                
                                                if (var7_2 < 0L) break block53;
                                                v8 = var15_10;
lbl64:
                                                // 2 sources

                                                if (v8 != false) break block53;
                                            
                                                {
                                                    if (v7 >= 0) break block51;
                                                }
                                                cfr_temp_3 = Math.abs(var5_6 - this.S[var17_11]) - 0.005;
                                                v7 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                            }
                                            
                                            if (var7_2 < 0L) break block50;
                                            if (v7 < 0) {
                                                return this.T[var17_11];
                                            }
                                        
                                        }
                                        ++var17_11;
                                        v7 = (double)var15_10;
                                    }
                                    if (v7 == false) continue;
                                }
                                v14 = (double)(var16_9 / 11.25f);
                                if (var7_2 < 0L) ** GOTO lbl25
                                v2 = Math.floor(v14);
                            }
                            var17_12 = ((float)v2 + 0.5f) * 11.25f;
                            var18_13 = 26.5f;
                            var19_14 /* !! */  = -1.0;
                            var21_15 = 2.0f;
                            while (var21_15 <= 70.0f) {
                                block55: {
                                    block56: {
                                        v15 = new Object[6];
                                        v15[5] = var13_8;
                                        v15[4] = var5_6;
                                        v15[3] = var3_5;
                                        v15[2] = Float.valueOf(var17_12);
                                        v15[1] = var9_3;
                                        v15[0] = Float.valueOf(var21_15);
                                        var22_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)341478024838799904L, (long)var7_2);
                                        
                                        v16 = var15_10;
                                        if (var7_2 >= 0L) {
                                            if (v16 != false) break block54;
                                        }
                                        ** GOTO lbl120
                                    
                                        {
                                            v16 = var15_10;
lbl120:
                                            // 2 sources

                                            if (var7_2 <= 0L) break block55;
                                            if (v16 != false) break block56;
                                        }
                                        if (var22_16 > var19_14 /* !! */ ) {
                                            var19_14 /* !! */  = (double)var22_16;
                                            var18_13 = var21_15;
                                        }
                                        var21_15 += 4.0f;
                                    }
                                    v16 = var15_10;
                                }
                                if (v16 == false) continue;
                            }
                            var21_15 = Math.max(2.0f, var18_13 - 4.0f);
                            if (var7_2 > 0L) {
                                // empty if block
                            }
                        }
                        var22_17 = Math.min(70.0f, var18_13 + 4.0f);
                        var23_18 = var21_15;
                        block38: while (var23_18 <= var22_17) {
                            v19 = this;
                            do {
                                block57: {
                                    block58: {
                                        v20 = new Object[6];
                                        v20[5] = var13_8;
                                        v20[4] = var5_6;
                                        v20[3] = var3_5;
                                        v20[2] = Float.valueOf(var17_12);
                                        v20[1] = var9_3;
                                        v20[0] = Float.valueOf(var23_18);
                                        var24_20 = ZkmStringPool.a("\u00fd", (Object)v19, (Object)v20, (long)341478024838799904L, (long)var7_2);
                                        
                                        v21 = var15_10;
                                        if (var7_2 < 0L) break block57;
                                        if (v21 != false) break block58;
                                    
                                        {
                                            v24 /* !! */  = var24_20 == var19_14 /* !! */  ? 0 : (var24_20 > var19_14 /* !! */  ? 1 : -1);
                                            if (var15_10 != false) break block59;
                                        }
                                        if (v24 /* !! */  > 0) {
                                            var19_14 /* !! */  = (double)var24_20;
                                            var18_13 = var23_18;
                                        }
                                        var23_18 += 0.5f;
                                    }
                                    v21 = var15_10;
                                }
                                if (v21 == false) continue block38;
                                v19 = this;
                            } while (var7_2 <= 0L);
                        }
                        v24 /* !! */  = v19.V;
                    }
                    var23_19 = v24 /* !! */ ;
                    
                    this.V = (this.V + 1) % 0;
                    if (var7_2 < 0L) break block60;
                    v25 = this;
                    if (var15_10 != false) break block61;
                
                    {
                        if (v25.U >= 0) break block62;
                    }
                    ++this.U;
                }
                this.P[var23_19] = var9_3;
                this.Q[var23_19] = var17_12;
                this.R[var23_19] = var3_5;
                this.S[var23_19] = var5_6;
                v25 = this;
            }
            v25.T[var23_19] = var18_13;
        }
        return var18_13;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double a(Object[] var1_1) {
        var10_2 = ((Float)var1_1[0]).floatValue();
        var8_3 = (Double)var1_1[1];
        var11_4 = ((Float)var1_1[2]).floatValue();
        var2_5 = (Double)var1_1[3];
        var4_6 = (Double)var1_1[4];
        var6_7 = (Long)var1_1[5];
        v0 = var6_7 = ATSpeedCAPHelper.X ^ var6_7;
        var12_8 = v0 ^ 45953847479925L;
        v1 = v0 ^ 134246012675626L;
        var14_9 = (int)(v1 >>> 32);
        var15_10 = (int)(v1 << 32 >>> 48);
        var16_11 = (int)(v1 << 48 >>> 48);
        var17_12 = v0 ^ 21291019100970L;
        var20_13 = true;
        var21_14 = var10_2;
        v2 = new Object[2];
        v2[1] = Float.valueOf(var11_4);
        v2[0] = Float.valueOf(var10_2);
        var22_15 = VectorHelper7.a(v2);
        var23_16 = var22_15.scale(0.5);
        var24_17 = 0.0;
        var26_18 = 0.0;
        var28_19 = 0.0;
        var19_20 = ZkmStringPool.a("r", (long)-8942838005918257574L, (long)var6_7);
        var30_21 = 0;
        while (true) {
            block19: {
                block18: {
                    block17: {
                        if (var30_21 >= 1200) {
                            return Math.hypot(var26_18, var28_19) / 1200.0 * 20.0 * 3.6;
                        }
                        
                        v3 = var24_17;
                        v4 = -var8_3 / 2.0;
                    
                        {
                            if (!(v3 <= v4)) ** GOTO lbl45
                        }
                        var20_13 = false;
                        
                        break block17;
lbl45:
                        // 1 sources

                        cfr_temp_0 = var24_17 - var8_3 / 2.0;
                        v7 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    
                        
                        if (v7 < 0) break block17;
                    
                        var20_13 = true;
                    }
                    
                    v10 = var20_13 != false ? var10_2 : -var10_2;
                
                    var31_22 = v10;
                    var32_23 = var22_15;
                    
                    if (var31_22 == var21_14) break block18;
                
                    var21_14 = var31_22;
                    v13 = new Object[2];
                    v13[1] = Float.valueOf(var11_4);
                    v13[0] = Float.valueOf(var31_22);
                    var22_15 = VectorHelper7.a(v13);
                }
                v14 = new Object[8];
                v14[7] = 0.0;
                v14[6] = var4_6;
                v14[5] = 0.08;
                v14[4] = Float.valueOf(var21_14);
                v14[3] = var12_8;
                v14[2] = var32_23;
                v14[1] = var22_15;
                v14[0] = var23_16;
                var33_24 = EntityHelper10.a(v14);
                v15 = new Object[7];
                v15[6] = 1.7976931348623157E308;
                v15[5] = (int)((char)var16_11);
                v15[4] = var2_5;
                v15[3] = var15_10;
                v15[2] = var22_15;
                v15[1] = var33_24;
                v15[0] = var14_9;
                var34_25 = EntityHelper10.c(v15);
                
                if (var34_25 != null) break block19;
            
                v17 = new Object[5];
                v17[4] = 0.08;
                v17[3] = Float.valueOf(var21_14);
                v17[2] = var17_12;
                v17[1] = var22_15;
                v17[0] = var23_16;
                var34_25 = EntityHelper10.a(v17);
            }
            var23_16 = var34_25;
            var24_17 += var23_16.y;
            var26_18 += var23_16.x;
            var28_19 += var23_16.z;
            ++var30_21;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float d(Object[] objectArray) {
        float f;
        float f2;
        block6: {
            float f3;
            float f4;
            block5: {
                long l = (Long)objectArray[0];
                float f5 = ((Float)objectArray[1]).floatValue();
                float f6 = ((Float)objectArray[2]).floatValue();
                l = X ^ l;
                f2 = f5 % f6;
                CallSite callSite = ZkmStringPool.a("r", (long)5052453657106738043L, (long)l);
                
                f4 = f2;
                f3 = 0.0f;
                if (callSite == false) break block5;
            
                {
                    if (!(f4 < f3)) break block6;
                }
                f4 = f2;
                f3 = f6;
            }
            f = f4 + f3;
            return f;
        }
        f = f2;
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void r(Object[] var1_1) {
        block73: {
            block74: {
                block75: {
                    block70: {
                        block71: {
                            block77: {
                                block78: {
                                    block76: {
                                        block72: {
                                            block68: {
                                                block69: {
                                                    block66: {
                                                        block67: {
                                                            var2_2 = (Long)var1_1[0];
                                                            v0 = var2_2 = ATSpeedCAPHelper.X ^ var2_2;
                                                            var4_3 = v0 ^ 20238000479044L;
                                                            var6_4 = v0 ^ 51081716180851L;
                                                            var8_5 = v0 ^ 3208437680874L;
                                                            var10_6 = v0 ^ 91382918405036L;
                                                            var12_7 = v0 ^ 53552974062634L;
                                                            var14_8 = v0 ^ 119105325473143L;
                                                            var16_9 = v0 ^ 2855392084182L;
                                                            var18_10 = ZkmStringPool.a("r", (long)8566049425672788870L, (long)var2_2);
                                                            
                                                            v1 = this.z;
                                                            if (var18_10 == false) break block66;
                                                        
                                                            {
                                                                if (v1 != ATSpeedCAPHelper.l.player.tickCount) break block67;
                                                                return;
                                                            }
                                                        }
                                                        this.z = ATSpeedCAPHelper.l.player.tickCount;
                                                        this.B = null;
                                                        v1 = ATSpeedCAPHelper.l.options.keyJump.isDown();
                                                    }
                                                    var19_11 = v1;
                                                    var20_12 = ATSpeedCAPHelper.l.options.keyShift.isDown();
                                                    
                                                    v4 = this.k;
                                                    if (var18_10 == false) break block68;
                                                
                                                    {
                                                        if (v4) break block69;
                                                        if (var19_11) break block69;
                                                    }
                                                    v4 = var20_12;
                                                    if (var2_2 > 0L) {
                                                        if (!v4) {
                                                            this.F = false;
                                                            v11 = new Object[1];
                                                            v11[0] = var16_9;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)8432080245600528284L, (long)var2_2);
                                                            return;
                                                        } else {
                                                            ** GOTO lbl64
                                                        }
                                                    }
                                                    break block68;
                                                }
                                                
                                                v4 = this.k;
                                            
                                            }
                                            
                                            if (!v4) {
                                                this.C = false;
                                                this.F = false;
                                                this.A = VanillaSteerMode.Vanilla;
                                                return;
                                            }
                                        
                                            v14 = new Object[1];
                                            v14[0] = var6_4;
                                            var21_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)8640067323149540094L, (long)var2_2);
                                            v15 = new Object[3];
                                            v15[2] = var20_12;
                                            v15[1] = var14_8;
                                            v15[0] = var19_11;
                                            var22_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)8372689982631979691L, (long)var2_2);
                                            
                                            v16 = this;
                                            if (var18_10 == false) break block70;
                                        
                                            {
                                                if (!v16.F) break block71;
                                                v22 = var22_14;
                                                if (var2_2 < 0L) break block72;
                                            }
                                            if (v22 != this.G) break block76;
                                            v23 = this;
                                            v24 /* !! */  = var18_10;
                                            if (var2_2 <= 0L) break block77;
                                            if (!v24 /* !! */ ) break block78;
                                            v25 = new Object[3];
                                            v25[2] = var4_3;
                                            v25[1] = Float.valueOf(this.H);
                                            v25[0] = Float.valueOf((float)var21_13);
                                            v22 = ZkmStringPool.a("\u00fd", (Object)v23, (Object)v25, (long)8443770140211879843L, (long)var2_2);
                                        }
                                        
                                        if (v22 == false) {
                                            v26 = new Object[1];
                                            v26[0] = var16_9;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)8432080245600528284L, (long)var2_2);
                                            return;
                                        }
                                    
                                    }
                                    this.F = false;
                                    v23 = this;
                                }
                                v24 /* !! */  = false;
                            }
                            v23.C = v24 /* !! */ ;
                        }
                        v16 = this;
                    }
                    v28 = new Object[2];
                    v28[1] = var8_5;
                    v28[0] = Float.valueOf((float)var21_13);
                    var23_15 = Mth.clamp((float)ZkmStringPool.a("\u00fd", (Object)v16, (Object)v28, (long)8556960354446574366L, (long)var2_2), (float)-90.0f, (float)90.0f);
                    
                    this.r = (float)var21_13;
                    this.s = var23_15;
                    v29 = new Object[3];
                    v29[2] = Float.valueOf(var23_15);
                    v29[1] = var10_6;
                    v29[0] = Float.valueOf((float)var21_13);
                    this.B = ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)8548033600704179060L, (long)var2_2);
                    v30 = this;
                    if (var18_10 == false) break block73;
                
                    {
                        if (!v30.a.B.a().booleanValue()) break block74;
                        var24_16 = this.B != null ? this.B : ATSpeedCAPHelper.l.player.getDeltaMovement();
                    }
                    
                    if (var2_2 <= 0L) return;
                    v35 = this;
                
                    {
                        v39 = new Object[2];
                        v39[1] = var12_7;
                        v39[0] = var24_16;
                        if (ZkmStringPool.a("\u00fd", (Object)v35, (Object)v39, (long)8455513872949942852L, (long)var2_2) == false) break block74;
                        if (var2_2 <= 0L) return;
                        if (!ElytraFly.ax) break block75;
                    }
                    ZkmStringPool.a("r", (Object)String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/pu.r>", new Object[]{var24_16.length()}), (long)8527180281961471528L, (long)var2_2);
                }
                this.F = true;
                this.G = (int)var22_14;
                this.H = var23_15;
                v40 = new Object[1];
                v40[0] = var16_9;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v40, (long)8432080245600528284L, (long)var2_2);
                return;
            }
            this.C = false;
            v30 = this;
        }
        v30.A = VanillaSteerMode.Steer;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void s(Object[] objectArray) {
        block37: {
            ATSpeedCAPHelper aTSpeedCAPHelper;
            block36: {
                float f;
                ATSpeedCAPHelper aTSpeedCAPHelper2;
                boolean bl;
                CallSite callSite;
                long l;
                long l2;
                long l3;
                long l4;
                block32: {
                    long l5;
                    block33: {
                        float f2;
                        block35: {
                            block34: {
                                float f3;
                                l4 = (Long)objectArray[0];
                                long l6 = l4 = X ^ l4;
                                l3 = l6 ^ 0x244836A388F9L;
                                l5 = l6 ^ 0x2D67246E2587L;
                                l2 = l6 ^ 0x6571F3D42AA5L;
                                l = l6 ^ 0x37E1E0BB4DF0L;
                                callSite = ZkmStringPool.a("r", (long)-7861985078985474214L, (long)l4);
                                
                                bl = this.C;
                                if (callSite != false) break block32;
                            
                                {
                                    if (bl) break block33;
                                    this.C = true;
                                    ATSpeedCAPHelper aTSpeedCAPHelper3 = this;
                                    f3 = ClientComponent98.a(new Object[0]) ? ClientComponent98.a(new Object[0]) : ATSpeedCAPHelper.l.player.getYRot();
                                }
                                
                                aTSpeedCAPHelper3.D = f3;
                                ATSpeedCAPHelper aTSpeedCAPHelper4 = this;
                                int n = ClientComponent98.a(new Object[0]);
                                if (l4 > 0L) {
                                    if (n == 0) break block34;
                                    n = 0;
                                }
                                f2 = ClientComponent98.b(new Object[n]);
                                break block35;
                            
                            }
                            f2 = ATSpeedCAPHelper.l.player.getXRot();
                        }
                        aTSpeedCAPHelper4.E = f2;
                    }
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    bl = this.q.d(objectArray2);
                
                }
                
                if (!bl) break block36;
            
                {
                    aTSpeedCAPHelper = this;
                    if (callSite != false) break block37;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l2;
                    if (!aTSpeedCAPHelper.q.b(objectArray3)) break block36;
                }
                float f4 = this.w ? this.u : this.D;
                
                aTSpeedCAPHelper2 = this;
            
                {
                    f = aTSpeedCAPHelper2.w ? this.v : this.E;
                }
                Object[] objectArray4 = new Object[6];
                objectArray4[5] = (double)this.a.al.a(new Object[0]);
                objectArray4[4] = Float.valueOf(f4);
                objectArray4[3] = Float.valueOf(f);
                objectArray4[2] = Float.valueOf(this.D);
                objectArray4[1] = l3;
                objectArray4[0] = Float.valueOf(this.E);
                ClientData45 clientData45 = this.q.a(objectArray4);
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l;
                objectArray5[0] = clientData45;
                this.B = this.q.b(objectArray5);
                this.r = this.D;
                this.s = this.E;
                this.A = VanillaSteerMode.Brake;
                return;
            }
            aTSpeedCAPHelper = this;
        }
        aTSpeedCAPHelper.A = VanillaSteerMode.Freeze;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Vec3 a(Object[] objectArray) {
        float f;
        float f2;
        Vec3 vec3;
        int n;
        int n2;
        int n3;
        long l;
        float f3;
        float f4;
        block18: {
            block16: {
                ATSpeedCAPHelper aTSpeedCAPHelper;
                block15: {
                    float f5;
                    CallSite callSite;
                    long l2;
                    block17: {
                        block14: {
                            ATSpeedCAPHelper aTSpeedCAPHelper2;
                            block13: {
                                f4 = ((Float)objectArray[0]).floatValue();
                                l2 = (Long)objectArray[1];
                                f3 = ((Float)objectArray[2]).floatValue();
                                long l3 = l2 = X ^ l2;
                                l = l3 ^ 0x75CC5A61D383L;
                                long l4 = l3 ^ 0x34F59F1671DFL;
                                long l5 = l3 ^ 0x1D93ADE0AC50L;
                                n3 = (int)(l5 >>> 32);
                                n2 = (int)(l5 << 32 >>> 48);
                                n = (int)(l5 << 48 >>> 48);
                                callSite = ZkmStringPool.a("r", (long)-3781937598847785243L, (long)l2);
                                
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l4;
                                if (!this.q.b(objectArray2)) {
                                    return null;
                                }
                            
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = Float.valueOf(f4);
                                objectArray3[0] = Float.valueOf(f3);
                                vec3 = VectorHelper7.a(objectArray3);
                                
                                aTSpeedCAPHelper2 = this;
                                if (callSite == false) break block13;
                            
                                {
                                    if (!aTSpeedCAPHelper2.w) break block14;
                                }
                                aTSpeedCAPHelper2 = this;
                            }
                            f5 = aTSpeedCAPHelper2.u;
                            break block17;
                        }
                        f5 = f4;
                    }
                    f2 = f5;
                    
                    aTSpeedCAPHelper = this;
                    if (callSite == false) break block15;
                
                    {
                        if (!aTSpeedCAPHelper.w) break block16;
                    }
                    aTSpeedCAPHelper = this;
                }
                f = aTSpeedCAPHelper.v;
                break block18;
            }
            f = f3;
        }
        float f6 = f;
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = (double)this.a.al.a(new Object[0]);
        objectArray4[4] = Float.valueOf(f2);
        objectArray4[3] = Float.valueOf(f6);
        objectArray4[2] = Float.valueOf(f4);
        objectArray4[1] = l;
        objectArray4[0] = Float.valueOf(f3);
        ClientData45 clientData45 = this.q.a(objectArray4);
        Object[] objectArray5 = new Object[7];
        objectArray5[6] = (double)this.a.ak.a(new Object[0]);
        objectArray5[5] = (int)((char)n);
        objectArray5[4] = (double)this.a.aj.a(new Object[0]);
        objectArray5[3] = n2;
        objectArray5[2] = vec3;
        objectArray5[1] = clientData45;
        objectArray5[0] = n3;
        return EntityHelper10.c(objectArray5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int b(Object[] var1_1) {
        block30: {
            block31: {
                block28: {
                    block29: {
                        block26: {
                            block27: {
                                block24: {
                                    block25: {
                                        block22: {
                                            block23: {
                                                block20: {
                                                    block21: {
                                                        var2_2 = ((Boolean)var1_1[0]).booleanValue();
                                                        var4_3 = (Long)var1_1[1];
                                                        var3_4 = (Boolean)var1_1[2];
                                                        var4_3 = ATSpeedCAPHelper.X ^ var4_3;
                                                        var6_5 = ZkmStringPool.a("r", (long)-8122821430089211141L, (long)var4_3);
                                                        
                                                        cfr_temp_0 = this.i - 0.0f;
                                                        v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                        if (var6_5 != false) break block20;
                                                    
                                                        {
                                                            if (v0 <= 0) break block21;
                                                        }
                                                        v0 = (float)true;
                                                        break block22;
                                                    }
                                                    cfr_temp_1 = this.i - 0.0f;
                                                    v0 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                                                }
                                                
                                                if (var6_5 != false) break block22;
                                                if (v0 >= 0) break block23;
                                            
                                                v0 = 2;
                                                break block22;
                                            }
                                            v0 = (float)false;
                                        }
                                        var7_6 = v0;
                                        
                                        v4 = var7_6;
                                        cfr_temp_2 = this.j - 0.0f;
                                        v5 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                        v6 = var6_5;
                                        if (var4_3 > 0L) {
                                            if (v6 != false) break block24;
                                        }
                                        ** GOTO lbl59
                                    
                                        {
                                            if (v5 <= 0) break block25;
                                        }
                                        v5 = 4;
                                        break block26;
                                    }
                                    cfr_temp_3 = this.j - 0.0f;
                                    v5 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                                }
                                
                                v6 = var6_5;
lbl59:
                                // 2 sources

                                if (v6 != false) break block26;
                                if (v5 >= 0) break block27;
                            
                                v5 = (float)false;
                                break block26;
                            }
                            v5 = (float)false;
                        }
                        var7_6 = v4 | v5;
                        
                        v10 = var2_2;
                        v11 = var6_5;
                        if (var4_3 > 0L) {
                            if (v11 != false) break block28;
                            if (v10 == 0) break block29;
                        }
                        ** GOTO lbl86
                    
                        var7_6 = var7_6 | 0;
                    }
                    v10 = (int)var3_4;
                }
                
                v11 = var6_5;
lbl86:
                // 2 sources

                if (v11 != false) break block30;
                if (v10 == 0) break block31;
            
                var7_6 = var7_6 | 0;
            }
            v10 = (int)var7_6;
        }
        return v10;
    }

    private boolean k(Object[] objectArray) {
        Object object;
        block2: {
            block3: {
                float f = ((Float)objectArray[0]).floatValue();
                float f2 = ((Float)objectArray[1]).floatValue();
                long l = (Long)objectArray[2];
                long l2 = (l = X ^ l) ^ 0x129BBD18D9A1L;
                CallSite callSite = ZkmStringPool.a("r", (long)5293575408071206088L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = Float.valueOf(f);
                objectArray2[0] = Float.valueOf(f2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l2;
                objectArray3[0] = VectorHelper7.a(objectArray2).scale(1.7);
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)5247581138300938191L, (long)l);
                if (callSite != false) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Exception decompiling
     */
    private boolean l(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        ModuleState15 moduleState15;
        block42: {
            ATSpeedCAPHelper aTSpeedCAPHelper;
            block43: {
                CallSite callSite;
                long l;
                block41: {
                    VanillaSteerMode vanillaSteerMode;
                    VanillaSteerMode vanillaSteerMode2;
                    block39: {
                        block40: {
                            long l2;
                            long l3;
                            block44: {
                                block37: {
                                    Object object;
                                    block38: {
                                        block36: {
                                            l = (Long)objectArray[0];
                                            moduleState15 = (ModuleState15)objectArray[1];
                                            long l4 = l;
                                            long l5 = l4 ^ 0x6545DAE0920EL;
                                            l3 = l4 ^ 0L;
                                            long l6 = l4 ^ 0x158D2AB1B15EL;
                                            l2 = l4 ^ 0x17D9C1C04AB5L;
                                            callSite = ZkmStringPool.a("r", (long)6379220747839599929L, (long)l);
                                            
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l6;
                                            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6521700809834042940L, (long)l);
                                            if (callSite != false) break block36;
                                        
                                            {
                                                if (object == false) break block37;
                                            }
                                            Object[] objectArray3 = new Object[1];
                                            objectArray3[0] = l5;
                                            object = ClientComponent80.a(objectArray3);
                                        }
                                        
                                        if (callSite != false) break block38;
                                    
                                        {
                                            if (object == false) break block37;
                                        }
                                        object = ATSpeedCAPHelper.l.player.isFallFlying();
                                    }
                                    if (object != false) break block44;
                                }
                                return;
                            }
                            
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l2;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)6447955450342629047L, (long)l);
                            vanillaSteerMode2 = this.A;
                            vanillaSteerMode = VanillaSteerMode.Vanilla;
                            if (callSite != false) break block39;
                        
                            {
                                if (vanillaSteerMode2 != vanillaSteerMode) break block40;
                            }
                            this.t = false;
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = moduleState15;
                            objectArray5[0] = l3;
                            super.k(objectArray5);
                            return;
                        }
                        
                        vanillaSteerMode2 = this.A;
                        vanillaSteerMode = VanillaSteerMode.Off;
                    
                    }
                    if (vanillaSteerMode2 == vanillaSteerMode) {
                        this.t = false;
                        return;
                    }
                    
                    if (!moduleState15.a(new Object[0])) break block41;
                
                    {
                        this.t = false;
                        this.g = -420.0f;
                        this.h = -420.0f;
                        VanillaSteerMode vanillaSteerMode3 = this.A;
                        if (callSite == false) {
                            vanillaSteerMode3 = vanillaSteerMode3 == VanillaSteerMode.Steer ? VanillaSteerMode.Off : VanillaSteerMode.Freeze;
                        }
                        this.A = vanillaSteerMode3;
                    }
                    return;
                }
                
                aTSpeedCAPHelper = this;
                if (callSite != false) break block42;
            
                {
                    if (aTSpeedCAPHelper.A != VanillaSteerMode.Freeze) break block43;
                }
                this.t = false;
                this.g = -420.0f;
                this.h = -420.0f;
                return;
            }
            this.t = true;
            this.g = this.r;
            aTSpeedCAPHelper = this;
        }
        aTSpeedCAPHelper.h = this.s;
        moduleState15.d = this.r;
        moduleState15.e = this.s;
        moduleState15.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void j(Object[] objectArray) {
        block31: {
            boolean bl;
            block33: {
                block34: {
                    float f;
                    float f2;
                    ClientComponent5 clientComponent5;
                    CallSite callSite;
                    long l;
                    block32: {
                        boolean bl2;
                        ClientComponent5 clientComponent52;
                        block30: {
                            boolean bl3;
                            long l2;
                            block29: {
                                block28: {
                                    block27: {
                                        l = (Long)objectArray[0];
                                        clientComponent52 = (ClientComponent5)objectArray[1];
                                        l2 = l ^ 0L;
                                        callSite = ZkmStringPool.a("r", (long)-8742952430619087924L, (long)l);
                                        
                                        bl3 = this.t;
                                        if (callSite == false) break block27;
                                    
                                        {
                                            if (!bl3) break block28;
                                        }
                                        float f3 = this.g - -420.0f;
                                        bl3 = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                                    }
                                    
                                    if (callSite == false) break block29;
                                
                                    {
                                        if (!bl3 && this.h == -420.0f) break block28;
                                    }
                                    bl3 = true;
                                    break block29;
                                }
                                bl3 = false;
                            }
                            boolean bl4 = bl3;
                            
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = clientComponent52;
                            objectArray2[0] = l2;
                            super.j(objectArray2);
                            bl2 = bl4;
                            if (l <= 0L || callSite == false) break block30;
                        
                            {
                                if (!bl2) break block31;
                                clientComponent5 = clientComponent52;
                                if (l <= 0L) break block32;
                            }
                            bl2 = clientComponent5.a(new Object[0]);
                        }
                        
                        if (!bl2) break block31;
                        clientComponent52.g = true;
                        clientComponent5 = clientComponent52;
                    
                    }
                    
                    ClientComponent5 clientComponent53 = clientComponent5;
                    f2 = clientComponent5.e;
                    f = this.y ? 1.0E-4f : -1.0E-4f;
                
                    
                    clientComponent53.e = f2 + f;
                    ATSpeedCAPHelper aTSpeedCAPHelper = this;
                    bl = this.y;
                    if (callSite == false) break block33;
                    if (bl) break block34;
                
                    bl = true;
                    break block33;
                }
                bl = false;
            }
            aTSpeedCAPHelper.y = bl;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        Object object;
        block12: {
            block13: {
                boolean bl;
                ModuleState20 moduleState20 = (ModuleState20)objectArray[0];
                long l = (Long)objectArray[1];
                long l2 = l;
                long l3 = l2 ^ 0x55E4ED7344F5L;
                long l4 = l2 ^ 0x465C0A10BD15L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5968172130200387438L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5824565831236066409L, (long)l);
                if (callSite != false) break block12;
            
                {
                    if (object == false) break block13;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l4;
                    bl = this.q.e(objectArray3);
                }
                if (bl) {
                    moduleState20.m = true;
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        Vec3 vec3;
        ModuleState17 moduleState17;
        block107: {
            String string;
            Object[] objectArray2;
            String string2;
            long l;
            long l2;
            block109: {
                block108: {
                    block106: {
                        double d;
                        block105: {
                            Vec3 vec32;
                            long l3;
                            block103: {
                                block104: {
                                    VanillaSteerMode vanillaSteerMode;
                                    VanillaSteerMode vanillaSteerMode2;
                                    block102: {
                                        VanillaSteerMode vanillaSteerMode3;
                                        VanillaSteerMode vanillaSteerMode4;
                                        boolean bl;
                                        long l4;
                                        block101: {
                                            boolean bl2;
                                            block100: {
                                                Object object;
                                                block99: {
                                                    moduleState17 = (ModuleState17)objectArray[0];
                                                    l2 = (Long)objectArray[1];
                                                    long l5 = l2;
                                                    l4 = l5 ^ 0x596266529CE6L;
                                                    long l6 = l5 ^ 0x6E2474773297L;
                                                    l = l5 ^ 0x3DECD779778BL;
                                                    l3 = l5 ^ 0x7B514E22405FL;
                                                    long l7 = l5 ^ 0x1EEC842611C7L;
                                                    CallSite callSite = ZkmStringPool.a("r", (long)-567875657798756960L, (long)l2);
                                                    
                                                    Object[] objectArray3 = new Object[1];
                                                    objectArray3[0] = l7;
                                                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-425388726875670875L, (long)l2);
                                                    if (callSite != false) return (boolean)object;
                                                
                                                    {
                                                        if (object == false) break block99;
                                                        Object[] objectArray4 = new Object[1];
                                                        objectArray4[0] = l6;
                                                        if (ClientComponent80.a(objectArray4) && ATSpeedCAPHelper.l.player.isFallFlying()) break block100;
                                                    }
                                                }
                                                object = false;
                                                return (boolean)object;
                                            }
                                            
                                            
                                            if (this.z != ATSpeedCAPHelper.l.player.tickCount) return false;
                                        
                                        
                                            {
                                                if (this.A == VanillaSteerMode.Off) return false;
                                            }
                                            if (this.A == VanillaSteerMode.Vanilla) {
                                                return false;
                                            }
                                            
                                            bl2 = moduleState17.f;
                                        
                                            {
                                                if (bl2) return false;
                                                if (!moduleState17.a(new Object[0])) break block101;
                                            }
                                            return false;
                                        }
                                        
                                        Object[] objectArray5 = new Object[1];
                                        objectArray5[0] = l4;
                                        bl = this.q.c(objectArray5);
                                    
                                        
                                        if (!bl) {
                                            return false;
                                        }
                                    
                                        
                                        vanillaSteerMode4 = this.A;
                                        vanillaSteerMode3 = VanillaSteerMode.Freeze;
                                    
                                        {
                                            if (vanillaSteerMode4 != vanillaSteerMode3) break block102;
                                        }
                                        this.q.e(new Object[]{moduleState17});
                                        return true;
                                    }
                                    
                                    vanillaSteerMode2 = this.A;
                                    vanillaSteerMode = VanillaSteerMode.Brake;
                                
                                    
                                    if (vanillaSteerMode2 != vanillaSteerMode) break block103;
                                
                                    {
                                        if (!ElytraFly.ax) break block104;
                                    }
                                    ZkmStringPool.a("r", (Object)String.format("brake: prev=%.2f -> %.3f", this.q.a(new Object[0]).length(), this.B.length()), (long)-381242778280865077L, (long)l2);
                                }
                                Object[] objectArray6 = new Object[2];
                                objectArray6[1] = this.B;
                                objectArray6[0] = moduleState17;
                                this.q.d(objectArray6);
                                return true;
                            }
                            vec3 = this.B;
                            
                            vec32 = vec3;
                        
                            {
                                if (vec32 != null) break block105;
                                if (!ElytraFly.ax) return false;
                            }
                            Object[] objectArray7 = new Object[1];
                            objectArray7[0] = l3;
                            if (!this.q.b(objectArray7)) return false;
                            ZkmStringPool.a("r", (Object)("no window room (ride null) prev=" + String.format("%.2f", this.q.a(new Object[0]).length())), (long)-381242778280865077L, (long)l2);
                            return false;
                        }
                        Object[] objectArray8 = new Object[2];
                        objectArray8[1] = Float.valueOf(this.r);
                        objectArray8[0] = Float.valueOf(this.s);
                        Vec3 vec33 = VectorHelper7.a(objectArray8);
                        Vec3 vec34 = ATSpeedCAPHelper.l.player.getDeltaMovement();
                        
                        double d2 = vec3.dot(vec33) - vec34.dot(vec33);
                        d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                    
                        {
                            if (d > 0) break block106;
                            if (!ElytraFly.ax) return false;
                        }
                        ZkmStringPool.a("r", (Object)String.format("FALLBACK to vanilla: ride.look=%.2f vanilla.look=%.2f prev=%.2f", vec3.dot(vec33), vec34.dot(vec33), this.q.a(new Object[0]).length()), (long)-381242778280865077L, (long)l2);
                        return false;
                    }
                    
                    
                    if (!ElytraFly.ax) break block107;
                
                
                    {
                        if (ATSpeedCAPHelper.l.player.tickCount % 10 != 0) break block107;
                    }
                    boolean bl = vec3.length() >= this.a.ak.a(new Object[0]) - 0.001;
                    
                    string2 = "boost: speed=%.2f b/t (%.0f km/h) horiz=%.2f prev=%.2f ride=%.2f pitch=%.1f%s hasRocket=%b";
                    Object[] objectArray9 = new Object[8];
                    objectArray9[0] = vec3.length();
                    objectArray9[1] = vec3.length() * 72.0;
                    objectArray9[2] = vec3.horizontalDistance();
                    objectArray9[3] = this.q.a(new Object[0]).length();
                    objectArray9[4] = vec3.length();
                    objectArray9[5] = Float.valueOf(this.s);
                    Object[] objectArray10 = objectArray9;
                    objectArray2 = objectArray9;
                    int n = 6;
                    if (!bl) break block108;
                    string = " AT-SPEED-CAP";
                    break block109;
                
                }
                string = "";
            }
            objectArray10[n] = string;
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l;
            objectArray2[7] = ClientComponent107.b(objectArray11);
            ZkmStringPool.a("r", (Object)String.format(string2, objectArray2), (long)-381242778280865077L, (long)l2);
        }
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = vec3;
        objectArray12[0] = moduleState17;
        this.q.d(objectArray12);
        return true;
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

