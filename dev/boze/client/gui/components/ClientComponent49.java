/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BindMode;
import dev.boze.client.enums.CombinedMaxSelfDmgMode;
import dev.boze.client.enums.PlaceFullMode;
import dev.boze.client.enums.TwoBuildersPitMode;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent62;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.access.ClientAccessor19;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.ClientAccessor27;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord;
import dev.boze.client.utils.data.DataRecord18;
import dev.boze.client.utils.state.BooleanState4;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent49
implements MinecraftAccessor,
ClientAccessor19,
ClientAccessor2 {
    public final ModeOption a;
    private final KeybindSetting b;
    private final ToggleOption c;
    private final OptionBase[] d;
    private final AutoCrystal e;
    private DataRecord18 f;
    private LongState16 g;
    private final LongState16 h;
    private static final long i = 42696079134268L;
    private static final Map m = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void d(Object[] objectArray) {
        String string;
        block5: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = i ^ l;
            
            if (!AutoCrystal.z) return;
        
            if (ClientComponent49.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/ok.d>" + ClientComponent49.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/ok.d>" + string);
    }

    public ClientComponent49(AutoCrystal autoCrystal, long l) {
        long l2 = l = i ^ l;
        long l3 = l2 ^ 0x70091AB9C425L;
        long l4 = l2 ^ 0xE6491D6021CL;
        this.a = new ModeOption("BasePlace", BindMode.Bind, "Place obsidian\nOnly works when no valid place positions found\n - Off: Don't place obsidian\n - Bind: Place Obsidian on bind press\n - Auto: Automatically place obsidian - not recommended\n");
        this.b = new KeybindSetting("PlaceBind", ClientComponent113.a(new Object[0]), l4, "Bind to place obsidian", () -> {
            boolean bl;
            long l = i ^ 0x1C4906664C32L;
            
            bl = this.a.a() == BindMode.Bind;
        
            return bl;
        }, this.a);
        this.c = new ToggleOption("AirPlace", false, l3, "Air place obsidian", (OptionBase)this.a);
        this.f = null;
        this.g = new LongState16();
        this.h = new LongState16();
        this.e = autoCrystal;
        this.d = new OptionBase[]{this.a, this.b, this.c};
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block6: {
            ClientComponent49 clientComponent49;
            block5: {
                ModuleState moduleState = (ModuleState)objectArray[0];
                long l = (Long)objectArray[1];
                long l2 = l ^ 0x6CAC840B0541L;
                CallSite callSite = ZkmStringPool.a("r", (long)8447314183870886764L, (long)l);
                
                clientComponent49 = this;
                if (callSite == false) break block5;
            
                {
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = moduleState.d;
                    objectArray2[1] = false;
                    objectArray2[0] = l2;
                    if (!clientComponent49.b.a(new Object[0]).b(objectArray2)) break block6;
                }
                clientComponent49 = this;
            }
            clientComponent49.h.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] objectArray) {
        block6: {
            ClientComponent49 clientComponent49;
            block5: {
                KeyRepeatState keyRepeatState = (KeyRepeatState)objectArray[0];
                long l = (Long)objectArray[1];
                long l2 = l ^ 0x745360BBF76AL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8713907270518390457L, (long)l);
                
                clientComponent49 = this;
                if (callSite == false) break block5;
            
                {
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = keyRepeatState.d;
                    objectArray2[1] = true;
                    objectArray2[0] = l2;
                    if (!clientComponent49.b.a(new Object[0]).b(objectArray2)) break block6;
                }
                clientComponent49 = this;
            }
            clientComponent49.h.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public HitResult[] a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        block50: {
            CallSite callSite2;
            BlockPos blockPos;
            ClientComponent49 clientComponent49;
            BlockPos blockPos2;
            ClientComponent49 clientComponent492;
            boolean bl;
            ClientComponent49 clientComponent493;
            long l5;
            long l6;
            block49: {
                CallSite callSite3;
                l4 = (Long)objectArray[0];
                long l7 = l4;
                long l8 = l7 ^ 0x272D9C7C73A9L;
                l3 = l7 ^ 0x4798569FDF17L;
                l6 = l7 ^ 0x1185A9246E58L;
                l2 = l7 ^ 0x21D0F9DF9500L;
                long l9 = l7 ^ 0x297622945440L;
                l5 = l7 ^ 0x4780AD09E610L;
                l = l7 ^ 0x72EEE38EEBB3L;
                CallSite callSite4 = ZkmStringPool.a("r", (long)-5312688522391003892L, (long)l4);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l8;
                callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5465427852528034373L, (long)l4);
            
                {
                    if (callSite3 != false) return null;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l9;
                
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5375270596669931063L, (long)l4) == false) {
                    return null;
                }
            
            
                
                if (!this.c.a().booleanValue()) break block49;
            
                BooleanState4.c = true;
            }
            callSite = null;
            
            clientComponent493 = this;
        
            {
                if (clientComponent493.f == null) break block50;
            }
            
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = 500.0;
            objectArray4[0] = l5;
            bl = this.g.a(objectArray4);
        
            {
                if (bl) break block50;
                clientComponent492 = this;
                blockPos2 = this.f.a;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l6;
            objectArray5[0] = blockPos2;
            
            if (ZkmStringPool.a("\u00fd", (Object)clientComponent492, (Object)objectArray5, (long)-5449069730502432818L, (long)l4) == false) break block50;
            clientComponent49 = this;
            blockPos = this.f.a;
        
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l3;
            objectArray6[0] = blockPos;
            callSite = ZkmStringPool.a("\u00fd", (Object)clientComponent49, (Object)objectArray6, (long)-5358638081125001461L, (long)l4);
            
            
            if (callSite == null) break block50;
        
            BooleanState4.c = false;
            callSite2 = callSite;
        
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l;
            objectArray7[0] = "Algorithm found best base place position " + ((DataRecord18)((Object)callSite2)).a.toShortString();
            ZkmStringPool.a("r", (Object)objectArray7, (long)-5370005869388775508L, (long)l4);
            this.f = callSite;
            return new HitResult[]{((DataRecord18)((Object)callSite)).b};
        }
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l2;
        CallSite callSite5 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-5393216922310973762L, (long)l4);
        Iterator iterator = callSite5.iterator();
        while (iterator.hasNext()) {
            CallSite callSite6;
            block51: {
                BlockPos blockPos = (BlockPos)iterator.next();
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l3;
                objectArray9[0] = blockPos;
                callSite6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)-5358638081125001461L, (long)l4);
                
                CallSite callSite7;
                
                callSite7 = callSite6;
            
                if (callSite7 == null) continue;
            
                
                
                if (callSite == null) break block51;
            
            
                {
                    CallSite callSite8 = callSite;
                    if (!(((DataRecord18)((Object)callSite8)).c < ((DataRecord18)((Object)callSite6)).c)) continue;
                }
            }
            callSite = callSite6;
        }
        BooleanState4.c = false;
        
        if (callSite == null) return null;
    
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l;
        objectArray10[0] = "Algorithm found best base place position " + ((DataRecord18)((Object)callSite)).a.toShortString();
        ZkmStringPool.a("r", (Object)objectArray10, (long)-5370005869388775508L, (long)l4);
        this.f = callSite;
        this.g.a(new Object[0]);
        return new HitResult[]{((DataRecord18)((Object)callSite)).b};
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private DataRecord18 a(Object[] var1_1) {
        block59: {
            block60: {
                var2_2 = (BlockPos)var1_1[0];
                var3_3 = (Long)var1_1[1];
                v0 = var3_3 = ClientComponent49.i ^ var3_3;
                var5_4 = v0 ^ 104741863547225L;
                var7_5 = v0 ^ 8753169476932L;
                var9_6 = v0 ^ 25048153416938L;
                var11_7 = v0 ^ 8712352040660L;
                var13_8 = v0 ^ 20131701342057L;
                var15_9 = v0 ^ 44836585680491L;
                var35_10 = var2_2;
                var18_11 = (ClientAccessor27)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, lambda$check$0(net.minecraft.core.BlockPos dev.boze.client.utils.data.DataRecord net.minecraft.core.BlockPos ), (Ldev/boze/client/utils/data/DataRecord;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/BlockHitResult;)((BlockPos)var35_10);
                var19_12 = null;
                var20_13 = null;
                var21_14 = 0.0;
                var17_15 = ZkmStringPool.a("r", (long)2841464203551198247L, (long)var3_3);
                v1 = new Object[3];
                v1[2] = var2_2;
                v1[1] = null;
                v1[0] = var15_9;
                var23_16 = ZkmStringPool.a("\u00fd", (Object)this.e.ad, (Object)v1, (long)2839513081195392793L, (long)var3_3);
                
                if (var23_16 == null) {
                    return null;
                }
            
                var24_17 = new Vec3((double)var2_2.getX() + 0.5, (double)var2_2.getY() + 1.0, (double)var2_2.getZ() + 0.5);
                v3 = new Object[3];
                v3[2] = var9_6;
                v3[1] = PlaceFullMode.Full;
                v3[0] = ClientComponent49.l.player;
                v4 = new Object[5];
                v4[4] = var18_11;
                v4[3] = var5_4;
                v4[2] = var24_17;
                v4[1] = ZkmStringPool.a("\u00fd", (Object)this.e.af, (Object)v3, (long)2880783365439240057L, (long)var3_3);
                v4[0] = ClientComponent49.l.player;
                var25_18 = ClientComponent91.a(v4);
                
                v5 /* !! */  = ClientComponent62.a;
                if (var3_3 < 0L || var17_15 != false) break block59;
                if (!v5 /* !! */ ) break block60;
            
                var25_18 = 0.0;
            }
            
            v7 = new Object[2];
            v7[1] = var11_7;
            v7[0] = var25_18;
            v5 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.e.ac, (Object)v7, (long)2796132112685413930L, (long)var3_3);
        
        }
        
        if (!v5 /* !! */ ) {
            return null;
        }
    
        var27_19 = ZkmStringPool.a("\u00fd", (Object)this.e.D, (Object)new Object[0], (long)2797425846504306046L, (long)var3_3).iterator();
        block52: while (true) {
            v10 /* !! */  = var27_19.hasNext();
            while (v10 /* !! */ ) {
                block66: {
                    block68: {
                        block67: {
                            block65: {
                                block63: {
                                    block64: {
                                        block62: {
                                            block61: {
                                                var28_21 = (LivingEntity)var27_19.next();
                                                
                                                if (var3_3 < 0L) break block52;
                                                if (var17_15 != false) return null;
                                            
                                                {
                                                    if (var28_21 == null) continue block52;
                                                }
                                                var29_22 = 0.0;
                                                v13 = new Object[3];
                                                v13[2] = var9_6;
                                                v13[1] = PlaceFullMode.Full;
                                                v13[0] = var28_21;
                                                v14 = new Object[5];
                                                v14[4] = var18_11;
                                                v14[3] = var5_4;
                                                v14[2] = var24_17;
                                                v14[1] = ZkmStringPool.a("\u00fd", (Object)this.e.af, (Object)v13, (long)2880783365439240057L, (long)var3_3);
                                                v14[0] = var28_21;
                                                var31_23 = ClientComponent91.a(v14);
                                                v15 = new Object[3];
                                                v15[2] = var31_23;
                                                v15[1] = var13_8;
                                                v15[0] = var28_21;
                                                var33_20 = ZkmStringPool.a("\u00fd", (Object)this.e.D, (Object)v15, (long)2799515578198523229L, (long)var3_3);
                                                
                                                v16 = var31_23 == var29_22 ? 0 : (var31_23 > var29_22 ? 1 : -1);
                                            
                                                {
                                                    if (v16 <= 0) break block61;
                                                    v20 /* !! */  = var31_23 == var33_20 ? 0 : (var31_23 > var33_20 ? 1 : -1);
                                                    v21 = var17_15;
                                                    if (var3_3 <= 0L) ** GOTO lbl136
                                                    if (v21 != false) break block62;
                                                }
                                                if (v20 /* !! */  >= 0) {
                                                    var29_22 = var31_23;
                                                }
                                            }
                                            v22 = new Object[3];
                                            v22[2] = var29_22;
                                            v22[1] = var7_5;
                                            v22[0] = var25_18;
                                            v20 /* !! */  = (double)ZkmStringPool.a("\u00fd", (Object)this.e.D, (Object)v22, (long)2679890891582755806L, (long)var3_3);
                                        }
                                        
                                        v21 = var17_15;
lbl136:
                                        // 2 sources

                                        if (var3_3 > 0L) {
                                            if (v21 != false) break block63;
                                        }
                                        ** GOTO lbl153
                                    
                                        {
                                            if (v20 /* !! */  != false) break block64;
                                            return null;
                                        }
                                    }
                                    v20 /* !! */  = var29_22 == var21_14 ? 0 : (var29_22 > var21_14 ? 1 : -1);
                                }
                                
                                if (var3_3 < 0L) break block65;
                                v21 = var17_15;
lbl153:
                                // 2 sources

                                if (v21 != false) break block65;
                            
                                {
                                    if (v20 /* !! */  <= 0) break block66;
                                    v28 = this.e.D;
                                    if (var3_3 < 0L) break block67;
                                }
                                v20 /* !! */  = (double)v28.p.a().booleanValue();
                            }
                            
                            if (v20 /* !! */  == false) break block68;
                            v28 = this.e.D;
                        
                        }
                        
                        if (v28.m.a() == CombinedMaxSelfDmgMode.Balance) break block68;
                    
                        {
                            v35 = var25_18;
                            if (!(v35 > (double)this.e.D.n.a(new Object[0]).floatValue())) break block68;
                        }
                        v36 = var29_22;
                        if (v36 < (double)(var28_21.getHealth() + var28_21.getAbsorptionAmount())) {
                            v10 /* !! */  = var17_15;
                            if (var3_3 <= 0L) continue;
                            if (!v10 /* !! */ ) continue block52;
                        }
                    }
                    var19_12 = var2_2;
                    var20_13 = var23_16;
                    var21_14 = var29_22;
                }
                v10 /* !! */  = var17_15;
                if (var3_3 < 0L) continue;
                if (v10 /* !! */ ) break block52;
                continue block52;
            }
            break;
        }
        
        if (var19_12 == null) return null;
        return new DataRecord18(var19_12, (HitResult)var20_13, var21_14);
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        ClientComponent49 clientComponent49;
        CallSite callSite;
        long l;
        long l2;
        block21: {
            BindMode bindMode;
            Enum enum_;
            block19: {
                block20: {
                    ClientComponent49 clientComponent492;
                    block17: {
                        block18: {
                            l2 = (Long)objectArray[0];
                            long l3 = l2 = i ^ l2;
                            long l4 = l3 ^ 0x571564EEE62EL;
                            l = l3 ^ 0x48227B3CFC6CL;
                            callSite = ZkmStringPool.a("r", (long)-6039716192435049864L, (long)l2);
                            
                            clientComponent492 = this;
                            if (callSite == false) break block17;
                        
                            {
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l4;
                                if (ZkmStringPool.a("\u00fd", (Object)clientComponent492.e.ab, (Object)objectArray2, (long)-5826408334694833455L, (long)l2) == false) break block18;
                                return false;
                            }
                        }
                        clientComponent492 = this;
                    }
                    
                    enum_ = clientComponent492.a.a();
                    bindMode = BindMode.Auto;
                    if (callSite == false) break block19;
                
                    {
                        if (enum_ != bindMode) break block20;
                        return true;
                    }
                }
                
                clientComponent49 = this;
                if (l2 <= 0L) break block21;
                enum_ = clientComponent49.a.a();
                bindMode = BindMode.Bind;
            
            }
            if (enum_ != bindMode) return false;
            clientComponent49 = this;
        }
        
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = 250.0;
        objectArray3[0] = l;
        bl = clientComponent49.h.a(objectArray3);
        if (callSite == false) return bl;
    
        {
            if (bl) return false;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = 0L;
        this.h.b(objectArray4);
        return true;
    }

    /*
     * Exception decompiling
     */
    private List a(Object[] var1_1) {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block58: {
            block56: {
                block57: {
                    block55: {
                        block54: {
                            block52: {
                                block53: {
                                    block51: {
                                        block50: {
                                            block49: {
                                                var4_2 = (BlockPos)var1_1[0];
                                                var2_3 = (Long)var1_1[1];
                                                v0 = var2_3 = ClientComponent49.i ^ var2_3;
                                                var5_4 = v0 ^ 84407463009259L;
                                                var7_5 = v0 ^ 71305146848677L;
                                                var9_6 = v0 ^ 18161214551213L;
                                                var11_7 = v0 ^ 94780974809522L;
                                                var13_8 = v0 ^ 115810988054627L;
                                                var15_9 = v0 ^ 135052554635125L;
                                                var17_10 = ZkmStringPool.a("r", (long)-7622721782875959200L, (long)var2_3);
                                                
                                                v1 = var4_2.getY();
                                                if (var17_10 == false) break block49;
                                            
                                                {
                                                    v1 = v1 == ClientComponent49.l.level.getMaxY() - 1 ? 1 : 0;
                                                }
                                            }
                                            var18_11 = v1;
                                            var19_12 = var4_2.above();
                                            
                                            v4 /* !! */  = var18_11;
                                            v5 = var17_10;
                                            if (var2_3 > 0L) {
                                                if (v5 == false) break block50;
                                            }
                                            ** GOTO lbl43
                                        
                                            {
                                                if (v4 /* !! */  != 0) break block51;
                                            }
                                            v4 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.e.ac, (Object)new Object[]{var19_12}, (long)-7538371592720842850L, (long)var2_3);
                                        }
                                        
                                        v5 = var17_10;
lbl43:
                                        // 2 sources

                                        if (v5 == false) return (boolean)v4 /* !! */ ;
                                        if (v4 /* !! */  != 0) break block51;
                                        return (boolean)0;
                                    
                                    }
                                    var20_13 = var4_2.above(2);
                                    
                                    v9 /* !! */  = var18_11;
                                    if (var17_10 == false) break block52;
                                
                                    {
                                        if (v9 /* !! */  != 0) break block53;
                                        v16 = this.e.P.a();
                                    }
                                    if (!v16) break block53;
                                    v9 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.e.ac, (Object)new Object[]{var20_13}, (long)-7538371592720842850L, (long)var2_3);
                                    v17 = var17_10;
                                    if (var2_3 < 0L) ** GOTO lbl90
                                    if (v17 != false) {
                                        if (v9 /* !! */  == 0) {
                                            return false;
                                        } else {
                                            ** GOTO lbl81
                                        }
                                    }
                                    break block52;
                                }
                                v18 = new Object[1];
                                v18[0] = var5_4;
                                v9 /* !! */  = TwoBuildersPitMode.b(v18);
                            }
                            
                            if (var2_3 < 0L) break block54;
                            v17 = var17_10;
lbl90:
                            // 2 sources

                            if (v17 == false) break block54;
                            if (v9 /* !! */  != 0) {
                            }
                            ** GOTO lbl99
                        
                            var21_14 = new AABB(var4_2.above());
                            
                            if (var2_3 < 0L || var17_10 != false) break block55;
lbl99:
                            // 2 sources

                            v9 /* !! */  = this.e.P.a().booleanValue();
                        
                        }
                        
                        v21 = v9 /* !! */  != 0 ? 2.0 : 1.0;
                    
                        var22_15 = v21;
                        var21_14 = new AABB(var4_2).expandTowards(0.0, var22_15, 0.0);
                    }
                    
                    v23 = this.e;
                    if (var17_10 == false) break block56;
                
                    {
                        v26 = new Object[2];
                        v26[1] = var9_6;
                        v26[0] = var21_14;
                        if (ZkmStringPool.a("\u00fd", (Object)v23.ac, (Object)v26, (long)-7606028449973739339L, (long)var2_3) == false) break block57;
                        return false;
                    }
                }
                v23 = this.e;
            }
            v27 = new Object[3];
            v27[2] = var7_5;
            v27[1] = PlaceFullMode.Full;
            v27[0] = ClientComponent49.l.player;
            var22_16 = ZkmStringPool.a("\u00fd", (Object)v23.af, (Object)v27, (long)-7586930223100754378L, (long)var2_3);
            var23_17 = var22_16.add(0.0, ClientComponent49.l.player.getEyeHeight(ClientComponent49.l.player.getPose()), 0.0);
            v28 = new Object[2];
            v28[1] = var4_2;
            v28[0] = var15_9;
            var24_18 = ZkmStringPool.a("\u00fd", (Object)this.e.ac, (Object)v28, (long)-7614947103290021105L, (long)var2_3);
            var25_19 = new Vec3((double)var4_2.getX() + 0.5, (double)var4_2.getY() + 1.0, (double)var4_2.getZ() + 0.5);
            v29 = new Object[3];
            v29[2] = var13_8;
            v29[1] = var24_18;
            v29[0] = var23_17;
            var26_20 = ClientComponent102.b(v29);
            
            v30 = new Object[4];
            v30[3] = var26_20;
            v30[2] = var22_16;
            v30[1] = var25_19;
            v30[0] = var11_7;
            v31 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.e.C, (Object)v30, (long)-7588748116178162837L, (long)var2_3);
            if (var17_10 == false) return (boolean)v31 /* !! */ ;
        
            {
                if (v31 /* !! */  != false) break block58;
                return false;
            }
        }
        v31 /* !! */  = (CallSite)true;
        return (boolean)v31 /* !! */ ;
    }

    public String a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/ok.a>".formatted(this.a.a(), this.c.a());
    }

    private boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = i ^ l;
        return ZkmStringPool.a("\u00fd", (Object)this.e.D, (Object)new Object[0], (long)-8472375592044389952L, (long)l).isEmpty();
    }

    private static /* synthetic */ BlockHitResult lambda$check$0(BlockPos blockPos, DataRecord dataRecord, BlockPos blockPos2) {
        int n;
        BlockState blockState;
        long l;
        block7: {
            block8: {
                l = i ^ 0x28D238E071EDL;
                blockState = ClientComponent49.l.level.getBlockState(blockPos2);
                CallSite callSite = ZkmStringPool.a("r", (long)4176745517794557856L, (long)l);
                
                n = blockPos2.equals((Object)blockPos);
                if (callSite == false) break block7;
                if (n == 0) break block8;
            
                blockState = Blocks.OBSIDIAN.defaultBlockState();
            }
            
            float f = blockState.getBlock().getExplosionResistance() - 600.0f;
            n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
        
        }
        
        if (n < 0) {
            return null;
        }
    
        return blockState.getCollisionShape((BlockGetter)ClientComponent49.l.level, blockPos2).clip(dataRecord.bD(), dataRecord.bE(), blockPos2);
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

