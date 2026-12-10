/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.InteractionHand
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.JumpSneakMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.Aura;
import dev.boze.client.systems.modules.misc.AutoEat;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.data.SingletonHolder7;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import dev.boze.client.utils.state.PathCalcState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionHand;

public class AntiAFK
extends Module {
    public static final AntiAFK x;
    private final ModeOption y;
    private final RangeSliderOption z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ValueSetting2 C;
    private final ToggleOption D;
    private final ValueSetting2 E;
    private final LongState16 F;
    private final LongState16 G;
    private BlockPos H;
    private boolean I;
    private boolean J;
    private boolean K;
    private ResourceKey L;
    private int M;
    private boolean N;
    private boolean O;
    private static final long P;
    private static final Map S;

    private AntiAFK() {
        long l;
        long l2 = l = P ^ 0x41D399A4FFA1L;
        long l3 = l2 ^ 0x3F0246ACF3BBL;
        long l4 = l2 ^ 0x14E50D2AA8ADL;
        long l5 = l2 ^ 0x62D714274458L;
        super("AntiAFK", "Prevents you from getting kicked for being AFK", HudGraphMode.Misc, l5);
        this.y = new ModeOption("Mode", JumpSneakMode.Jump, "Mode of AntiAFK\n - Jump: Jumps to prevent being kicked\n - Sneak: Sneaks to prevent being kicked\n - Swing: Swings to prevent being kicked\n");
        this.z = new RangeSliderOption("Delay", new double[]{5.0, 10.0}, 0.1, 100.0, 1.0, "Delay in minutes between actions");
        this.A = new ToggleOption("UseBaritone", false, "Walk around with Baritone explore to prevent AFK detection. Requires Baritone to be loaded.", BaritoneBlockHelper::a);
        this.B = new ToggleOption("KeepRange", true, "Keep within Range of where AntiAFK started; when exceeded, return to start then re-explore.", l4, () -> {
            boolean bl;
            block6: {
                block5: {
                    CallSite callSite;
                    long l;
                    block4: {
                        l = P ^ 0xF2AB683B82FL;
                        callSite = ZkmStringPool.a("r", (long)-4239110519559452924L, (long)l);
                        
                        bl = this.A.a();
                        if (callSite == null) break block4;
                        if (!bl) break block5;
                    
                        bl = BaritoneBlockHelper.a();
                    }
                    
                    if (callSite == null) break block6;
                    if (!bl) break block5;
                
                    bl = true;
                    break block6;
                }
                bl = false;
            }
            return bl;
        }, this.A);
        this.C = new ValueSetting2("Range", 500, 1, 1000, 10, "Maximum horizontal distance from start position when KeepRange is enabled.", () -> {
            boolean bl;
            block6: {
                block5: {
                    CallSite callSite;
                    long l;
                    block4: {
                        l = P ^ 0x71A75EAB37D8L;
                        callSite = ZkmStringPool.a("r", (long)5394426133764704499L, (long)l);
                        
                        bl = this.A.a();
                        if (callSite == null) break block4;
                        if (!bl) break block5;
                    
                        bl = BaritoneBlockHelper.a();
                    }
                    
                    if (callSite == null) break block6;
                    if (!bl) break block5;
                
                    bl = true;
                    break block6;
                }
                bl = false;
            }
            return bl;
        }, this.A, l3);
        this.D = new ToggleOption("KillIfStuck", false, "Run /kill when Baritone explore repeatedly fails to find a path", l4, () -> {
            boolean bl;
            block6: {
                block5: {
                    CallSite callSite;
                    long l;
                    block4: {
                        l = P ^ 0x543B2F7851C7L;
                        callSite = ZkmStringPool.a("r", (long)3225699250326367980L, (long)l);
                        
                        bl = this.A.a();
                        if (callSite == null) break block4;
                        if (!bl) break block5;
                    
                        bl = BaritoneBlockHelper.a();
                    }
                    
                    if (callSite == null) break block6;
                    if (!bl) break block5;
                
                    bl = true;
                    break block6;
                }
                bl = false;
            }
            return bl;
        }, this.A);
        this.E = new ValueSetting2("FailLimit", 3, 1, 20, 1, "Consecutive explore path-find failures (CALC_FAILED) before running /kill", () -> {
            boolean bl;
            CallSite callSite;
            long l;
            block10: {
                block9: {
                    l = P ^ 0x522D24D48C33L;
                    callSite = ZkmStringPool.a("r", (long)-1065107399379078376L, (long)l);
                    
                    bl = this.A.a();
                    if (callSite == null) break block9;
                
                    {
                        if (!bl) return false;
                    }
                    bl = this.D.a();
                }
                
                if (callSite == null) break block10;
                if (!bl) return false;
            
                bl = BaritoneBlockHelper.a();
            }
            
            if (callSite == null) return bl;
            if (!bl) return false;
            return true;
        
        }, this.D, l3);
        this.F = new LongState16();
        this.G = new LongState16();
        this.H = null;
        this.I = false;
        this.J = false;
        this.K = false;
        this.M = 0;
        this.N = false;
        this.O = false;
        this.p = true;
        this.z.f(new Object[]{dArray -> this.z.e(new Object[0])});
        this.A.f(new Object[]{bl -> {
            long l;
            long l2;
            block9: {
                Object object;
                CallSite callSite;
                long l3;
                block8: {
                    long l4 = l2 = P ^ 0x17CC69259786L;
                    l = l4 ^ 0x224FDF9793F7L;
                    l3 = l4 ^ 0x502F5EBA020FL;
                    callSite = ZkmStringPool.a("r", (long)-1548464662680459091L, (long)l2);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1500641872334175567L, (long)l2);
                    if (callSite == null) break block8;
                    if (object == false) {
                        return;
                    }
                
                    object = bl;
                }
                
                if (object == false) break block9;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1569519269546796104L, (long)l2);
                    if (callSite != null) return;
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1514148091078907311L, (long)l2);
        }});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            AntiAFK antiAFK;
            long l;
            long l2;
            block5: {
                l2 = (Long)objectArray[0];
                l = l2 ^ 0x22A886DF106AL;
                CallSite callSite = ZkmStringPool.a("r", (long)-511214563244721464L, (long)l2);
                
                antiAFK = this;
                if (callSite == null) break block5;
            
                {
                    if (!antiAFK.A.a().booleanValue()) break block6;
                }
                antiAFK = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            ZkmStringPool.a("\u00fd", (Object)antiAFK, (Object)objectArray2, (long)-553239007015908899L, (long)l2);
        }
    }

    @Override
    public void l() {
        long l = P ^ 0x2042FA487BB5L;
        long l2 = l ^ 0x15C14CFA7FC4L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)490784451795224162L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        block11: {
            AntiAFK antiAFK;
            block12: {
                CallSite callSite;
                long l;
                long l2;
                block10: {
                    l2 = (Long)objectArray[0];
                    l = (l2 = P ^ l2) ^ 0x79132F6B8398L;
                    callSite = ZkmStringPool.a("r", (long)-7874337809754107753L, (long)l2);
                    
                    if (!BaritoneBlockHelper.a()) return;
                
                    {
                        if (AntiAFK.l.player != null) break block10;
                        return;
                    }
                }
                
                if (l2 <= 0L) return;
                antiAFK = this;
                if (callSite == null) break block11;
            
                {
                    if (antiAFK.O) break block12;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = this::a;
                BaritoneBlockHelper.b(objectArray2);
                this.O = true;
            }
            this.H = AntiAFK.l.player.blockPosition();
            this.L = AntiAFK.l.level.dimension();
            this.I = false;
            this.J = false;
            this.K = false;
            this.M = 0;
            antiAFK = this;
        }
        antiAFK.N = false;
    }

    private void b(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l2 = (l = P ^ l) ^ 0x1C498F8F602DL;
            
            if (this.H == null) {
                return;
            }
        
            
            if (l <= 0L) break block6;
            if (BaritoneBlockHelper.a()) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                BaritoneBlockHelper.c(objectArray2);
            }
        
            this.H = null;
            this.I = false;
            this.J = false;
            this.K = false;
            this.M = 0;
            this.N = false;
        }
    }

    /*
     * Exception decompiling
     */
    private void a(PathCalcState var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void c(Object[] objectArray) {
        block5: {
            AntiAFK antiAFK;
            block6: {
                long l = (Long)objectArray[0];
                l = P ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2903831461974141540L, (long)l);
                
                antiAFK = this;
                if (callSite == null) break block5;
            
                if (!antiAFK.N) break block6;
                return;
            }
            antiAFK = this;
        }
        antiAFK.N = true;
        l.execute(() -> {
            long l;
            long l2;
            block17: {
                Object object;
                long l3;
                block16: {
                    CallSite callSite;
                    block15: {
                        long l4 = l3 = P ^ 0x5DEC8905EFC6L;
                        l2 = l4 ^ 0x3886972FDD89L;
                        l = l4 ^ 0x20E56F00F1AFL;
                        this.N = false;
                        callSite = ZkmStringPool.a("r", (long)-7871459032201965331L, (long)l3);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-7823618924547556623L, (long)l3);
                        if (callSite == null) break block15;
                    
                        {
                            if (object == false) return;
                        }
                        object = this.A.a();
                    }
                    
                    if (callSite == null) break block16;
                
                    {
                        if (object == false) return;
                    }
                    object = this.D.a();
                }
                
                if (object == false) return;
            
                {
                    if (AntiAFK.l.player != null) break block17;
                    return;
                }
            }
            this.M = 0;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            BaritoneBlockHelper.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = "/kill";
            ChatImpl.b(objectArray2);
        });
    }

    @EventHandler
    private void a(ModuleState12 moduleState12) {
        long l = P ^ 0x2B273C5C1E36L;
        long l2 = l ^ 0x1EA48AEE1A47L;
        
        if (moduleState12.d instanceof DeathScreen) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7155259650917426145L, (long)l);
        }
    
    }

    @EventHandler
    private void a(SingletonHolder singletonHolder) {
        long l = P ^ 0x647C85854F2DL;
        long l2 = l ^ 0x51FF33374B5CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3627607605415195386L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder7 var1_1) {
        block96: {
            block95: {
                block94: {
                    block93: {
                        block92: {
                            block91: {
                                block90: {
                                    v0 = var2_2 = AntiAFK.P ^ 121573536697937L;
                                    var4_3 = v0 ^ 100131756706336L;
                                    var6_4 = v0 ^ 131505423649296L;
                                    var8_5 = v0 ^ 136337909872685L;
                                    var10_6 = v0 ^ 119869708652372L;
                                    var12_7 = v0 ^ 95592256623123L;
                                    var14_8 = v0 ^ 45566329854936L;
                                    var16_9 = v0 ^ 41237186814465L;
                                    var18_10 = v0 ^ 38051106673024L;
                                    var20_11 = v0 ^ 57237239002338L;
                                    var22_12 = ZkmStringPool.a("r", (long)8310767256320749946L, (long)var2_2);
                                    
                                    
                                    if (AntiAFK.l.player != null) break block90;
                                
                                    this.F.a(new Object[0]);
                                    this.H = null;
                                    this.I = false;
                                    this.J = false;
                                    this.K = false;
                                    this.M = 0;
                                    this.N = false;
                                    return;
                                
                                }
                                
                                if (this.A.a() == false) return;
                            
                                if (!BaritoneBlockHelper.a()) {
                                    return;
                                }
                                
                                if (this.H == null) break block91;
                            
                                {
                                    if (AntiAFK.l.level.dimension() == this.L) break block91;
                                }
                                v7 = new Object[1];
                                v7[0] = var4_3;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)8298958783627555718L, (long)var2_2);
                            }
                            
                            v8 = AntiAFK.l.getConnection().hasClientLoaded();
                        
                            {
                                if (v8 == false) return;
                            }
                            v11 = AntiAFK.l.player.isDeadOrDying();
                            
                            if (v11) {
                                return;
                            }
                        
                            
                            
                            if (ZkmStringPool.a("\u00fd", (Object)Aura.x, (Object)new Object[0], (long)8092272852341647026L, (long)var2_2) != false) return;
                        
                            v14 = ZkmStringPool.a("\u00fd", (Object)AutoEat.x, (Object)new Object[0], (long)8236744914938932009L, (long)var2_2);
                        
                            if (v14 != false) {
                                return;
                            }
                            
                            v16 = this;
                        
                            {
                                if (v16.H != null) break block92;
                            }
                            v19 = new Object[1];
                            v19[0] = var14_8;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)8349827453351740015L, (long)var2_2);
                            return;
                        }
                        var23_13 = AntiAFK.l.player.getX() - ((double)this.H.getX() + 0.5);
                        var25_14 = AntiAFK.l.player.getZ() - ((double)this.H.getZ() + 0.5);
                        var27_15 = Math.sqrt(var23_13 * var23_13 + var25_14 * var25_14);
                        
                        v20 = this.I;
                    
                        {
                            if (!v20) break block93;
                            cfr_temp_0 = var27_15 - 3.0;
                            ** if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1)) > 0) goto lbl122
                        }
