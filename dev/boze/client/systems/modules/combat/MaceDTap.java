/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$StatusOnly
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.MaceItem
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AutoManualMode;
import dev.boze.client.enums.AwaitMode;
import dev.boze.client.enums.BlocksDamageMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.mixin.PlayerMoveC2SPacketAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.MaceItem;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class MaceDTap
extends Module {
    public static final MaceDTap x;
    private final ValueSetting2 y;
    private final ValueSetting2 z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ModeOption C;
    private final ModeOption D;
    private final ModeOption E;
    private final ValueSetting4 F;
    private final SliderOption G;
    private final ValueSetting2 H;
    private final ModeOption I;
    private final SliderOption J;
    private final SliderOption K;
    private final ValueSetting4 L;
    private final SliderOption M;
    private final SliderOption N;
    private final ValueSetting2 O;
    private final SliderOption P;
    private final SliderOption Q;
    private final SliderOption R;
    private final SliderOption S;
    private final SliderOption T;
    private final SliderOption U;
    private final SliderOption V;
    private final SliderOption W;
    private final SliderOption X;
    private final SliderOption Y;
    private boolean Z;
    private boolean aa;
    private boolean ab;
    private double ac;
    private static final long bb;
    private static final Map fb;

    private MaceDTap() {
        long l;
        long l2 = l = bb ^ 0x56AD688928EDL;
        long l3 = l2 ^ 0x34732D9A9DD7L;
        long l4 = l2 ^ 0x7707C91918BBL;
        long l5 = l2 ^ 0x440D74792757L;
        long l6 = l2 ^ 0x6C202A008F8L;
        long l7 = l2 ^ 0x2DF0DA5E09F5L;
        int n = (int)(l7 >>> 32);
        int n2 = (int)(l7 << 32 >>> 48);
        int n3 = (int)(l7 << 48 >>> 48);
        super("MaceDTap", "Spoof fall distance to boost mace damage on attacks", HudGraphMode.Combat, l6);
        this.y = new ValueSetting2("HitAmount", 1, 0, 10, 1, "How many extra hits to send per attack\nHigh values are not recommended\n");
        this.z = new ValueSetting2("NoGroundPackets", 4, 1, 10, 1, "How many not-on-ground packets to send before each position spoof");
        this.A = new ToggleOption("PaperClip", false, "Use PaperClip-style padding for position packets\nEnable on Paper servers that limit movement to 10 blocks per tick\n");
        this.B = new ToggleOption("DisableWhenBlocked", true, "Don't send extra attacks if target is blocking or invulnerable");
        this.C = new ModeOption("Swap", SilentAltMode.Silent, "Swap mode\n - Normal: Regular hotbar swap\n - Silent: Silent swap via packet\n - Alt: Alt swap via inventory click\n");
        this.D = new ModeOption("AntiPop", AwaitMode.Off, "Prevent totem pop after dtap by spoofing ground\n - Off: No protection\n - Await: Spoof ground until you jump manually\n - Auto: Automatically jump after dtap then stop\nAntiHunger -> Ground can be used as an alternative\n");
        this.E = new ModeOption("HeightMode", AutoManualMode.Auto, "How hit heights are determined\n - Auto: First hit + auto strictly-increasing follow-ups (recommended)\n - Manual: Configure each hit height by hand\nEach hit must deal strictly more damage than the previous one to\nbeat the target's 500ms damage tick. Only the damage difference (delta)\nof a follow-up hit is applied, which is what kills through a totem pop.\n");
        this.F = new ValueSetting4("AutoHits", "Automatic strictly-increasing hits", () -> {
            boolean bl;
            long l = bb ^ 0x752981C5D827L;
            
            bl = this.E.a() == AutoManualMode.Auto;
        
            return bl;
        });
        this.G = new SliderOption("BaseHeight", 23.0, 1.0, 1000.0, 1.0, "Fall height for the first hit (pops the totem)\nHeights above 22 only work on Paper/Spigot\n", l5, this.F);
        this.H = new ValueSetting2(n, (short)n2, "Hits", 2, (char)n3, 1, 12, 1, "How many strictly-increasing hits to send in the burst", this.F);
        this.I = new ModeOption("StepMode", BlocksDamageMode.Blocks, "Unit for the increase applied to each follow-up hit\n - Blocks: Add a fixed fall height per hit\n - Damage: Add a fixed amount of smash damage per hit (curve-aware)\nAbove 8 blocks of fall, +1 block equals +1 smash damage, so the two\nmodes match there. Damage mode also stays correct for low base heights.\n", l3, (OptionBase)this.F);
        this.J = new SliderOption("HeightStep", 17.0, 1.0, 500.0, 1.0, "Fall height (blocks) added per follow-up hit", () -> {
            Enum enum_;
            long l;
            block7: {
                l = bb ^ 0x43140089407CL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6572469413419970919L, (long)l);
                
                enum_ = this.E.a();
                if (callSite != null) break block7;
            
                {
                    if (enum_ != AutoManualMode.Auto) return false;
                }
                enum_ = this.I.a();
            }
            
            if (enum_ != BlocksDamageMode.Blocks) return false;
            return true;
        
        }, this.F, l4);
        this.K = new SliderOption("DamageStep", 17.0, 1.0, 500.0, 1.0, "Smash damage added per follow-up hit (the lethal delta after a totem pop)", () -> {
            Enum enum_;
            long l;
            block7: {
                l = bb ^ 0x7E82CA454365L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6354341086437601920L, (long)l);
                
                enum_ = this.E.a();
                if (callSite != null) break block7;
            
                {
                    if (enum_ != AutoManualMode.Auto) return false;
                }
                enum_ = this.I.a();
            }
            
            if (enum_ != BlocksDamageMode.Damage) return false;
            return true;
        
        }, this.F, l4);
        this.L = new ValueSetting4("ManualHits", "Configure hit heights by hand", () -> {
            boolean bl;
            long l = bb ^ 0x41378050FB00L;
            
            bl = this.E.a() == AutoManualMode.Manual;
        
            return bl;
        });
        this.M = new SliderOption("Hit1", 23.0, 1.0, 1000.0, 1.0, "Height of hit 1", l5, this.L);
        this.N = new SliderOption("Hit2", 40.0, 1.0, 1000.0, 1.0, "Height of hit 2", l5, this.L);
        this.O = new ValueSetting2(n, (short)n2, "ExtraHits", 0, (char)n3, 0, 10, 1, "Number of extra configurable hit heights", this.L);
        this.P = new SliderOption("Hit3", 75.0, 1.0, 1000.0, 1.0, "Height of hit 3", () -> {
            boolean bl;
            long l = bb ^ 0x5EE78F5428CDL;
            CallSite callSite = ZkmStringPool.a("r", (long)-3712945112479242712L, (long)l);
            
            bl = this.O.a(new Object[0]).intValue();
            if (callSite != null) return bl;
        
            if (bl < true) return false;
            return true;
        }, this.L, l4);
        this.Q = new SliderOption("Hit4", 90.0, 1.0, 1000.0, 1.0, "Height of hit 4", () -> {
            int n;
            long l = bb ^ 0x12429019AB0DL;
            CallSite callSite = ZkmStringPool.a("r", (long)5744540003513099752L, (long)l);
            
            n = this.O.a(new Object[0]);
            if (callSite != null) return n != 0;
        
            if (n < 2) return 0 != 0;
            return 1 != 0;
        }, this.L, l4);
        this.R = new SliderOption("Hit5", 105.0, 1.0, 1000.0, 1.0, "Height of hit 5", () -> {
            int n;
            long l = bb ^ 0x1629C68CBE59L;
            CallSite callSite = ZkmStringPool.a("r", (long)6551806007561842876L, (long)l);
            
            n = this.O.a(new Object[0]);
            if (callSite != null) return n != 0;
        
            if (n < 3) return 0 != 0;
            return 1 != 0;
        }, this.L, l4);
        this.S = new SliderOption("Hit6", 120.0, 1.0, 1000.0, 1.0, "Height of hit 6", () -> {
            int n;
            long l = bb ^ 0x5CA57FED7918L;
            CallSite callSite = ZkmStringPool.a("r", (long)-7084731393982351363L, (long)l);
            
            n = this.O.a(new Object[0]);
            if (callSite != null) return n != 0;
        
            if (n < 4) return 0 != 0;
            return 1 != 0;
        }, this.L, l4);
        this.T = new SliderOption("Hit7", 135.0, 1.0, 1000.0, 1.0, "Height of hit 7", () -> {
            int n;
            long l = bb ^ 0x269F622094A7L;
            CallSite callSite = ZkmStringPool.a("r", (long)8075658297959668290L, (long)l);
            
            n = this.O.a(new Object[0]);
            if (callSite != null) return n != 0;
        
            if (n < 5) return 0 != 0;
            return 1 != 0;
        }, this.L, l4);
        this.U = new SliderOption("Hit8", 150.0, 1.0, 1000.0, 1.0, "Height of hit 8", () -> {
            int n;
            long l = bb ^ 0xFBBA49FFAF6L;
            CallSite callSite = ZkmStringPool.a("r", (long)2180772787250869267L, (long)l);
            
            n = this.O.a(new Object[0]);
            if (callSite != null) return n != 0;
        
            if (n < 6) return 0 != 0;
            return 1 != 0;
        }, this.L, l4);
        this.V = new SliderOption("Hit9", 165.0, 1.0, 1000.0, 1.0, "Height of hit 9", () -> {
            int n;
            long l = bb ^ 0x14642597BE0FL;
            CallSite callSite = ZkmStringPool.a("r", (long)6537734158727606506L, (long)l);
            
            n = this.O.a(new Object[0]);
            if (callSite != null) return n != 0;
        
            if (n < 7) return 0 != 0;
            return 1 != 0;
        }, this.L, l4);
        this.W = new SliderOption("Hit10", 180.0, 1.0, 1000.0, 1.0, "Height of hit 10", () -> {
            int n;
            long l = bb ^ 0x5FAE5D920D71L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1601881383991458924L, (long)l);
            
            n = this.O.a(new Object[0]);
            if (callSite != null) return n != 0;
        
            if (n < 8) return 0 != 0;
            return 1 != 0;
        }, this.L, l4);
        this.X = new SliderOption("Hit11", 195.0, 1.0, 1000.0, 1.0, "Height of hit 11", () -> {
            int n;
            long l = bb ^ 0xC0660196A9BL;
            CallSite callSite = ZkmStringPool.a("r", (long)-8201429895919983490L, (long)l);
            
            n = this.O.a(new Object[0]);
            if (callSite != null) return n != 0;
        
            if (n < 9) return 0 != 0;
            return 1 != 0;
        }, this.L, l4);
        this.Y = new SliderOption("Hit12", 210.0, 1.0, 1000.0, 1.0, "Height of hit 12", () -> {
            int n;
            long l = bb ^ 0xB30E573C766L;
            CallSite callSite = ZkmStringPool.a("r", (long)2581598055686015363L, (long)l);
            
            n = this.O.a(new Object[0]);
            if (callSite != null) return n != 0;
        
            if (n < 10) return 0 != 0;
            return 1 != 0;
        }, this.L, l4);
        this.Z = false;
        this.aa = false;
        this.ab = false;
        this.ac = Double.NaN;
    }

    @Override
    public void l() {
        this.aa = false;
        this.ab = false;
        this.ac = Double.NaN;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 var1_1) {
        block80: {
            block79: {
                block76: {
                    v0 = var2_2 = MaceDTap.bb ^ 50172498509327L;
                    var4_3 = v0 ^ 91546504076236L;
                    var6_4 = v0 ^ 94852371928014L;
                    var8_5 = v0 ^ 50997967508113L;
                    var10_6 = v0 ^ 22144562258438L;
                    var12_7 = v0 ^ 36234080987776L;
                    var14_8 = v0 ^ 18076529636584L;
                    var16_9 = ZkmStringPool.a("r", (long)-7297367063465447190L, (long)var2_2);
                    
                    if (this.Z) {
                        return;
                    }
                
                    v2 = new Object[1];
                    v2[0] = var6_4;
                    
                    if (!ClientComponent80.a(v2)) {
                        return;
                    }
                
                    if (this.aa) {
                        block78: {
                            block77: {
                                var18_10 = var1_1.c;
                                
                                if (!(var18_10 instanceof ServerboundMovePlayerPacket)) break block76;
                            
                                var17_12 = (ServerboundMovePlayerPacket)var18_10;
                                
                                v5 = ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-7397331013474150089L, (long)var2_2);
                            
                                {
                                    if (v5 == false) break block77;
                                }
                                ((PlayerMoveC2SPacketAccessor)var17_12).setOnGround(false);
                            }
                            
                            if (ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-7347815812737772679L, (long)var2_2) == false) break block76;
                        
                            var18_11 = ZkmStringPool.a("\u00fd", (Object)var17_12, (double)0.0, (long)-7439620813757064606L, (long)var2_2);
                            
                            v9 = this;
                        
                            {
                                if (!v9.ab) break block78;
                                ** if (Double.isNaN((double)this.ac) || !(var18_11 > this.ac)) goto lbl71
                            }
lbl-1000:
                            // 1 sources

                            {
                                this.aa = false;
                                this.ab = false;
                            }
                        }
                        this.ac = (double)var18_11;
                    }
                }
                var18_10 = var1_1.c;
                
                v15 = var18_10 instanceof ServerboundAttackPacket;
            
                if (v15 == false) return;
                var17_12 = (ServerboundAttackPacket)var18_10;
                
                v17 = MaceDTap.l.level;
            
                {
                    if (v17 == null) return;
                }
                var19_13 = MaceDTap.l.level.getEntity((int)ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-7338748009411162991L, (long)var2_2));
                
                v20 = var19_13;
            
                {
                    if (v20 instanceof LivingEntity == false) return;
                }
                var18_10 = (LivingEntity)var19_13;
                
                if (MaceDTap.l.player.isFallFlying()) {
                    return;
                }
            
                
                
                if (!this.B.a().booleanValue()) break block79;
            
            
                {
                    if (var18_10.isBlocking() != false) return;
                }
                
                if (var18_10.isInvulnerable()) {
                    return;
                }
            
            }
            v29 = new Object[1];
            v29[0] = var12_7;
            var19_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-7316596038919201327L, (long)var2_2);
            
            v30 = var19_14;
        
            {
                if (v30 != -1) break block80;
                return;
            }
        }
        this.Z = true;
        v33 = new Object[5];
        v33[4] = (int)var19_14;
        v33[3] = var10_6;
        v33[2] = (SilentAltMode)this.C.a();
        v33[1] = 50;
        v33[0] = this;
        var20_15 = PacketComponent2.f(v33);
        v34 = new Object[1];
        v34[0] = var4_3;
        var21_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v34, (long)-7411327203742201567L, (long)var2_2);
        for (var22_17 = 0; var22_17 < this.y.a(new Object[0]); ++var22_17) {
            var23_18 = var21_16.iterator();
            while (var23_18.hasNext()) {
                var24_19 = (Double)var23_18.next();
                
                v35 = new Object[3];
                v35[2] = var24_19;
                v35[1] = var18_10;
                v35[0] = var8_5;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v35, (long)-7407339254967206898L, (long)var2_2);
            
            }
        }
        
        if (var20_15) {
            v37 = new Object[2];
            v37[1] = var14_8;
            v37[0] = this;
            PacketComponent2.i(v37);
        }
    
        this.Z = false;
        
        v39 = this;
    
        {
            if (v39.D.a() == AwaitMode.Off) return;
        }
        this.aa = true;
        this.ab = false;
        this.ac = MaceDTap.l.player.getY();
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
        var2_2 = MaceDTap.bb ^ 23968652784826L;
        var4_3 = var2_2 ^ 121124974549371L;
        var6_4 = ZkmStringPool.a("r", (long)1157340702497716831L, (long)var2_2);
        
        if (!this.aa) {
            return;
        }
    
        v1 = new Object[1];
        v1[0] = var4_3;
        
        if (!ClientComponent80.a(v1)) {
            return;
        }
    
        if (!MaceDTap.l.player.onGround()) {
            return;
        }
        
        v3 = this.D.a();
        v4 = AwaitMode.Await;
    
        {
            if (v3 != v4) ** GOTO lbl-1000
            if (var1_1.f == false) return;
        }
        this.ab = true;
        return;
