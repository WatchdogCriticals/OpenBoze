/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundUseItemPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.item.BowItem
 *  net.minecraft.world.item.EggItem
 *  net.minecraft.world.item.EnderpearlItem
 *  net.minecraft.world.item.ExperienceBottleItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.SnowballItem
 *  net.minecraft.world.item.SplashPotionItem
 *  net.minecraft.world.item.TridentItem
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.Old2bPaperClipMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState11;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.TridentItem;

public class FastProjectile
extends Module {
    public static final FastProjectile x;
    private final ModeOption y;
    private final ValueSetting2 z;
    private final ValueSetting2 A;
    private final ValueSetting2 B;
    private final ValueSetting2 C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    public final ToggleOption G;
    public final SliderOption H;
    private final SliderOption I;
    private final ValueSetting4 J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final ToggleOption P;
    private final ToggleOption Q;
    private final LongState16 R;
    private static final long S;
    private static final Map V;

    public FastProjectile() {
        long l;
        long l2 = l = S ^ 0x2D4BEBBA8211L;
        long l3 = l2 ^ 0x6941A2CD2D45L;
        long l4 = l2 ^ 0x2B0480FEF655L;
        super("FastProjectile", "Shoot and throw projectiles faster", HudGraphMode.Combat, l4);
        this.y = new ModeOption("Mode", Old2bPaperClipMode.Old2b, "Mode for FastProjectile\n - Old2b: Old 2b2t FastProjectile exploit\n - PaperClip: FastProjectile using PaperClip\n - Protocol: 1.12 FastProjectile exploit\n");
        this.z = new ValueSetting2("Runs", 8, 1, 200, 1, "Runs", () -> {
            boolean bl;
            long l = S ^ 0x331F0519C0CCL;
            
            bl = this.y.a() == Old2bPaperClipMode.Protocol;
        
            return bl;
        });
        this.A = new ValueSetting2("Buffer", 10, 0, 200, 1, "Buffer", () -> {
            boolean bl;
            long l = S ^ 0x5FCA05123DD3L;
            
            bl = this.y.a() == Old2bPaperClipMode.Protocol;
        
            return bl;
        });
        this.B = new ValueSetting2("Teleports", 0, 0, 100, 1, "Teleports", () -> {
            boolean bl;
            long l = S ^ 0x10977890D571L;
            
            bl = this.y.a() == Old2bPaperClipMode.Protocol;
        
            return bl;
        });
        this.C = new ValueSetting2("Interval", 25, 0, 100, 1, "Interval", () -> {
            boolean bl;
            long l = S ^ 0x65AD8ED38953L;
            
            bl = this.y.a() == Old2bPaperClipMode.Protocol;
        
            return bl;
        });
        this.D = new ToggleOption("Move", true, "Move while shooting", () -> {
            boolean bl;
            long l = S ^ 0x574FB5D5B7BCL;
            
            bl = this.y.a() == Old2bPaperClipMode.Protocol;
        
            return bl;
        });
        this.E = new ToggleOption("Rotate", false, "Rotate", () -> {
            boolean bl;
            long l = S ^ 0x13D7B832D741L;
            
            bl = this.y.a() != Old2bPaperClipMode.Protocol;
        
            return bl;
        });
        this.F = new ToggleOption("Minimize", false, "Minimizes movement", () -> {
            boolean bl;
            long l = S ^ 0x602CA3E29B40L;
            
            bl = this.y.a() == Old2bPaperClipMode.Old2b;
        
            return bl;
        });
        this.G = new ToggleOption("Diagonal", false, "Make Trajectories show a 2nd diagonal path when needed\nIf you're looking between two axis when shooting\nThe arrow will accelerate faster along the diagonal\nSo it will not go exactly where you are looking\n", () -> {
            boolean bl;
            long l = S ^ 0x6D86911BB8E6L;
            
            bl = this.y.a() == Old2bPaperClipMode.PaperClip;
        
            return bl;
        });
        this.H = new SliderOption("Factor", 1.0, 0.1, 20.0, 0.1, "Factor", () -> {
            boolean bl;
            long l = S ^ 0x2BC7B1A40847L;
            
            bl = this.y.a() != Old2bPaperClipMode.Protocol;
        
            return bl;
        });
        this.I = new SliderOption("Cooldown", 5.0, 0.0, 10.0, 0.1, "Cooldown in seconds");
        this.J = new ValueSetting4("Selection", "Projectile selection");
        this.K = new ToggleOption("Bows", true, l3, "Apply on bows", (OptionBase)this.J);
        this.L = new ToggleOption("Tridents", true, l3, "Apply on tridents", (OptionBase)this.J);
        this.M = new ToggleOption("EPearls", false, l3, "Apply on ender pearls", (OptionBase)this.J);
        this.N = new ToggleOption("Xp", false, l3, "Apply on xp", (OptionBase)this.J);
        this.O = new ToggleOption("Eggs", false, l3, "Apply on eggs", (OptionBase)this.J);
        this.P = new ToggleOption("SplashPotions", false, l3, "Apply on splash potions", (OptionBase)this.J);
        this.Q = new ToggleOption("Snowballs", false, l3, "Apply on snowballs", (OptionBase)this.J);
        this.R = new LongState16();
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
        block74: {
            block71: {
                v0 = var2_2 = FastProjectile.S ^ 45131739636982L;
                var4_3 = v0 ^ 42202775863095L;
                var6_4 = v0 ^ 5262211439974L;
                var8_5 = v0 ^ 42522413906674L;
                var10_6 = v0 ^ 75763299342519L;
                var12_7 = v0 ^ 78428907751195L;
                var14_8 = ZkmStringPool.a("r", (long)-7776914067074007486L, (long)var2_2);
                
                v1 = new Object[1];
                v1[0] = var6_4;
                if (!ClientComponent80.a(v1)) {
                    return;
                }
            
                
                
                if (!(var1_1.c instanceof ServerboundPlayerActionPacket)) break block71;
            
            
                {
                    if (!ZkmStringPool.a("\u00fd", (Object)((ServerboundPlayerActionPacket)var1_1.c), (long)-7649272222736672155L, (long)var2_2).equals(ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM)) break block71;
                }
                v9 = new Object[1];
                v9[0] = var8_5;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-7561350622664408400L, (long)var2_2) != false) ** GOTO lbl-1000
            }
            
            
            if (var1_1.c instanceof ServerboundUseItemPacket == false) return;
        
            v11 = new Object[2];
            v11[1] = FastProjectile.l.player.getItemInHand((InteractionHand)ZkmStringPool.a("\u00fd", (Object)((ServerboundUseItemPacket)var1_1.c), (long)-7648821402933069557L, (long)var2_2)).getItem();
            v11[0] = var10_6;
            v12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-7720432895845309699L, (long)var2_2);
        
            
            
            if (v12 == false) return;
        
        
