/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CoverMode2;
import dev.boze.client.enums.FlatTallMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.NCPGrimMode2;
import dev.boze.client.enums.ObsidianBlastProofMode;
import dev.boze.client.enums.StrictMode4;
import dev.boze.client.enums.TickPacketMode2;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent130;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent150;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent86;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixininterfaces.IBlockHitResult;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.Step;
import dev.boze.client.utils.AwaitPacketHelper;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder3;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.DoubleState2;
import dev.boze.client.utils.state.FloatState6;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.LongState21;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SelfTrap
extends Module {
    public static SelfTrap x;
    private final ClientComponent130 y;
    private final AwaitPacketHelper z;
    private final ModeOption A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ValueSetting4 D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final SlotComponent3 J;
    private HitResult[] K;
    private BlockHitResult L;
    private ClientComponent11 M;
    private final LongState16 N;
    private final LongState16 O;
    private int P;
    private LinkedList Q;
    private int R;
    private static final long S;
    private static final Map V;

    private SelfTrap() {
        long l;
        long l2 = l = S ^ 0x11BD58109303L;
        long l3 = l2 ^ 0x17FF64777F4FL;
        long l4 = l2 ^ 0x55BA4644A45FL;
        super("SelfTrap", "Traps yourself with obsidian, which protects you from explosions\nIf no Obsidian, will use Ender Chests or other blast proof blocks\n", HudGraphMode.Combat, l4);
        this.y = new ClientComponent130();
        this.z = new AwaitPacketHelper();
        this.A = new ModeOption("Head", CoverMode2.Cover, "Head move\n - Open: Leave head open\n - Cover: Cover head with obsidian\n - Only: Only place head block(s)\nOnly is only recommended together with AirPlace\n");
        this.B = new ToggleOption("DoubleHead", false, "Place 2 blocks above head instead of 1", () -> {
            boolean bl;
            long l = S ^ 0x592E80267C86L;
            
            bl = this.A.a() != CoverMode2.Open;
        
            return bl;
        });
        this.C = new ToggleOption("AutoCenter", true, "Automatically center on block", () -> {
            boolean bl;
            long l = S ^ 0x5E712EEFFFB9L;
            long l2 = l ^ 0x57B5D8101439L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = this.z.a(objectArray) == NCPGrimMode2.NCP;
        
            return bl;
        });
        this.D = new ValueSetting4("AutoDisable", "Auto disable settings");
        this.E = new ToggleOption("OnJump", false, l3, "Disable when you jump", (OptionBase)this.D);
        this.F = new ToggleOption("OnStep", false, l3, "Disable when you step", (OptionBase)this.D);
        this.G = new ToggleOption("OnTP", false, l3, "Disable when you teleport/chorus", (OptionBase)this.D);
        this.H = new ToggleOption("OnDeath", true, l3, "Disable when you die", (OptionBase)this.D);
        this.I = new ToggleOption("WhenDone", false, l3, "Disable when done selfTraping", (OptionBase)this.D);
        this.J = new SlotComponent3(this, 151);
        this.K = null;
        this.L = null;
        this.N = new LongState16();
        this.O = new LongState16();
        this.P = 0;
        this.Q = new LinkedList();
        this.R = 0;
        Bootstrap.d.subscribe(this.y);
        this.p = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.y.a(new Object[0])}, (long)7028072585126321256L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        SelfTrap selfTrap;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x50D3D192A1D9L;
                l = l3 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l2);
                
                selfTrap = this;
                if (callSite != null) break block5;
            
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                if (selfTrap.z.a(objectArray2) != NCPGrimMode2.NCP) break block6;
                return String.valueOf(FloatState6.a(new Object[0]));
            }
            selfTrap = this;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        return super.b(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        SelfTrap selfTrap;
        long l;
        long l2;
        block11: {
            boolean bl;
            block9: {
                long l3;
                block10: {
                    l2 = (Long)objectArray[0];
                    long l4 = l2;
                    l = l4 ^ 0xB8CD468E2C6L;
                    long l5 = l4 ^ 0x288D2387FEB3L;
                    long l6 = l4 ^ 0x6DC56EF633CEL;
                    l3 = l4 ^ 0x670AA43A382FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-379796809992056598L, (long)l2);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    bl = ClientComponent80.a(objectArray2);
                    if (callSite != null) break block9;
                
                    {
                        if (bl) break block10;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l5;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l2);
                    return;
                }
                
                this.K = null;
                this.z.g.e(new Object[0]);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l3;
                this.z.c(objectArray4);
                this.R = 0;
                selfTrap = this;
                if (l2 <= 0L) break block11;
                bl = selfTrap.C.a();
            
            }
            if (!bl) return;
            selfTrap = this;
        }
        
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        if (selfTrap.z.a(objectArray5) != NCPGrimMode2.NCP) return;
        ClientComponent94.a(new Object[0]);
        return;
    
    }

    @Override
    public void l() {
        long l;
        long l2 = l = S ^ 0x4741699FF710L;
        long l3 = l2 ^ 0x2203EF32C679L;
        long l4 = l2 ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = this;
        ClientComponent124.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        this.z.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(DoubleState2 doubleState2) {
        Object object;
        long l;
        long l2;
        block7: {
            l2 = S ^ 0x2E7A739BF574L;
            l = l2 ^ 0x4BF728B0281L;
            CallSite callSite = ZkmStringPool.a("r", (long)470798655882013912L, (long)l2);
            
            object = this.F.a();
            if (callSite != null) break block7;
        
            {
                if (!object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)Step.x, (Object)new Object[0], (long)395182756005948646L, (long)l2);
        }
        
        if (!object) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)446180375824373131L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState12 moduleState12) {
        block10: {
            boolean bl;
            long l;
            long l2;
            block9: {
                l2 = S ^ 0x4CC39A0C062L;
                l = l2 ^ 0x2E0938B03797L;
                CallSite callSite = ZkmStringPool.a("r", (long)3719610815736650190L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite != null) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.H.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3685928041495142557L, (long)l2);
            }
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(ModuleState10 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [86[CATCHBLOCK]], but top level block is 40[TRYBLOCK]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        BlockPos[] blockPosArray;
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l = S ^ l;
        long l3 = l2 ^ 0x1536CCB5B02BL;
        long l4 = l2 ^ 0x1A247CC2E6EFL;
        long l5 = l2 ^ 0x4DAB3C6ECDBAL;
        long l6 = l2 ^ 0x32BF37C71BE9L;
        long l7 = l2 ^ 0x28AEC06C3706L;
        long l8 = l2 ^ 0x6EB17E895D70L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = this.z.M;
        objectArray2[1] = l6;
        objectArray2[0] = (ObsidianBlastProofMode)this.z.L.a();
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = this.z.a(objectArray3);
        objectArray4[1] = LongState21.a(objectArray2);
        objectArray4[0] = l8;
        int n = ClientComponent118.h(objectArray4);
        CallSite callSite = ZkmStringPool.a("r", (long)6234887317755690198L, (long)l);
        
        if (n == -1) {
            return;
        }
    
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l7;
        AABB aABB = AwaitPacketHelper.a(objectArray5);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l5;
        objectArray6[1] = FlatTallMode.Flat;
        objectArray6[0] = aABB;
        BlockPos[] blockPosArray2 = blockPosArray = ClientComponent150.a(objectArray6);
        int n2 = blockPosArray2.length;
        int n3 = 0;
        while (n3 < n2) {
            CallSite callSite2;
            block9: {
                block10: {
                    block11: {
                        BlockPos blockPos2 = blockPosArray2[n3];
                        
                        callSite2 = callSite;
                        if (l < 0L) break block9;
                        if (callSite2 != null) break block10;
                    
                        {
                            if (!blockPos2.equals((Object)blockPos)) break block11;
                        }
                        Object[] objectArray7 = new Object[7];
                        objectArray7[6] = l3;
                        objectArray7[5] = null;
                        objectArray7[4] = null;
                        objectArray7[3] = -1;
                        objectArray7[2] = n;
                        objectArray7[1] = this.J;
                        objectArray7[0] = blockPos;
                        this.z.g(objectArray7);
                        return;
                    }
                    ++n3;
                }
                callSite2 = callSite;
            }
            if (callSite2 == null) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder2 var1_1) {
        block35: {
            block34: {
                v0 = var2_2 = SelfTrap.S ^ 27038391167245L;
                var4_3 = v0 ^ 61685100465971L;
                var6_4 = v0 ^ 101478267213726L;
                var8_5 = v0 ^ 63830559528110L;
                var10_6 = v0 ^ 57756619098616L;
                var12_7 = v0 ^ 66971035514919L;
                var14_8 = ZkmStringPool.a("r", (long)-7281852140094705503L, (long)var2_2);
                
                v1 = this;
            
                {
                    if (!v1.z.a()) break block34;
                    return;
                }
            }
            
            if (this.M != null) {
            }
            ** GOTO lbl103
        
            v5 = new Object[3];
            v5[2] = this.z.M;
            v5[1] = var6_4;
            v5[0] = (ObsidianBlastProofMode)this.z.L.a();
            v6 = new Object[2];
            v6[1] = var4_3;
            v6[0] = LongState21.a(v5);
            var15_9 = ClientComponent118.i(v6);
            
            v7 = var15_9;
            v8 = -1;
        
            {
                if (v7 == v8) break block35;
                v12 = SelfTrap.l.player.getInventory().getSelectedSlot();
            }
            
            if (v12 != var15_9) {
            }
            ** GOTO lbl90
        
            {
                v17 = new Object[2];
                v17[1] = this.z.i.d(new Object[0]) * 50.0;
                v17[0] = var10_6;
                v18 = this.N.a(v17);
                if (!v18) break block35;
            }
            v19 = new Object[4];
            v19[3] = var15_9;
            v19[2] = var12_7;
            v19[1] = 151;
            v19[0] = this;
            v20 = ClientComponent124.a(v19);
            
            if (!v20) break block35;
            this.N.a(new Object[0]);
            v21 = this;
        
            
            v21.z.i.e(new Object[0]);
            break block35;
lbl90:
            // 1 sources

            v23 = new Object[4];
            v23[3] = var15_9;
            v23[2] = var12_7;
            v23[1] = 151;
            v23[0] = this;
            ClientComponent124.a(v23);
        
        }
        
        return;
lbl103:
        // 1 sources

        v25 = new Object[2];
        v25[1] = var8_5;
        v25[0] = this;
        ClientComponent124.a(v25);
        v26 = this;
    
        v26.N.a(new Object[0]);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block74: {
            block72: {
                block73: {
                    block71: {
                        block70: {
                            block69: {
                                block68: {
                                    block67: {
                                        block66: {
                                            block65: {
                                                block63: {
                                                    block64: {
                                                        var2_2 = (Long)var1_1[0];
                                                        v0 = var2_2 = SelfTrap.S ^ var2_2;
                                                        var4_3 = v0 ^ 55756552933164L;
                                                        var6_4 = v0 ^ 127781757238092L;
                                                        var8_5 = v0 ^ 138578253816511L;
                                                        var10_6 = v0 ^ 101897180169802L;
                                                        var12_7 = v0 ^ 77778612480677L;
                                                        var14_8 = v0 ^ 697939787987L;
                                                        var16_9 = v0 ^ 121352403937844L;
                                                        var18_10 = ZkmStringPool.a("r", (long)803236024977662325L, (long)var2_2);
                                                        while (!this.Q.isEmpty()) {
                                                            
                                                            v1 = this;
                                                            if (var2_2 < 0L) break block63;
                                                            ((Runnable)v1.Q.poll()).run();
                                                            if (var18_10 == null) {
                                                                continue;
                                                            }
                                                            break block64;
                                                        
                                                        }
                                                        
                                                        v3 = this.E.a();
                                                        if (var18_10 != null) break block65;
                                                        if (!v3) break block64;
                                                        ** GOTO lbl31
                                                    
                                                    }
                                                    v1 = this;
                                                }
                                                v3 = v1.z.c.a();
                                            }
                                            
                                            v5 = var18_10;
lbl60:
                                            // 2 sources

                                            if (var2_2 <= 0L) ** GOTO lbl74
                                            if (v5 != null) break block66;
                                            if (!v3) break block67;
                                            ** GOTO lbl67
                                        
                                        }
                                        
                                        v5 = var18_10;
lbl74:
                                        // 2 sources

                                        if (v5 != null) break block68;
                                        if (!v3) break block67;
                                    
                                        v3 = true;
                                        break block68;
                                    }
                                    v3 = false;
                                }
                                
                                v13 = new Object[2];
                                v13[1] = var8_5;
                                v13[0] = v3;
                                v14 /* !! */  = ZkmStringPool.a("r", (Object)v13, (long)657136984295838874L, (long)var2_2);
                                if (var18_10 != null) break block69;
                                if (v14 /* !! */  != false) {
                                    return false;
                                }
                            
                                v17 = new Object[3];
                                v17[2] = this.z.M;
                                v17[1] = var10_6;
                                v17[0] = (ObsidianBlastProofMode)this.z.L.a();
                                v18 = new Object[1];
                                v18[0] = var6_4;
                                v19 = new Object[3];
                                v19[2] = this.z.a(v18);
                                v19[1] = LongState21.a(v17);
                                v19[0] = var14_8;
                                v14 /* !! */  = (CallSite)ClientComponent118.h(v19);
                            }
                            var19_11 = v14 /* !! */ ;
                            
                            v20 /* !! */  = var19_11;
                            if (var18_10 != null) return (boolean)v20 /* !! */ ;
                            if (v20 /* !! */  != -1) break block70;
                            ** GOTO lbl124
                        
                        }
                        v23 = new Object[1];
                        v23[0] = var12_7;
                        var20_12 = AwaitPacketHelper.a(v23);
                        var21_13 = ((CoverMode2)this.A.a()).a;
                        
                        v24 = this.B.a().booleanValue();
                        v25 = var18_10;
                        if (var2_2 < 0L) ** GOTO lbl167
                        if (v25 != null) break block71;
                        if (v24 == 0) ** GOTO lbl159
                        ** GOTO lbl144
                    
                        var21_13 = FlatTallMode.DoubleTop;
                        
                        if (var2_2 <= 0L) break block72;
                        break block73;
lbl159:
                        // 2 sources

                        v30 = this;
                    
                        v24 = v30.B.a().booleanValue();
                    }
                    
                    v25 = var18_10;
lbl167:
                    // 2 sources

                    if (var2_2 < 0L) ** GOTO lbl198
                    if (v25 != null) break block74;
                    if (v24 == 0) break block73;
                    ** GOTO lbl174
                
                    var21_13 = FlatTallMode.DoubleHead;
                }
                v36 = new Object[4];
                v36[3] = var16_9;
                v36[2] = var21_13;
                v36[1] = var20_12;
                v36[0] = this.z;
                this.K = ClientComponent150.a(v36);
            }
            v24 = this.K.length;
        }
        
        v25 = var18_10;
lbl198:
        // 2 sources

        if (v25 != null) return (boolean)v24;
        if (v24 != 0) return (boolean)1;
        ** GOTO lbl204
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        ClientComponent11 clientComponent11;
        GhostRotations ghostRotations;
        long l;
        long l2;
        block33: {
            SelfTrap selfTrap;
            block34: {
                block31: {
                    SelfTrap selfTrap2;
                    block32: {
                        CallSite callSite;
                        block29: {
                            block30: {
                                l2 = (Long)objectArray[0];
                                long l3 = l2 = S ^ l2;
                                l = l3 ^ 0x250BE8926BD8L;
                                long l4 = l3 ^ 0x4CFDD43A32FAL;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)-3508350473167772385L, (long)l2);
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.z.h;
                                objectArray2[1] = this.z.g;
                                objectArray2[0] = this.z.e;
                                ClientComponent95.a.a(objectArray2);
                                callSite = callSite2;
                                
                                selfTrap2 = this;
                                if (callSite != null) break block29;
                            
                                {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l4;
                                    if (ZkmStringPool.a("\u00fd", (Object)selfTrap2, (Object)objectArray3, (long)-3584519725382065484L, (long)l2) != false) break block30;
                                }
                                this.M = null;
                                return false;
                            }
                            selfTrap2 = this;
                        }
                        
                        if (callSite != null) break block31;
                    
                        {
                            if (selfTrap2.K == null) break block32;
                            if (this.K.length == 0) break block32;
                        }
                        selfTrap = this;
                        if (l2 < 0L) break block33;
                        if (selfTrap.K[0] instanceof BlockHitResult) break block34;
                    }
                    selfTrap2 = this;
                }
                selfTrap2.M = null;
                return false;
            }
            selfTrap = this;
        }
        
        selfTrap.L = (BlockHitResult)this.K[0];
        ghostRotations = GhostRotations.x;
    
        {
            clientComponent11 = ghostRotations.O == null ? new ClientComponent11((Entity)SelfTrap.l.player) : GhostRotations.x.O;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.L.getLocation();
        objectArray4[0] = SelfTrap.l.player.getEyePosition();
        ClientComponent11 clientComponent112 = VectorHelper.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.z.f.a();
        objectArray5[1] = l;
        objectArray5[0] = clientComponent112;
        this.M = clientComponent11.e(objectArray5);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=149)
    public void a(BooleanState2 booleanState2) {
        Object object;
        long l;
        int n;
        block13: {
            AwaitPacketHelper awaitPacketHelper;
            CallSite callSite;
            long l2;
            long l3;
            block12: {
                long l4 = l3 = S ^ 0x756458C80299L;
                l2 = l4 ^ 0x21E9586AC8BAL;
                long l5 = l4 ^ 0x68E60B2EAD3DL;
                n = (int)(l5 >>> 32);
                l = l5 << 32 >>> 32;
                callSite = ZkmStringPool.a("r", (long)-1052215051705394379L, (long)l3);
                
                awaitPacketHelper = this.z;
                if (callSite != null) break block12;
            
                {
                    if (awaitPacketHelper.a()) return;
                }
                awaitPacketHelper = this.z;
            }
            
            if (awaitPacketHelper.d.a() == MouseMode.Mouse) return;
        
            {
                object = booleanState2.a(new Object[0]);
                if (callSite != null) break block13;
            }
            if (object) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-946036837726036036L, (long)l3);
        }
        if (!object) {
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = n;
        objectArray[0] = clientComponent11 -> {
            boolean bl;
            BlockHitResult blockHitResult;
            long l;
            block14: {
                BlockHitResult blockHitResult2;
                block15: {
                    CallSite callSite;
                    block12: {
                        block13: {
                            long l2 = l = S ^ 0x1B575CAF0EFFL;
                            long l3 = l2 ^ 0x4ABD7970E904L;
                            long l4 = l2 ^ 0x703D1BD31E20L;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = true;
                            objectArray2[2] = clientComponent11;
                            objectArray2[1] = l4;
                            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)-225198790682768225L, (long)l);
                            blockHitResult2 = ClientComponent151.b(objectArray2);
                            callSite = ZkmStringPool.a("r", (long)-215141649659930797L, (long)l);
                            
                            blockHitResult = blockHitResult2;
                            if (callSite != null) break block12;
                        
                            if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                            return false;
                        }
                        blockHitResult = blockHitResult2;
                    }
                    
                    if (callSite != null) break block14;
                
                    if (blockHitResult.getBlockPos() == this.L.getBlockPos()) break block15;
                    return false;
                }
                blockHitResult = blockHitResult2;
            }
            
            bl = blockHitResult.getDirection() == this.L.getDirection();
        
            return bl;
        };
        booleanState2.a(new Object[]{this.M.c(objectArray)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=149)
    public void a(ModuleState4 moduleState4) {
        AwaitPacketHelper awaitPacketHelper;
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        block41: {
            Screen screen;
            boolean bl2;
            long l8 = l7 = S ^ 0x6E23FB8D16FBL;
            long l9 = l8 ^ 0x1AEB7EC2C73L;
            l6 = l8 ^ 0x7C378A455730L;
            l5 = l8 ^ 0xCA62FA3E5ACL;
            l4 = l8 ^ 0x3AAEFB2FDCD8L;
            l3 = l8 ^ 0x3FC9DE52F100L;
            l2 = l8 ^ 0x549BCF10624L;
            l = l8 ^ 0x3CC68201B7F8L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1943342015844266153L, (long)l7);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l9;
            bl2 = ClientComponent80.a(objectArray);
        
            {
                if (!bl2) return;
            }
            if (moduleState4.a(new Object[0])) {
                return;
            }
            
            screen = SelfTrap.l.gui.screen();
        
            {
                if (screen == null) break block41;
            }
            
            if (!(SelfTrap.l.gui.screen() instanceof ClickGuiScreen)) {
                return;
            }
        
        }
        
        bl = this.z.a();
    
        
        if (bl) return;
    
        {
            awaitPacketHelper = this.z;
        }
        
        if (awaitPacketHelper.d.a() == MouseMode.Normal) {
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1820268139223266338L, (long)l7) == false) {
            return;
        }
    
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)SelfTrap.l.player);
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        ClientComponent11 clientComponent112 = this.M.b(objectArray);
        ClientComponent11 clientComponent113 = clientComponent112.h(new Object[]{clientComponent11});
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = clientComponent113;
        objectArray2[0] = l5;
        Pair[] pairArray = ClientComponent11.a(objectArray2);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n2 = 0;
        while (true) {
            block42: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block43: {
                    BlockHitResult blockHitResult2;
                    if (n2 >= n) {
                        moduleState4.d += ((Double)pair.getFirst()).doubleValue();
                        moduleState4.e += ((Double)pair.getSecond()).doubleValue();
                        moduleState4.b(new Object[]{true});
                        return;
                    }
                    pair2 = pairArray2[n2];
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l3;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = pair2;
                    objectArray4[1] = clientComponent11;
                    objectArray4[0] = l;
                    Object[] objectArray5 = new Object[4];
                    objectArray5[3] = true;
                    objectArray5[2] = ClientComponent11.l(objectArray4);
                    objectArray5[1] = l2;
                    objectArray5[0] = (double)ZkmStringPool.a("r", (Object)objectArray3, (long)-1955798569400953701L, (long)l7);
                    blockHitResult = ClientComponent151.b(objectArray5);
                    
                    
                    blockHitResult2 = blockHitResult;
                
                
                    {
                        if (blockHitResult2.getType() == HitResult.Type.MISS) break block42;
                    }
                    
                    
                    if (blockHitResult.getBlockPos() == this.L.getBlockPos()) break block43;
                    break block42;
                
                
                }
                if (blockHitResult.getDirection() == this.L.getDirection()) {
                    pair = pair2;
                }
            }
            ++n2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=149)
    public void a(ClientComponent5 var1_1) {
        block35: {
            v0 = var2_2 = SelfTrap.S ^ 58594721429505L;
            var4_3 = v0 ^ 66581982974849L;
            var6_4 = v0 ^ 49985728456789L;
            var8_5 = v0 ^ 55994348443530L;
            var10_6 = v0 ^ 45726516514599L;
            var12_7 = v0 ^ 89240272902460L;
            var14_8 = v0 ^ 8651312622963L;
            var16_9 = v0 ^ 34060130416200L;
            var18_10 = v0 ^ 69785103150651L;
            var20_11 = ZkmStringPool.a("r", (long)-8359375994053615187L, (long)var2_2);
            
            if (this.z.b()) {
                return;
            }
        
            v2 = new Object[1];
            v2[0] = var6_4;
            this.z.e(v2);
            v3 = new Object[1];
            v3[0] = var4_3;
            v4 = new Object[3];
            v4[2] = this.z.d(new Object[0]);
            v4[1] = var10_6;
            v4[0] = this.z.a((Object[])v3).interactMode;
            
            if (var1_1.b(v4)) {
                return;
            }
        
            v6 = new Object[1];
            v6[0] = var8_5;
            
            if (ZkmStringPool.a("r", (Object)v6, (long)-8487383849933024924L, (long)var2_2) != false) {
                return;
            }
        
            
            
            if (this.P <= 0) break block35;
        
            --this.P;
            return;
        
        }
        v10 = new Object[1];
        v10[0] = var16_9;
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-8434283006608546298L, (long)var2_2) == false) {
            return;
        }
    
        
        if (this.z.d(new Object[0]) == false) return;
    
        var21_12 = 0;
        while (var21_12 < this.K.length) {
            block37: {
                block36: {
                    var22_13 = this.K[var21_12];
                    var23_14 = var22_13.getLocation();
                    var24_15 = false;
                    
                    if (!(var22_13 instanceof BlockHitResult)) break block36;
                
                    var25_16 = (BlockHitResult)var22_13;
                    var26_17 = var25_16.getBlockPos();
                    var27_18 = ((IBlockHitResult)var25_16).boze$getAttack();
                    if (var27_18 == null) ** GOTO lbl-1000
                    var28_19 = Surround.S.makeBoundingBox(var27_18);
                    
                    if (var28_19.contains(SelfTrap.l.player.getEyePosition())) break block37;
                
                    var23_14 = var27_18;
                    var24_15 = true;
                    
                    break block36;
                
lbl-1000:
                    // 1 sources

                    {
                        if (!SelfTrap.l.level.getBlockState(var26_17).isAir()) break block36;
                        v18 = new Object[1];
                        v18[0] = var4_3;
                        v19 = this.z.a(v18) == NCPGrimMode2.Grim;
                    }
                    
                    v20 = new Object[2];
                    v20[1] = v19;
                    v20[0] = var14_8;
                    if (ZkmStringPool.a("r", (Object)v20, (long)-8573700352142122082L, (long)var2_2) == false) break block36;
                    break block37;
                
                }
                v23 = new Object[2];
                v23[1] = var23_14;
                v23[0] = var18_10;
                var1_1.c(v23);
                this.R = var21_12;
                v24 = new Object[3];
                v24[2] = var24_15;
                v24[1] = var1_1;
                v24[0] = var12_7;
                this.z.d(v24);
                return;
            }
            ++var21_12;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=151)
    public void a(ClientComponent8 var1_1) {
        block193: {
            block202: {
                block195: {
                    block194: {
                        block192: {
                            block191: {
                                block201: {
                                    block190: {
                                        v0 = var2_2 = SelfTrap.S ^ 35102843714574L;
                                        var4_3 = v0 ^ 69683557734960L;
                                        var6_4 = v0 ^ 75353949035011L;
                                        var8_5 = v0 ^ 131974833808712L;
                                        var10_6 = v0 ^ 100266433381021L;
                                        var12_7 = v0 ^ 86673429555220L;
                                        var14_8 = v0 ^ 57165410147579L;
                                        var16_9 = v0 ^ 84984337935525L;
                                        var18_10 = v0 ^ 24369417443214L;
                                        var20_11 = v0 ^ 87449802366635L;
                                        var22_12 = v0 ^ 127175359528859L;
                                        var24_13 = v0 ^ 133679037343336L;
                                        var26_14 = v0 ^ 102788544121087L;
                                        var28_15 = v0 ^ 81262052775350L;
                                        var30_16 = v0 ^ 52963212103324L;
                                        var32_17 = v0 ^ 15351379247509L;
                                        var34_18 = v0 ^ 128124309974225L;
                                        var36_19 = v0 ^ 88925246304126L;
                                        var38_20 = v0 ^ 134894221692263L;
                                        var40_21 = v0 ^ 138779335407346L;
                                        var42_22 = v0 ^ 85792531176437L;
                                        var44_23 = v0 ^ 42421321413325L;
                                        var46_24 = v0 ^ 92278133022629L;
                                        var48_25 = v0 ^ 81095067897894L;
                                        var50_26 = v0 ^ 50001663469948L;
                                        var52_27 = v0 ^ 7968513541124L;
                                        var58_28 = ZkmStringPool.a("r", (long)5760857593052947874L, (long)var2_2);
                                        
                                        v1 = this.z.c.a();
                                    
                                        {
                                            if (!v1) break block190;
                                        }
                                        
                                        if (!this.z.a()) break block190;
                                    
                                        v5 = true;
                                        break block201;
                                    }
                                    v5 = false;
                                }
                                
                                v6 = new Object[2];
                                v6[1] = var24_13;
                                v6[0] = v5;
                                v7 = ZkmStringPool.a("r", (Object)v6, (long)5605179465872625741L, (long)var2_2);
                            
                                {
                                    if (v7 != false) return;
                                }
                                v10 = new Object[1];
                                v10[0] = var18_10;
                                v11 = new Object[3];
                                v11[2] = this.z.d(new Object[0]);
                                v11[1] = this.z.a((Object[])v10).type;
                                v11[0] = var28_15;
                                if (var1_1.b(v11)) {
                                    return;
                                }
                                
                                v12 = this;
                            
                                {
                                    if (v12.K != null) break block191;
                                    return;
                                }
                            }
                            
                            v15 = this.z.h(new Object[0]);
                        
                            {
                                if (!v15) break block192;
                            }
                            this.K = null;
                            this.R = 0;
                            return;
                        }
                        
                        
                        if (!this.z.b()) break block193;
                    
                    
                        {
                            v24 = new Object[1];
                            v24[0] = var46_24;
                            this.z.a(v24);
                        }
                        if (this.L == null || this.M == null) {
                            
                            v25 = this.z;
                        
                            {
                                v28 = new Object[1];
                                v28[0] = var8_5;
                                if (v25.e(v28) != false) return;
                            }
                            v29 = new Object[1];
                            v29[0] = var38_20;
                            this.z.c(v29);
                            return;
                        }
                        v30 = new Object[3];
                        v30[2] = this.z.M;
                        v30[1] = var10_6;
                        v30[0] = (ObsidianBlastProofMode)this.z.L.a();
                        v31 = new Object[2];
                        v31[1] = var4_3;
                        v31[0] = LongState21.a(v30);
                        var59_29 = ClientComponent118.i(v31);
                        
                        v32 = var59_29;
                    
                        {
                            if (v32 == -1) break block194;
                            if (SelfTrap.l.player.getInventory().getSelectedSlot() == var59_29) break block195;
                        }
                    }
                    v38 = new Object[1];
                    v38[0] = var8_5;
                    
                    if (!this.z.e(v38)) {
                        v39 = new Object[1];
                        v39[0] = var38_20;
                        this.z.c(v39);
                    }
                
                    this.K = null;
                    this.L = null;
                    this.O.a(new Object[0]);
                    return;
                }
                
                v41 = GhostRotations.x;
            
                {
                    var60_31 = v41.O == null ? new ClientComponent11((Entity)SelfTrap.l.player) : GhostRotations.x.O;
                }
                v44 = new Object[1];
                v44[0] = var42_22;
                v45 = new Object[4];
                v45[3] = true;
                v45[2] = var60_31;
                v45[1] = var34_18;
                v45[0] = (double)ZkmStringPool.a("r", (Object)v44, (long)5633697876651097710L, (long)var2_2);
                var61_33 = ClientComponent151.b(v45);
                
                v46 = new Object[3];
                v46[2] = var16_9;
                v46[1] = var61_33;
                v46[0] = this.L;
                v47 = ClientComponent36.a(v46);
            
                {
                    if (!v47) ** GOTO lbl-1000
                    v56 = this;
                }
                v57 = new Object[2];
                v57[1] = this.z.j.d(new Object[0]) * 50.0;
                v57[0] = var14_8;
                if (v56.O.a(v57)) {
                    v58 = new Object[2];
                    v58[1] = var6_4;
                    v58[0] = this.L;
                    if (this.z.c(v58)) {
                        ((KeyBindingAccessor)SelfTrap.l.options.keyUse).setClickCount(1);
                        v59 = new Object[1];
                        v59[0] = var12_7;
                        this.z.b(v59);
                        this.O.a(new Object[0]);
                        this.z.j.e(new Object[0]);
                        v60 = new Object[2];
                        v60[1] = this.L;
                        v60[0] = var30_16;
                        this.y.a(v60);
                    }
                }
                break block202;
lbl-1000:
                // 1 sources

                {
                    v61 = this;
                }
                v62 = new Object[1];
                v62[0] = var8_5;
                
                if (!v61.z.e(v62)) {
                    v63 = new Object[1];
                    v63[0] = var38_20;
                    this.z.c(v63);
                }
            
                this.O.a(new Object[0]);
            }
            this.K = null;
            this.L = null;
            return;
        }
        for (var59_30 = 0; var59_30 < this.K.length; ++var59_30) {
            block198: {
                block200: {
                    block199: {
                        block203: {
                            block197: {
                                block196: {
                                    var60_32 = this.K[var59_30];
                                    
                                    if (var60_32.getType() != HitResult.Type.BLOCK) continue;
                                
                                    v66 = new Object[3];
                                    v66[2] = this.z.M;
                                    v66[1] = var10_6;
                                    v66[0] = (ObsidianBlastProofMode)this.z.L.a();
                                    v67 = new Object[1];
                                    v67[0] = var22_12;
                                    v68 = new Object[3];
                                    v68[2] = this.z.a(v67);
                                    v68[1] = LongState21.a(v66);
                                    v68[0] = var52_27;
                                    var61_34 = ClientComponent118.h(v68);
                                    
                                    if (var61_34 == -1) {
                                        break;
                                    }
                                
                                    var62_44 = (BlockHitResult)var60_32;
                                    var63_45 = var62_44.getBlockPos();
                                    var64_35 = SelfTrap.l.level.getBlockState(var63_45).isAir();
                                    
                                    if (var64_35) break block196;
                                
                                    var63_45 = var63_45.relative(var62_44.getDirection());
                                }
                                
                                v71 = new Object[4];
                                v71[3] = SelfTrap.l.player;
                                v71[2] = var63_45;
                                v71[1] = var20_11;
                                v71[0] = var62_44.getBlockPos();
                                v72 = this.z.i(v71);
                            
                                
                                if (v72) {
                                    continue;
                                }
                            
                                
                                v76 = this.J;
                                v77 = new Object[1];
                                v77[0] = var22_12;
                                v78 = this.z.a(v77);
                                v79 = var61_34;
                                v80 = this.z.v.a();
                            
                                {
                                    if (!v80) break block197;
                                }
                                
                                if (!this.z.v.e(new Object[0])) break block197;
                            
                                v84 = true;
                                break block203;
                            }
                            v84 = false;
                        }
                        
                        v85 = new Object[4];
                        v85[3] = v84;
                        v85[2] = v79;
                        v85[1] = var26_14;
                        v85[0] = v78;
                        v86 = v76.b(v85);
                    
                        {
                            if (!v86) break;
                        }
                        
                        
                        if (!this.z.d(new Object[0])) break block198;
                    
                    
                        {
                            if (!var64_35) break block199;
                        }
                        v95 = new Object[1];
                        v95[0] = var18_10;
                        
                        v96 = new Object[2];
                        v96[1] = this.z.a(v95) == NCPGrimMode2.Grim;
                        v96[0] = var50_26;
                        if (ZkmStringPool.a("r", (Object)v96, (long)5551586298313353105L, (long)var2_2) != false) break block200;
                    
                    }
                    
                    v98 = this.R;
                
                    {
                        if (var59_30 <= v98) break block200;
                        v102 = new Object[2];
                        v102[1] = var62_44.getLocation();
                        v102[0] = var48_25;
                        ** if (this.z.b((Object[])v102)) goto lbl-1000
                    }
lbl-1000:
                    // 1 sources

                    {
                        break;
                    }
lbl-1000:
                    // 1 sources

                    {
                        break block198;
                    }
                }
                
                v103 = this.R;
            
                if (var59_30 != v103 && (var65_37 = ((IBlockHitResult)var62_44).boze$getAttack()) != null) {
                    var66_39 = Surround.S.makeBoundingBox(var65_37);
                    
                    v105 = var66_39.contains(SelfTrap.l.player.getEyePosition());
                
                    {
                        if (v105) break block198;
                        v111 = new Object[2];
                        v111[1] = var65_37;
                        v111[0] = var48_25;
                        v112 = this.z.b(v111);
                    }
                    if (!v112) break;
                }
            }
            var65_36 = false;
            v113 = new Object[3];
            v113[2] = var62_44;
            v113[1] = var40_21;
            v113[0] = this.z;
            var66_38 = ClientComponent150.b(v113);
            
            v114 = var66_38;
        
            if (v114 && this.z.F.a() == StrictMode4.On) {
                var65_36 = true;
            }
            
            if (SelfTrap.l.level.getBlockState(var62_44.getBlockPos()).isAir()) {
            }
            ** GOTO lbl-1000
        
            {
                v120 = var62_44;
                v121 = var61_34 == -2;
            }
            
            v122 = new Object[3];
            v122[2] = var44_23;
            v122[1] = v121;
            v122[0] = v120;
            ZkmStringPool.a("r", (Object)v122, (long)5704554109728081299L, (long)var2_2);
        
lbl-1000:
            // 1 sources

            {
                v125 = var1_1;
                v126 = this;
                v127 = VanillaPacketMode.Packet;
                v128 = this.z.w.a();
                v129 = this.z.D.a() != TickPacketMode2.Off;
            }
            
            v130 = var62_44;
            v131 = var61_34 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        
            var54_40 = v131;
            var55_41 = v130;
            var56_42 = v129;
            var57_43 = v128;
            v133 = new Object[7];
            v133[6] = var54_40;
            v133[5] = var55_41;
            v133[4] = var56_42;
            v133[3] = var57_43;
            v133[2] = var32_17;
            v133[1] = v127;
            v133[0] = v126;
            v125.e(v133);
            
            ClientComponent131.a.put(var63_45, System.currentTimeMillis());
            v134 = new Object[2];
            v134[1] = var62_44;
            v134[0] = var30_16;
            this.y.a(v134);
            this.P = this.z.b(new Object[0]);
        
            {
                if (!var65_36) continue;
            }
            ClientComponent131.a.remove(var63_45);
        }
        v137 = new Object[1];
        v137[0] = var36_19;
        this.J.a(v137);
        this.K = null;
        this.R = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder3 singletonHolder3) {
        block6: {
            SelfTrap selfTrap;
            long l;
            long l2;
            block5: {
                l2 = S ^ 0x4743B5FC781DL;
                l = l2 ^ 0x6D86B4EC8FE8L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8367136308191845967L, (long)l2);
                
                selfTrap = this;
                if (callSite != null) break block5;
            
                {
                    if (!selfTrap.E.a().booleanValue()) break block6;
                }
                selfTrap = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)selfTrap, (Object)objectArray, (long)-8405881251157468958L, (long)l2);
        }
    }

    private static /* synthetic */ void lambda$onPacketReceive$0(Vec3 vec3) {
        long l = S ^ 0x16DF03D20D84L;
        long l2 = l ^ 0x2BCBE43D434L;
        Object[] objectArray = new Object[2];
        objectArray[1] = vec3;
        objectArray[0] = l2;
        ClientComponent86.b(objectArray);
    }

    static {
        S = 56901017532048L;
        V = new HashMap(13);
        x = new SelfTrap();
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

