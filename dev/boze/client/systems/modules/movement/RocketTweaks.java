/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.common.ClientboundPingPacket
 *  net.minecraft.network.protocol.game.ClientboundEntityEventPacket
 *  net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.FireworkRocketEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.entity.EntityTypeTest
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.enums.SmartAlwaysMode2;
import dev.boze.client.gui.components.ClientComponent108;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent97;
import dev.boze.client.gui.components.ClientComponent98;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.mixin.FireworkRocketEntityAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.ElytraMace;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.EntityHelper10;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.VectorHelper7;
import dev.boze.client.utils.data.ClientData45;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class RocketTweaks
extends Module {
    public static RocketTweaks x;
    private final ToggleOption y;
    private final SliderOption z;
    private final ModeOption A;
    private final ValueSetting2 B;
    private final ToggleOption C;
    private final ModeOption D;
    private final ToggleOption E;
    private final SliderOption F;
    private final ValueSetting2 G;
    private final ValueSetting9 H;
    private final ModeOption I;
    private final ToggleOption J;
    private final SliderOption K;
    private final ValueSetting2 L;
    private final ValueSetting2 M;
    private final LinkedList N;
    private final LinkedList O;
    private final LongState16 P;
    private final LongState16 Q;
    private final LongState16 R;
    private Vec3 S;
    private final ClientComponent97 T;
    private final ClientComponent108 U;
    private boolean V;
    private static final long W;
    private static final Map Z;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = W ^ l;
            callSite = ZkmStringPool.a("r", (long)2944470002828527404L, (long)l);
            
            bl = this.L.a(new Object[0]).intValue();
            if (callSite == null) break block7;
        
            {
                if (bl <= false) return false;
            }
            bl = this.y.a();
        }
        
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    
    }

    private RocketTweaks() {
        long l;
        long l2 = l = W ^ 0x7732E736F56DL;
        long l3 = l2 ^ 0x1452CA58400EL;
        long l4 = l2 ^ 0x6BF2DAF14CC0L;
        long l5 = l2 ^ 0x496A7406E0CL;
        long l6 = l2 ^ 0x56A88341FC78L;
        int n = (int)(l6 >>> 32);
        int n2 = (int)(l6 << 32 >>> 48);
        int n3 = (int)(l6 << 48 >>> 48);
        long l7 = l2 ^ 0x7462AA492033L;
        long l8 = l2 ^ 0x47E243C3EB60L;
        long l9 = l2 ^ 0x74E8FEA3D48CL;
        long l10 = l2 ^ 0x4015917717D6L;
        long l11 = l2 ^ 0x3627887AFB23L;
        long l12 = l2 ^ 0x1D155084FA2EL;
        int n4 = (int)(l12 >>> 32);
        int n5 = (int)(l12 << 32 >>> 48);
        int n6 = (int)(l12 << 48 >>> 48);
        super("RocketTweaks", "Tweaks for firework rockets", HudGraphMode.Movement, l11);
        this.y = new ToggleOption("GrimBoost", false, "Ride Grim's firework window while flying normally\nGoes where you look, faster than the rocket alone\nKeeps a rocket live the way ElytraFly GrimRocket does\nPauses while ElytraFly or ElytraMace is on, or another module rotates\n");
        this.z = new SliderOption("GrimSpeed", 6.0, 0.5, 10.0, 0.1, "Hard speed cap in blocks per tick\nkm/h = this x 72\n", l9, this.y);
        this.A = new ModeOption("Swap", SilentAltMode.Silent, "Mode for swapping to fireworks\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to firework and back\n - Alt: Alternative silent swap, searches entire inventory\n", l5, (OptionBase)this.y);
        this.B = new ValueSetting2(n4, (short)n5, "Overlap", 1, (char)n6, 0, 8, 1, "Ticks before the current firework expires to fire the next one\nKeeps a firework always live so Grim always sees one\nLower uses fewer rockets; 0 fires on death (may set you back in the gap)\n", this.y);
        this.C = new ToggleOption("MultiTask", false, l7, "Allow rocket swaps while eating, drinking, or using another item", (OptionBase)this.y);
        this.D = new ModeOption("Auto", SmartAlwaysMode2.Off, "Automatically fire fireworks", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = W ^ 0xE80316F21CEL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1719609647997483054L, (long)l);
                    
                    bl = this.y.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.E = new ToggleOption("OnTakeoff", false, "Fire on takeoff", l10, () -> {
            boolean bl;
            long l = W ^ 0x712079F7F806L;
            
            bl = this.D.a() == SmartAlwaysMode2.Smart;
        
            return bl;
        }, this.D);
        this.F = new SliderOption("BelowSpeed", 0.0, 0.0, 3.5, 0.1, "Fire below this speed (blocks/tick)\nSet to 0 to disable\n", () -> {
            boolean bl;
            long l = W ^ 0x42D2EC37CA27L;
            
            bl = this.D.a() == SmartAlwaysMode2.Smart;
        
            return bl;
        }, this.D, l8);
        this.G = new ValueSetting2("BelowPitch", -90, -90, 0, 1, "Fire below this pitch\nRemember, negative pitch = up\nSet to -90 to disable\n", () -> {
            boolean bl;
            long l = W ^ 0xBA51D92D011L;
            
            bl = this.D.a() == SmartAlwaysMode2.Smart;
        
            return bl;
        }, this.D, l4);
        this.H = new ValueSetting9("MinDelay", 1.0f, 1.0f, 60.0f, n, 0.5f, "Minimum delay between firing fireworks (in seconds)", (short)n2, this.D, n3);
        this.I = new ModeOption("Swap", SilentAltMode2.Silent, "Mode for swapping to fireworks\n - Off: Don't swap, won't firework when not holding fireworks\nHot-bar only modes:\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to tool and back\nWhole inventory modes (you don't need to keep the firework in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n", l5, (OptionBase)this.D);
        this.J = new ToggleOption("AutoDisable", false, l7, "Automatically disables after using one firework\nAlso disables if no fireworks are found in inventory\nAlso disables if player is not gliding\n", (OptionBase)this.D);
        this.K = new SliderOption("ExtraBoost", 0.0, 0.0, 10.0, 0.1, "Additional boost when using firework rockets", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = W ^ 0x42614F183F34L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-659508224156657368L, (long)l);
                    
                    bl = this.y.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.L = new ValueSetting2("ExtendDuration", 0, 0, 60, 1, "Extend rocket duration by this amount", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = W ^ 0x57F6C6B559DEL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8056129031896236094L, (long)l);
                    
                    bl = this.y.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.M = new ValueSetting2(n4, (short)n5, "ChunkLimit", 8, (char)n6, 1, 15, 1, "The max amount of chunks away from the starting chunk to extend for\nThis must not be greater than the server's view distance\n", this.L);
        this.N = new LinkedList();
        this.O = new LinkedList();
        this.P = new LongState16();
        this.Q = new LongState16();
        this.R = new LongState16();
        this.S = null;
        this.T = new ClientComponent97(string -> {}, l3);
        this.U = new ClientComponent108();
        this.V = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        RocketTweaks rocketTweaks;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                l = l2 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4996767255512689321L, (long)l2);
                
                rocketTweaks = this;
                if (callSite == null) break block5;
            
                if (rocketTweaks.S == null) break block6;
                return "Extending";
            }
            rocketTweaks = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x4A29D8B59B53L;
        this.R.a(new Object[0]);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.T.a(objectArray2);
        this.V = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void l() {
        long l;
        long l2;
        block5: {
            long l3 = l2 = W ^ 0x42531887CE02L;
            l = l3 ^ 0x1DF6FE729C87L;
            long l4 = l3 ^ 0x28CC25FECD98L;
            CallSite callSite = ZkmStringPool.a("r", (long)571663522861049886L, (long)l2);
            
            if (callSite == null) return;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (ClientComponent80.a(objectArray)) break block5;
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)351315986648245757L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        RocketTweaks rocketTweaks;
        long l;
        long l2;
        block16: {
            Enum enum_;
            CallSite callSite;
            block14: {
                block15: {
                    l2 = W ^ 0x12343FD05616L;
                    l = l2 ^ 0x2250E009EB74L;
                    callSite = ZkmStringPool.a("r", (long)-6919036909650317302L, (long)l2);
                    
                    enum_ = clientComponent8.b;
                    if (callSite == null) break block14;
                
                    {
                        if (enum_ != SequentialVanillaMode.Vanilla) break block15;
                        return;
                    }
                }
                
                enum_ = this.D.a();
            
            }
            
            if (enum_ == SmartAlwaysMode2.Off) return;
            rocketTweaks = this;
        
            
            if (callSite == null) break block16;
        
            {
                if (rocketTweaks.y.a() != false) return;
            }
            rocketTweaks = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)rocketTweaks, (Object)objectArray, (long)-7175212836619215247L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block103: {
            block104: {
                block99: {
                    block102: {
                        block101: {
                            block105: {
                                block100: {
                                    block97: {
                                        var2_2 = (Long)var1_1[0];
                                        v0 = var2_2 = RocketTweaks.W ^ var2_2;
                                        var4_3 = v0 ^ 45499040578567L;
                                        var6_4 = v0 ^ 112634473152350L;
                                        var8_5 = v0 ^ 103278955092677L;
                                        var10_6 = v0 ^ 52451420334855L;
                                        var12_7 = v0 ^ 109050509736081L;
                                        var14_8 = v0 ^ 46306518668892L;
                                        var16_9 = ZkmStringPool.a("r", (long)-4968402688924986116L, (long)var2_2);
                                        
                                        v1 = new Object[2];
                                        v1[1] = (double)(this.H.a(new Object[0]).floatValue() * 1000.0f);
                                        v1[0] = var10_6;
                                        if (!this.Q.a(v1)) {
                                            return;
                                        }
                                    
                                        
                                        v3 = RocketTweaks.l.player.isFallFlying();
                                    
                                        
                                        if (v3) break block97;
                                    
                                        {
                                            this.R.a(new Object[0]);
                                            if (this.J.a() == false) return;
                                        }
                                        v8 = new Object[1];
                                        v8[0] = var4_3;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-5136624278784005363L, (long)var2_2);
                                        return;
                                    }
                                    for (Entity var18_13 : RocketTweaks.l.level.entitiesForRendering()) {
                                        block98: {
                                            
                                            v9 = var18_13;
                                        
                                            {
                                                v12 = v9 instanceof FireworkRocketEntity;
                                            }
                                            if (!v12) continue;
                                            
                                            v13 = ((FireworkRocketEntityAccessor)var18_13).getAttachedToEntity();
                                        
                                            {
                                                if (v13 == null) break block98;
                                                if (((FireworkRocketEntityAccessor)var18_13).getAttachedToEntity() == RocketTweaks.l.player) return;
                                            }
                                        }
                                        
                                        if (!(var18_13.distanceTo((Entity)RocketTweaks.l.player) < 3.0f)) continue;
                                        return;
                                    
                                    }
                                    
                                    v18 = this;
                                
                                    {
                                        if (v18.D.a() != SmartAlwaysMode2.Smart) break block99;
                                    }
                                    
                                    v21 = this.E.a();
                                
                                    {
                                        if (!v21) break block100;
                                    }
                                    v24 = new Object[2];
                                    v24[1] = 1000.0;
                                    v24[0] = var10_6;
                                    
                                    if (this.R.a(v24)) break block100;
                                
                                    v26 = true;
                                    break block105;
                                }
                                v26 = false;
                            }
                            var17_11 = v26;
                            
                            v27 = var17_11;
                        
                            {
                                if (v27) break block101;
                                cfr_temp_0 = this.F.a(new Object[0]) - 0.0;
                                ** if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) <= 0) goto lbl135
                            }
lbl-1000:
                            // 1 sources

                            {
                                cfr_temp_1 = RocketTweaks.l.player.getDeltaMovement().length() - this.F.a(new Object[0]);
                                if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1)) < 0) {
                                    var17_11 = true;
                                }
                            }
                        }
                        
                        
                        if (var17_11) break block102;
                    
                    
                        {
                            if (this.G.a(new Object[0]) <= -90) break block102;
                        }
                        cfr_temp_2 = RocketTweaks.l.player.getXRot() - (float)this.G.a(new Object[0]).intValue();
                        if ((cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1)) < 0) {
                            var17_11 = true;
                        }
                    }
                    if (!var17_11) {
                        return;
                    }
                }
                
                v38 = RocketTweaks.l.player.getOffhandItem().getItem();
                v39 = Items.FIREWORK_ROCKET;
            
                {
                    if (v38 != v39) ** GOTO lbl-1000
                }
                RocketTweaks.l.gameMode.useItem((Player)RocketTweaks.l.player, InteractionHand.OFF_HAND);
                this.Q.a(new Object[0]);
                break block103;
