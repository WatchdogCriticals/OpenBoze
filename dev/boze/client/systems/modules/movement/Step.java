/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.world.entity.ai.attributes.Attributes
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.VanillaNCPMode2;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.DoubleState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.ai.attributes.Attributes;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Step
extends Module {
    public static final Step x;
    private final LinkedHashMap y;
    private final LinkedHashMap z;
    private final ModeOption A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ValueSetting9 D;
    private final ValueSetting2 E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private boolean I;
    private final LongState16 J;
    private final LongState16 K;
    private boolean L;
    private static final long M;
    private static final Map P;

    public Step() {
        long l;
        long l2 = l = M ^ 0x4C4CE4AA4B89L;
        long l3 = l2 ^ 0x5DF92CCC8C0FL;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x4B443EFA67A1L;
        long l5 = l2 ^ 0x3D7627F78B54L;
        long l6 = l2 ^ 0x1644FF098A59L;
        int n4 = (int)(l6 >>> 32);
        int n5 = (int)(l6 << 32 >>> 48);
        int n6 = (int)(l6 << 48 >>> 48);
        super("Step", "Automatically steps up blocks", HudGraphMode.Movement, l5);
        this.y = new LinkedHashMap();
        this.z = new LinkedHashMap();
        this.A = new ModeOption("Mode", VanillaNCPMode2.Vanilla, "Mode for step");
        this.B = new ToggleOption("OnlyForward", false, "Only step while holding forward without backward\nStrafing is allowed\n");
        this.C = new ToggleOption("Upwards", true, "Step upwards");
        this.D = new ValueSetting9("Height", 1.0f, 1.0f, 3.0f, n, 0.5f, "Upwards step height", (short)n2, this.C, n3);
        this.E = new ValueSetting2(n4, (short)n5, "Delay", 0, (char)n6, 0, 500, 50, "Delays each step", this.C);
        this.F = new ToggleOption("UseTimer", false, "Use timer to minimize flagging");
        this.G = new ToggleOption("SurroundDisable", false, "Disables step when surrounding");
        this.H = new ToggleOption("ReEnable", false, "Re-enable Step when Surround turns off\nOnly if SurroundDisable was the reason it got disabled", l4, this.G::a, this.G);
        this.I = false;
        this.J = new LongState16();
        this.K = new LongState16();
        this.L = false;
        this.y.put(1.0, new double[]{0.42, 0.753});
        this.y.put(1.5, new double[]{0.42, 0.75, 1.0, 1.16, 1.23, 1.2});
        this.y.put(2.0, new double[]{0.42, 0.78, 0.63, 0.51, 0.9, 1.21, 1.45, 1.43});
        this.y.put(2.5, new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652, 1.869, 2.019, 1.907});
        this.z.put(1.0, new double[]{0.42, 0.753});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        CallSite callSite;
        long l = (Long)objectArray[0];
        long l2 = (l = M ^ l) ^ 0x5D5EB3CD609L;
        CallSite callSite2 = ZkmStringPool.a("r", (long)-3292824345572229699L, (long)l);
        
        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3261471575817651423L, (long)l);
        if (callSite2 == null) return;
    
        {
            if (callSite == false) return;
        }
        this.L = true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = false;
        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3337961232532970551L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        block15: {
            block14: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (var2_2 = Step.M ^ var2_2) ^ 21125779762324L;
                var6_4 = ZkmStringPool.a("r", (long)2941025754828064544L, (long)var2_2);
                
                v0 /* !! */  = this.L;
                if (var6_4 == null) break block14;
                if (!v0 /* !! */ ) {
                    return;
                }
            
                this.L = false;
                v0 /* !! */  = this.G.a();
            }
            
            v2 = var6_4;
            if (var2_2 >= 0L) {
                if (v2 == null) break block15;
            }
            ** GOTO lbl33
        
            {
                if (v0 /* !! */  == false) return;
            }
            v0 /* !! */  = this.H.a();
        }
        
        v2 = var6_4;