lbl-1000:
            // 2 sources

            {
                v17 = this;
            }
            v18 = new Object[2];
            v18[1] = this.I.a(new Object[0]) * 1000.0;
            v18[0] = var12_7;
            if (!v17.R.a(v18)) {
                return;
            }
            
            if (this.y.a() == Old2bPaperClipMode.Old2b) {
            }
            ** GOTO lbl116
        
            for (var15_9 = 0; var15_9 < (int)(this.H.a(new Object[0]) * 10.0); ++var15_9) {
                block72: {
                    
                    
                    if (!this.E.a().booleanValue()) break block72;
                
                
                    {
                        v23(FastProjectile.l.player.getX(), FastProjectile.l.player.getY() + (this.F.a() != false ? 1.3E-13 : 4.3E-13), FastProjectile.l.player.getZ(), ((ClientPlayerEntityAccessor)FastProjectile.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)FastProjectile.l.player).getLastPitchClient(), true, FastProjectile.l.player.horizontalCollision);
                        FastProjectile.l.player.connection.send((Packet)v23);
                    }
                    FastProjectile.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(FastProjectile.l.player.getX(), FastProjectile.l.player.getY() + (this.F.a() != false ? 2.7E-13 : 8.4E-13), FastProjectile.l.player.getZ(), ((ClientPlayerEntityAccessor)FastProjectile.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)FastProjectile.l.player).getLastPitchClient(), false, FastProjectile.l.player.horizontalCollision));
                    continue;
                }
                
                v24 = FastProjectile.l.player.connection;
                v25 = v26;
                v27 = v26;
                v28 = FastProjectile.l.player.getX();
                v29 = FastProjectile.l.player.getY();
                v30 = this.F.a() != false ? 1.3E-13 : 4.3E-13;
            
                v25(v28, v29 + v30, FastProjectile.l.player.getZ(), true, FastProjectile.l.player.horizontalCollision);
                v24.send((Packet)v27);
                FastProjectile.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(FastProjectile.l.player.getX(), FastProjectile.l.player.getY() + (this.F.a() != false ? 2.7E-13 : 8.4E-13), FastProjectile.l.player.getZ(), false, FastProjectile.l.player.horizontalCollision));
            }
            
            return;
