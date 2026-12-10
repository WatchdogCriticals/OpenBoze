/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.TimerMode;
import dev.boze.client.gui.components.ClientComponent107;
import dev.boze.client.gui.components.ClientComponent108;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent66;
import dev.boze.client.gui.components.ClientComponent67;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.systems.modules.movement.AutoWalk;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.ClientHelper9;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ElytraHelper3
extends ClientComponent66 {
    private final ClientComponent108 c = new ClientComponent108();
    private final LongState16 d = new LongState16();
    private boolean e = false;
    private double f = Double.NaN;
    public float g = -420.0f;
    public float h = -420.0f;
    public float i;
    public float j;
    public boolean k;
    private double m = -420.0;
    private int n = -1;
    private float o = -420.0f;
    private final ClientComponent67 p = new ClientComponent67(this.a);
    private static final long W = 35892562033645L;
    private static final Map bb = new HashMap(13);

    public ElytraHelper3(ElytraFly elytraFly) {
        super(elytraFly);
    }

    public boolean f(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        
        bl = this.a.y.a() == CreativeControlMode.ControlRocket;
    
        return bl;
    }

    @Override
    public boolean a(Object[] objectArray) {
        ModuleState17 moduleState17 = (ModuleState17)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return false;
    }

    @Override
    public boolean b(Object[] objectArray) {
        ModuleState20 moduleState20 = (ModuleState20)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void f(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [19[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public int a(Object[] objectArray) {
        return 0;
    }

    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return true;
    }

    public boolean h(Object[] objectArray) {
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] var1_1) {
        block23: {
            block22: {
                block24: {
                    block21: {
                        block20: {
                            var2_2 = (Long)var1_1[0];
                            var2_2 = ElytraHelper3.W ^ var2_2;
                            var4_3 = ZkmStringPool.a("r", (long)-1279428044296338560L, (long)var2_2);
                            
                            v0 = this.e;
                            if (var4_3 != false) return v0;
                        
                            {
                                if (v0) break block20;
                            }
                            this.f = NaN;
                            return true;
                        }
                        var5_4 = ElytraHelper3.l.player.getY();
                        
                        v3 = Double.isNaN(this.f);
                    
                        {
                            if (v3) break block21;
                            cfr_temp_0 = var5_4 - this.f;
                            v8 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                            v9 = var4_3;
                            if (var2_2 <= 0L) ** GOTO lbl49
                            if (v9 != false) break block22;
                        }
                        if (v8 <= 0) break block24;
                    }
                    this.f = var5_4;
                    return false;
                }
                cfr_temp_1 = var5_4 - (this.f - 1.0);
                v8 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
            }
            
            v9 = var4_3;
lbl49:
            // 2 sources

            if (v9 != false) return (boolean)v8;
            if (v8 > 0) break block23;
        
            v8 = (double)true;
            return (boolean)v8;
        }
        v8 = (double)false;
        return (boolean)v8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        boolean bl2;
        CallSite callSite2;
        long l = (Long)objectArray[0];
        SingletonHolder5 singletonHolder5 = (SingletonHolder5)objectArray[1];
        long l2 = l;
        long l3 = l2 ^ 0x7D5322DC627AL;
        long l4 = l2 ^ 0xD9BD28D412AL;
        long l5 = l2 ^ 0x3E8DAD9D5A08L;
        long l6 = l2 ^ 0x3ECEB1CDF807L;
        CallSite callSite3 = ZkmStringPool.a("r", (long)-6129813500850829432L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        if (!ClientComponent80.a(objectArray2)) {
            return;
        }
    
        
        
        if (!ElytraHelper3.l.player.isFallFlying()) return;
    
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6243794384532421325L, (long)l);
    
        
        
        if (callSite2 == false) return;
    
        bl2 = this.e;
    
        
        
        if (!bl2) return;
    
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = 100.0;
        objectArray4[0] = l6;
        bl = this.a.az.a(objectArray4);
    
        
        
        if (!bl) return;
    
        callSite = ZkmStringPool.a("\u00fd", (Object)AutoWalk.x, (Object)new Object[0], (long)-6269639346731712160L, (long)l);
    
        
        if (callSite != false) {
            this.e = false;
            return;
        }
    
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = l5;
        objectArray5[2] = (double)this.a.X.a(new Object[0]).floatValue();
        objectArray5[1] = 12;
        objectArray5[0] = this.a;
        ModuleHelper5.a(objectArray5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        block14: {
            block15: {
                block13: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2;
                    var4_3 = v0 ^ 138058676085430L;
                    var6_4 = v0 ^ 14674729468390L;
                    var8_5 = ZkmStringPool.a("r", (long)7511885075428918657L, (long)var2_2);
                    
                    v1 = new Object[1];
                    v1[0] = var6_4;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)7608152991175607807L, (long)var2_2);
                    if (var8_5 != false) break block13;
                
                    {
                        if (v2 /* !! */  == false) break block14;
                    }
                    v5 = new Object[1];
                    v5[0] = var4_3;
                    v2 /* !! */  = (CallSite)ClientComponent80.a(v5);
                }
                
                v6 = var8_5;
                if (var2_2 >= 0L) {
                    if (v6 != false) break block15;
                }
                ** GOTO lbl42
            
                {
                    if (v2 /* !! */  == false) break block14;
                }
                v2 /* !! */  = (CallSite)ElytraHelper3.l.player.isFallFlying();
            }
            
            v6 = var8_5;
lbl42:
            // 2 sources

            if (v6 != false) return (boolean)v2 /* !! */ ;
            if (v2 /* !! */  == false) break block14;
        
            v2 /* !! */  = (CallSite)true;
            return (boolean)v2 /* !! */ ;
        }
        v2 /* !! */  = (CallSite)false;
        return (boolean)v2 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void j(Object[] var1_1) {
        block44: {
            block42: {
                block43: {
                    block41: {
                        block45: {
                            block40: {
                                block38: {
                                    block39: {
                                        block37: {
                                            block36: {
                                                var2_2 = (Long)var1_1[0];
                                                var4_3 = (ClientComponent5)var1_1[1];
                                                v0 = var2_2;
                                                var5_4 = v0 ^ 54271617224254L;
                                                var7_5 = v0 ^ 72107805797742L;
                                                var9_6 = v0 ^ 126175593026627L;
                                                var11_7 = v0 ^ 101333475954614L;
                                                var13_8 = ZkmStringPool.a("r", (long)-8883386130241672951L, (long)var2_2);
                                                
                                                v1 = new Object[1];
                                                v1[0] = var7_5;
                                                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-8854681488714176137L, (long)var2_2);
                                                if (var13_8 != false) break block36;
                                            
                                                {
                                                    if (v2 /* !! */  == false) return;
                                                }
                                                v5 = new Object[1];
                                                v5[0] = var5_4;
                                                v2 /* !! */  = (CallSite)ClientComponent80.a(v5);
                                            }
                                            
                                            if (v2 /* !! */  == false) return;
                                        
                                            {
                                                if (var4_3.a(new Object[0]) != NCPGrimMode4.Grim) break block37;
                                                return;
                                            }
                                        }
                                        
                                        v8 = ElytraHelper3.l.player.isFallFlying();
                                        if (var2_2 < 0L || var13_8 != false) break block38;
                                    
                                        {
                                            if (v8 != 0) break block39;
                                        }
                                        this.d.a(new Object[0]);
                                        this.f = NaN;
                                        ZkmStringPool.a("\u00fd", (Object)this.p, (Object)new Object[0], (long)-8864857196294741384L, (long)var2_2);
                                        v11 = new Object[1];
                                        v11[0] = var11_7;
                                        this.c.a(v11);
                                        return;
                                    }
                                    
                                    v12 = new Object[2];
                                    v12[1] = 500.0;
                                    v12[0] = var9_6;
                                    v8 = (int)this.d.a(v12);
                                
                                }
                                
                                if (var2_2 > 0L) {
                                    if (v8 == 0) break block40;
                                }
                                ** GOTO lbl82
                            
                                {
                                    cfr_temp_0 = Math.abs(ElytraHelper3.l.player.getY() - this.m) - 5.0;
                                    v8 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
lbl82:
                                    // 2 sources

                                    v16 = var13_8;
                                    if (var2_2 < 0L) ** GOTO lbl94
                                    if (v16 != false) break block41;
                                }
                                if (v8 <= 0) break block45;
                            }
                            this.m = ElytraHelper3.l.player.getY();
                        }
                        v8 = (cfr_temp_1 = this.g - -420.0f) == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                    }
                    
                    if (var2_2 < 0L) break block42;
                    v16 = var13_8;
lbl94:
                    // 2 sources

                    if (v16 != false) break block42;
                
                    {
                        if (v8 == 0) break block43;
                    }
                    var4_3.e = this.g;
                    var4_3.a(new Object[0]);
                    this.g = -420.0f;
                }
                
                v19 = this;
                if (var13_8 != false) break block44;
                cfr_temp_2 = v19.h - -420.0f;
                v8 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
            
            }
            
            if (v8 == 0) return;
            var4_3.f = this.h;
            var4_3.a(new Object[0]);
            v19 = this;
        
        }
        v19.h = -420.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] var1_1) {
        block142: {
            block144: {
                block143: {
                    block141: {
                        block140: {
                            block138: {
                                block139: {
                                    block136: {
                                        block137: {
                                            block135: {
                                                block134: {
                                                    var3_2 = (Long)var1_1[0];
                                                    var2_3 = (ModuleState15)var1_1[1];
                                                    v0 = var3_2;
                                                    var5_4 = v0 ^ 111350699299342L;
                                                    var7_5 = v0 ^ 27337052252493L;
                                                    var9_6 = v0 ^ 59981263984402L;
                                                    var11_7 = v0 ^ 114681040559057L;
                                                    var13_8 = v0 ^ 23696050860382L;
                                                    var15_9 = v0 ^ 70741974309275L;
                                                    var17_10 = v0 ^ 22301624857483L;
                                                    var19_11 = v0 ^ 32504408016854L;
                                                    var21_12 = v0 ^ 96954307381637L;
                                                    var23_13 = ZkmStringPool.a("r", (long)6528705500464838652L, (long)var3_2);
                                                    
                                                    v1 = new Object[1];
                                                    v1[0] = var13_8;
                                                    v2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)6425948375646025031L, (long)var3_2);
                                                
                                                    {
                                                        if (v2 == false) return;
                                                    }
                                                    v5 = new Object[1];
                                                    v5[0] = var5_4;
                                                    
                                                    
                                                    if (ClientComponent80.a(v5) == false) return;
                                                
                                                    v7 = ElytraHelper3.l.player.isFallFlying();
                                                
                                                    
                                                    if (!v7) {
                                                        return;
                                                    }
                                                
                                                    
                                                    
                                                    if (!var2_3.a(new Object[0])) break block134;
                                                
                                                    this.g = -420.0f;
                                                    this.h = -420.0f;
                                                    return;
                                                
                                                }
                                                this.g = ElytraHelper3.l.player.getYRot();
                                                
                                                
                                                if (this.i != 0.0f) break block135;
                                            
                                            
                                                {
                                                    if (this.j != 0.0f) break block135;
                                                }
                                                this.g = -420.0f;
                                                break block138;
                                            }
                                            
                                            
                                            if (this.i == 0.0f) break block136;
                                        
                                        
                                            {
                                                if (!(this.j >= 1.0f)) ** GOTO lbl102
                                            }
                                            
                                            this.g = this.g + (float)(this.i > 0.0f ? -45 : 45);
                                            break block137;
lbl102:
                                            // 1 sources

                                            cfr_temp_0 = this.j - -1.0f;
                                            v22 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                        
                                            
                                            
                                            if (v22 > 0) break block137;
                                        
                                        
                                            {
                                                v27 = this;
                                                v27.g = v27.g + (float)(this.i > 0.0f ? 45 : -45);
                                            }
                                        }
                                        
                                        
                                        if (!(this.i < 0.0f)) ** GOTO lbl166
                                    
                                        this.g += 180.0f;
                                    
                                    }
                                    
                                    
                                    if (this.j == 0.0f) break block138;
                                
                                
                                    {
                                        if (!(this.j >= 1.0f)) break block139;
                                    }
                                    this.g += -90.0f;
                                    break block138;
                                }
                                
                                
                                if (!(this.j <= 1.0f)) break block138;
                            
                                this.g += 90.0f;
                            
                            }
                            
                            
                            if (this.g == -420.0f) break block140;
                        
                            this.g %= 360.0f;
                            var2_3.d = this.g;
                            var2_3.a(new Object[0]);
                        
                        }
                        
                        
                        if (this.n != ElytraHelper3.l.player.tickCount) break block141;
                    
                        var2_3.e = this.o;
                        var2_3.a(new Object[0]);
                        this.h = this.o;
                        return;
                    
                    }
                    var24_14 = ElytraHelper3.l.options.keyShift.isDown();
                    var25_15 = ElytraHelper3.l.options.keyJump.isDown();
                    
                    v42 = this;
                
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)v42.a, (long)6539503425276148089L, (long)var3_2) == false) ** GOTO lbl220
                        if (this.k || var25_15 || var24_14) ** GOTO lbl220
                    }
                    v48 = new Object[1];
                    v48[0] = var19_11;
                    var26_16 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.p, (Object)v48, (long)6627818535926719283L, (long)var3_2);
                    
                    break block142;
