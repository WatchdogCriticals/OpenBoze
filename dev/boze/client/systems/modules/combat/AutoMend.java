/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundContainerClosePacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.enchantment.Enchantments
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent119;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.ClientHelper10;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.PlayerHelper2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoMend
extends Module {
    public static final AutoMend x;
    private final ModeOption y;
    private final ToggleOption z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ModeOption C;
    private final ToggleOption D;
    private final ValueSetting2 E;
    public final ToggleOption F;
    public final ValueSetting9 G;
    public final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private float K;
    private int L;
    private boolean M;
    private static final long N;
    private static final Map Q;

    public AutoMend() {
        long l;
        long l2 = l = N ^ 0x63E7AFFB1B3FL;
        long l3 = l2 ^ 0x761421BE50A5L;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x54DE08B68CEEL;
        long l5 = l2 ^ 0x169B2A8557FEL;
        super("AutoMend", "Automatically mends your armor", HudGraphMode.Combat, l5);
        this.y = new ModeOption("Mode", NCPGrimMode4.NCP, "Interaction mode");
        this.z = new ToggleOption("Rotate", true, "Rotate");
        this.A = new ToggleOption("TickShift", false, "Always TickShift rotations\nWill flag on most servers\n", () -> {
            AutoMend autoMend;
            CallSite callSite;
            long l;
            block7: {
                l = N ^ 0x362E329998D3L;
                callSite = ZkmStringPool.a("r", (long)1203223946002709218L, (long)l);
                
                autoMend = this;
                if (callSite != null) break block7;
            
                {
                    if (autoMend.y.a() != NCPGrimMode4.NCP) return false;
                }
                autoMend = this;
            }
            
            boolean bl = autoMend.z.a();
            if (callSite != null) return bl;
            if (!bl) return false;
            return true;
        
        });
        this.B = new ToggleOption("Swing", true, "Swing");
        this.C = new ModeOption("Swap", SilentAltMode.Silent, "Auto swap mode");
        this.D = new ToggleOption("MultiTask", false, "Throw XP while already using items");
        this.E = new ValueSetting2("Delay", 1, 0, 4, 1, "Delay for throwing XP");
        this.F = new ToggleOption("MendRemove", true, "Remove armor when mending using AutoArmor");
        this.G = new ValueSetting9("Threshold", 1.0f, 0.5f, 1.0f, n, 0.01f, "Durability threshold for removing mended armor\n1.0 = 100% (fully repaired)\n0.95 = 95% (remove slightly early)\n", (short)n2, this.F, n3);
        this.H = new ToggleOption("UseXCarry", false, l4, "Move mended armor to XCarry slots first\nFalls back to regular inventory if no XCarry slot is available\nRequires XCarry to be enabled\n", (OptionBase)this.F);
        this.I = new ToggleOption("DamageDisable", true, "Disable on damage");
        this.J = new ToggleOption("CrystalDisable", true, "Disable when crystals placed nearby");
        this.M = false;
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
            block6: {
                long l = (Long)objectArray[0];
                long l2 = l;
                long l3 = l2 ^ 0x288D2387FEB3L;
                long l4 = l2 ^ 0x6DC56EF633CEL;
                CallSite callSite = ZkmStringPool.a("r", (long)-379796809992056598L, (long)l);
                
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    if (ClientComponent80.a(objectArray2)) break block6;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l);
                return;
            }
            this.M = false;
            this.K = AutoMend.l.player.getHealth() + AutoMend.l.player.getAbsorptionAmount();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        boolean bl;
        long l;
        block19: {
            CallSite callSite;
            long l2;
            block18: {
                long l3;
                block17: {
                    long l4 = l = N ^ 0x763AF2B58C8DL;
                    long l5 = l4 ^ 0x28CC25FECD98L;
                    l2 = l4 ^ 0x2CA222A8B48EL;
                    l3 = l4 ^ 0x6EF869312ABEL;
                    callSite = ZkmStringPool.a("r", (long)354928783256465084L, (long)l);
                    
                    bl = this.M;
                    if (callSite != null) break block17;
                
                    {
                        if (!bl) return;
                    }
                    this.M = false;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    bl = ClientComponent80.a(objectArray);
                }
                
                if (callSite != null) break block18;
            
                {
                    if (!bl) return;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = this;
                PacketComponent2.i(objectArray);
                bl = AntiCheat.x.M.a();
            }
            
            if (callSite != null) break block19;
        
            {
                if (!bl) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ClientComponent119.a(objectArray);
        }
        
        if (bl) return;
        AutoMend.l.player.connection.send((Packet)new ServerboundContainerClosePacket(0));
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean n(Object[] objectArray) {
        long l;
        boolean bl;
        block25: {
            boolean bl2;
            boolean bl3;
            bl = (Boolean)objectArray[0];
            long l2 = (Long)objectArray[1];
            long l3 = l2;
            long l4 = l3 ^ 0x151456F5034FL;
            long l5 = l3 ^ 0x505C1B84CE32L;
            long l6 = l3 ^ 0x456CBA05DA54L;
            l = l3 ^ 0L;
            CallSite callSite = ZkmStringPool.a("r", (long)524261752128023830L, (long)l2);
            
            bl3 = bl;
        
            {
                if (!bl3) break block25;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                bl2 = ClientComponent80.a(objectArray2);
            }
            if (!bl2) break block25;
            boolean bl4 = false;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l6;
            objectArray3[0] = AutoMend.l.player;
            for (ItemStack itemStack : ClientHelper10.a(objectArray3)) {
                boolean bl5;
                boolean bl6;
                
                
                bl6 = itemStack.isEmpty();
            
            
                {
                    if (bl6) continue;
                    bl5 = itemStack.isDamaged();
                }
                if (!bl5) continue;
                bl4 = true;
                
                break;
            
            }
            
            
            if (bl4) break block25;
        
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)576239867281609797L, (long)l2);
            return false;
        
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = bl;
        return super.n(objectArray5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=5)
    public void a(ClientComponent5 clientComponent5) {
        AutoMend autoMend;
        long l;
        block45: {
            block46: {
                boolean bl;
                Object object;
                CallSite callSite;
                long l2;
                long l3;
                block43: {
                    long l4;
                    block44: {
                        long l5;
                        block41: {
                            block42: {
                                long l6 = l = N ^ 0x2A82BA7BD0D4L;
                                l3 = l6 ^ 0x313C20415CBCL;
                                l4 = l6 ^ 0x79B6AED9B227L;
                                l2 = l6 ^ 0x75DC16FDF1C6L;
                                l5 = l6 ^ 0x57937BD7044L;
                                callSite = ZkmStringPool.a("r", (long)6392201481379803877L, (long)l);
                                
                                if (clientComponent5.a(new Object[0]) != this.y.a()) {
                                    return;
                                }
                            
                                
                                object = this.L;
                                if (callSite != null) break block41;
                            
                                {
                                    if (object >= this.E.a(new Object[0])) break block42;
                                    return;
                                }
                            }
                            object = ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)6577169826564960987L, (long)l);
                        }
                        
                        if (callSite != null) break block43;
                    
                        {
                            if (object == 0) break block44;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l5;
                            if (ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)objectArray, (long)6427728884557221752L, (long)l) != CreativeControlMode.Recast) break block44;
                            return;
                        }
                    }
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6626821752228607625L, (long)l);
                
                }
                
                if (object == 0) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6344467085963905974L, (long)l);
                    return;
                }
            
                autoMend = this;
                
                if (callSite != null) break block45;
            
                {
                    if (autoMend.y.a() != NCPGrimMode4.NCP) break block46;
                    bl = this.z.a();
                }
                if (bl && this.A.a().booleanValue()) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = Float.valueOf(clientComponent5.e);
                    objectArray[0] = l2;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6344545278543170719L, (long)l);
                    return;
                }
            }
            autoMend = this;
        }
        
        if (autoMend.z.a() == false) return;
        clientComponent5.f = 90.0f;
        clientComponent5.b(new Object[]{true});
        return;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler(priority=110)
    public void a(ClientComponent8 clientComponent8) {
        long l;
        long l2;
        block5: {
            long l3 = l2 = N ^ 0x4857FE602E46L;
            long l4 = l3 ^ 0x1558C30AE5AFL;
            l = l3 ^ 0x170952E60F54L;
            CallSite callSite = ZkmStringPool.a("r", (long)-6473981965329134473L, (long)l2);
            
            if (callSite != null) return;
        
            Object[] objectArray = new Object[2];
            objectArray[1] = l4;
            objectArray[0] = SequentialVanillaMode.Sequential;
            if (!clientComponent8.a(objectArray)) break block5;
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = null;
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6440648270511771123L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block80: {
            block79: {
                block77: {
                    block78: {
                        block76: {
                            block81: {
                                block75: {
                                    var3_2 = (Long)var1_1[0];
                                    var2_3 = (Float)var1_1[1];
                                    v0 = var3_2 = AutoMend.N ^ var3_2;
                                    var5_4 = v0 ^ 77360438780023L;
                                    var7_5 = v0 ^ 117894551189513L;
                                    var9_6 = v0 ^ 10216428888878L;
                                    var11_7 = v0 ^ 8236327408668L;
                                    var13_8 = v0 ^ 71969880136898L;
                                    var15_9 = v0 ^ 29523004402434L;
                                    var17_10 = v0 ^ 67451232316355L;
                                    var19_11 = v0 ^ 16292688023276L;
                                    var21_12 = v0 ^ 11989256932836L;
                                    var23_13 = v0 ^ 132467459723632L;
                                    var25_14 = v0 ^ 130400242520619L;
                                    var27_15 = v0 ^ 43751875485817L;
                                    var29_16 = v0 ^ 76037577181740L;
                                    var31_17 = ZkmStringPool.a("r", (long)2629783352053730862L, (long)var3_2);
                                    
                                    v1 = this.L++;
                                
                                    {
                                        if (v1 >= this.E.a(new Object[0])) break block75;
                                        return;
                                    }
                                }
                                v4 = new Object[1];
                                v4[0] = var19_11;
                                
                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)2827209579745675842L, (long)var3_2) == false) {
                                    return;
                                }
                            
                                v6 = new Object[2];
                                v6[1] = var21_12;
                                v6[0] = (boolean)this.D.a();
                                
                                if (ZkmStringPool.a("r", (Object)v6, (long)2757868135893220289L, (long)var3_2) != false) {
                                    return;
                                }
                            
                                v8 = new Object[1];
                                v8[0] = var7_5;
                                if (ZkmStringPool.a("r", (Object)v8, (long)2717245690366230247L, (long)var3_2) != false) {
                                    return;
                                }
                                
                                v9 = this.C.a() == SilentAltMode.Silent;
                            
                                var32_18 = v9;
                                var34_19 = false;
                                
                                v11 = var32_18;
                            
                                {
                                    if (!v11) ** GOTO lbl138
                                    v18 = this.M;
                                }
                                if (!v18) ** GOTO lbl138
                                v19 = new Object[1];
                                v19[0] = var23_13;
                                if (PacketComponent2.a(v19) != this) break block81;
                                v20 = new Object[1];
                                v20[0] = var17_10;
                                var35_20 = PacketComponent2.c(v20).getItem() == Items.EXPERIENCE_BOTTLE;
                                
                                if (var35_20) {
                                }
                                ** GOTO lbl115
                            
                                v22 = new Object[1];
                                v22[0] = var25_14;
                                v23 = new Object[5];
                                v23[4] = PacketComponent2.b(v22);
                                v23[3] = var13_8;
                                v23[2] = (SilentAltMode)this.C.a();
                                v23[1] = 110;
                                v23[0] = this;
                                PacketComponent2.f(v23);
                                var34_19 = true;
                                var33_21 /* !! */  = (CallSite)false;
                                
                                break block76;
lbl115:
                                // 1 sources

                                v24 = new Object[2];
                                v24[1] = var29_16;
                                v24[0] = this;
                                PacketComponent2.i(v24);
                                this.M = false;
                                v25 = new Object[1];
                                v25[0] = var15_9;
                                v26 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)2650629154178725799L, (long)var3_2);
                            
                                var33_21 /* !! */  = v26;
                                break block76;
                            }
                            this.M = false;
                            v28 = new Object[1];
                            v28[0] = var15_9;
                            var33_21 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)2650629154178725799L, (long)var3_2);
                            
                            break block76;