lbl116:
            // 1 sources

            v32 = this.y.a();
            v33 = Old2bPaperClipMode.PaperClip;
        
            if (v32 != v33) break block74;
            FastProjectile.l.player.connection.send((Packet)new ServerboundPlayerCommandPacket((Entity)FastProjectile.l.player, ServerboundPlayerCommandPacket.Action.START_SPRINTING));
            var15_10 = FastProjectile.l.player.getX();
            var17_12 = FastProjectile.l.player.getY();
            var19_14 = FastProjectile.l.player.getZ();
            var21_15 = this.H.a(new Object[0]) / 10.0 * Math.sqrt(500.0);
            var23_16 = FastProjectile.l.player.getViewVector(1.0f).scale(var21_15);
            
            if (this.E.a().booleanValue()) {
            }
            ** GOTO lbl144
        
            for (var24_17 = 0; var24_17 < 4; ++var24_17) {
                
                FastProjectile.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(var15_10, var17_12, var19_14, FastProjectile.l.player.getYRot(), FastProjectile.l.player.getXRot(), true, FastProjectile.l.player.horizontalCollision));
                continue;
            
            }
            FastProjectile.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(var15_10 - var23_16.x, var17_12, var19_14 - var23_16.z, FastProjectile.l.player.getYRot(), FastProjectile.l.player.getXRot(), true, FastProjectile.l.player.horizontalCollision));
            FastProjectile.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(var15_10, var17_12, var19_14, FastProjectile.l.player.getYRot(), FastProjectile.l.player.getXRot(), false, FastProjectile.l.player.horizontalCollision));
            
            return;
