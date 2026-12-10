/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import com.mojang.datafixers.util.Pair;
import dev.boze.api.utility.WorldHelper;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.NotCrystalsAllMode;
import dev.boze.client.enums.ObsidianWebsMode;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent130;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.ModeComponent3;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.Step;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder3;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.DoubleState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class HoleFill
extends Module {
    public static final HoleFill x;
    private final ClientComponent130 y;
    private final ModeComponent3 z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final SliderOption C;
    private final SliderOption D;
    private final ModeOption E;
    private final ValueSetting4 F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final SlotComponent3 L;
    private HitResult[] M;
    private BlockHitResult N;
    private ClientComponent11 O;
    private final LongState16 P;
    private final LongState16 Q;
    private int R;
    private static final long S;
    private static final Map V;

    private HoleFill() {
        long l;
        long l2 = l = S ^ 0x14ABB3B70ADDL;
        long l3 = l2 ^ 0x7507F1FCAE59L;
        long l4 = l2 ^ 0x758DA5165AE6L;
        long l5 = l2 ^ 0x3742D3CF7549L;
        super("HoleFill", "Automatically fills holes around you", HudGraphMode.Combat, l5);
        this.y = new ClientComponent130();
        this.z = new ModeComponent3();
        this.A = new ToggleOption("Double", true, "Fill double holes");
        this.B = new ToggleOption("Proximity", false, "Only fill holes when a target is nearby");
        this.C = new SliderOption("Horizontal", 4.0, 0.5, 8.0, 0.5, "Horizontal proximity radius", l4, this.B);
        this.D = new SliderOption("Vertical", 2.0, 0.5, 8.0, 0.5, "Vertical proximity radius", l4, this.B);
        this.E = new ModeOption("Block", ObsidianWebsMode.Obsidian, "Type of block to use");
        this.F = new ValueSetting4("AutoDisable", "Auto disable settings");
        this.G = new ToggleOption("OnJump", false, l3, "Disable when you jump", (OptionBase)this.F);
        this.H = new ToggleOption("OnStep", false, l3, "Disable when you step", (OptionBase)this.F);
        this.I = new ToggleOption("OnTP", false, l3, "Disable when you teleport/chorus", (OptionBase)this.F);
        this.J = new ToggleOption("OnDeath", true, l3, "Disable when you die", (OptionBase)this.F);
        this.K = new ToggleOption("WhenDone", false, l3, "Disable when done filling", (OptionBase)this.F);
        this.L = new SlotComponent3(this, 70);
        this.M = null;
        this.N = null;
        this.P = new LongState16();
        this.Q = new LongState16();
        this.R = 0;
        Bootstrap.d.subscribe(this.y);
        this.p = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.y.a(new Object[0])}, (long)-5719896710787478146L, (long)l);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block102: {
            block94: {
                block93: {
                    block92: {
                        block91: {
                            block90: {
                                block89: {
                                    block88: {
                                        block87: {
                                            block85: {
                                                block86: {
                                                    var2_2 = (Long)var1_1[0];
                                                    v0 = var2_2 = HoleFill.S ^ var2_2;
                                                    var4_3 = v0 ^ 56132545686032L;
                                                    var6_4 = v0 ^ 129257976471152L;
                                                    var8_5 = v0 ^ 140402320312195L;
                                                    var10_6 = v0 ^ 25546986549288L;
                                                    var12_7 = v0 ^ 114608753439645L;
                                                    var14_8 = v0 ^ 123214772647695L;
                                                    var16_9 = v0 ^ 21439559719762L;
                                                    var18_10 = v0 ^ 1212079285743L;
                                                    var20_11 = v0 ^ 107539764422376L;
                                                    var22_12 = ZkmStringPool.a("r", (long)3321874560355992649L, (long)var2_2);
                                                    
                                                    v1 = this.G.a();
                                                    if (var22_12 != null) break block85;
                                                    if (!v1) break block86;
                                                    ** GOTO lbl23
                                                
                                                }
                                                v1 = this.z.c.a();
                                            }
                                            
                                            v3 = var22_12;
lbl50:
                                            // 2 sources

                                            if (var2_2 <= 0L) ** GOTO lbl64
                                            if (v3 != null) break block87;
                                            if (!v1) break block88;
                                            ** GOTO lbl57
                                        
                                        }
                                        
                                        v3 = var22_12;
lbl64:
                                        // 2 sources

                                        if (v3 != null) break block89;
                                        if (!v1) break block88;
                                    
                                        v1 = true;
                                        break block89;
                                    }
                                    v1 = false;
                                }
                                
                                v11 = new Object[2];
                                v11[1] = var8_5;
                                v11[0] = v1;
                                v12 /* !! */  = ZkmStringPool.a("r", (Object)v11, (long)3180279262506889638L, (long)var2_2);
                                if (var22_12 != null) break block90;
                                if (v12 /* !! */  != false) {
                                    return false;
                                }
                            
                                v15 = new Object[1];
                                v15[0] = var6_4;
                                v16 = new Object[3];
                                v16[2] = this.z.a(v15);
                                v16[1] = ZkmStringPool.a("\u00fd", (Object)((ObsidianWebsMode)this.E.a()), (Object)new Object[0], (long)3270032304928560379L, (long)var2_2);
                                v16[0] = var18_10;
                                v12 /* !! */  = (CallSite)ClientComponent118.h(v16);
                            }
                            var23_13 = v12 /* !! */ ;
                            
                            v17 /* !! */  = var23_13;
                            if (var22_12 != null) return (boolean)v17 /* !! */ ;
                            if (v17 /* !! */  != -1) break block91;
                            ** GOTO lbl108
                        
                        }
                        v20 = new Object[1];
                        v20[0] = var16_9;
                        var24_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)3311613458571743337L, (long)var2_2);
                        
                        v21 = var24_14.isEmpty();
                        v22 = var22_12;
                        if (var2_2 <= 0L) ** GOTO lbl134
                        if (v22 != null) break block92;
                        if (!v21) break block93;
                        ** GOTO lbl127
                    
                    }
                    
                    v22 = var22_12;
lbl134:
                    // 2 sources

                    if (v22 != null) return v21;
                    if (v21 == false) return false;
                    ** GOTO lbl140
                
                }
                var25_15 = new ArrayList<HitResult>();
                var26_16 = var24_14.iterator();
                while (var26_16.hasNext()) {
                    block101: {
                        block95: {
                            block96: {
                                var27_17 = (BlockPos)var26_16.next();
                                
                                
                                v28 /* !! */  = this.B.a();
                                v29 = var22_12;
                                if (var2_2 > 0L && var2_2 >= 0L) {
                                    if (v29 != null) break block94;
                                }
                                ** GOTO lbl290
                            
                                if (!v28 /* !! */ ) break block95;
                            
                                var28_18 = false;
                                var29_20 = this.C.a(new Object[0]);
                                var31_22 = this.D.a(new Object[0]);
                                for (Player var34_24 : HoleFill.l.level.players()) {
                                    block100: {
                                        block99: {
                                            block98: {
                                                block97: {
                                                    
                                                    v32 = new Object[2];
                                                    v32[1] = var20_11;
                                                    v32[0] = var34_24;
                                                    v28 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)3353280124562718349L, (long)var2_2);
                                                    v29 = var22_12;
                                                    if (var2_2 >= 0L) {
                                                        if (v29 != null) break block96;
                                                        if (v28 /* !! */ ) break block97;
                                                    }
                                                    ** GOTO lbl290
                                                
                                                    if (var2_2 >= 0L) continue;
                                                }
                                                var35_25 = var34_24.blockPosition();
                                                var36_26 = Math.abs(var35_25.getX() - var27_17.getX());
                                                var38_27 = Math.abs(var35_25.getZ() - var27_17.getZ());
                                                var40_28 = Math.abs(var35_25.getY() - var27_17.getY());
                                                
                                                v34 = var36_26 == var29_20 ? 0 : (var36_26 < var29_20 ? -1 : 1);
                                                v35 = var22_12;
                                                if (var2_2 < 0L) ** GOTO lbl207
                                                if (v35 != null) break block98;
                                                if (v34 > 0) ** GOTO lbl235
                                                ** GOTO lbl200
                                            
                                            }
                                            
                                            v35 = var22_12;
lbl207:
                                            // 2 sources

                                            if (var2_2 <= 0L) ** GOTO lbl221
                                            if (v35 != null) break block99;
                                            if (v34 > 0) ** GOTO lbl235
                                            ** GOTO lbl214
                                        
                                        }
                                        
                                        v35 = var22_12;
lbl221:
                                        // 2 sources

                                        if (v35 != null) break block100;
                                        if (v34 <= 0) {
                                        }
                                        ** GOTO lbl235
                                    
                                        v34 = (double)true;
                                    }
                                    var28_18 = v34;
                                    
                                    block103: {
                                        v41 = var22_12;
                                        if (var2_2 >= 0L) {
                                            if (v41 == null) break;
                                        }
                                        break block103;
lbl235:
                                        // 4 sources

                                        v41 = var22_12;
                                    }
                                    if (v41 == null) continue;
                                    break;
                                
                                }
                                v43 = var28_18;
                            }
                            if (!v43) continue;
                        }
                        var28_19 = new HashSet<BlockPos>();
                        v44 = new Object[4];
                        v44[3] = NotCrystalsAllMode.NotCrystals;
                        v44[2] = var27_17;
                        v44[1] = var28_19;
                        v44[0] = var14_8;
                        if (!ClientComponent131.a(v44)) continue;
                        v45 = new Object[3];
                        v45[2] = var27_17;
                        v45[1] = var28_19;
                        v45[0] = var12_7;
                        var29_21 = this.z.a(v45);
                        
                        if (var2_2 <= 0L) break block101;
                        if (var29_21 == null) continue;
                        ** GOTO lbl266
                    
                    }
                    
                    if (var2_2 <= 0L) break;
                    v48 = new Object[1];
                    v48[0] = var10_6;
                    if (var25_15.size() < this.z.a(v48)) continue;
                    break;
                
                }
                v28 /* !! */  = var25_15.isEmpty();
            }
            
            v29 = var22_12;
