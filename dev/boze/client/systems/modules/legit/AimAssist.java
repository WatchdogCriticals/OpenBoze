/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.TridentItem
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.legit;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AngleClosestMode2;
import dev.boze.client.enums.ClickingHoldingMode;
import dev.boze.client.enums.DistanceFOVMode2;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LeftClickRightClickMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ItemListOption2;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AimAssist
extends Module
implements ClientAccessor9 {
    public static final AimAssist x;
    public final ToggleOption y;
    public final ClientColorBindingImpl z;
    private final ValueSetting9 A;
    private final ClientComponent71 B;
    private final ItemListOption2 C;
    private final ModeOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ModeOption H;
    private final ValueSetting2 I;
    private final ModeOption J;
    private final SliderOption K;
    private final SliderOption L;
    private final ToggleOption M;
    private final SliderOption N;
    private final RangeSliderOption O;
    private final RangeSliderOption P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private final ValueSetting2 S;
    private final ModeOption T;
    private final ToggleOption U;
    private final SliderOption V;
    private final ToggleOption W;
    private final ToggleOption X;
    private final TargetComponent1 Y;
    private Entity Z;
    private final Comparator aa;
    private final LongState16 ab;
    private final LongState16 ac;
    private final LongState16 ad;
    private static final long bb;
    private static final Map fb;

    public AimAssist() {
        long l;
        long l2 = l = bb ^ 0x2D3D64D9E820L;
        long l3 = l2 ^ 0x5ACF3C2BC1BBL;
        long l4 = l2 ^ 0x38CFA50E9ED3L;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        long l5 = l2 ^ 0x1A8FD8ECB627L;
        long l6 = l2 ^ 0x5840AE359988L;
        super("AimAssist", "Assists your aim", HudGraphMode.Legit, l6);
        this.y = new ToggleOption("Render", true, "Render target");
        this.z = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.l, "Color for target", (OptionBase)this.y);
        this.A = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", (short)n2, this.y, n3);
        this.B = new ClientComponent71();
        this.C = new ItemListOption2("Gun", "Gun item");
        this.D = new ModeOption("AimPoint", AngleClosestMode2.Angle, "Aim point to use");
        this.E = new ToggleOption("UseGhostRot", true, "Use ghost rotation algorithm\nThis will use the PointScale, Tracking, and Noise options from GhostRotations, but Min/Max Speed from here");
        this.F = new ToggleOption("StopOverTarget", false, "Stop assisting when looking at target\nNote: If you are using AimAssist as an AimBot (high speed), having this on will make it look unnatural");
        this.G = new ToggleOption("OnlyWeapon", false, "Only assist when holding weapon");
        this.H = new ModeOption("OnlyWhen", ClickingHoldingMode.Clicking, "When to activate\n - Off: Always active\n - Clicking: Active for a period after clicking\n - Holding: Only active while holding");
        this.I = new ValueSetting2("Ticks", 5, 1, 40, 1, "Ticks to assist for after clicking", () -> {
            boolean bl;
            long l = bb ^ 0x6457B2605BD7L;
            
            bl = this.H.a() == ClickingHoldingMode.Clicking;
        
            return bl;
        });
        this.J = new ModeOption("GunMode", LeftClickRightClickMode.Off, "Aim assist for gun mini-games\n - Off: Disable gun mode\n - LeftClick: Enable gun mode, assume left click for OnlyWhen\n - RightClick: Enable gun mode, assume right click for OnlyWhen\nSet item for OnlyWeapon: .set aimassist gun <item name>\n");
        this.K = new SliderOption("Range", 3.0, 1.0, 7.0, 0.1, "Range to target within", () -> {
            boolean bl;
            long l = bb ^ 0x6F74AEC84A03L;
            
            bl = this.J.a() == LeftClickRightClickMode.Off;
        
            return bl;
        });
        this.L = new SliderOption("GunRange", 100.0, 1.0, 300.0, 1.0, "Range to target within", () -> {
            boolean bl;
            long l = bb ^ 0x43C972A5F6B3L;
            
            bl = this.J.a() != LeftClickRightClickMode.Off;
        
            return bl;
        });
        this.M = new ToggleOption("ThroughWalls", false, "Target through walls");
        this.N = new SliderOption("BoxScale", 0.95, 0.1, 1.0, 0.01, "Scale of the box to target within\nLower value = smaller effective hitbox to aim at\n");
        this.O = new RangeSliderOption("Speed", new double[]{1.0, 2.0}, 0.1, 20.0, 0.1, "Aim assist speed");
        this.P = new RangeSliderOption("Delta", new double[]{0.0, 5.0}, 0.0, 10.0, 0.1, "Mouse delta change per poll limits\nWon't assist if delta below min\nWill limit assists to max\nMin: 0 is recommended to avoid fast jitters\n");
        this.Q = new ToggleOption("DontResist", false, "Don't resist mouse movement in opposite directions");
        this.R = new ToggleOption("Vertical", true, "Assist vertical rotation\nThis may increase your chance of getting flagged");
        this.S = new ValueSetting2("FOV", 180, 1, 180, 1, "Maximum FOV to target within");
        this.T = new ModeOption("Priority", DistanceFOVMode2.Distance, "The priority to target enemies with");
        this.U = new ToggleOption("Sticky", false, "Stick to the same target when possible");
        this.V = new SliderOption("Timeout", 0.0, 0.0, 10.0, 0.1, "Seconds to keep the sticky target after it leaves Range before switching\n0.0 = drop it as soon as it leaves range\nRange only: a target that dies or leaves visual range is dropped immediately\n", l5, this.U);
        this.W = new ToggleOption("DisableOnDeath", true, "Disable when you die");
        this.X = new ToggleOption("DisableOnTP", true, "Disable when you get teleported");
        this.Y = new TargetComponent1();
        this.aa = Comparator.comparing(var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [15[CATCHBLOCK], 14[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
        this.ab = new LongState16();
        this.ac = new LongState16();
        this.ad = new LongState16();
        this.B.b(new Object[]{this.y});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block14: {
            block13: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (var2_2 = AimAssist.bb ^ var2_2) ^ 68901988156830L;
                var6_4 = ZkmStringPool.a("r", (long)1635129351792878753L, (long)var2_2);
                
                v0 = this.U.a().booleanValue();
                if (var6_4 == false) break block13;
            
                {
                    if (v0 == 0) return (boolean)0;
                }
                cfr_temp_0 = this.V.a(new Object[0]) - 0.0;
                v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
            }
            
            v3 = var6_4;
            if (var2_2 >= 0L) {
                if (v3 == false) break block14;
            }
            ** GOTO lbl41
        
            {
                if (v0 <= 0) return (boolean)0;
            }
            v6 = new Object[2];
            v6[1] = this.V.a(new Object[0]) * 1000.0;
            v6[0] = var4_3;
            v0 = (int)this.ad.a(v6);
        }
        
        v3 = var6_4;
lbl41:
        // 2 sources

        if (v3 == false) return (boolean)v0;
        if (v0 != 0) return (boolean)0;
        return (boolean)1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=44)
    public void a(ModuleState4 moduleState4) {
        CallSite callSite;
        block131: {
            boolean bl;
            Pair pair;
            long l;
            long l2;
            long l3;
            block129: {
                double d;
                block128: {
                    boolean bl2;
                    ClientComponent11 clientComponent11;
                    ClientComponent11 clientComponent112;
                    long l4;
                    long l5;
                    long l6;
                    long l7;
                    long l8;
                    block127: {
                        ClientComponent11 clientComponent113;
                        ClientComponent11 clientComponent114;
                        EntityHitResult entityHitResult;
                        Object object;
                        long l9;
                        block126: {
                            long l10;
                            block123: {
                                long l11;
                                block125: {
                                    boolean bl3;
                                    boolean bl4;
                                    block124: {
                                        boolean bl5;
                                        Enum enum_;
                                        block121: {
                                            boolean bl6;
                                            boolean bl7;
                                            boolean bl8;
                                            block122: {
                                                boolean bl9;
                                                long l12;
                                                block120: {
                                                    Screen screen;
                                                    boolean bl10;
                                                    long l13 = l3 = bb ^ 0x37BF22B7836EL;
                                                    l8 = l13 ^ 0x4633A572AB6L;
                                                    long l14 = l13 ^ 0x6948BA6EFF12L;
                                                    l10 = l13 ^ 0x770943481513L;
                                                    l9 = l13 ^ 0x50094BED3F17L;
                                                    l7 = l13 ^ 0x448352D092F1L;
                                                    l6 = l13 ^ 0x14D187C78451L;
                                                    l5 = l13 ^ 0x6440222136CDL;
                                                    l2 = l13 ^ 0x65C00B85B2BCL;
                                                    l = l13 ^ 0x5BBA2BB6C993L;
                                                    l11 = l13 ^ 0x2AD5297F656FL;
                                                    l12 = l13 ^ 0xC4A534A157FL;
                                                    l4 = l13 ^ 0x54208F836499L;
                                                    CallSite callSite2 = ZkmStringPool.a("r", (long)3909178370756559952L, (long)l3);
                                                    
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l14;
                                                    bl10 = ClientComponent80.a(objectArray);
                                                
                                                    {
                                                        if (!bl10) return;
                                                    }
                                                    if (moduleState4.a(new Object[0])) {
                                                        return;
                                                    }
                                                    
                                                    screen = AimAssist.l.gui.screen();
                                                
                                                    {
                                                        if (screen == null) break block120;
                                                    }
                                                    
                                                    if (!(AimAssist.l.gui.screen() instanceof ClickGuiScreen)) {
                                                        return;
                                                    }
                                                
                                                }
                                                
                                                bl9 = this.G.a();
                                            
                                                
                                                if (!bl9) break block121;
                                            
                                                {
                                                    if (this.J.a() == LeftClickRightClickMode.Off) break block122;
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l12;
                                                    if (AimAssist.l.player.getMainHandItem().getItem() != this.C.b(objectArray)) {
                                                        return;
                                                    }
                                                    break block121;
                                                }
                                            }
                                            
                                            bl8 = AimAssist.l.player.getMainHandItem().is(ItemTags.SWORDS);
                                        
                                            {
                                                if (bl8) break block121;
                                            }
                                            
                                            
                                            if (AimAssist.l.player.getMainHandItem().getItem() instanceof AxeItem) break block121;
                                        
                                            bl7 = AimAssist.l.player.getMainHandItem().getItem() instanceof TridentItem;
                                        
                                            
                                            
                                            if (bl7) break block121;
                                        
                                            bl6 = AimAssist.l.player.getMainHandItem().getItem() instanceof MaceItem;
                                        
                                            if (!bl6) {
                                                return;
                                            }
                                        }
                                        
                                        enum_ = this.H.a();
                                    
                                        {
                                            if (enum_ == ClickingHoldingMode.Off) break block123;
                                        }
                                        
                                        bl5 = this.J.a() == LeftClickRightClickMode.RightClick ? AimAssist.l.options.keyUse.isDown() : AimAssist.l.options.keyAttack.isDown();
                                    
                                        bl4 = bl5;
                                        
                                        if (this.H.a() != ClickingHoldingMode.Holding) break block124;
                                    
                                        {
                                            if (!bl4) {
                                                return;
                                            }
                                            break block123;
                                        }
                                    }
                                    
                                    bl3 = bl4;
                                
                                    {
                                        if (!bl3) break block125;
                                    }
                                    this.ab.a(new Object[0]);
                                }
                                Object[] objectArray = new Object[2];
                                objectArray[1] = (double)(this.I.a(new Object[0]) * 50);
                                objectArray[0] = l11;
                                if (this.ab.a(objectArray)) {
                                    return;
                                }
                            }
                            clientComponent112 = new ClientComponent11((Entity)AimAssist.l.player);
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l10;
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3965457901274555743L, (long)l3);
                            
                            if (callSite == null) {
                                return;
                            }
                        
                            if (this.F.a().booleanValue()) {
                                Entity entity;
                                HitResult hitResult;
                                object = AimAssist.l.hitResult;
                                
                                hitResult = object;
                            
                                {
                                    if (!(hitResult instanceof EntityHitResult)) break block126;
                                }
                                entityHitResult = (EntityHitResult)object;
                                
                                entity = entityHitResult.getEntity();
                            
                                {
                                    if (entity != callSite) break block126;
                                    return;
                                }
                            }
                        }
                        entityHitResult = callSite.getBoundingBox().inflate((double)callSite.getPickRadius()).deflate(1.0 - this.N.a(new Object[0]));
                        Object[] objectArray = new Object[4];
                        objectArray[3] = l9;
                        objectArray[2] = clientComponent112;
                        objectArray[1] = callSite;
                        objectArray[0] = entityHitResult;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3987628302504318424L, (long)l3);
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = object;
                        objectArray2[0] = AimAssist.l.player.getEyePosition();
                        clientComponent11 = VectorHelper.a(objectArray2);
                        
                        clientComponent114 = clientComponent11;
                        clientComponent113 = clientComponent112;
                    
                        {
                            Object[] objectArray3 = new Object[]{clientComponent113};
                            if (!((double)clientComponent114.c(objectArray3) > (double)this.S.a(new Object[0]).intValue() * 1.417)) break block127;
                            return;
                        }
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = this.O.a();
                    objectArray[1] = l7;
                    objectArray[0] = clientComponent11;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l6;
                    ClientComponent11 clientComponent115 = clientComponent112.e(objectArray).b(objectArray4);
                    ClientComponent11 clientComponent116 = clientComponent115.h(new Object[]{clientComponent112});
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = clientComponent116;
                    objectArray5[0] = l5;
                    Pair[] pairArray = ClientComponent11.a(objectArray5);
                    pair = pairArray[0];
                    for (Pair pair2 : pairArray) {
                        Double d2;
                        AimAssist aimAssist;
                        
                        aimAssist = this;
                    
                        {
                            d2 = aimAssist.J.a() != LeftClickRightClickMode.Off ? this.L.a(new Object[0]) : this.K.a(new Object[0]);
                        }
                        Object[] objectArray6 = new Object[3];
                        objectArray6[2] = pair2;
                        objectArray6[1] = clientComponent112;
                        objectArray6[0] = l4;
                        Object[] objectArray7 = new Object[4];
                        objectArray7[3] = (boolean)this.M.a();
                        objectArray7[2] = l8;
                        objectArray7[1] = ClientComponent11.l(objectArray6);
                        objectArray7[0] = (double)d2;
                        if (ClientComponent94.a(objectArray7) == null) continue;
                        pair = pair2;
                        
                        break;
                    
                    }
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l2;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l2;
                    d = Mth.clamp((double)((Double)pair.getFirst()), (double)(-this.P.c(objectArray8) * 10.0), (double)(this.P.c(objectArray9) * 10.0));
                    
                    bl2 = this.Q.a();
                
                    {
                        if (!bl2) break block128;
                        double d3 = moduleState4.d * d - 0.0;
                        if ((d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1)) < 0) break block129;
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                
                
                if (!(Math.abs(d) >= this.P.b(objectArray) * 10.0)) break block129;
            
                moduleState4.d += d;
                moduleState4.b(new Object[]{true});
            
            }
            
            bl = this.R.a();
        
            if (bl) {
                double d;
                block130: {
                    boolean bl11;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l2;
                    d = Mth.clamp((double)((Double)pair.getSecond()), (double)(-this.P.c(objectArray) * 10.0), (double)(this.P.c(objectArray10) * 10.0));
                    
                    bl11 = this.Q.a();
                
                    {
                        if (!bl11) break block130;
                        double d4 = moduleState4.e * d - 0.0;
                        if ((d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1)) < 0) break block131;
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                
                if (Math.abs(d) >= this.P.b(objectArray) * 10.0) {
                    moduleState4.e += d;
                    moduleState4.b(new Object[]{true});
                }
            
            }
        }
        this.Z = callSite;
        this.ac.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        AimAssist aimAssist;
        CallSite callSite;
        long l;
        block22: {
            Object object;
            block21: {
                AimAssist aimAssist2;
                long l2;
                block20: {
                    l = (Long)objectArray[0];
                    l2 = l ^ 0x460BEEF122CEL;
                    callSite = ZkmStringPool.a("r", (long)-5957126528088582914L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                    if (callSite != false) break block20;
                
                    {
                        if (object == false) return false;
                    }
                    object = this.y.a();
                }
                
                if (callSite != false) break block21;
            
                {
                    if (object == false) return false;
                    aimAssist2 = this;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = aimAssist2.B.a(objectArray2);
            }
            if (object == false) return false;
            aimAssist = this;
            
            if (callSite != false) break block22;
        
            {
                if (aimAssist.Z == null) return false;
            }
            aimAssist = this;
        }
        
        boolean bl = aimAssist.z.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        AimAssist aimAssist;
        CallSite callSite;
        long l;
        block22: {
            Object object;
            block21: {
                AimAssist aimAssist2;
                long l2;
                block20: {
                    l = (Long)objectArray[0];
                    l2 = l ^ 0x4905FFD882D5L;
                    callSite = ZkmStringPool.a("r", (long)958993982456657125L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                    if (callSite != false) break block20;
                
                    {
                        if (object == false) return false;
                    }
                    object = this.y.a();
                }
                
                if (callSite != false) break block21;
            
                {
                    if (object == false) return false;
                    aimAssist2 = this;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = aimAssist2.B.a(objectArray2);
            }
            if (object == false) return false;
            aimAssist = this;
            
            if (callSite != false) break block22;
        
            {
                if (aimAssist.Z == null) return false;
            }
            aimAssist = this;
        }
        
        boolean bl = aimAssist.z.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        block17: {
            AimAssist aimAssist;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            block18: {
                block16: {
                    long l4 = l3 = bb ^ 0x15A1B68DEE5EL;
                    l2 = l4 ^ 0x4B70D595F5D2L;
                    l = l4 ^ 0x8CBBD45085FL;
                    callSite = ZkmStringPool.a("r", (long)6347647905593467325L, (long)l3);
                    
                    aimAssist = this;
                    if (callSite != false) break block16;
                
                    {
                        if (!aimAssist.y.a().booleanValue()) break block17;
                    }
                    aimAssist = this;
                }
                
                if (callSite != false) break block18;
            
                {
                    if (aimAssist.Z == null) break block17;
                }
                aimAssist = this;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = 2500.0;
            objectArray[0] = l;
            if (!aimAssist.ac.a(objectArray)) {
                AABB aABB;
                block19: {
                    double d = Mth.lerp((double)renderHelper.e, (double)this.Z.xOld, (double)this.Z.getX()) - this.Z.getX();
                    double d2 = Mth.lerp((double)renderHelper.e, (double)this.Z.yOld, (double)this.Z.getY()) - this.Z.getY();
                    double d3 = Mth.lerp((double)renderHelper.e, (double)this.Z.zOld, (double)this.Z.getZ()) - this.Z.getZ();
                    AABB aABB2 = this.Z.getBoundingBox();
                    
                    aABB = aABB2;
                    if (callSite != false) break block19;
                
                    {
                        if (aABB == null) break block17;
                    }
                    aABB = new AABB(d + aABB2.minX, d2 + aABB2.minY, d3 + aABB2.minZ, d + aABB2.maxX, d2 + aABB2.maxY, d3 + aABB2.maxZ);
                }
                AABB aABB3 = aABB;
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = 0;
                objectArray2[5] = Float.valueOf(this.A.a(new Object[0]).floatValue());
                objectArray2[4] = LinesTrianglesMode2.Full;
                objectArray2[3] = this.z.a(new Object[0]);
                objectArray2[2] = l2;
                objectArray2[1] = aABB3;
                objectArray2[0] = renderHelper;
                this.B.k(objectArray2);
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
    public void a(ModuleState12 moduleState12) {
        block10: {
            boolean bl;
            long l;
            long l2;
            block9: {
                l2 = bb ^ 0x5C136955063L;
                l = l2 ^ 0x1E7EE33DE162L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1923877642546243747L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite == false) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.W.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1886378835613190552L, (long)l2);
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
                        long l4 = l2 = bb ^ 0x69A4799E2CE8L;
                        l = l4 ^ 0x721BAC369DE9L;
                        l3 = l4 ^ 0x3753E1475094L;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)-7304526169956326645L, (long)l2);
                        
                        packet = packet2;
                        if (callSite != false) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.X.a().booleanValue();
                    if (callSite != false) break block23;
                
                    {
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    n = ClientComponent80.a(objectArray) ? 1 : 0;
                }
                
                if (callSite != false) break block24;
            
                {
                    if (n == 0) return;
                }
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-7430740667839801985L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite != false) break block25;
        
            {
                if (n == 0) return;
            }
            double d = AimAssist.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-7334659791270439013L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7396792862786024733L, (long)l2);
        return;
    
    }

    /*
     * Exception decompiling
     */
    private Vec3 a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [42[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    private Entity a(Object[] var1_1) {
        block63: {
            block64: {
                block47: {
                    block48: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = AimAssist.bb ^ var2_2;
                        var4_3 = v0 ^ 66584277974215L;
                        var6_4 = v0 ^ 109358804383202L;
                        var9_5 = new ArrayList<LivingEntity>();
                        var10_6 = null;
                        var8_7 = ZkmStringPool.a("r", (long)-8047871447814411782L, (long)var2_2);
                        
                        v1 = this;
                        if (var8_7 != false) break block47;
                    
                        {
                            if (v1.J.a() == LeftClickRightClickMode.Off) break block48;
                        }
                        v4 = this.L.a(new Object[0]);
                        break block64;
                    }
                    v1 = this;
                }
                v4 = v1.K.a(new Object[0]);
            }
            var11_8 = v4 + 1.0;
            for (Entity var14_10 : AimAssist.l.level.entitiesForRendering()) {
                block62: {
                    block60: {
                        block61: {
                            block58: {
                                block59: {
                                    block56: {
                                        block57: {
                                            block55: {
                                                block54: {
                                                    block52: {
                                                        block53: {
                                                            block50: {
                                                                block51: {
                                                                    block49: {
                                                                        
                                                                        v5 = var14_10;
                                                                        if (var2_2 < 0L) return v5;
                                                                        if (var8_7 != false) return v5;
                                                                    
                                                                        {
                                                                            v8 = v5 instanceof LivingEntity;
                                                                            v9 = var8_7;
                                                                            if (var2_2 < 0L) ** GOTO lbl52
                                                                            if (v9 != false) break block49;
                                                                        }
                                                                        if (v8 == 0 && var2_2 >= 0L) continue;
                                                                        v10 = new Object[2];
                                                                        v10[1] = var14_10;
                                                                        v10[0] = var4_3;
                                                                        v8 = (int)this.Y.b(v10);
                                                                    }
                                                                    
                                                                    v9 = var8_7;
lbl52:
                                                                    // 2 sources

                                                                    if (var2_2 >= 0L) {
                                                                        if (v9 != false) break block50;
                                                                        if (v8 != 0) break block51;
                                                                    }
                                                                    ** GOTO lbl65
                                                                
                                                                    if (var2_2 > 0L) continue;
                                                                }
                                                                v8 = (cfr_temp_0 = (double)var14_10.distanceTo((Entity)AimAssist.l.player) - var11_8) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                            }
                                                            
                                                            v9 = var8_7;
lbl65:
                                                            // 2 sources

                                                            if (v9 != false) break block52;
                                                            if (v8 <= 0) break block53;
                                                        
                                                            v8 = 1;
                                                            break block52;
                                                        }
                                                        v8 = 0;
                                                    }
                                                    var15_11 = v8;
                                                    
                                                    v13 = var15_11;
                                                
                                                    {
                                                        if (v13 == 0) break block54;
                                                    }
                                                    if (var14_10 != this.Z) continue;
                                                    
                                                    v16 = new Object[1];
                                                    v16[0] = var6_4;
                                                    v17 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-8047368245055584881L, (long)var2_2);
                                                    v18 = var8_7;
                                                    if (var2_2 > 0L) {
                                                        if (v18 != false) break block55;
                                                        if (v17 /* !! */  != 0) break block54;
                                                    }
                                                    ** GOTO lbl105
                                                
                                                    if (var2_2 > 0L) continue;
                                                }
                                                v17 /* !! */  = ((LivingEntity)var14_10).isDeadOrDying();
                                            }
                                            
                                            v18 = var8_7;
lbl105:
                                            // 2 sources

                                            if (var2_2 >= 0L) {
                                                if (v18 != false) break block56;
                                                if (v17 /* !! */  == 0) break block57;
                                            }
                                            ** GOTO lbl118
                                        
                                            if (var2_2 > 0L) continue;
                                        }
                                        v17 /* !! */  = (cfr_temp_1 = ((LivingEntity)var14_10).getHealth() + ((LivingEntity)var14_10).getAbsorptionAmount() - 0.0f) == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                                    }
                                    
                                    v18 = var8_7;
lbl118:
                                    // 2 sources

                                    if (var2_2 >= 0L) {
                                        if (v18 != false) break block58;
                                        if (v17 /* !! */  > 0) break block59;
                                    }
                                    ** GOTO lbl131
                                
                                    if (var2_2 >= 0L) continue;
                                }
                                v17 /* !! */  = (int)this.M.a().booleanValue();
                            }
                            
                            v18 = var8_7;
lbl131:
                            // 2 sources

                            if (v18 != false) break block60;
                        
                            {
                                if (v17 /* !! */  != 0) break block61;
                                v25 = AimAssist.l.player.hasLineOfSight(var14_10);
                            }
                            if (!v25 && var2_2 > 0L) continue;
                        }
                        v17 /* !! */  = var15_11;
                    }
                    if (v17 /* !! */  != 0) {
                        var10_6 = (LivingEntity)var14_10;
                        if (var2_2 > 0L) continue;
                    }
                    
                    if (var2_2 <= 0L) break block62;
                    if (var14_10 == this.Z) {
                        this.ad.a(new Object[0]);
                    }
                
                    var9_5.add((LivingEntity)var14_10);
                }
                if (var2_2 > 0L) continue;
            }
            
            v5 = var10_6;
            if (var8_7 != false) return v5;
        
            {
                if (v5 == null) break block63;
                return var10_6;
            }
        }
        v5 = var9_5.stream().min(this.aa).orElse(null);
        return v5;
    }

    private ClientComponent11 a(Object[] objectArray) {
        return new ClientComponent11((Entity)AimAssist.l.player);
    }

    static {
        bb = 3000443056228L;
        fb = new HashMap(13);
        x = new AimAssist();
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