lbl-1000:
                        // 1 sources

                        {
                            this.I = false;
                            return;
                        }
lbl122:
                        // 1 sources

                        v26 = new Object[2];
                        v26[1] = 1000.0;
                        v26[0] = var16_9;
                        
                        
                        if (this.G.a(v26) == false) return;
                    
                        v28 = new Object[1];
                        v28[0] = var8_5;
                        v29 = BaritoneBlockHelper.d(v28);
                    
                        
                        if (v29 != false) return;
                        this.H = AntiAFK.l.player.blockPosition();
                        this.I = false;
                        this.J = false;
                        return;
                    
                    }
                    
                    
                    if (!this.B.a().booleanValue()) break block94;
                
                
                    {
                        cfr_temp_1 = var27_15 - (double)this.C.a(new Object[0]).intValue();
                        if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) <= 0) break block94;
                    }
                    v38 = new Object[2];
                    v38[1] = 500.0;
                    v38[0] = var16_9;
                    if (this.G.a(v38) == false) return;
                    this.I = true;
                    v39 = new Object[3];
                    v39[2] = this.H.getZ();
                    v39[1] = this.H.getX();
                    v39[0] = var12_7;
                    BaritoneBlockHelper.e(v39);
                    this.G.a(new Object[0]);
                    return;
                }
                v40 = new Object[1];
                v40[0] = var6_4;
                
                
                if (!BaritoneBlockHelper.f(v40)) break block95;
            
                this.K = true;
                return;
            
            }
            v43 = new Object[1];
            v43[0] = var10_6;
            
            
            if (BaritoneBlockHelper.b(v43) != false) return;
        
            v45 = new Object[1];
            v45[0] = var18_10;
            v46 = BaritoneBlockHelper.c(v45);
        
            
            if (v46) {
                return;
            }
        
            
            v49 = this.J;
        
            
            if (!v49) break block96;
        
            {
                if (this.K == false) return;
            }
        }
        v54 = new Object[2];
        v54[1] = var20_11;
        v54[0] = "explore";
        BaritoneBlockHelper.a(v54);
        this.J = true;
        this.K = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        LongState16 longState16;
        block16: {
            AntiAFK antiAFK;
            Enum enum_;
            CallSite callSite;
            long l;
            long l2;
            block14: {
                block15: {
                    l2 = P ^ 0x54DD664DD9FAL;
                    l = l2 ^ 0x1FCE2AEAF5AAL;
                    callSite = ZkmStringPool.a("r", (long)-6557526351077185839L, (long)l2);
                    
                    enum_ = clientComponent8.b;
                    if (callSite == null) break block14;
                
                    {
                        if (enum_ != SequentialVanillaMode.Sequential) break block15;
                        return;
                    }
                }
                
                enum_ = this.y.a();
            
            }
            
            if (enum_ != JumpSneakMode.Swing) return;
            antiAFK = this;
        
            
            longState16 = antiAFK.F;
            if (callSite == null) break block16;
        
            {
                Object[] objectArray = new Object[2];
                objectArray[1] = this.z.d(new Object[0]) * 60000.0;
                objectArray[0] = l;
                if (!longState16.a(objectArray)) return;
            }
            AntiAFK.l.player.swing(InteractionHand.MAIN_HAND);
            longState16 = this.F;
        }
        longState16.a(new Object[0]);
        this.z.e(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState4 var1_1) {
        block7: {
            var2_2 = AntiAFK.P ^ 14305196669588L;
            var4_3 = ZkmStringPool.a("r", (long)545117357398312383L, (long)var2_2);
            
            cfr_temp_0 = var1_1.d - 0.0;
            v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
            if (var4_3 == null) break block7;
        
            {
                if (v0 != false) ** GOTO lbl19
            }
            cfr_temp_1 = var1_1.e - 0.0;
            v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
        }
        
        if (v0 == false) return;
lbl19:
        // 2 sources

        this.F.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(BooleanState var1_1) {
        block22: {
            block21: {
                v0 = var2_2 = AntiAFK.P ^ 65325793054124L;
                var4_3 = v0 ^ 127521870501518L;
                var6_4 = v0 ^ 123671772897788L;
                var8_5 = ZkmStringPool.a("r", (long)-1105471864081567097L, (long)var2_2);
                
                
                v1 = new Object[1];
                v1[0] = var4_3;
                if (var1_1.a(v1)) {
                }
                ** GOTO lbl-1000
            
                this.F.a(new Object[0]);
            
                
                return;
            
lbl-1000:
                // 1 sources

                {
                    if (this.y.a() == JumpSneakMode.Swing) return;
                }
                
                
                v7 = new Object[2];
                v7[1] = this.z.d(new Object[0]) * 60000.0;
                v7[0] = var6_4;
                if (this.F.a(v7) == false) return;
            
                v9 = this;
            
                
                if (v9.y.a() != JumpSneakMode.Jump) break block21;
                var1_1.f = true;
                break block22;
            
            }
            var1_1.g = true;
        }
        this.F.a(new Object[0]);
        this.z.e(new Object[0]);
    }

    static {
        P = 93200240376373L;
        S = new HashMap(13);
        x = new AntiAFK();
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