lbl-1000:
        // 1 sources

        {
            v10 = this.D.a();
        }
        
        if (v10 != AwaitMode.Auto) return;
        var1_1.f = true;
        v11 = this;
    
        v11.ab = true;
    }

    private void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            LivingEntity livingEntity = (LivingEntity)objectArray[1];
            double d = (Double)objectArray[2];
            long l2 = (l = bb ^ l) ^ 0x1C3468155E0DL;
            int n = 0;
            CallSite callSite = ZkmStringPool.a("r", (long)-6200750145547566174L, (long)l);
            block2: while (n < this.z.a(new Object[0])) {
                
                MaceDTap.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.StatusOnly(false, MaceDTap.l.player.horizontalCollision));
                ++n;
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 != null) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 == null) continue block2;
                } while (l < 0L);
                break;
            
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = d;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6244274055152882451L, (long)l);
            MaceDTap.l.player.connection.send((Packet)new ServerboundAttackPacket(livingEntity.getId()));
        }
    }

    /*
     * Unable to fully structure code
     */
    private void b(Object[] var1_1) {
        block20: {
            block17: {
                block19: {
                    block18: {
                        var2_2 = (Double)var1_1[0];
                        var4_3 = (Long)var1_1[1];
                        var4_3 = MaceDTap.bb ^ var4_3;
                        var7_4 = MaceDTap.l.player.getX();
                        var6_5 = ZkmStringPool.a("r", (long)1596166545470930038L, (long)var4_3);
                        var9_6 = MaceDTap.l.player.getY();
                        var11_7 = MaceDTap.l.player.getZ();
                        
                        v0 = this.A.a();
                        if (var6_5 != null) break block17;
                        if (!v0) break block18;
                    
                        var13_8 = Math.max(0, (int)Math.ceil(var2_2 / 10.0) - 1);
                        for (var14_9 = 0; var14_9 < var13_8; ++var14_9) {
                            
                            MaceDTap.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.StatusOnly(true, MaceDTap.l.player.horizontalCollision));
                            v2 = var6_5;
                            if (var4_3 > 0L) {
                                if (v2 == null) {
                                    continue;
                                }
                                break block19;
                            }
                            ** GOTO lbl33
                        
                        }
                    }
                    MaceDTap.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(var7_4, var9_6 + var2_2, var11_7, false, MaceDTap.l.player.horizontalCollision));
                }
                
                v2 = var6_5;
lbl33:
                // 2 sources

                if (v2 != null) break block20;
                v0 = this.A.a();
            
            }
            if (v0) {
                var13_8 = Math.max(0, (int)Math.ceil(var2_2 / 10.0) - 1);
                var14_9 = 0;
                block9: while (var14_9 < var13_8) {
                    
                    MaceDTap.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.StatusOnly(true, MaceDTap.l.player.horizontalCollision));
                    ++var14_9;
                    do {
                        v5 = var6_5;
                        if (var4_3 >= 0L) {
                            if (v5 != null) break block20;
                            v5 = var6_5;
                        }
                        if (v5 == null) continue block9;
                    } while (var4_3 < 0L);
                    break;
                
                }
            }
            MaceDTap.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(var7_4, var9_6, var11_7, false, MaceDTap.l.player.horizontalCollision));
        }
    }

    private int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x5565F2EFF943L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = (SilentAltMode)this.C.a();
        objectArray2[0] = itemStack -> itemStack.getItem() instanceof MaceItem;
        return ClientComponent118.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] objectArray) {
        long l;
        block10: {
            MaceDTap maceDTap;
            long l2;
            block9: {
                l = (Long)objectArray[0];
                l2 = (l = bb ^ l) ^ 0x3B1A1B2F7024L;
                CallSite callSite = ZkmStringPool.a("r", (long)6967068328511163135L, (long)l);
                
                maceDTap = this;
                if (callSite != null) break block9;
            
                {
                    if (maceDTap.E.a() != AutoManualMode.Auto) break block10;
                }
                maceDTap = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            return ZkmStringPool.a("\u00fd", (Object)maceDTap, (Object)objectArray2, (long)6920836756120613251L, (long)l);
        }
        ArrayList<Double> arrayList = new ArrayList<Double>();
        arrayList.add(this.M.a(new Object[0]));
        arrayList.add(this.N.a(new Object[0]));
        int n = Math.min(this.O.a(new Object[0]), 0);
        SliderOption[] sliderOptionArray = new SliderOption[]{};
        sliderOptionArray[0] = this.P;
        sliderOptionArray[1] = this.Q;
        sliderOptionArray[2] = this.R;
        sliderOptionArray[3] = this.S;
        sliderOptionArray[4] = this.T;
        sliderOptionArray[5] = this.U;
        sliderOptionArray[0] = this.V;
        sliderOptionArray[0] = this.W;
        sliderOptionArray[0] = this.X;
        sliderOptionArray[0] = this.Y;
        SliderOption[] sliderOptionArray2 = sliderOptionArray;
        int n2 = 0;
        while (n2 < n) {
            
            if (l <= 0L) continue;
            arrayList.add(sliderOptionArray2[n2].a(new Object[0]));
            ++n2;
        
        }
        return arrayList;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List d(Object[] var1_1) {
        block18: {
            block17: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = MaceDTap.bb ^ var2_2;
                var4_3 = v0 ^ 38280236282925L;
                var6_4 = v0 ^ 96943627631881L;
                var9_5 = new ArrayList<Double>();
                var8_6 = ZkmStringPool.a("r", (long)-1057533332847994110L, (long)var2_2);
                var10_7 = this.G.a(new Object[0]);
                var12_8 = Math.max(1, this.H.a(new Object[0]));
                
                v1 = this;
                if (var8_6 != null) ** GOTO lbl29
                if (v1.I.a() == BlocksDamageMode.Damage) {
                }
                ** GOTO lbl-1000
            
                v3 = new Object[2];
                v3[1] = var4_3;
                v3[0] = var10_7;
                var13_9 = ZkmStringPool.a("r", (Object)v3, (long)-1048567788591163095L, (long)var2_2);
                var15_11 = this.K.a(new Object[0]);
                var17_13 = 0;
                ** GOTO lbl32
lbl-1000:
                // 1 sources

                {
                    v1 = this;
lbl29:
                    // 2 sources

                    var13_10 = v1.J.a(new Object[0]);
                    var15_12 = 0;
                    break block17;
lbl32:
                    // 2 sources

                    block8: while (var17_13 < var12_8) {
                        
                        v4 = new Object[2];
                        v4[1] = var6_4;
                        v4[0] = (double)(var13_9 + (double)var17_13 * var15_11);
                        var9_5.add((double)ZkmStringPool.a("r", (Object)v4, (long)-1080452233971803394L, (long)var2_2));
                        ++var17_13;
                        do {
                            v5 = var8_6;
                            if (var2_2 > 0L) {
                                if (v5 != null) break block18;
                                v5 = var8_6;
                            }
                            if (v5 == null) continue block8;
                        } while (var2_2 <= 0L);
                        break;
                    
                    }
                    ** try [egrp 2[TRYBLOCK] [2 : 275->282)] { 
lbl53:
                    // 1 sources

                    break block18;
                }
lbl54:
                // 1 sources

                catch (MatchException v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)-1011579125085075737L, (long)var2_2);
                }
            }
            block10: while (var15_12 < var12_8) {
                
                do {
                    if (var2_2 > 0L) {
                        v8 = var9_5;
                        if (var8_6 != null) return v8;
                        v8.add(var10_7 + (double)var15_12 * var13_10);
                        ++var15_12;
                    }
                    if (var8_6 == null) continue block10;
                } while (var2_2 < 0L);
                break;
            
            }
        }
        v8 = var9_5;
        return v8;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static double a(Object[] objectArray) {
        double d;
        double d2;
        long l;
        double d3;
        block10: {
            block11: {
                d3 = (Double)objectArray[0];
                l = (Long)objectArray[1];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6582320429765652746L, (long)l);
                
                double d4 = d3 - 3.0;
                d2 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                if (callSite != null) break block10;
            
                if (d2 > 0) break block11;
                return 4.0 * d3;
            }
            
            d = d3;
            if (l < 0L) return d;
            double d5 = d - 8.0;
            d2 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
        
        }
        
        if (d2 <= 0) {
            return 12.0 + 2.0 * (d3 - 3.0);
        }
    
        d = 22.0 + (d3 - 8.0);
        return d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static double b(Object[] objectArray) {
        double d;
        double d2;
        long l;
        double d3;
        block10: {
            block11: {
                d3 = (Double)objectArray[0];
                l = (Long)objectArray[1];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1332330422564304942L, (long)l);
                
                double d4 = d3 - 12.0;
                d2 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                if (callSite != null) break block10;
            
                if (d2 > 0) break block11;
                return d3 / 4.0;
            }
            
            d = d3;
            if (l <= 0L) return d;
            double d5 = d - 22.0;
            d2 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
        
        }
        
        if (d2 <= 0) {
            return 3.0 + (d3 - 12.0) / 2.0;
        }
    
        d = 8.0 + (d3 - 22.0);
        return d;
    }

    static {
        bb = 43603457139161L;
        fb = new HashMap(13);
        x = new MaceDTap();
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