lbl-1000:
                // 1 sources

                {
                    v44 = RocketTweaks.l.player.getMainHandItem().getItem();
                }
                if (v44 != Items.FIREWORK_ROCKET) ** GOTO lbl-1000
                
                RocketTweaks.l.gameMode.useItem((Player)RocketTweaks.l.player, InteractionHand.MAIN_HAND);
                this.Q.a(new Object[0]);
            
lbl-1000:
                // 1 sources

                {
                    if (this.I.a() == SilentAltMode2.Off) break block103;
                }
                v47 = new Object[3];
                v47[2] = (SilentAltMode2)this.I.a();
                v47[1] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$handleAutoFirework$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                v47[0] = var12_7;
                var17_12 = ClientComponent118.a(v47);
                
                v48 = var17_12;
            
                {
                    if (v48 != -1) break block104;
                    return;
                }
            }
            
            v51 = new Object[5];
            v51[4] = var8_5;
            v51[3] = var17_12;
            v51[2] = (SilentAltMode2)this.I.a();
            v51[1] = 600;
            v51[0] = this;
            v52 = PacketComponent2.e(v51);
        
            if (!v52) {
                return;
            }
            v54 = new Object[2];
            v54[1] = var6_4;
            v54[0] = InteractionHand.MAIN_HAND;
            ClientComponent140.a(v54);
            RocketTweaks.l.player.swing(InteractionHand.MAIN_HAND);
            this.Q.a(new Object[0]);
            v55 = new Object[2];
            v55[1] = var14_8;
            v55[0] = this;
            PacketComponent2.i(v55);
        }
        
        v56 = this.J.a();
    
        if (v56 == false) return;
        v58 = new Object[1];
        v58[0] = var4_3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v58, (long)-5136624278784005363L, (long)var2_2);
    }

    /*
     * Exception decompiling
     */
    @EventHandler(priority=1000)
    public void a(ModuleState20 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [20[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        long l;
        block20: {
            Object object;
            int n;
            long l2;
            block22: {
                CallSite callSite;
                long l3;
                block21: {
                    boolean bl;
                    block19: {
                        long l4 = l3 = W ^ 0x4B3F5A23AA3AL;
                        long l5 = l4 ^ 0x21A0675AA9A0L;
                        long l6 = l4 ^ 0x26E089421EC0L;
                        l2 = l6 >>> 32;
                        n = (int)(l6 << 32 >>> 32);
                        l = l4 ^ 0x64CD119013DL;
                        callSite = ZkmStringPool.a("r", (long)7194216308635470886L, (long)l3);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l5;
                        bl = ClientComponent80.a(objectArray);
                        if (callSite == null) break block19;
                        if (!bl) {
                            return;
                        }
                    
                        
                        bl = this.y.a();
                    
                    }
                    
                    if (!bl) break block20;
                
                    {
                        object = RocketTweaks.l.player.isFallFlying();
                        if (callSite == null) break block21;
                        if (!object) break block20;
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)7144847319307406010L, (long)l3);
                }
                
                if (callSite == null) break block22;
            
                {
                    if (object) break block20;
                }
                object = ZkmStringPool.a("\u00fd", (Object)ElytraMace.x, (Object)new Object[0], (long)7144847319307406010L, (long)l3);
            }
            if (!object) {
                Object[] objectArray = new Object[2];
                objectArray[1] = n;
                objectArray[0] = l2;
                this.T.b(objectArray);
                return;
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.T.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState17 moduleState17) {
        Vec3 vec3;
        Vec3 vec32;
        Vec3 vec33;
        long l;
        block69: {
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            CallSite callSite;
            int n;
            int n2;
            int n3;
            long l2;
            block68: {
                Object object;
                block67: {
                    long l3;
                    block66: {
                        block65: {
                            long l4;
                            block64: {
                                long l5;
                                block63: {
                                    block62: {
                                        block61: {
                                            block60: {
                                                block59: {
                                                    block58: {
                                                        long l6 = l = W ^ 0xA9B2F3DD7CDL;
                                                        l3 = l6 ^ 0x574200617A26L;
                                                        long l7 = l6 ^ 0x60041244D457L;
                                                        l2 = l6 ^ 0x3448ED6604C3L;
                                                        l4 = l6 ^ 0x75712811A69FL;
                                                        l5 = l6 ^ 0x239981554E2AL;
                                                        long l8 = l6 ^ 0x5C171AE77B10L;
                                                        n3 = (int)(l8 >>> 32);
                                                        n2 = (int)(l8 << 32 >>> 48);
                                                        n = (int)(l8 << 48 >>> 48);
                                                        callSite = ZkmStringPool.a("r", (long)2171223451800728017L, (long)l);
                                                        
                                                        Object[] objectArray = new Object[1];
                                                        objectArray[0] = l7;
                                                        object = ClientComponent80.a(objectArray);
                                                        if (callSite == null) break block58;
                                                    
                                                        {
                                                            if (!object) return;
                                                        }
                                                        object = this.y.a();
                                                    }
                                                    
                                                    if (callSite == null) break block59;
                                                
                                                    {
                                                        if (!object) return;
                                                    }
                                                    object = RocketTweaks.l.player.isFallFlying();
                                                }
                                                
                                                if (callSite == null) break block60;
                                                if (!object) {
                                                    return;
                                                }
                                            
                                                object = ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)2220513675727746893L, (long)l);
                                            }
                                            
                                            if (callSite == null) break block61;
                                        
                                            {
                                                if (object) return;
                                            }
                                            object = ZkmStringPool.a("\u00fd", (Object)ElytraMace.x, (Object)new Object[0], (long)2220513675727746893L, (long)l);
                                        }
                                        
                                        if (callSite == null) break block62;
                                        if (object) {
                                            return;
                                        }
                                    
                                        object = moduleState17.f;
                                    }
                                    
                                    if (callSite == null) break block63;
                                
                                    {
                                        if (object) return;
                                    }
                                    object = moduleState17.a(new Object[0]);
                                }
                                
                                if (callSite == null) break block64;
                                if (object) {
                                    return;
                                }
                            
                                Object[] objectArray = new Object[2];
                                objectArray[1] = (double)Math.max(500, AntiCheat.x.G.a(new Object[0]) * 50 + 100);
                                objectArray[0] = l5;
                                object = Options.M.a(objectArray);
                            }
                            
                            if (callSite == null) break block65;
                            if (!object) {
                                return;
                            }
                        
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l4;
                            object = this.T.b(objectArray);
                        }
                        
                        if (callSite == null) break block66;
                    
                        {
                            if (!object) return;
                        }
                        object = ClientComponent98.a(new Object[0]);
                    }
                    
                    if (callSite == null) break block67;
                    if (!object) {
                        return;
                    }
                
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    object = this.T.c(objectArray);
                }
                if (!object) {
                    return;
                }
                f5 = RocketTweaks.l.player.getYRot();
                f4 = RocketTweaks.l.player.getXRot();
                
                float f6 = f5 - ClientComponent98.a(new Object[0]);
                f3 = f6 == 0.0f ? 0 : (f6 > 0.0f ? 1 : -1);
                if (callSite == null) break block68;
            
                {
                    f3 = f3 != false || f4 != ClientComponent98.b(new Object[0]) ? 1.0f : 0.0f;
                }
            }
            float f7 = f3;
            
            f2 = f7 != false ? ClientComponent98.a(new Object[0]) : ClientComponent98.c(new Object[0]);
        
            float f8 = f2;
            
            f = f7 != false ? ClientComponent98.b(new Object[0]) : ClientComponent98.d(new Object[0]);
        
            float f9 = f;
            Object[] objectArray = new Object[6];
            objectArray[5] = 0.005;
            objectArray[4] = Float.valueOf(f8);
            objectArray[3] = Float.valueOf(f9);
            objectArray[2] = Float.valueOf(f5);
            objectArray[1] = l2;
            objectArray[0] = Float.valueOf(f4);
            ClientData45 clientData45 = this.T.a(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = Float.valueOf(f5);
            objectArray2[0] = Float.valueOf(f4);
            vec33 = VectorHelper7.a(objectArray2);
            Object[] objectArray3 = new Object[7];
            objectArray3[6] = (double)this.z.a(new Object[0]);
            objectArray3[5] = (int)((char)n);
            objectArray3[4] = 0.0;
            objectArray3[3] = n2;
            objectArray3[2] = vec33;
            objectArray3[1] = clientData45;
            objectArray3[0] = n3;
            vec32 = EntityHelper10.c(objectArray3);
            
            vec3 = vec32;
            if (callSite == null) break block69;
            if (vec3 == null) return;
        
            vec3 = vec32;
        }
        
        if (vec3.dot(vec33) <= RocketTweaks.l.player.getDeltaMovement().dot(vec33)) {
            return;
        }
    
        Object[] objectArray = new Object[2];
        objectArray[1] = vec32;
        objectArray[0] = moduleState17;
        this.T.d(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper2 playerHelper2) {
        int n;
        block25: {
            CallSite callSite;
            long l;
            block24: {
                block23: {
                    block22: {
                        l = W ^ 0x6A3E6C3AEF26L;
                        long l2 = l ^ 0xA15143ECBCL;
                        callSite = ZkmStringPool.a("r", (long)2795289083718617402L, (long)l);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        n = ClientComponent80.a(objectArray);
                        if (callSite == null) break block22;
                        if (n == 0) {
                            return;
                        }
                    
                        n = RocketTweaks.l.player.isFallFlying();
                    }
                    
                    if (callSite == null) break block23;
                
                    {
                        if (n == 0) return;
                    }
                    double d = this.K.a(new Object[0]) - 0.0;
                    n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                }
                
                if (callSite == null) break block24;
            
                {
                    if (n <= 0) return;
                }
                n = this.y.a().booleanValue() ? 1 : 0;
            }
            
            if (callSite == null) break block25;
        
            {
                if (n != 0) return;
                n = RocketTweaks.l.level.getEntities((EntityTypeTest)EntityTypes.FIREWORK_ROCKET, RocketTweaks.l.player.getBoundingBox().inflate(30.0), fireworkRocketEntity -> {
                    boolean bl;
                    long l = W ^ 0x43E02AA09F4BL;
                    
                    bl = ((FireworkRocketEntityAccessor)fireworkRocketEntity).getAttachedToEntity() == RocketTweaks.l.player;
                
                    return bl;
                }).isEmpty() ? 1 : 0;
            }
        }
        if (n != 0) {
            return;
        }
        Vec3 vec3 = RocketTweaks.l.player.getLookAngle();
        Vec3 vec32 = RocketTweaks.l.player.getDeltaMovement();
        RocketTweaks.l.player.push((vec3.x * 0.1 + (vec3.x * 1.5 - vec32.x) * 0.5) * this.K.a(new Object[0]), (vec3.y * 0.1 + (vec3.y * 1.5 - vec32.y) * 0.5) * this.K.a(new Object[0]), (vec3.z * 0.1 + (vec3.z * 1.5 - vec32.z) * 0.5) * this.K.a(new Object[0]));
    }

    private void b(Object[] objectArray) {
        block13: {
            ClientboundEntityEventPacket clientboundEntityEventPacket;
            CallSite callSite;
            Iterator iterator;
            long l;
            block11: {
                Iterator iterator2;
                block12: {
                    l = (Long)objectArray[0];
                    l = W ^ l;
                    iterator = this.N.iterator();
                    callSite = ZkmStringPool.a("r", (long)6119230625584724763L, (long)l);
                    while (iterator.hasNext()) {
                        iterator2 = iterator;
                        if (l < 0L) break block11;
                        clientboundEntityEventPacket = (ClientboundEntityEventPacket)iterator2.next();
                        
                        RocketTweaks.l.getConnection().handleEntityEvent(clientboundEntityEventPacket);
                        if (callSite != null) {
                            continue;
                        }
                        break block12;
                    
                    }
                    this.N.clear();
                }
                iterator2 = iterator = this.O.iterator();
            }
            block5: while (iterator.hasNext()) {
                clientboundEntityEventPacket = (ClientboundRemoveEntitiesPacket)iterator.next();
                
                RocketTweaks.l.getConnection().handleRemoveEntities((ClientboundRemoveEntitiesPacket)clientboundEntityEventPacket);
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 == null) break block13;
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block5;
                } while (l <= 0L);
                break;
            
            }
            this.O.clear();
            this.S = null;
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
    public void a(ClientComponent5 var1_1) {
        block41: {
            block42: {
                block43: {
                    block40: {
                        block38: {
                            block39: {
                                v0 = var2_2 = RocketTweaks.W ^ 93147476610585L;
                                var4_3 = v0 ^ 12173828168860L;
                                var6_4 = v0 ^ 16607338061995L;
                                var8_5 = v0 ^ 138217284818942L;
                                var10_6 = ZkmStringPool.a("r", (long)-8649758927494780923L, (long)var2_2);
                                
                                if (var1_1.a(new Object[0]) == NCPGrimMode4.Grim) {
                                    return;
                                }
                            
                                
                                v2 = this;
                                if (var10_6 == null) break block38;
                            
                                {
                                    v7 = new Object[1];
                                    v7[0] = var6_4;
                                    if (ZkmStringPool.a("\u00fd", (Object)v2, (Object)v7, (long)-8923220545312483828L, (long)var2_2) != false) break block39;
                                    ** if (this.S == null) goto lbl37
                                }
lbl-1000:
                                // 1 sources

                                {
                                    v8 = new Object[1];
                                    v8[0] = var4_3;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-8864431089694595610L, (long)var2_2);
                                }
lbl37:
                                // 2 sources

                                return;
                            }
                            v2 = this;
                        }
                        
                        v9 = v2.S;
                        if (var10_6 == null) break block40;
                    
                        {
                            if (v9 == null) break block41;
                            v9 = this.S;
                        }
                    }
                    
                    if (v9.distanceToSqr(RocketTweaks.l.player.getX(), 0.0, RocketTweaks.l.player.getZ()) > Math.pow(this.M.a(new Object[0]) * 16, 2.0)) break block42;
                
                    {
                        v17 = RocketTweaks.l.player.isFallFlying();
                        if (var10_6 == null) break block43;
                        if (!v17) break block42;
                    }
                    v18 = new Object[2];
                    v18[1] = 55000.0;
                    v18[0] = var8_5;
                    v17 = this.P.a(v18);
                }
                if (!v17) break block41;
            }
            v19 = new Object[1];
            v19[0] = var4_3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-8864431089694595610L, (long)var2_2);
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
    public void a(ModuleState10 var1_1) {
        block61: {
            v0 = var2_2 = RocketTweaks.W ^ 71739801765522L;
            var4_3 = v0 ^ 47966263936264L;
            var6_4 = v0 ^ 29214860093472L;
            var8_5 = ZkmStringPool.a("r", (long)5728288033414783118L, (long)var2_2);
            
            v1 = new Object[1];
            v1[0] = var4_3;
            v2 = ClientComponent80.a(v1);
        
            {
                if (v2 == false) return;
            }
            v5 = new Object[1];
            v5[0] = var6_4;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)5521782271285747335L, (long)var2_2) == false) {
                return;
            }
            var10_6 = var1_1.c;
            
            v6 = var10_6;
        
            {
                if (!(v6 instanceof ClientboundEntityEventPacket)) break block61;
            }
            var9_7 = (ClientboundEntityEventPacket)var10_6;
            var11_8 = ZkmStringPool.a("\u00fd", (Object)var9_7, (Object)RocketTweaks.l.level, (long)5498140088773054538L, (long)var2_2);
            
            v9 = var11_8;
        
            {
                if (v9 instanceof FireworkRocketEntity == false) return;
            }
            var10_6 = (FireworkRocketEntity)var11_8;
            
            if (((FireworkRocketEntityAccessor)var10_6).getAttachedToEntity() != RocketTweaks.l.player) return;
        
            {
                if (RocketTweaks.l.player.isFallFlying() == false) return;
                ** if (this.S != null) goto lbl63
            }
lbl-1000:
            // 1 sources

            {
                this.S = new Vec3(RocketTweaks.l.player.getX(), 0.0, RocketTweaks.l.player.getZ());
                this.P.a(new Object[0]);
            }
lbl63:
            // 2 sources

            this.N.add(var9_7);
            var1_1.a(new Object[0]);
            return;
        }
        
        v16 = this;
    
        {
            if (v16.S == null) return;
        }
        
        v19 = new Object[1];
        v19[0] = var6_4;
        v20 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)5521782271285747335L, (long)var2_2);
    
        {
            if (v20 == false) return;
            v24 = var1_1.c instanceof ClientboundPingPacket;
        }
        
        if (v24) {
            var1_1.a(new Object[0]);
            return;
        }
    
        var11_9 = var1_1.c;
        
        v27 = var11_9;
    
        {
            if (v27 instanceof ClientboundRemoveEntitiesPacket == false) return;
        }
        var10_6 = (ClientboundRemoveEntitiesPacket)var11_9;
        var11_9 = ZkmStringPool.a("\u00fd", (Object)var10_6, (long)5501566746935334926L, (long)var2_2).iterator();
        while (var11_9.hasNext() != false) {
            var12_10 = (Integer)var11_9.next();
            var14_12 = RocketTweaks.l.level.getEntity(var12_10);
            
            v30 = var14_12;
        
            {
                if (!(v30 instanceof FireworkRocketEntity)) continue;
            }
            var13_11 = (FireworkRocketEntity)var14_12;
            
            
            if (((FireworkRocketEntityAccessor)var13_11).getAttachedToEntity() != RocketTweaks.l.player) continue;
        
            this.O.add(var10_6);
        
            var1_1.a(new Object[0]);
        }
    }

    private static /* synthetic */ boolean lambda$handleAutoFirework$0(ItemStack itemStack) {
        boolean bl;
        long l = W ^ 0x1EEF2B367A6FL;
        
        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
    
        return bl;
    }

    static {
        W = 60276610682754L;
        Z = new HashMap(13);
        x = new RocketTweaks();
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