lbl33:
        // 2 sources

        if (v2 == null) return;
    
        {
            if (v0 /* !! */  == false) return;
        }
        v7 = new Object[2];
        v7[1] = var4_3;
        v7[0] = true;
        v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)3112052294992861524L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        Object object;
        long l;
        long l2;
        block13: {
            l2 = M ^ 0x75BF99069316L;
            l = l2 ^ 0x7C7B69304735L;
            CallSite callSite = ZkmStringPool.a("r", (long)-7752397883864843367L, (long)l2);
            
            if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                return;
            }
        
            
            if (Step.l.player == null) {
                return;
            }
        
            
            object = this.G.a();
            if (callSite == null) break block13;
        
            {
                if (!object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)Surround.x, (Object)new Object[0], (long)-7739270589326770939L, (long)l2);
        }
        
        if (!object) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7764725836163408838L, (long)l2);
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
    public void a(DoubleState2 var1_1) {
        block80: {
            block82: {
                block79: {
                    block78: {
                        block77: {
                            v0 = var2_2 = Step.M ^ 12096321833418L;
                            var4_3 = v0 ^ 16677605764968L;
                            var6_4 = v0 ^ 3043332562409L;
                            var8_5 = v0 ^ 47608522234805L;
                            var10_6 = v0 ^ 20265717120177L;
                            var12_7 = ZkmStringPool.a("r", (long)5671594943199519045L, (long)var2_2);
                            
                            if (Step.l.player == null) {
                                return;
                            }
                        
                            
                            v2 = this.G.a();
                        
                            {
                                if (!v2) break block77;
                                ** if (ZkmStringPool.a("\u00fd", (Object)Surround.x, (Object)new Object[0], (long)5639888650930841561L, (long)var2_2) == false) goto lbl35
                            }
lbl-1000:
                            // 1 sources

                            {
                                v7 = new Object[1];
                                v7[0] = var6_4;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)5684202721140229862L, (long)var2_2);
                                return;
                            }
                        }
                        
                        
                        if (this.C.a() == false) return;
                    
                    
                        {
                            v11 = this;
                        }
                        v12 = new Object[1];
                        v12[0] = var4_3;
                        if (ZkmStringPool.a("\u00fd", (Object)v11, (Object)v12, (long)5485826281174260563L, (long)var2_2) == false) {
                            return;
                        }
                        
                        if (this.A.a() == VanillaNCPMode2.Vanilla) {
                            return;
                        }
                    
                        
                        v14 = Step.l.player.isUnderWater();
                    
                        {
                            if (v14 != false) return;
                        }
                        
                        
                        if (!(Step.l.player.fallDistance < 0.1)) return;
                    
                        cfr_temp_0 = Step.l.player.getDeltaMovement().y - 0.5;
                        v18 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    
                        
                        
                        if (v18 >= 0) return;
                    
                        cfr_temp_1 = var1_1.a(new Object[0]) - (double)this.D.a(new Object[0]).floatValue();
                        v21 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                    
                        
                        
                        if (v21 > 0) return;
                    
                        cfr_temp_2 = var1_1.a(new Object[0]) - 0.0;
                        v24 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                    
                        
                        
                        if (v24 < 0) return;
                    
                        cfr_temp_3 = var1_1.a(new Object[0]) - 0.6;
                        v27 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                    
                        if (v27 < 0) {
                            return;
                        }
                        
                        if (this.A.a() != VanillaNCPMode2.NCPStrict) break block78;
                    
                        {
                            if (!(var1_1.a(new Object[0]) > 1.0)) break block78;
                            return;
                        }
                    }
                    var13_8 = null;
                    
                    if (this.A.a() != VanillaNCPMode2.NCP) break block79;
                
                    var13_8 = this.y;
                    break block82;
                }
                
                v32 = this.A.a();
                v33 = VanillaNCPMode2.NCPStrict;
            
                if (v32 == v33) {
                    var13_8 = this.z;
                }
            }
            
            if (var13_8 == null) {
                return;
            }
        
            v36 = new Object[3];
            v36[2] = var1_1.a(new Object[0]);
            v36[1] = var8_5;
            v36[0] = var13_8;
            v37 = new Object[2];
            v37[1] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)5592847929939236448L, (long)var2_2);
            v37[0] = var13_8;
            var14_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)5576731382708723268L, (long)var2_2);
            
            v38 = this;
        
            {
                if (!v38.F.a().booleanValue()) break block80;
                v43 = this;
                v44 = 15;
                v45 = 1.0f;
                v46 = 1.0f;
                v47 = ((CallSite)var14_9).length;
            }
            v48 = new Object[4];
            v48[3] = var10_6;
            v48[2] = (double)(v45 / (v46 * (float)v47 + 1.0f + (float)(this.A.a() == VanillaNCPMode2.NCPStrict)));
            v48[1] = v44;
            v48[0] = v43;
            ModuleHelper5.a(v48);
        }
        this.I = true;
        for (reference var18_13 : var14_9) {
            block83: {
                block81: {
                    
                    v49 = Step.l.player.connection;
                    v50 = v51;
                    v52 = v51;
                    v53 = Step.l.player.getX();
                    v54 = Step.l.player.getY();
                    if (!(var1_1.a(new Object[0]) <= 1.0)) break block81;
                
                    v56 = var18_13 * var1_1.a(new Object[0]);
                    break block83;
                }
                v56 = var18_13;
            }
            v50(v53, v54 + v56, Step.l.player.getZ(), true, Step.l.player.horizontalCollision);
            v49.send((Packet)v52);
        }
        
        if (this.A.a() != VanillaNCPMode2.NCPStrict) return;
        v57 = Step.l.player.connection;
    
        v57.send((Packet)new ServerboundMovePlayerPacket.Pos(Step.l.player.getX(), Step.l.player.getY() + var1_1.a(new Object[0]), Step.l.player.getZ(), true, Step.l.player.horizontalCollision));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        long l;
        block85: {
            boolean bl;
            boolean bl2;
            long l2;
            block84: {
                block83: {
                    boolean bl3;
                    boolean bl4;
                    boolean bl5;
                    boolean bl6;
                    float f;
                    long l3;
                    block87: {
                        block82: {
                            double d;
                            double d2;
                            boolean bl7;
                            boolean bl8;
                            long l4;
                            block86: {
                                block81: {
                                    block80: {
                                        int n;
                                        block79: {
                                            block78: {
                                                Step step;
                                                long l5 = l = M ^ 0x55AF23DF200BL;
                                                l4 = l5 ^ 0x518449EC06A9L;
                                                l2 = l5 ^ 0x38F26045F91EL;
                                                long l6 = l5 ^ 0x5C6BD3E9F428L;
                                                l3 = l5 ^ 0x4C8221A6777FL;
                                                CallSite callSite = ZkmStringPool.a("r", (long)2843129409578682500L, (long)l);
                                                
                                                if (Step.l.player == null) {
                                                    return;
                                                }
                                            
                                                
                                                step = this;
                                            
                                                {
                                                    if (!step.G.a().booleanValue() || ZkmStringPool.a("\u00fd", (Object)Surround.x, (Object)new Object[0], (long)2847882965832502808L, (long)l) == false) break block78;
                                                }
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l6;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2820105408787984167L, (long)l);
                                                return;
                                            }
                                            f = this.D.a(new Object[0]).floatValue();
                                            
                                            if (this.A.a() != VanillaNCPMode2.NCPStrict) break block79;
                                        
                                            f = 1.0f;
                                        }
                                        
                                        n = this.E.a(new Object[0]);
                                    
                                        {
                                            if (n == 0) break block80;
                                            Object[] objectArray = new Object[2];
                                            objectArray[1] = (double)this.E.a(new Object[0]).intValue();
                                            objectArray[0] = l3;
                                            if (!this.K.a(objectArray)) break block81;
                                        }
                                    }
                                    bl8 = true;
                                    break block86;
                                }
                                bl8 = false;
                            }
                            bl6 = bl8;
                            
                            bl7 = Step.l.player.isUnderWater();
                        
                            {
                                if (bl7) break block82;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l4;
                            
                            
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2729409382252851858L, (long)l) == false) break block82;
                        
                            double d3 = Step.l.player.fallDistance - 0.1;
                            d2 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                        
                            
                            
                            if (d2 >= 0) break block82;
                        
                            double d4 = Step.l.player.getDeltaMovement().y - 0.5;
                            d = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                        
                            
                            if (d >= 0) break block82;
                        
                            bl5 = true;
                            break block87;
                        }
                        bl5 = false;
                    }
                    boolean bl9 = bl5;
                    
                    Object[] objectArray = new Object[2];
                    objectArray[1] = 80.0;
                    objectArray[0] = l3;
                    bl4 = this.J.a(objectArray);
                
                    {
                        if (!bl4 && this.A.a() != VanillaNCPMode2.Vanilla) break block83;
                    }
                    
                    
                    if (!bl6) break block83;
                
                    bl3 = this.C.a();
                
                    
                    if (!bl3) break block83;
                
                    
                    if (!bl9) break block83;
                    Step.l.player.getAttribute(Attributes.STEP_HEIGHT).setBaseValue((double)f);
                    break block84;
                
                }
                Step.l.player.getAttribute(Attributes.STEP_HEIGHT).setBaseValue((double)0.6f);
            }
            
            if (this.A.a() == VanillaNCPMode2.Vanilla) {
                return;
            }
        
            
            bl2 = Step.l.player.onGround();
        
            {
                if (!bl2) break block85;
                bl = this.I;
            }
            if (bl) {
                this.I = false;
                this.K.a(new Object[0]);
                if (this.F.a().booleanValue()) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = this;
                    objectArray[0] = l2;
                    ModuleHelper5.b(objectArray);
                }
            }
        }
        
        if (Step.l.player.onGround()) return;
        this.J.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block13: {
            var2_2 = (Long)var1_1[0];
            var2_2 = Step.M ^ var2_2;
            var4_3 = ZkmStringPool.a("r", (long)2363409433866620732L, (long)var2_2);
            
            v0 = this.B.a();
            if (var4_3 == null) return v0;
        
            {
                if (v0 == false) return true;
                v0 = Step.l.options.keyUp.isDown();
                v5 = var4_3;
                if (var2_2 < 0L) ** GOTO lbl30
                if (v5 == null) break block13;
            }
            if (v0 == false) return false;
            v0 = Step.l.options.keyDown.isDown();
        }
        
        v5 = var4_3;