lbl290:
            // 3 sources

            if (v29 != null) return v28 /* !! */ ;
            if (!v28 /* !! */ ) break block102;
            ** GOTO lbl296
        
        }
        this.M = var25_15.toArray(new HitResult[0]);
        return true;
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
            HoleFill holeFill;
            block34: {
                block31: {
                    HoleFill holeFill2;
                    block32: {
                        CallSite callSite;
                        block29: {
                            block30: {
                                l2 = (Long)objectArray[0];
                                long l3 = l2 = S ^ l2;
                                long l4 = l3 ^ 0x4C6F38116BCBL;
                                l = l3 ^ 0x43CFCF6F5F1DL;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)-321247537593855526L, (long)l2);
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.z.h;
                                objectArray2[1] = this.z.g;
                                objectArray2[0] = this.z.e;
                                ClientComponent95.a.a(objectArray2);
                                callSite = callSite2;
                                
                                holeFill2 = this;
                                if (callSite != null) break block29;
                            
                                {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l4;
                                    if (ZkmStringPool.a("\u00fd", (Object)holeFill2, (Object)objectArray3, (long)-394980652079093265L, (long)l2) != false) break block30;
                                }
                                this.O = null;
                                return false;
                            }
                            holeFill2 = this;
                        }
                        
                        if (callSite != null) break block31;
                    
                        {
                            if (holeFill2.M == null) break block32;
                            if (this.M.length == 0) break block32;
                        }
                        holeFill = this;
                        if (l2 <= 0L) break block33;
                        if (holeFill.M[0] instanceof BlockHitResult) break block34;
                    }
                    holeFill2 = this;
                }
                holeFill2.O = null;
                return false;
            }
            holeFill = this;
        }
        
        holeFill.N = (BlockHitResult)this.M[0];
        ghostRotations = GhostRotations.x;
    
        {
            clientComponent11 = ghostRotations.O == null ? new ClientComponent11((Entity)HoleFill.l.player) : GhostRotations.x.O;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.N.getLocation();
        objectArray4[0] = HoleFill.l.player.getEyePosition();
        ClientComponent11 clientComponent112 = VectorHelper.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.z.f.a();
        objectArray5[1] = l;
        objectArray5[0] = clientComponent112;
        this.O = clientComponent11.e(objectArray5);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block5: {
            long l;
            block6: {
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x288D2387FEB3L;
                long l5 = l3 ^ 0x6DC56EF633CEL;
                l = l3 ^ 0x670AA43A382FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-379796809992056598L, (long)l2);
                
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    if (ClientComponent80.a(objectArray2)) break block6;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l2);
                return;
            }
            this.M = null;
            this.z.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            this.z.c(objectArray4);
        }
    }

    @Override
    public void l() {
        long l;
        long l2 = l = S ^ 0x20AF17B3BFD8L;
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
            l2 = S ^ 0x4C2ADF23865L;
            l = l2 ^ 0x49E9D2CE8758L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8984169207569471231L, (long)l2);
            
            object = this.H.a();
            if (callSite != null) break block7;
        
            {
                if (!object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)Step.x, (Object)new Object[0], (long)-9177573212222019265L, (long)l2);
        }
        
        if (!object) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8941778421495197614L, (long)l2);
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
                l2 = S ^ 0x22206A273D8BL;
                l = l2 ^ 0x6F0B151B82B6L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8736992801406538513L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite != null) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.J.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8789252941290433092L, (long)l2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        int n;
        long l;
        long l2;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            CallSite callSite;
            block24: {
                block23: {
                    Packet packet;
                    long l3;
                    block22: {
                        long l4 = l2 = S ^ 0x65A9D381A4D7L;
                        l = l4 ^ 0x2882ACBD1BEAL;
                        l3 = l4 ^ 0x6DCAE1CCD697L;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)2297874710112908723L, (long)l2);
                        
                        packet = packet2;
                        if (callSite != null) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.I.a().booleanValue();
                    if (callSite != null) break block23;
                
                    {
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    n = ClientComponent80.a(objectArray) ? 1 : 0;
                }
                
                if (callSite != null) break block24;
            
                {
                    if (n == 0) return;
                }
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2225884472725181308L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite != null) break block25;
        
            {
                if (n == 0) return;
            }
            double d = HoleFill.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2032626871563686296L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2259129767157894368L, (long)l2);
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
    public void a(SingletonHolder2 var1_1) {
        block35: {
            block34: {
                v0 = var2_2 = HoleFill.S ^ 128264821084557L;
                var4_3 = v0 ^ 56921034227579L;
                var6_4 = v0 ^ 54784142189798L;
                var8_5 = v0 ^ 69652999174576L;
                var10_6 = v0 ^ 60705878181999L;
                var12_7 = ZkmStringPool.a("r", (long)-6144702293754609431L, (long)var2_2);
                
                v1 = this;
            
                {
                    if (!v1.z.a()) break block34;
                    return;
                }
            }
            
            if (this.O != null) {
            }
            ** GOTO lbl97
        
            v5 = new Object[2];
            v5[1] = var4_3;
            v5[0] = ZkmStringPool.a("\u00fd", (Object)((ObsidianWebsMode)this.E.a()), (Object)new Object[0], (long)-6214554551659917221L, (long)var2_2);
            var13_8 = ClientComponent118.i(v5);
            
            v6 = var13_8;
            v7 = -1;
        
            {
                if (v6 == v7) break block35;
                v11 = HoleFill.l.player.getInventory().getSelectedSlot();
            }
            
            if (v11 != var13_8) {
            }
            ** GOTO lbl84
        
            {
                v16 = new Object[2];
                v16[1] = this.z.i.d(new Object[0]) * 50.0;
                v16[0] = var8_5;
                v17 = this.P.a(v16);
                if (!v17) break block35;
            }
            v18 = new Object[4];
            v18[3] = var13_8;
            v18[2] = var10_6;
            v18[1] = 70;
            v18[0] = this;
            v19 = ClientComponent124.a(v18);
            
            if (!v19) break block35;
            this.P.a(new Object[0]);
            v20 = this;
        
            
            v20.z.i.e(new Object[0]);
            break block35;
lbl84:
            // 1 sources

            v22 = new Object[4];
            v22[3] = var13_8;
            v22[2] = var10_6;
            v22[1] = 70;
            v22[0] = this;
            ClientComponent124.a(v22);
        
        }
        
        return;
lbl97:
        // 1 sources

        v24 = new Object[2];
        v24[1] = var6_4;
        v24[0] = this;
        ClientComponent124.a(v24);
        v25 = this;
    
        v25.P.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(BooleanState2 booleanState2) {
        Object object;
        long l;
        int n;
        block13: {
            ModeComponent3 modeComponent3;
            CallSite callSite;
            long l2;
            long l3;
            block12: {
                long l4 = l3 = S ^ 0x5C6ABEF80B33L;
                l2 = l4 ^ 0x6E2399A7F5D5L;
                long l5 = l4 ^ 0x26069332EC5FL;
                n = (int)(l5 >>> 32);
                l = l5 << 32 >>> 32;
                callSite = ZkmStringPool.a("r", (long)-5762486442028983721L, (long)l3);
                
                modeComponent3 = this.z;
                if (callSite != null) break block12;
            
                {
                    if (modeComponent3.a()) return;
                }
                modeComponent3 = this.z;
            }
            
            if (modeComponent3.d.a() == MouseMode.Mouse) return;
        
            {
                object = booleanState2.a(new Object[0]);
                if (callSite != null) break block13;
            }
            if (object) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5548623848037929559L, (long)l3);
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
                            long l2 = l = S ^ 0x582B01DF14D3L;
                            long l3 = l2 ^ 0x6E2F5A2CBBE0L;
                            long l4 = l2 ^ 0x54AF388F4CC4L;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = true;
                            objectArray2[2] = clientComponent11;
                            objectArray2[1] = l4;
                            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)-5891893076126998917L, (long)l);
                            blockHitResult2 = ClientComponent151.b(objectArray2);
                            callSite = ZkmStringPool.a("r", (long)-5771488966461323849L, (long)l);
                            
                            blockHitResult = blockHitResult2;
                            if (callSite != null) break block12;
                        
                            if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                            return false;
                        }
                        blockHitResult = blockHitResult2;
                    }
                    
                    if (callSite != null) break block14;
                
                    if (blockHitResult.getBlockPos() == this.N.getBlockPos()) break block15;
                    return false;
                }
                blockHitResult = blockHitResult2;
            }
            
            bl = blockHitResult.getDirection() == this.N.getDirection();
        
            return bl;
        };
        booleanState2.a(new Object[]{this.O.c(objectArray)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(ModuleState4 moduleState4) {
        ModeComponent3 modeComponent3;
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
            long l8 = l7 = S ^ 0x24019EC6391L;
            long l9 = l8 ^ 0xA232BA111D1L;
            l6 = l8 ^ 0x77BA16086A92L;
            l5 = l8 ^ 0x72BB3EED80EL;
            l4 = l8 ^ 0x30093EB39D77L;
            l3 = l8 ^ 0x3444421FCCA2L;
            l2 = l8 ^ 0xEC420BC3B86L;
            l = l8 ^ 0x374B1E4C8A5AL;
            CallSite callSite = ZkmStringPool.a("r", (long)-2835623763418025227L, (long)l7);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l9;
            bl2 = ClientComponent80.a(objectArray);
        
            {
                if (!bl2) return;
            }
            if (moduleState4.a(new Object[0])) {
                return;
            }
            
            screen = HoleFill.l.gui.screen();
        
            {
                if (screen == null) break block41;
            }
            
            if (!(HoleFill.l.gui.screen() instanceof ClickGuiScreen)) {
                return;
            }
        
        }
        
        bl = this.z.a();
    
        
        if (bl) return;
    
        {
            modeComponent3 = this.z;
        }
        
        if (modeComponent3.d.a() == MouseMode.Normal) {
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2712000230632176373L, (long)l7) == false) {
            return;
        }
    
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)HoleFill.l.player);
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        ClientComponent11 clientComponent112 = this.O.b(objectArray);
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
                    objectArray5[0] = (double)ZkmStringPool.a("r", (Object)objectArray3, (long)-2776029238268090055L, (long)l7);
                    blockHitResult = ClientComponent151.b(objectArray5);
                    
                    
                    blockHitResult2 = blockHitResult;
                
                
                    {
                        if (blockHitResult2.getType() == HitResult.Type.MISS) break block42;
                    }
                    
                    
                    if (blockHitResult.getBlockPos() == this.N.getBlockPos()) break block43;
                    break block42;
                
                
                }
                if (blockHitResult.getDirection() == this.N.getDirection()) {
                    pair = pair2;
                }
            }
            ++n2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(ClientComponent5 clientComponent5) {
        Object object;
        long l;
        block24: {
            CallSite callSite;
            long l2;
            block22: {
                long l3;
                block23: {
                    block21: {
                        block20: {
                            long l4;
                            block19: {
                                long l5 = l2 = S ^ 0x38EFCD05FE87L;
                                long l6 = l5 ^ 0x56C545D65DCFL;
                                l3 = l5 ^ 0x12E7E088D5F2L;
                                l4 = l5 ^ 0x58A6259859C4L;
                                long l7 = l5 ^ 0x43DD9E61C169L;
                                l = l5 ^ 0x55330AEF6075L;
                                callSite = ZkmStringPool.a("r", (long)5022619254393303011L, (long)l2);
                                
                                object = this.z.b();
                                if (callSite != null) break block19;
                                if (object != 0) {
                                    return;
                                }
                            
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l6;
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.z.d(new Object[0]);
                                objectArray2[1] = l7;
                                objectArray2[0] = this.z.a((Object[])objectArray).interactMode;
                                object = clientComponent5.b(objectArray2);
                            }
                            
                            if (callSite != null) break block20;
                            if (object != 0) {
                                return;
                            }
                        
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l4;
                            object = ZkmStringPool.a("r", (Object)objectArray, (long)4933881478585851690L, (long)l2);
                        }
                        
                        if (callSite != null) break block21;
                        if (object != 0) {
                            return;
                        }
                    
                        object = this.R;
                    }
                    
                    if (callSite != null) break block22;
                
                    {
                        if (object <= 0) break block23;
                    }
                    --this.R;
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4953363346963683286L, (long)l2);
            }
            
            if (callSite != null) break block24;
            if (object == 0) {
                return;
            }
        
            
            object = this.z.d(new Object[0]);
        
        }
        if (object == 0) return;
        HitResult hitResult = this.M[0];
        Vec3 vec3 = hitResult.getLocation();
        Object[] objectArray = new Object[2];
        objectArray[1] = vec3;
        objectArray[0] = l;
        clientComponent5.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(ClientComponent8 var1_1) {
        block137: {
            block150: {
                block141: {
                    block140: {
                        block139: {
                            block138: {
                                block136: {
                                    block149: {
                                        block135: {
                                            v0 = var2_2 = HoleFill.S ^ 28475575117379L;
                                            var4_3 = v0 ^ 53901899759099L;
                                            var6_4 = v0 ^ 103933671721141L;
                                            var8_5 = v0 ^ 41155240429702L;
                                            var10_6 = v0 ^ 24681908767121L;
                                            var12_7 = v0 ^ 30000414416866L;
                                            var14_8 = v0 ^ 28455487371213L;
                                            var16_9 = v0 ^ 51894963354257L;
                                            var18_10 = v0 ^ 52646223907184L;
                                            var20_11 = v0 ^ 55025702735136L;
                                            var22_12 = v0 ^ 90277491953278L;
                                            var24_13 = v0 ^ 49119182192160L;
                                            var26_14 = v0 ^ 131732893959435L;
                                            var28_15 = v0 ^ 20121183661342L;
                                            var30_16 = v0 ^ 26878268749037L;
                                            var32_17 = v0 ^ 44151938138787L;
                                            var34_18 = v0 ^ 66635688385146L;
                                            var36_19 = v0 ^ 44044049434419L;
                                            var38_20 = v0 ^ 89944992275481L;
                                            var40_21 = v0 ^ 113085789148801L;
                                            var42_22 = v0 ^ 118819257324304L;
                                            var44_23 = v0 ^ 23509675441748L;
                                            var50_24 = ZkmStringPool.a("r", (long)-7099981351940933849L, (long)var2_2);
                                            
                                            v1 = this.z.c.a();
                                        
                                            {
                                                if (!v1) break block135;
                                            }
                                            
                                            if (!this.z.a()) break block135;
                                        
                                            v5 = true;
                                            break block149;
                                        }
                                        v5 = false;
                                    }
                                    
                                    v6 = new Object[2];
                                    v6[1] = var30_16;
                                    v6[0] = v5;
                                    v7 = ZkmStringPool.a("r", (Object)v6, (long)-6967920881091280184L, (long)var2_2);
                                
                                    {
                                        if (v7 != false) return;
                                    }
                                    v10 = new Object[1];
                                    v10[0] = var26_14;
                                    v11 = new Object[3];
                                    v11[2] = this.z.d(new Object[0]);
                                    v11[1] = this.z.a((Object[])v10).type;
                                    v11[0] = var36_19;
                                    if (var1_1.b(v11)) {
                                        return;
                                    }
                                    
                                    v12 = this;
                                
                                    {
                                        if (v12.M != null) break block136;
                                        return;
                                    }
                                }
                                
                                v15 = this.z;
                            
                                {
                                    if (!v15.b()) break block137;
                                }
                                
                                v18 = new Object[1];
                                v18[0] = var20_11;
                                this.z.a(v18);
                                v19 = this;
                            
                                {
                                    if (v19.N == null) break block138;
                                    if (this.O != null) break block139;
                                }
                            }
                            
                            v24 = this.z;
                        
                            {
                                v27 = new Object[1];
                                v27[0] = var14_8;
                                if (v24.e(v27) != false) return;
                            }
                            v28 = new Object[1];
                            v28[0] = var12_7;
                            this.z.c(v28);
                            return;
                        }
                        v29 = new Object[2];
                        v29[1] = var6_4;
                        v29[0] = ZkmStringPool.a("\u00fd", (Object)((ObsidianWebsMode)this.E.a()), (Object)new Object[0], (long)-7057392620333095019L, (long)var2_2);
                        var51_25 = ClientComponent118.i(v29);
                        
                        v30 = var51_25;
                    
                        {
                            if (v30 == -1) break block140;
                            if (HoleFill.l.player.getInventory().getSelectedSlot() == var51_25) break block141;
                        }
                    }
                    v36 = new Object[1];
                    v36[0] = var14_8;
                    
                    if (!this.z.e(v36)) {
                        v37 = new Object[1];
                        v37[0] = var12_7;
                        this.z.c(v37);
                    }
                
                    this.M = null;
                    this.N = null;
                    this.Q.a(new Object[0]);
                    return;
                }
                
                v39 = GhostRotations.x;
            
                {
                    var52_27 = v39.O == null ? new ClientComponent11((Entity)HoleFill.l.player) : GhostRotations.x.O;
                }
                v42 = new Object[1];
                v42[0] = var18_10;
                v43 = new Object[4];
                v43[3] = true;
                v43[2] = var52_27;
                v43[1] = var44_23;
                v43[0] = (double)ZkmStringPool.a("r", (Object)v42, (long)-7157473559251981077L, (long)var2_2);
                var53_29 = ClientComponent151.b(v43);
                
                v44 = new Object[3];
                v44[2] = var24_13;
                v44[1] = var53_29;
                v44[0] = this.N;
                v45 = ClientComponent36.a(v44);
            
                {
                    if (!v45) ** GOTO lbl-1000
                    v54 = this;
                }
                v55 = new Object[2];
                v55[1] = this.z.j.d(new Object[0]) * 50.0;
                v55[0] = var22_12;
                if (v54.Q.a(v55)) {
                    v56 = new Object[2];
                    v56[1] = var8_5;
                    v56[0] = this.N;
                    if (this.z.c(v56)) {
                        ((KeyBindingAccessor)HoleFill.l.options.keyUse).setClickCount(1);
                        v57 = new Object[1];
                        v57[0] = var16_9;
                        this.z.b(v57);
                        this.Q.a(new Object[0]);
                        this.z.j.e(new Object[0]);
                        v58 = new Object[2];
                        v58[1] = this.N;
                        v58[0] = var38_20;
                        this.y.a(v58);
                    }
                }
                break block150;
lbl-1000:
                // 1 sources

                {
                    v59 = this;
                }
                v60 = new Object[1];
                v60[0] = var14_8;
                
                if (!v59.z.e(v60)) {
                    v61 = new Object[1];
                    v61[0] = var12_7;
                    this.z.c(v61);
                }
            
                this.Q.a(new Object[0]);
            }
            this.M = null;
            this.N = null;
            return;
        }
        v63 = new Object[2];
        v63[1] = true;
        v63[0] = var10_6;
        var51_26 = ClientComponent154.a.a(v63);
        for (var52_28 = 0; var52_28 < this.M.length; ++var52_28) {
            block148: {
                block152: {
                    block147: {
                        block146: {
                            block145: {
                                block144: {
                                    block151: {
                                        block143: {
                                            block142: {
                                                var53_30 = this.M[var52_28];
                                                
                                                if (var53_30.getType() != HitResult.Type.BLOCK) continue;
                                            
                                                v65 = new Object[1];
                                                v65[0] = var28_15;
                                                v66 = new Object[3];
                                                v66[2] = this.z.a(v65);
                                                v66[1] = ZkmStringPool.a("\u00fd", (Object)((ObsidianWebsMode)this.E.a()), (Object)new Object[0], (long)-7057392620333095019L, (long)var2_2);
                                                v66[0] = var40_21;
                                                var54_35 = ClientComponent118.h(v66);
                                                
                                                
                                                if (var54_35 != -1) break block142;
                                            
                                                this.M = null;
                                                break;
                                            
                                            }
                                            var55_36 = (BlockHitResult)var53_30;
                                            
                                            v69 = this.L;
                                            v70 = new Object[1];
                                            v70[0] = var28_15;
                                            v71 = this.z.a(v70);
                                            v72 = var54_35;
                                            v73 = this.z.v.a();
                                        
                                            {
                                                if (!v73) break block143;
                                            }
                                            
                                            if (!this.z.v.e(new Object[0])) break block143;
                                        
                                            v77 = true;
                                            break block151;
                                        }
                                        v77 = false;
                                    }
                                    
                                    v78 = new Object[4];
                                    v78[3] = v77;
                                    v78[2] = v72;
                                    v78[1] = var34_18;
                                    v78[0] = v71;
                                    v79 = v69.b(v78);
                                
                                    {
                                        if (v79) break block144;
                                    }
                                    this.M = null;
                                    break;
                                }
                                
                                
                                if (var52_28 <= 0) break block145;
                            
                            
                                {
                                    v86 = this;
                                }
                                v87 = new Object[2];
                                v87[1] = var53_30.getLocation();
                                v87[0] = var32_17;
                                
                                if (v86.z.b(v87)) break block145;
                                v88 = new Object[1];
                                v88[0] = var4_3;
                                this.L.a(v88);
                                v89 = this;
                            
                                v89.M = null;
                                return;
                            }
                            var56_37 = var55_36.getBlockPos();
                            var57_38 = HoleFill.l.level.getBlockState(var56_37).isAir();
                            
                            if (var57_38) break block146;
                        
                            var56_37 = var56_37.relative(var55_36.getDirection());
                        }
                        
                        
                        if (!var51_26.containsKey(var56_37)) break block147;
                    
                        v93 = var56_37.equals((Object)((ClientPlayerInteractionManagerAccessor)HoleFill.l.gameMode).getDestroyBlockPos());
                    
                        
                        if (v93) break block147;
                    
                        v96 = true;
                        break block152;
                    }
                    v96 = false;
                }
                var58_39 = v96;
                var59_40 = new AABB(var56_37);
                
                if (HoleFill.l.level.getEntitiesOfClass(EndCrystal.class, var59_40, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) break block148;
            
                var58_39 = true;
            }
            
            v98 = var1_1;
            v99 = this;
            v100 = VanillaPacketMode.Packet;
            v101 = this.z.w.a();
            v102 = false;
            v103 = var55_36;
            v104 = var54_35 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        
            var46_31 = v104;
            var47_32 = v103;
            var48_33 = v102;
            var49_34 = v101;
            
            v106 = new Object[7];
            v106[6] = var46_31;
            v106[5] = var47_32;
            v106[4] = var48_33;
            v106[3] = var49_34;
            v106[2] = var42_22;
            v106[1] = v100;
            v106[0] = v99;
            v98.e(v106);
            v107 = new Object[2];
            v107[1] = var55_36;
            v107[0] = var38_20;
            this.y.a(v107);
            this.R = this.z.b(new Object[0]);
        
            {
                if (!var58_39) continue;
            }
            ClientComponent131.a.remove(var56_37);
        }
        v110 = new Object[1];
        v110[0] = var4_3;
        this.L.a(v110);
        this.M = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var2_2 = HoleFill.S ^ var2_2;
        var5_3 = new ArrayList<BlockPos>();
        var6_4 = HoleFill.l.player.blockPosition();
        var4_5 = ZkmStringPool.a("r", (long)-3813444966152543933L, (long)var2_2);
        var7_6 = (int)Math.ceil(this.z.o.a(new Object[0]) + 1.0);
        var8_7 = 3;
        var9_8 = HoleFill.l.player.getBoundingBox();
        var10_9 = var6_4.getX() - var7_6;
        while (var10_9 < var6_4.getX() + var7_6) {
            block31: {
                v0 = var6_4;
                if (var4_5 != null) return (List)v0;
                for (var11_10 = (v3707790).getY() - var8_7; var11_10 < var6_4.getY() + var8_7; ++var11_10) {
                    v1 = var12_11 = var6_4.getZ() - var7_6;
                    while (var12_11 < var6_4.getZ() + var7_6) {
                        block26: {
                            block27: {
                                block28: {
                                    block30: {
                                        block29: {
                                            var13_12 = new BlockPos(var10_9, var11_10, var12_11);
                                            
                                            v2 = var4_5;
                                            if (var2_2 <= 0L) break block26;
                                            if (v2 != null) break block27;
                                            v1 = (int)var9_8.intersects((double)var13_12.getX(), (double)var13_12.getY(), (double)var13_12.getZ(), (double)(var13_12.getX() + 1), (double)(var13_12.getY() + 1), (double)(var13_12.getZ() + 1));
                                            if (var2_2 < 0L) continue;
                                        
                                            
                                            if (var2_2 >= 0L) {
                                                if (v1 != 0) break block28;
                                            }
                                            ** GOTO lbl41
                                        
                                            {
                                                v7 = WorldHelper.isHole(var13_12, this.A.a());
lbl41:
                                                // 2 sources

                                                v8 = var4_5;
                                                if (var2_2 < 0L) ** GOTO lbl49
                                                if (v8 != null) break block29;
                                                if (!v7) break block28;
                                            }
                                            v7 = HoleFill.l.level.getBlockState(var13_12).getFluidState().isEmpty();
                                        }
                                        
                                        v8 = var4_5;
lbl49:
                                        // 2 sources

                                        if (v8 != null) break block28;
                                        if (v7) break block30;
                                    
                                        if (var2_2 > 0L) break block28;
                                    }
                                    v7 = var5_3.add(var13_12);
                                }
                                ++var12_11;
                            }
                            v2 = var4_5;
                        }
                        if (v2 == null) continue;
                    }
                    v0 = var4_5;
                    if (var2_2 > 0L) {
                        if (v0 == null) continue;
                    }
                    break block31;
                }
                ++var10_9;
                v0 = var4_5;
                if (var2_2 <= 0L) return (List)v0;
            }
            if (v0 == null) continue;
        }
        v0 = var5_3.stream().sorted(Comparator.comparing((Function<BlockPos, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getHoleBlocks$0(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)Ljava/lang/Double;)()));
        if (var2_2 < 0L) return (List)v0;
        v0 = v0.collect(Collectors.toList());
        return (List)v0;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean c(Object[] var1_1) {
        block39: {
            block37: {
                block38: {
                    block35: {
                        block36: {
                            block33: {
                                block34: {
                                    block31: {
                                        block32: {
                                            block29: {
                                                block30: {
                                                    var4_2 = (Player)var1_1[0];
                                                    var2_3 = (Long)var1_1[1];
                                                    v0 = var2_3 = HoleFill.S ^ var2_3;
                                                    var5_4 = v0 ^ 12403392376126L;
                                                    var7_5 = v0 ^ 47820545136989L;
                                                    var9_6 = v0 ^ 4465041972006L;
                                                    var11_7 = ZkmStringPool.a("r", (long)-5284518205872956167L, (long)var2_3);
                                                    
                                                    v1 = var4_2;
                                                    if (var11_7 != null) break block29;
                                                
                                                    v4 = new Object[2];
                                                    v4[1] = v1;
                                                    v4[0] = var5_4;
                                                    if (ZkmStringPool.a("r", (Object)v4, (long)-5434370169566811359L, (long)var2_3) != false) break block30;
                                                    return false;
                                                }
                                                v1 = var4_2;
                                            }
                                            
                                            if (var2_3 < 0L || var11_7 != null) break block31;
                                        
                                            if (v1 != HoleFill.l.player) break block32;
                                            return false;
                                        }
                                        v1 = var4_2;
                                    }
                                    
                                    v7 /* !! */  = v1 instanceof RemotePlayerSubclass;
                                    v8 = var11_7;
                                    if (var2_3 <= 0L) ** GOTO lbl64
                                    if (v8 != null) break block33;
                                
                                    if (v7 /* !! */  == 0) break block34;
                                    return false;
                                }
                                v11 = new Object[2];
                                v11[1] = var9_6;
                                v11[0] = var4_2;
                                v7 /* !! */  = (int)ZkmStringPool.a("r", (Object)v11, (long)-5233011167629327419L, (long)var2_3);
                            }
                            
                            v8 = var11_7;
lbl64:
                            // 2 sources

                            if (var2_3 <= 0L) ** GOTO lbl80
                            if (v8 != null) break block35;
                        
                            if (v7 /* !! */  == 0) break block36;
                            return false;
                        }
                        cfr_temp_0 = (double)var4_2.distanceTo((Entity)HoleFill.l.player) - (this.z.o.a(new Object[0]) + 6.0);
                        v7 /* !! */  = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    }
                    
                    v8 = var11_7;
lbl80:
                    // 2 sources

                    if (var2_3 <= 0L) ** GOTO lbl100
                    if (v8 != null) break block37;
                
                    if (v7 /* !! */  <= 0) break block38;
                    return false;
                }
                v16 = new Object[3];
                v16[2] = var4_2;
                v16[1] = true;
                v16[0] = var7_5;
                v7 /* !! */  = (int)ClientComponent94.b(v16);
            }
            
            v8 = var11_7;
lbl100:
            // 2 sources

            if (v8 != null) return (boolean)v7 /* !! */ ;
            if (v7 /* !! */  == 0) break block39;
            return (boolean)0;
        
        }
        var12_8 = BlockPos.containing((Position)HoleFill.l.player.position());
        
        v18 = HoleFill.l.level.getBlockState(var12_8).isRedstoneConductor((BlockGetter)HoleFill.l.level, var12_8);
        if (var11_7 != null) return v18;
        if (v18 != false) return false;
        return true;
    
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
            HoleFill holeFill;
            long l;
            long l2;
            block5: {
                l2 = S ^ 0x152DB48F0F13L;
                l = l2 ^ 0x5806CBB3B02EL;
                CallSite callSite = ZkmStringPool.a("r", (long)-5465188122802479497L, (long)l2);
                
                holeFill = this;
                if (callSite != null) break block5;
            
                {
                    if (!holeFill.G.a().booleanValue()) break block6;
                }
                holeFill = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)holeFill, (Object)objectArray, (long)-5431769918536440028L, (long)l2);
        }
    }

    private static /* synthetic */ Double lambda$getHoleBlocks$0(BlockPos blockPos) {
        return HoleFill.l.player.getEyePosition().distanceTo(new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5));
    }

    private static /* synthetic */ boolean lambda$onInteract$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        S = 92557396917848L;
        V = new HashMap(13);
        x = new HoleFill();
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