lbl138:
                            // 2 sources

                            v29 = new Object[1];
                            v29[0] = var15_9;
                            v30 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)2650629154178725799L, (long)var3_2);
                        
                            var33_21 /* !! */  = v30;
                        }
                        
                        if (var34_19) break block77;
                    
                        
                        
                        if (var33_21 /* !! */  != -1) break block78;
                    
                        v34 = new Object[2];
                        v34[1] = var27_15;
                        v34[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)2745307158647665785L, (long)var3_2), "No XP bottles found", GuiIcon.WARNING, YellowRedMode.Yellow);
                        ClientComponent145.a(v34);
                        v35 = new Object[1];
                        v35[0] = var5_4;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v35, (long)2650197219905451901L, (long)var3_2);
                        return;
                    
                    }
                    v37 = new Object[5];
                    v37[4] = (int)var33_21 /* !! */ ;
                    v37[3] = var13_8;
                    v37[2] = (SilentAltMode)this.C.a();
                    v37[1] = 110;
                    v37[0] = this;
                    
                    if (!PacketComponent2.f(v37)) {
                        return;
                    }
                
                    
                    if (var32_18) {
                        this.M = true;
                    }
                
                }
                
                if (var2_3 != null) {
                    AutoMend.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(AutoMend.l.player.getX(), AutoMend.l.player.getY(), AutoMend.l.player.getZ(), var2_3.floatValue(), 90.0f, AutoMend.l.player.onGround(), AutoMend.l.player.horizontalCollision));
                }
            
                
                v41 = var33_21 /* !! */  == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            
                
                v43 = new Object[2];
                v43[1] = var9_6;
                v43[0] = v41;
                ClientComponent140.a(v43);
                v44 = this.B.a();
            
                {
                    if (!v44) break block79;
                    AutoMend.l.player.swing(var33_21 /* !! */  == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND);
                }
            }
            this.L = 0;
            
            
            if (var32_18) break block80;
        
            v49 = new Object[2];
            v49[1] = var29_16;
            v49[0] = this;
            PacketComponent2.i(v49);
        
        }
        
        
        if (AntiCheat.x.M.a() == false) return;
    
        v52 = new Object[1];
        v52[0] = var11_7;
        v53 = ClientComponent119.a(v52);
    
        
        if (v53 != false) return;
    
        
        if (var34_19 != false) return;
        AutoMend.l.player.connection.send((Packet)new ServerboundContainerClosePacket(0));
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
        block26: {
            block27: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = AutoMend.N ^ var2_2;
                var4_3 = v0 ^ 17012703932139L;
                var6_4 = v0 ^ 28903882996365L;
                var8_5 = v0 ^ 89419419480470L;
                var10_6 = ZkmStringPool.a("r", (long)7466918069563182543L, (long)var2_2);
                
                v1 = new Object[1];
                v1[0] = var4_3;
                v2 = ClientComponent80.a(v1);
                if (var10_6 != null) break block26;
            
                {
                    if (v2) break block27;
                    return false;
                }
            }
            v2 = false;
        }
        var11_7 = v2;
        v5 = new Object[2];
        v5[1] = var6_4;
        v5[0] = AutoMend.l.player;
        var12_8 = ClientHelper10.a(v5);
        var13_9 = var12_8.length;
        var14_10 = 0;
        while (var14_10 < var13_9) {
            block28: {
                block29: {
                    block30: {
                        block31: {
                            var15_11 = var12_8[var14_10];
                            
                            v6 = var10_6;
                            if (var2_2 <= 0L) break block28;
                            if (v6 != null) break block29;
                        
                            {
                                v12 = var15_11.isEmpty();
                                if (var10_6 != null) return v12;
                                if (v12) ** GOTO lbl85
                            }
                            v13 = var15_11.isDamaged();
                            v14 = var10_6;
                            if (var2_2 <= 0L) ** GOTO lbl72
                            if (v14 != null) break block31;
                            if (!v13) ** GOTO lbl85
                            v15 = new Object[3];
                            v15[2] = Enchantments.MENDING;
                            v15[1] = var15_11;
                            v15[0] = var8_5;
                            v13 = ItemHelper7.b(v15);
                        }
                        
                        v14 = var10_6;
lbl72:
                        // 2 sources

                        if (v14 != null) break block30;
                        if (v13) {
                        }
                        ** GOTO lbl85
                    
                        v13 = true;
                    }
                    var11_7 = v13;
                    
                    if (var2_2 > 0L) {
                        break;
                    }
                    break block29;
lbl85:
                    // 3 sources

                    ++var14_10;
                
                }
                v6 = var10_6;
            }
            if (v6 == null) continue;
        }
        v12 = var11_7;
        return v12;
    }

    public int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = N ^ l) ^ 0x1F0C83E92AD1L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = (SilentAltMode)this.C.a();
        objectArray2[0] = itemStack -> {
            boolean bl;
            long l = N ^ 0x7F5983E005B6L;
            
            bl = itemStack.getItem() == Items.EXPERIENCE_BOTTLE;
        
            return bl;
        };
        return ClientComponent118.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 var1_1) {
        block29: {
            block28: {
                v0 = var2_2 = AutoMend.N ^ 129488884132537L;
                var4_3 = v0 ^ 121471888942801L;
                var6_4 = v0 ^ 22322170975492L;
                var9_5 = AutoMend.l.player.getHealth() + AutoMend.l.player.getAbsorptionAmount();
                var8_6 = ZkmStringPool.a("r", (long)7122713458165237896L, (long)var2_2);
                
                v1 = this.I.a();
            
                {
                    if (!v1) break block28;
                    cfr_temp_0 = var9_5 - this.K;
                    ** if ((cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1)) >= 0) goto lbl29
                }
lbl-1000:
                // 1 sources

                {
                    v6 = new Object[1];
                    v6[0] = var4_3;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)7089031353928413659L, (long)var2_2);
                    return;
                }
            }
            
            v7 = this.J.a();
        
            if (!v7) break block29;
            for (Entity var11_8 : AutoMend.l.level.entitiesForRendering()) {
                
                
                v9 = var11_8 instanceof EndCrystal;
            
            
                {
                    if (!v9) continue;
                }
                
                
                cfr_temp_1 = var11_8.distanceTo((Entity)AutoMend.l.player) - 6.0f;
                if ((cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1)) >= 0) continue;
            
                v14 = new Object[3];
                v14[2] = var11_8.position();
                v14[1] = var6_4;
                v14[0] = AutoMend.l.player;
                cfr_temp_2 = ClientComponent91.c(v14) - Math.min(2.0f, var9_5);
                v15 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
            
                
                if (v15 < 0) continue;
                v17 = new Object[1];
                v17[0] = var4_3;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)7089031353928413659L, (long)var2_2);
            
            }
        }
        this.K = var9_5;
    }

    static {
        N = 3005802188045L;
        Q = new HashMap(13);
        x = new AutoMend();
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