lbl30:
        // 2 sources

        if (v5 == null) return v0;
        if (v0 != false) return false;
        return true;
    
    }

    @EventHandler
    public void a(ModuleState10 moduleState10) {
        long l = M ^ 0x20666F43009L;
        
        if (moduleState10.c instanceof ClientboundPlayerPositionPacket) {
            this.J.a(new Object[0]);
        }
    
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.L = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block6: {
            LocalPlayer localPlayer;
            block5: {
                long l = M ^ 0x727CB4960091L;
                long l2 = l ^ 0x1F21F70CD984L;
                CallSite callSite = ZkmStringPool.a("r", (long)571663522861049886L, (long)l);
                Object[] objectArray = new Object[2];
                objectArray[1] = this;
                objectArray[0] = l2;
                ModuleHelper5.b(objectArray);
                this.J.a(new Object[0]);
                this.I = false;
                CallSite callSite2 = callSite;
                
                localPlayer = Step.l.player;
                if (callSite2 == null) break block5;
            
                {
                    if (localPlayer == null) break block6;
                }
                localPlayer = Step.l.player;
            }
            localPlayer.getAttribute(Attributes.STEP_HEIGHT).setBaseValue((double)0.6f);
        }
    }

    private double[] a(Object[] objectArray) {
        LinkedHashMap linkedHashMap = (LinkedHashMap)objectArray[0];
        int n = (Integer)objectArray[1];
        Map.Entry entry = (Map.Entry)linkedHashMap.entrySet().toArray()[n];
        return (double[])entry.getValue();
    }

    private double a(Object[] objectArray) {
        LinkedHashMap linkedHashMap = (LinkedHashMap)objectArray[0];
        int n = (Integer)objectArray[1];
        Map.Entry entry = (Map.Entry)linkedHashMap.entrySet().toArray()[n];
        return (Double)entry.getKey();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        int n;
        LinkedHashMap linkedHashMap = (LinkedHashMap)objectArray[0];
        long l = (Long)objectArray[1];
        double d = (Double)objectArray[2];
        l = M ^ l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 0;
        objectArray2[0] = linkedHashMap;
        double d2 = Math.abs((double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1720013950243970781L, (long)l) - d));
        int n2 = 0;
        int n3 = 1;
        CallSite callSite = ZkmStringPool.a("r", (long)1446113134982429665L, (long)l);
        while (n3 < linkedHashMap.size()) {
            CallSite callSite2;
            block8: {
                block9: {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = n3;
                    objectArray3[0] = linkedHashMap;
                    double d3 = Math.abs((double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)1720013950243970781L, (long)l) - d));
                    
                    callSite2 = callSite;
                    if (l < 0L) break block8;
                    if (callSite2 == null) break block9;
                
                    {
                        n = d3 == d2 ? 0 : (d3 < d2 ? -1 : 1);
                        if (callSite == null) return n;
                    }
                    if (n < 0) {
                        n2 = n3;
                        d2 = d3;
                    }
                    ++n3;
                }
                callSite2 = callSite;
            }
            if (callSite2 != null) continue;
        }
        n = n2;
        return n;
    }

    static {
        M = 7686144262417L;
        P = new HashMap(13);
        x = new Step();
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