lbl220:
                    // 2 sources

                    v49 = this;
                
                    ZkmStringPool.a("\u00fd", (Object)v49.p, (Object)new Object[0], (long)6397899011291790920L, (long)var3_2);
                    v51 = new Object[1];
                    v51[0] = var9_6;
                    v52 = new Object[4];
                    v52[3] = ClientComponent107.b(v51);
                    v52[2] = Float.valueOf(ElytraHelper3.l.player.getYRot());
                    v52[1] = var15_9;
                    v52[0] = ElytraHelper3.l.player.getDeltaMovement();
                    var26_16 /* !! */  = (reference)ClientHelper9.a(v52);
                    
                    v53 = var24_14;
                
                    {
                        if (!v53) ** GOTO lbl272
                        if (this.g != -420.0f) ** GOTO lbl252
                    }
                    var26_16 /* !! */  = (reference)90.0f;
                    
                    break block143;
lbl252:
                    // 1 sources

                    v57 = this;
                
                    
                    v59 = v57.a;
                
                    {
                        v62 = new Object[1];
                        v62[0] = var17_10;
                        var26_16 /* !! */  = (reference)(ZkmStringPool.a("\u00fd", (Object)v59, (Object)v62, (long)6556379507872042167L, (long)var3_2) == CreativeControlMode.GrimRocket ? 7.5f * this.a.G.a(new Object[0]).floatValue() : this.a.J.a(new Object[0]).floatValue());
                    }
                }
                
                this.d.a(new Object[0]);
                break block142;