lbl144:
            // 1 sources

            v37 = 0;
        
            var24_18 = v37;
            while (true) {
                if (var24_18 >= 4) {
                    FastProjectile.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(var15_10 - var23_16.x, var17_12, var19_14 - var23_16.z, true, FastProjectile.l.player.horizontalCollision));
                    FastProjectile.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(var15_10, var17_12, var19_14, false, FastProjectile.l.player.horizontalCollision));
                    return;
                }
                
                FastProjectile.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(var15_10, var17_12, var19_14, true, FastProjectile.l.player.horizontalCollision));
                ++var24_18;
            
            }
        }
        var15_11 = 0;
        while (var15_11 < this.z.a(new Object[0]) + this.A.a(new Object[0])) {
            block73: {
                
                v40 = var15_11;
            
                {
                    if (v40 == 0) break block73;
                }
                
                
                if (var15_11 % this.C.a(new Object[0]) != 0) break block73;
            
                v44 = ZkmStringPool.a("r", (Object)new Object[0], (long)-7752077189484412659L, (long)var2_2).e.b;
            
                var16_20 = v44;
                for (var17_13 = 0; var17_13 < this.B.a(new Object[0]); ++var17_13) {
                    FastProjectile.l.player.connection.send((Packet)new ServerboundAcceptTeleportationPacket(++var16_20));
                }
            }
            v46 = new Object[3];
            v46[2] = var4_3;
            v46[1] = true;
            v46[0] = 0.001;
            var16_19 = ClientComponent94.b(v46);
            
            v47 = FastProjectile.l.player.connection;
            v48 = v49;
            v50 = v49;
            v51 = FastProjectile.l.player.getX();
            v52 = this.D.a() != false ? var16_19.x : 0.0;
        
            v48(v51 + v52, FastProjectile.l.player.getY() + 1.3E-13, FastProjectile.l.player.getZ() + (this.D.a() != false ? var16_19.z : 0.0), ((ClientPlayerEntityAccessor)FastProjectile.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)FastProjectile.l.player).getLastPitchClient(), true, FastProjectile.l.player.horizontalCollision);
            v47.send((Packet)v50);
            FastProjectile.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(FastProjectile.l.player.getX() + (this.D.a() != false ? var16_19.x * 2.0 : 0.0), FastProjectile.l.player.getY() + 2.7E-13, FastProjectile.l.player.getZ() + (this.D.a() != false ? var16_19.z * 2.0 : 0.0), ((ClientPlayerEntityAccessor)FastProjectile.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)FastProjectile.l.player).getLastPitchClient(), false, FastProjectile.l.player.horizontalCollision));
            ++var15_11;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block63: {
            block61: {
                block62: {
                    block59: {
                        block60: {
                            block57: {
                                block58: {
                                    block55: {
                                        block56: {
                                            var3_2 = (Long)var1_1[0];
                                            var2_3 = (Item)var1_1[1];
                                            var3_2 = FastProjectile.S ^ var3_2;
                                            var5_4 = ZkmStringPool.a("r", (long)8731895545312072573L, (long)var3_2);
                                            
                                            v0 = var2_3 instanceof EnderpearlItem;
                                            if (var5_4 != null) break block55;
                                        
                                            {
                                                if (!v0) break block56;
                                                if (this.M.a() != false) return true;
                                            }
                                        }
                                        v0 = var2_3 instanceof ExperienceBottleItem;
                                    }
                                    
                                    v5 = var5_4;
                                    if (var3_2 >= 0L) {
                                        if (v5 != null) break block57;
                                    }
                                    ** GOTO lbl52
                                
                                    {
                                        if (!v0) break block58;
                                        v0 = this.N.a();
                                        if (var5_4 != null) return v0;
                                    }
                                    if (v0 != false) return true;
                                }
                                v0 = var2_3 instanceof EggItem;
                            }
                            
                            v5 = var5_4;
lbl52:
                            // 2 sources

                            if (var3_2 >= 0L) {
                                if (v5 != null) break block59;
                            }
                            ** GOTO lbl76
                        
                            {
                                if (!v0) break block60;
                                v0 = this.O.a();
                                if (var5_4 != null) return v0;
                            }
                            if (v0 != false) return true;
                        }
                        v0 = var2_3 instanceof SplashPotionItem;
                    }
                    
                    v5 = var5_4;
lbl76:
                    // 2 sources

                    if (var3_2 > 0L) {
                        if (v5 != null) break block61;
                    }
                    ** GOTO lbl100
                
                    {
                        if (!v0) break block62;
                        v0 = this.P.a();
                        if (var5_4 != null) return v0;
                    }
                    if (v0 != false) return true;
                }
                v0 = var2_3 instanceof SnowballItem;
            }
            
            v5 = var5_4;
lbl100:
            // 2 sources

            if (var3_2 >= 0L) {
                if (v5 != null) break block63;
            }
            ** GOTO lbl114
        
            {
                if (v0 == false) return false;
            }
            v0 = this.Q.a();
        }
        
        v5 = var5_4;
lbl114:
        // 2 sources

        if (v5 != null) return v0;
        if (v0 == false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block32: {
            block30: {
                block31: {
                    var2_2 = (Long)var1_1[0];
                    var2_2 = FastProjectile.S ^ var2_2;
                    var4_3 = ZkmStringPool.a("r", (long)1974985635153260856L, (long)var2_2);
                    
                    v0 = this.K.a();
                    if (var4_3 != null) break block30;
                
                    {
                        if (!v0) break block31;
                        if (FastProjectile.l.player.getMainHandItem().getItem() instanceof BowItem != false) return true;
                    }
                    v0 = FastProjectile.l.player.getOffhandItem().getItem() instanceof BowItem;
                    v6 = var4_3;
                    if (var2_2 < 0L) ** GOTO lbl37
                    if (v6 == null) {
                        if (v0) {
                            return true;
                        } else {
                            ** GOTO lbl32
                        }
                    }
                    break block30;
                }
                v0 = this.L.a();
            }
            
            v6 = var4_3;
lbl37:
            // 2 sources

            if (var2_2 > 0L) {
                if (v6 != null) break block32;
            }
            ** GOTO lbl51
        
            {
                if (v0 == false) return false;
            }
            v0 = FastProjectile.l.player.getMainHandItem().getItem() instanceof TridentItem;
        }
        
        v6 = var4_3;
lbl51:
        // 2 sources

        if (v6 != null) return v0;
    
        {
            if (v0 != false) return true;
            v0 = FastProjectile.l.player.getOffhandItem().getItem() instanceof TridentItem;
            if (var4_3 != null) return v0;
        }
        if (v0 == false) return false;
        return true;
    }

    static {
        S = 124829902550408L;
        V = new HashMap(13);
        x = new FastProjectile();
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

