/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.phys.HitResult$Type
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent107;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent114;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent66;
import dev.boze.client.gui.components.ClientComponent67;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.AutoWalk;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.ClientHelper9;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class RocketDueHelper
extends ClientComponent66 {
    private final LongState16 c;
    private final LongState16 d;
    private double e;
    private float f;
    private float g;
    private int h;
    private float i;
    private float j;
    private boolean k;
    private int m;
    private double n;
    private double o;
    private double p;
    private double q;
    private double r;
    private boolean s;
    private double t;
    private double u;
    private int v;
    private int w;
    private double x;
    private long y;
    private double z;
    private double A;
    private double B;
    private double C;
    private double D;
    private double E;
    private double F;
    private boolean G;
    private int H;
    private int I;
    private final ClientComponent67 J;
    private boolean K;
    private int L;
    private int M;
    private static final long N = 7696459242466L;
    private static final Map Q = new HashMap(13);

    /*
     * WARNING - void declaration
     */
    public RocketDueHelper(char c, ElytraFly elytraFly, short s, int n) {
        long l = ((long)c << 48 | (long)s << 48 >>> 16 | (long)n << 32 >>> 32) ^ N;
        super(elytraFly);
        this.c = new LongState16();
        this.d = new LongState16();
        this.e = -420.0;
        this.h = -1;
        this.k = false;
        this.m = 1;
        this.t = 0.0;
        this.u = 0.0;
        this.v = 0;
        this.w = 1;
        this.A = 12.0;
        this.B = 0.0;
        this.C = 0.0;
        this.D = 0.0;
        this.E = 0.0;
        this.F = 1.0;
        this.G = false;
        CallSite callSite = ZkmStringPool.a("r", (long)1319742675355811822L, (long)l);
        
        this.H = 0;
        this.I = 0;
        this.J = new ClientComponent67(this.a);
        this.K = false;
        this.L = 0;
        this.M = 0;
        if (ZkmStringPool.a("r", (long)1207621671106169674L, (long)l) != false) {
            void var7_7;
            ZkmStringPool.a("r", (int)(++var7_7), (long)1280227056318636333L, (long)l);
        }
    
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x55E8CFAB9DF1L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7903916014320339799L, (long)l);
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x7CC301CE0AC0L;
        long l4 = l2 ^ 0x2044FDCAF441L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)288278828524282599L, (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = this.a;
        ClientComponent124.a(objectArray3);
    }

    private void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = N ^ l;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = -1;
        this.y = 0L;
        this.z = 0.0;
        this.A = ThreadLocalRandom.current().nextDouble(12.0, 24.0);
        this.t = 0.0;
        this.v = 0;
        this.B = 0.0;
        this.E = 0.0;
        this.k = false;
        this.G = false;
        ZkmStringPool.a("\u00fd", (Object)this.J, (Object)new Object[0], (long)-1688967049813750258L, (long)l);
        this.d.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l(Object[] objectArray) {
        block45: {
            long l;
            BooleanState booleanState;
            block44: {
                float f;
                float f2;
                float f3;
                float f4;
                float f5;
                block47: {
                    block43: {
                        boolean bl;
                        float f6;
                        block46: {
                            block42: {
                                boolean bl2;
                                block40: {
                                    block41: {
                                        CallSite callSite;
                                        booleanState = (BooleanState)objectArray[0];
                                        l = (Long)objectArray[1];
                                        long l2 = l ^ 0x523B0F7052D7L;
                                        CallSite callSite2 = ZkmStringPool.a("r", (long)-7467324396309891616L, (long)l);
                                        
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l2;
                                        if (!ClientComponent80.a(objectArray2)) {
                                            return;
                                        }
                                    
                                        f5 = this.f;
                                        f4 = this.g;
                                        
                                        callSite = ZkmStringPool.a("\u00fd", (Object)AutoWalk.x, (Object)new Object[0], (long)-7471213038992707123L, (long)l);
                                    
                                        {
                                            if (callSite == false) break block40;
                                        }
                                        
                                        if (!AutoWalk.x.y.a().booleanValue()) break block41;
                                        booleanState.b = false;
                                        booleanState.c = true;
                                        break block40;
                                    
                                    }
                                    booleanState.b = true;
                                    booleanState.c = false;
                                }
                                
                                RocketDueHelper rocketDueHelper = this;
                                bl2 = booleanState.b;
                            
                                {
                                    if (!bl2) break block42;
                                }
                                f6 = 1.0f;
                                break block46;
                            }
                            
                            f6 = booleanState.c ? -1.0f : 0.0f;
                        
                        }
                        
                        rocketDueHelper.f = f6;
                        RocketDueHelper rocketDueHelper = this;
                        bl = booleanState.d;
                    
                        {
                            if (!bl) break block43;
                        }
                        f3 = 1.0f;
                        break block47;
                    }
                    
                    f3 = booleanState.e ? -1.0f : 0.0f;
                
                }
                
                rocketDueHelper.g = f3;
                f2 = this.f;
                f = f5;
            
                {
                    if (f2 != f) break block44;
                    if (this.g == f4) break block45;
                }
            }
            boolean bl = booleanState.e;
            boolean bl3 = booleanState.d;
            boolean bl4 = booleanState.c;
            boolean bl5 = booleanState.b;
            float f = this.g;
            float f7 = this.f;
            ZkmStringPool.a("r", (Object)("input fwd=" + f7 + " side=" + f + " (f=" + bl5 + " b=" + bl4 + " l=" + bl3 + " r=" + bl + ")"), (long)-7280717879133752693L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void n(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        double d;
        long l;
        BooleanState2 booleanState2;
        block55: {
            RocketDueHelper rocketDueHelper;
            long l2;
            long l3;
            block54: {
                double d2;
                double d3;
                CallSite callSite3;
                block52: {
                    block53: {
                        double d4;
                        int n;
                        long l4;
                        block50: {
                            block51: {
                                block48: {
                                    block49: {
                                        float f;
                                        float f2;
                                        boolean bl;
                                        block46: {
                                            block47: {
                                                RocketDueHelper rocketDueHelper2;
                                                block45: {
                                                    booleanState2 = (BooleanState2)objectArray[0];
                                                    l3 = (Long)objectArray[1];
                                                    long l5 = l3;
                                                    long l6 = l5 ^ 0x538EC5E0577EL;
                                                    l = l5 ^ 0x2E17F8492C3DL;
                                                    l4 = l5 ^ 0x346BC7BD086CL;
                                                    l2 = l5 ^ 0x134475AB8301L;
                                                    callSite3 = ZkmStringPool.a("r", (long)-6923534813666692468L, (long)l3);
                                                    
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = l6;
                                                    n = ClientComponent80.a(objectArray2);
                                                    if (callSite3 == false) break block45;
                                                    if (n == 0) {
                                                        return;
                                                    }
                                                
                                                    n = RocketDueHelper.l.player.isFallFlying();
                                                }
                                                
                                                if (callSite3 == false) break block46;
                                            
                                                {
                                                    if (n != 0) break block47;
                                                    this.y = 0L;
                                                    rocketDueHelper2 = this;
                                                }
                                                if (rocketDueHelper2.K) {
                                                    ZkmStringPool.a("r", (Object)"glide ended, releasing steer", (long)-6963497288526874846L, (long)l3);
                                                    this.K = false;
                                                }
                                                this.f = 0.0f;
                                                this.g = 0.0f;
                                                this.k = false;
                                                ZkmStringPool.a("\u00fd", (Object)this.J, (Object)new Object[0], (long)-7081398540712379592L, (long)l3);
                                                this.h = -1;
                                                this.d.a(new Object[0]);
                                                return;
                                            }
                                            n = this.K;
                                        }
                                        
                                        if (callSite3 == false) break block48;
                                    
                                        {
                                            if (n != 0) break block49;
                                            bl = GhostRotations.x.O != null;
                                            f2 = RocketDueHelper.l.player.getXRot();
                                            f = RocketDueHelper.l.player.getYRot();
                                        }
                                        ZkmStringPool.a("r", (Object)("glide started, body=" + f + "/" + f2 + " fakeRotation=" + bl), (long)-6963497288526874846L, (long)l3);
                                        this.K = true;
                                    }
                                    n = booleanState2.a(new Object[0]);
                                }
                                
                                if (callSite3 == false) break block50;
                            
                                {
                                    if (n == 0) break block51;
                                }
                                this.y = 0L;
                                this.k = false;
                                this.h = -1;
                                ++this.M;
                                return;
                            }
                            
                            n = this.h;
                        
                        }
                        
                        if (n != RocketDueHelper.l.player.tickCount) {
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l4;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6966649813521979619L, (long)l3);
                            this.h = RocketDueHelper.l.player.tickCount;
                        }
                    
                        ++this.L;
                        long l7 = System.nanoTime();
                        
                        d4 = this.y == 0L ? 0.0 : Math.min(0.05, (double)(l7 - this.y) / 1.0E9);
                    
                        d = d4;
                        
                        this.y = l7;
                        this.z += d / this.A;
                        d3 = this.z;
                        d2 = 1.0;
                        if (callSite3 == false) break block52;
                    
                        {
                            if (!(d3 >= d2)) break block53;
                        }
                        this.z -= 1.0;
                        this.A = ThreadLocalRandom.current().nextDouble(12.0, 24.0);
                    }
                    d3 = 0.5;
                    d2 = 0.5 * Math.cos(this.z * Math.PI * 2.0);
                }
                double d5 = d3 - d2;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = d5;
                objectArray4[0] = this.a.ab.a();
                callSite2 = ZkmStringPool.a("r", (Object)objectArray4, (long)-7011303376332382645L, (long)l3);
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = d5;
                objectArray5[0] = this.a.ac.a();
                callSite = ZkmStringPool.a("r", (Object)objectArray5, (long)-7011303376332382645L, (long)l3);
                
                rocketDueHelper = this;
                if (callSite3 == false) break block54;
            
                {
                    if (!rocketDueHelper.k) break block55;
                }
                rocketDueHelper = this;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = (double)callSite;
            objectArray6[2] = l2;
            objectArray6[1] = (double)callSite2;
            objectArray6[0] = d;
            ZkmStringPool.a("\u00fd", (Object)rocketDueHelper, (Object)objectArray6, (long)-7065202937880010509L, (long)l3);
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l;
            booleanState2.a(new Object[]{new ClientComponent11((float)this.n, (float)this.q).b(objectArray7).a(new Object[0])});
            return;
        }
        ClientComponent11 clientComponent11 = new ClientComponent11(this.i, this.j);
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = 1.0 - Math.exp((double)(-callSite * 5.0 * d));
        objectArray8[1] = 1.0 - Math.exp((double)(-callSite2 * 5.0 * d));
        objectArray8[0] = clientComponent11;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l;
        booleanState2.a(new Object[]{booleanState2.a(new Object[0]).g(objectArray8).b(objectArray9).a(new Object[0])});
    }

    private static double a(Object[] objectArray) {
        double[] dArray = (double[])objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = Math.min(dArray[0], dArray[1]);
        double d3 = Math.max(dArray[0], dArray[1]);
        return d2 + (d3 - d2) * d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void r(Object[] var1_1) {
        block78: {
            block77: {
                block76: {
                    block81: {
                        block75: {
                            block80: {
                                block74: {
                                    block79: {
                                        block73: {
                                            block72: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = var2_2 = RocketDueHelper.N ^ var2_2;
                                                var4_3 = v0 ^ 11403201162631L;
                                                var6_4 = v0 ^ 65293290593140L;
                                                var8_5 = v0 ^ 128460560988541L;
                                                var10_6 = v0 ^ 55879033094636L;
                                                var12_7 = v0 ^ 74808771088229L;
                                                var14_8 = v0 ^ 28377481498920L;
                                                var16_9 = v0 ^ 37964993584781L;
                                                var18_10 = v0 ^ 8306953360769L;
                                                var21_11 = GhostRotations.x.y.a();
                                                var22_12 = RocketDueHelper.l.options.keyJump.isDown();
                                                var23_13 = RocketDueHelper.l.options.keyShift.isDown();
                                                var20_14 = ZkmStringPool.a("r", (long)-8180349847878884409L, (long)var2_2);
                                                
                                                cfr_temp_0 = this.f - 0.0f;
                                                v1 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                            
                                                {
                                                    var24_15 = v1 != false || this.g != 0.0f;
                                                }
                                                v5 = new Object[1];
                                                v5[0] = var6_4;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-8180674020368020106L, (long)var2_2);
                                                if (var21_11) {
                                                    v6 = new Object[1];
                                                    v6[0] = var18_10;
                                                    var25_16 /* !! */  = GhostRotations.x.d(v6);
                                                    
                                                    if (!var24_15) break block72;
                                                
                                                    v8 = new Object[3];
                                                    v8[2] = Float.valueOf(this.g);
                                                    v8[1] = var8_5;
                                                    v8[0] = Float.valueOf(this.f);
                                                    var25_16 /* !! */  += ZkmStringPool.a("r", (Object)v8, (long)-8225343884161532032L, (long)var2_2);
                                                } else {
                                                    var25_16 /* !! */  = RocketDueHelper.l.player.getYRot();
                                                    
                                                    if (this.g == 0.0f) break block72;
                                                
                                                    var25_16 /* !! */  += (float)((double)(-this.g) * this.B);
                                                }
                                            }
                                            
                                            if (var24_15) break block73;
                                        
                                            
                                            if (var22_12) break block73;
                                        
                                            
                                            if (var23_13) break block73;
                                        
                                            v13 = true;
                                            break block79;
                                        }
                                        v13 = false;
                                    }
                                    var26_17 = v13;
                                    
                                    v14 = var26_17;
                                
                                    {
                                        if (!v14) break block74;
                                    }
                                    
                                    if (ZkmStringPool.a("\u00fd", (Object)this.a, (long)-8340948085546078329L, (long)var2_2) == false) break block74;
                                
                                    v18 = true;
                                    break block80;
                                }
                                v18 = false;
                            }
                            var27_18 = v18;
                            
                            if (var26_17) {
                            }
                            ** GOTO lbl125
                        
                            
                            
                            if (var27_18) ** GOTO lbl125
                        
                        
                            {
                                v23 = this.a.ad.a();
                            }
                            if (!v23) ** GOTO lbl125
                            v24 = new Object[1];
                            v24[0] = var4_3;
                            var25_16 /* !! */  = (float)ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-8223224678662084878L, (long)var2_2);
                            
                            break block75;
lbl125:
                            // 3 sources

                            v25 = this;
                        
                            v25.k = false;
                        }
                        if (!var27_18) break block81;
                        v27 = new Object[1];
                        v27[0] = var14_8;
                        var28_19 = ZkmStringPool.a("\u00fd", (Object)this.J, (Object)v27, (long)-8285293418042837555L, (long)var2_2);
                        break block77;
                    }
                    ZkmStringPool.a("\u00fd", (Object)this.J, (Object)new Object[0], (long)-8198834870213187402L, (long)var2_2);
                    v28 = new Object[1];
                    v28[0] = var10_6;
                    v29 = new Object[4];
                    v29[3] = ClientComponent107.b(v28);
                    v29[2] = Float.valueOf(var25_16 /* !! */ );
                    v29[1] = var12_7;
                    v29[0] = RocketDueHelper.l.player.getDeltaMovement();
                    var28_19 = (reference)ClientHelper9.a(v29);
                    
                    v30 = this;
                
                    {
                        v34 = new Object[2];
                        v34[1] = 500.0;
                        v34[0] = var16_9;
                        if (v30.d.a(v34) && !(Math.abs(RocketDueHelper.l.player.getY() - this.e) > 5.0)) break block76;
                    }
                    this.e = RocketDueHelper.l.player.getY();
                }
                
                
                if (!var23_13) ** GOTO lbl183
            
            
                {
                    var28_19 = (reference)(var24_15 != false ? this.a.J.a(new Object[0]).floatValue() : 90.0f);
                }
                
                this.d.a(new Object[0]);
                break block77;
lbl183:
                // 1 sources

                v38 = var22_12;
            
                
                
                if (!v38) ** GOTO lbl202
            
            
                {
                    var28_19 = (reference)(var24_15 != false ? -this.a.I.a(new Object[0]).floatValue() : -90.0f);
                }
                
                this.d.a(new Object[0]);
                break block77;
lbl202:
                // 1 sources

                cfr_temp_1 = RocketDueHelper.l.player.getY() - this.e;
                v43 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
            
                
                if (v43 >= 0) break block77;
            
                var28_19 -= 0.5f;
            }
            this.i = Mth.wrapDegrees((float)var25_16 /* !! */ );
            this.j = Mth.clamp((float)var28_19, (float)-90.0f, (float)90.0f);
            
            if (!ElytraFly.ax) break block78;
        
            {
                v48 = new Object[22];
                v48[0] = var21_11;
                v48[1] = Float.valueOf(this.f);
                v48[2] = Float.valueOf(this.g);
                v48[3] = var22_12;
                v48[4] = var23_13;
                v48[5] = var24_15;
                v48[6] = var27_18;
                v48[7] = this.a.ad.a();
                v48[8] = this.k;
                v48[9] = this.m;
                v48[10] = this.t;
                v48[11] = this.B;
                v48[12] = this.C;
                v48[13] = this.n;
                v48[14] = Float.valueOf(RocketDueHelper.l.player.getYRot());
                v48[15] = Float.valueOf(RocketDueHelper.l.player.getXRot());
                v49 = new Object[1];
                v49[0] = var18_10;
                v48[16] = Float.valueOf(GhostRotations.x.d(v49));
                v48[17] = GhostRotations.x.O == null ? "null" : String.format("%.1f/%.1f fix=%b", new Object[]{Float.valueOf(GhostRotations.x.O.a(new Object[0])), Float.valueOf(GhostRotations.x.O.b(new Object[0])), GhostRotations.x.O.a(new Object[0])});
                v48[18] = Float.valueOf(this.i);
                v48[19] = Float.valueOf(this.j);
                v48[20] = this.L;
                v48[21] = this.M;
                ZkmStringPool.a("r", (Object)String.format("silent=%b fwd=%.0f side=%.0f jump=%b sneak=%b steering=%b infinite=%b | orbit=%b orbiting=%b dir=%d radius=%.1f rate=%.2f offset=%.1f heading=%.1f | body=%.1f/%.1f cam=%.1f fake=%s | target=%.1f/%.1f | lastTick claimed=%d dirty=%d", v48), (long)-8299427642563582804L, (long)var2_2);
            }
            this.L = 0;
            this.M = 0;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float a(Object[] var0) {
        block47: {
            block49: {
                block48: {
                    block50: {
                        var4_1 = ((Float)var0[0]).floatValue();
                        var1_2 = (Long)var0[1];
                        var3_3 = ((Float)var0[2]).floatValue();
                        var1_2 = RocketDueHelper.N ^ var1_2;
                        var6_4 = 0.0f;
                        var5_5 = ZkmStringPool.a("r", (long)7997242276491248541L, (long)var1_2);
                        
                        cfr_temp_0 = var4_1 - 0.0f;
                        v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                        if (var5_5 == false) break block47;
                    
                        {
                            if (v0 == false) ** GOTO lbl-1000
                            cfr_temp_1 = var3_3 - 1.0f;
                            v7 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                            v8 = var5_5;
                            if (var1_2 <= 0L) ** GOTO lbl50
                        }
                        if (v8 == false || var1_2 < 0L) break block50;
                        if (v7 < 0) ** GOTO lbl42
                        var6_4 = var6_4 + (var4_1 > 0.0f ? -45.0f : 45.0f);
                        
                        if (var1_2 > 0L) {
                            // empty if block
                        }
                        break block48;
lbl42:
                        // 1 sources

                        cfr_temp_2 = var3_3 - -1.0f;
                        v7 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                    
                    }
                    
                    v8 = var5_5;
lbl50:
                    // 2 sources

                    if (v8 == false) break block49;
                
                    {
                        if (v7 > 0) break block48;
                        var6_4 = var6_4 + (var4_1 > 0.0f ? 45.0f : -45.0f);
                    }
                }
                
                cfr_temp_3 = var4_1 - 0.0f;
                v7 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
            
            }
            if (v7 >= 0) return var6_4;
            var6_4 += 180.0f;
            
            if (var1_2 > 0L) {
                return var6_4;
            }
        
lbl-1000:
            // 2 sources

            {
                v0 = (cfr_temp_4 = var3_3 - 0.0f) == 0.0f ? 0 : (cfr_temp_4 > 0.0f ? 1 : -1);
            }
        }
        
        if (v0 == false) return var6_4;
    
        {
            v20 = var6_4;
            v21 = var3_3;
            if (var5_5 == false) return v20 + v21;
            v21 = v21 >= 1.0f ? -90.0f : 90.0f;
        }
        return v20 + v21;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void s(Object[] objectArray) {
        double d;
        double d2;
        block31: {
            double d3;
            double d4;
            block32: {
                block33: {
                    double d5;
                    block29: {
                        double d6;
                        int n;
                        double d7;
                        double d8;
                        CallSite callSite;
                        long l;
                        block27: {
                            block30: {
                                RocketDueHelper rocketDueHelper;
                                block28: {
                                    l = (Long)objectArray[0];
                                    l = N ^ l;
                                    double[] dArray = this.a.ae.a();
                                    callSite = ZkmStringPool.a("r", (long)-3535410669906140335L, (long)l);
                                    d8 = Math.min(dArray[0], dArray[1]);
                                    d7 = Math.max(dArray[0], dArray[1]);
                                    
                                    RocketDueHelper rocketDueHelper2 = this;
                                    rocketDueHelper = rocketDueHelper2;
                                    n = rocketDueHelper2.v - 1;
                                    if (callSite != false) break block27;
                                
                                    {
                                        rocketDueHelper.v = n;
                                        if (n <= 0) break block28;
                                        rocketDueHelper = this;
                                    }
                                    if (l < 0L || l < 0L) break block30;
                                    if (rocketDueHelper.u < d8) break block28;
                                    d2 = this.u;
                                    if (l < 0L) break block31;
                                    d4 = d7;
                                    if (l <= 0L) break block32;
                                    if (!(d2 > d4)) break block33;
                                }
                                rocketDueHelper = this;
                            }
                            
                            double d9 = this.t - 0.0;
                            n = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                        
                        }
                        
                        d6 = n > 0 ? Mth.clamp((double)this.t, (double)d8, (double)d7) : (d8 + d7) * 0.5;
                    
                        
                        rocketDueHelper.x = d6;
                        RocketDueHelper rocketDueHelper = this;
                        d5 = d8;
                        if (callSite != false) break block29;
                    
                        {
                            d5 = d5 == d7 ? d8 : ThreadLocalRandom.current().nextDouble(d8, d7);
                        }
                    }
                    rocketDueHelper.u = d5;
                    this.w = this.v = ThreadLocalRandom.current().nextInt(0, 0);
                }
                d3 = 1.0;
                d4 = this.v;
            }
            d2 = d3 - d4 / (double)this.w;
        }
        double d10 = d2;
        this.t = this.x + (this.u - this.x) * (0.5 - 0.5 * Math.cos(Math.PI * d10));
        double d11 = RocketDueHelper.l.player.getDeltaMovement().horizontalDistance();
        this.B = d = Math.min(20.0, Math.toDegrees(d11 / Math.max(this.t, 0.1)));
    }

    /*
     * Exception decompiling
     */
    private void t(Object[] var1_1) {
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
    private float b(Object[] objectArray) {
        RocketDueHelper rocketDueHelper;
        block12: {
            block13: {
                double d;
                long l = (Long)objectArray[0];
                l = N ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5043583049604491417L, (long)l);
                
                rocketDueHelper = this;
                if (callSite == false) break block12;
            
                {
                    if (rocketDueHelper.k) break block13;
                    this.k = true;
                    this.n = RocketDueHelper.l.player.getYRot();
                    this.o = 0.0;
                    this.p = 0.0;
                    this.q = RocketDueHelper.l.player.getXRot();
                    this.s = true;
                    this.r = 0.0;
                    this.E = 0.0;
                    d = ThreadLocalRandom.current().nextDouble();
                }
                if (d < 0.3) {
                    this.m = -this.m;
                }
            }
            rocketDueHelper = this;
        }
        return (float)rocketDueHelper.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void f(Object[] var1_1) {
        block84: {
            block86: {
                block83: {
                    block82: {
                        block81: {
                            block79: {
                                block80: {
                                    block77: {
                                        block78: {
                                            var2_2 = (Long)var1_1[0];
                                            var4_3 = (ModuleState20)var1_1[1];
                                            v0 = var2_2;
                                            var5_4 = v0 ^ 9970062651879L;
                                            var7_5 = v0 ^ 59436649476468L;
                                            var9_6 = v0 ^ 99892165129467L;
                                            var11_7 = v0 ^ 97972532798764L;
                                            var13_8 = v0 ^ 81968462785434L;
                                            var15_9 = ZkmStringPool.a("r", (long)4139920056441246741L, (long)var2_2);
                                            
                                            v1 = new Object[1];
                                            v1[0] = var5_4;
                                            v2 = ClientComponent80.a(v1);
                                            if (var15_9 == false) break block77;
                                        
                                            {
                                                if (v2 == 0) break block78;
                                                if (RocketDueHelper.l.player.isFallFlying()) break block79;
                                            }
                                        }
                                        this.G = false;
                                        v7 = new Object[1];
                                        v7[0] = var5_4;
                                        v2 = (int)ClientComponent80.a(v7);
                                    }
                                    
                                    if (var15_9 == false) break block80;
                                
                                    {
                                        if (v2 == 0) return;
                                        v2 = this.H;
                                    }
                                }
                                
                                if (v2 <= RocketDueHelper.l.player.tickCount) return;
                                v11 = this;
                            
                                v11.H = -1000;
                                return;
                            }
                            v13 = new Object[1];
                            v13[0] = var9_6;
                            
                            
                            if (!ClientComponent107.b(v13)) break block81;
                        
                            this.c.a(new Object[0]);
                            this.G = false;
                            return;
                        
                        }
                        v16 = new Object[1];
                        v16[0] = var7_5;
                        
                        
                        if (!ClientComponent114.b(v16)) break block82;
                    
                        this.G = false;
                        return;
                    
                    }
                    
                    
                    if (this.f != 0.0f) break block83;
                
                    cfr_temp_0 = this.g - 0.0f;
                    v20 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                
                    
                    
                    if (v20 != false) break block83;
                
                    v23 = RocketDueHelper.l.options.keyJump.isDown();
                
                    
                    
                    if (v23) break block83;
                
                    v26 = RocketDueHelper.l.options.keyShift.isDown();
                
                    
                    if (v26) break block83;
                
                    v29 = true;
                    break block86;
                }
                v29 = false;
            }
            var16_10 = v29;
            
            v30 = var16_10;
        
            {
                if (!v30) break block84;
                ** if (ZkmStringPool.a("\u00fd", (Object)this.a, (long)4118990336022452880L, (long)var2_2) == false) goto lbl161
            }
lbl-1000:
            // 1 sources

            {
                v37 = new Object[1];
                v37[0] = var11_7;
                if (ZkmStringPool.a("\u00fd", (Object)this.J, (Object)v37, (long)4230342664077821755L, (long)var2_2) == false) {
                    this.G = false;
                    return;
                }
            }
        }
        
        
        if (RocketDueHelper.l.player.tickCount - this.H < this.I) {
            return;
        }
    
    
        v40 = new Object[2];
        v40[1] = (double)(this.a.Z.a(new Object[0]) * 50);
        v40[0] = var13_8;
        
        
        if (this.c.a(v40) == false) return;
    
    
        {
            v44 = this.G;
        }
        
        if (!v44) {
            ZkmStringPool.a("r", (Object)"rocket due", (long)4162991281772892603L, (long)var2_2);
        }
    
        this.G = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void o(Object[] objectArray) {
        Object object;
        long l;
        long l2;
        long l3;
        block37: {
            long l4;
            block38: {
                ElytraFly elytraFly;
                Object object2;
                CallSite callSite;
                long l5;
                block35: {
                    long l6;
                    block36: {
                        boolean bl;
                        long l7;
                        block34: {
                            block33: {
                                long l8;
                                block32: {
                                    SingletonHolder2 singletonHolder2 = (SingletonHolder2)objectArray[0];
                                    l3 = (Long)objectArray[1];
                                    long l9 = l3;
                                    l7 = l9 ^ 0x21220DBDA1EFL;
                                    l2 = l9 ^ 0x41B8DEB22FA8L;
                                    long l10 = l9 ^ 0x4F093C3E2D5L;
                                    l4 = l9 ^ 0x3286B2C78890L;
                                    l8 = l9 ^ 0x81C44587D7DL;
                                    l6 = l9 ^ 0x696D280A5213L;
                                    l5 = l9 ^ 0x4F026AD98977L;
                                    l = l9 ^ 0x5E19ACAD6475L;
                                    callSite = ZkmStringPool.a("r", (long)3044994900840613671L, (long)l3);
                                    
                                    object2 = this.G;
                                    if (callSite == false) break block32;
                                
                                    {
                                        if (object2 == 0) return;
                                    }
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l10;
                                    object2 = ClientComponent80.a(objectArray2);
                                }
                                
                                if (callSite == false) break block33;
                                if (object2 == 0) {
                                    return;
                                }
                            
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l8;
                                object2 = ZkmStringPool.a("r", (Object)objectArray3, (long)2911201381309979864L, (long)l3);
                            }
                            
                            if (callSite == false) break block34;
                            if (object2 != 0) {
                                return;
                            }
                        
                            object2 = this.a.P.a();
                        }
                        
                        if (callSite == false) break block35;
                    
                        {
                            if (object2 != 0) break block36;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l7;
                            bl = ClientComponent107.a(objectArray4);
                        }
                        if (bl) {
                            return;
                        }
                    }
                    Object[] objectArray5 = new Object[4];
                    objectArray5[3] = 8;
                    objectArray5[2] = 0;
                    objectArray5[1] = l6;
                    objectArray5[0] = itemStack -> {
                        boolean bl;
                        long l = N ^ 0x4E3930801E0L;
                        
                        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
                    
                        return bl;
                    };
                    object2 = ClientComponent118.e(objectArray5);
                }
                int n = object2;
                
                object = n;
                if (callSite == false) break block37;
            
                {
                    if (object == -1) break block38;
                    elytraFly = this.a;
                }
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = n;
                objectArray6[2] = l5;
                objectArray6[1] = 600;
                objectArray6[0] = elytraFly;
                if (ClientComponent124.a(objectArray6)) return;
                ZkmStringPool.a("r", (Object)("rocket: GhostSwap refused, owner=" + String.valueOf(ClientComponent124.a(new Object[0])) + " priority=" + ClientComponent124.a(new Object[0])), (long)3096197678759281289L, (long)l3);
                return;
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l4;
            object = ZkmStringPool.a("r", (Object)objectArray7, (long)3102246625760354133L, (long)l3);
        }
        if (object != 0) {
            return;
        }
        this.G = false;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)objectArray8, (long)3105341583839082658L, (long)l3);
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = new Object[0];
        objectArray9[2] = "No fireworks in the hotbar or offhand, disabling";
        objectArray9[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (long)3010178836320811942L, (long)l3);
        objectArray9[0] = l;
        ChatImpl.g(objectArray9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] var1_1) {
        block55: {
            block53: {
                block54: {
                    block51: {
                        block52: {
                            block49: {
                                block50: {
                                    block48: {
                                        block47: {
                                            block46: {
                                                block45: {
                                                    block44: {
                                                        var4_2 = (ClientComponent8)var1_1[0];
                                                        var2_3 = (Long)var1_1[1];
                                                        v0 = var2_3;
                                                        var5_4 = v0 ^ 6428437054451L;
                                                        var7_5 = v0 ^ 56825062975926L;
                                                        var9_6 = v0 ^ 10120741166171L;
                                                        var11_7 = v0 ^ 12107448882016L;
                                                        var13_8 = v0 ^ 80054309930200L;
                                                        var15_9 = ZkmStringPool.a("r", (long)-3928568352446716732L, (long)var2_3);
                                                        
                                                        if (var4_2.b != SequentialVanillaMode.Vanilla) {
                                                            return;
                                                        }
                                                    
                                                        
                                                        v2 /* !! */  = this.G;
                                                        if (var15_9 != false) break block44;
                                                    
                                                        {
                                                            if (v2 /* !! */  == false) return;
                                                        }
                                                        v2 /* !! */  = var4_2.f(new Object[0]);
                                                    }
                                                    
                                                    if (var15_9 != false) break block45;
                                                
                                                    {
                                                        if (v2 /* !! */  != false) return;
                                                    }
                                                    v7 = new Object[1];
                                                    v7[0] = var5_4;
                                                    v2 /* !! */  = ClientComponent80.a(v7);
                                                }
                                                
                                                if (var15_9 != false) break block46;
                                                if (!v2 /* !! */ ) {
                                                    return;
                                                }
                                            
                                                v9 = new Object[1];
                                                v9[0] = var9_6;
                                                v2 /* !! */  = ZkmStringPool.a("r", (Object)v9, (long)-3944965174310633986L, (long)var2_3);
                                            }
                                            
                                            if (var15_9 != false) break block47;
                                        
                                            {
                                                if (v2 /* !! */ ) break block48;
                                            }
                                            v12 = new Object[1];
                                            v12[0] = var7_5;
                                            v2 /* !! */  = ZkmStringPool.a("r", (Object)v12, (long)-3878894544507404685L, (long)var2_3);
                                        }
                                        if (!v2 /* !! */ ) {
                                            return;
                                        }
                                    }
                                    
                                    v13 = RocketDueHelper.l;
                                    if (var15_9 != false) break block49;
                                
                                    {
                                        if (v13.hitResult == null) break block50;
                                        ** if (RocketDueHelper.l.hitResult.getType() != HitResult.Type.BLOCK) goto lbl92
                                    }
lbl-1000:
                                    // 1 sources

                                    {
                                        ZkmStringPool.a("r", (Object)"rocket: crosshair on a block, holding the click", (long)-3759971007241067601L, (long)var2_3);
                                        return;
                                    }
                                }
                                v13 = RocketDueHelper.l;
                            }
                            var16_10 = (KeyBindingAccessor)v13.options.keyUse;
                            
                            v18 = var16_10;
                            if (var15_9 != false) break block51;
                        
                            {
                                if (v18.getClickCount() == 0) break block52;
                                return;
                            }
                        }
                        v18 = var16_10;
                    }
                    
                    v18.setClickCount(1);
                    var4_2.a(new Object[0]);
                    ZkmStringPool.a("r", (Object)("rocket: use click, mainhand=" + String.valueOf(RocketDueHelper.l.player.getMainHandItem().getItem()) + " offhand=" + String.valueOf(RocketDueHelper.l.player.getOffhandItem().getItem())), (long)-3759971007241067601L, (long)var2_3);
                    v21 = this;
                    v22 = RocketDueHelper.l.player;
                    if (var15_9 != false) break block53;
                
                    {
                        v21.H = v22.tickCount;
                        v21 = this;
                        v25 = new Object[1];
                        v25[0] = var9_6;
                        if (ZkmStringPool.a("r", (Object)v25, (long)-3944965174310633986L, (long)var2_3) == false) break block54;
                    }
                    v26 = RocketDueHelper.l.player.getMainHandItem();
                    break block55;
                }
                v22 = RocketDueHelper.l.player;
            }
            v26 = v22.getOffhandItem();
        }
        v27 = new Object[2];
        v27[1] = var11_7;
        v27[0] = v26;
        v21.I = ClientComponent107.a(v27) - 3;
        this.G = false;
        v28 = new Object[2];
        v28[1] = var13_8;
        v28[0] = this.a;
        ClientComponent124.a(v28);
    }

    private static boolean f(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = N ^ l;
        
        bl = RocketDueHelper.l.player.getMainHandItem().getItem() == Items.FIREWORK_ROCKET;
    
        return bl;
    }

    private static boolean g(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = N ^ l;
        
        bl = RocketDueHelper.l.player.getOffhandItem().getItem() == Items.FIREWORK_ROCKET;
    
        return bl;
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