lbl272:
                // 1 sources

                v63 = var25_15;
            
                
                
                if (!v63) ** GOTO lbl311
            
            
                {
                    if (this.g != -420.0f) ** GOTO lbl291
                }
                var26_16 /* !! */  = (reference)-90.0f;
                
                break block144;
lbl291:
                // 1 sources

                v68 = this;
            
                
                v70 = v68.a;
            
                {
                    v73 = new Object[1];
                    v73[0] = var17_10;
                    var26_16 /* !! */  = (reference)(ZkmStringPool.a("\u00fd", (Object)v70, (Object)v73, (long)6556379507872042167L, (long)var3_2) == CreativeControlMode.GrimRocket ? -7.5f * this.a.F.a(new Object[0]).floatValue() : -this.a.I.a(new Object[0]).floatValue());
                }
            }
            
            this.d.a(new Object[0]);
            break block142;
lbl311:
            // 1 sources

            cfr_temp_1 = ElytraHelper3.l.player.getY() - this.m;
            v74 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
        
            if (v74 < 0) {
                var26_16 /* !! */  -= 0.5f;
            }
        }
        var27_17 = new ClientComponent11((Entity)ElytraHelper3.l.player);
        var28_18 = new ClientComponent11(ElytraHelper3.l.player.getYRot(), (float)var26_16 /* !! */ );
        v76 = new Object[2];
        v76[1] = 1.0;
        v76[0] = var28_18;
        v77 = new Object[1];
        v77[0] = var7_5;
        var28_18 = var27_17.f(v76).b(v77);
        var29_19 = var28_18.h(new Object[]{var27_17});
        v78 = new Object[2];
        v78[1] = var29_19;
        v78[0] = var11_7;
        var30_20 = ClientComponent11.a(v78);
        var31_21 = var29_19;
        var32_22 = 3.4028234663852886E38;
        var34_23 = var30_20;
        var35_24 = var34_23.length;
        var36_25 = 0;
        while (true) {
            block145: {
                if (var36_25 >= var35_24) {
                    var2_3.e = this.h = var31_21.b(new Object[0]);
                    var2_3.a(new Object[0]);
                    this.n = ElytraHelper3.l.player.tickCount;
                    this.o = this.h;
                    return;
                }
                var37_26 = var34_23[var36_25];
                v79 = new Object[3];
                v79[2] = var37_26;
                v79[1] = var27_17;
                v79[0] = var21_12;
                var38_27 = ClientComponent11.l(v79);
                var39_28 = var38_27.a(new Object[0]).distanceTo(var28_18.a(new Object[0]));
                
                if (!(var39_28 < var32_22)) break block145;
            
                var31_21 = var38_27;
                var32_22 = var39_28;
            }
            ++var36_25;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void l(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [74[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void m(Object[] var1_1) {
        block46: {
            block45: {
                block44: {
                    block43: {
                        block42: {
                            block41: {
                                var4_2 = (KeyRepeatState)var1_1[0];
                                var2_3 = (Long)var1_1[1];
                                v0 = var2_3;
                                var5_4 = v0 ^ 9263624772459L;
                                var7_5 = v0 ^ 87179140492327L;
                                var9_6 = ZkmStringPool.a("r", (long)-8791358815422044096L, (long)var2_3);
                                
                                v1 = this;
                                if (var9_6 != false) break block41;
                            
                                {
                                    v4 = new Object[1];
                                    v4[0] = var7_5;
                                    if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)v4, (long)-8911263821421352898L, (long)var2_3) == false) return;
                                }
                                v1 = this;
                            }
                            
                            if (v1.a.W.a() != TimerMode.Timer) return;
                        
                            {
                                if (var4_2.g != PressRepeatMode.Press) return;
                                v9 = ElytraHelper3.l.options.keyUp.matches(var4_2.f);
                                v10 = var9_6;
                                if (var2_3 <= 0L) ** GOTO lbl48
                                if (v10 != false) break block42;
                            }
                            if (v9) ** GOTO lbl104
                            v9 = ElytraHelper3.l.options.keyDown.matches(var4_2.f);
                        }
                        
                        v10 = var9_6;
lbl48:
                        // 2 sources

                        if (var2_3 > 0L) {
                            if (v10 != false) break block43;
                        }
                        ** GOTO lbl62
                    
                        {
                            if (v9) ** GOTO lbl104
                        }
                        v9 = ElytraHelper3.l.options.keyLeft.matches(var4_2.f);
                    }
                    
                    v10 = var9_6;
lbl62:
                    // 2 sources

                    if (var2_3 >= 0L) {
                        if (v10 != false) break block44;
                    }
                    ** GOTO lbl76
                
                    {
                        if (v9) ** GOTO lbl104
                    }
                    v9 = ElytraHelper3.l.options.keyRight.matches(var4_2.f);
                }
                
                v10 = var9_6;
lbl76:
                // 2 sources

                if (var2_3 > 0L) {
                    if (v10 != false) break block45;
                }
                ** GOTO lbl91
            
                {
                    if (v9) ** GOTO lbl104
                }
                v9 = ElytraHelper3.l.options.keyJump.matches(var4_2.f);
            }
            
            if (var2_3 <= 0L) break block46;
            v10 = var9_6;
lbl91:
            // 2 sources

            if (v10 != false) break block46;
        
            {
                if (v9) ** GOTO lbl104
            }
            v9 = ElytraHelper3.l.options.keyShift.matches(var4_2.f);
        }
        
        if (v9 == false) return;
lbl104:
        // 6 sources

        v19 = new Object[2];
        v19[1] = this.a;
        v19[0] = var5_4;
        ModuleHelper5.b(v19);
        this.e = false;
        return;
    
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

