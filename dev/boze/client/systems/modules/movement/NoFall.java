/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.LiquidBlockContainer
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.material.Fluids
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.VanillaGrimMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent128;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.legit.AutoMace;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.BlockHelper14;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.DoubleState7;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.LongState21;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState20;
import dev.boze.client.utils.state.ModuleState4;
import dev.boze.client.utils.state.YC2wNbState;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class NoFall
extends Module {
    public static final NoFall x;
    private ModeOption y;
    private final RangeSliderOption z;
    public final RangeSliderOption A;
    public final RangeSliderOption B;
    private final ToggleOption C;
    public final RangeSliderOption D;
    private final ToggleOption E;
    private SliderOption F;
    private ToggleOption G;
    private SliderOption H;
    private double I;
    private final LongState16 J;
    private boolean K;
    private boolean L;
    private final LongState16 M;
    private final LongState16 N;
    private final LongState16 O;
    private boolean P;
    private boolean Q;
    private BlockHelper14 R;
    private static final long S;
    private static final Map V;

    private VanillaGrimMode a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = S ^ l) ^ 0x6176A30CCEC0L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)3379429661507533799L, (long)l) != false) {
            return VanillaGrimMode.Ghost;
        }
    
        return (VanillaGrimMode)this.y.a();
    }

    private boolean a() {
        boolean bl;
        long l = S ^ 0x126E4A6B85F7L;
        long l2 = l ^ 0x29C8F60AAD36L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6186388899968192396L, (long)l) == VanillaGrimMode.Ghost;
    
        return bl;
    }

    public NoFall() {
        long l;
        long l2 = l = S ^ 0x4CF987F1A617L;
        long l3 = l2 ^ 0x72155B8A4B57L;
        long l4 = l2 ^ 0x25ABFBD363D7L;
        long l5 = l2 ^ 0x67648D0A4C78L;
        super("NoFall", "Prevent falling or fall damage\nGhost mode requires Water Bucket\n", HudGraphMode.Movement, l5);
        this.y = new ModeOption("Mode", VanillaGrimMode.Grim, "Mode for no fall", () -> {
            Object object;
            block2: {
                block3: {
                    long l = S ^ 0x49FCACEB3E1FL;
                    long l2 = l ^ 0x4F76EBC6F3BDL;
                    CallSite callSite = ZkmStringPool.a("r", (long)1428368778906139682L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)1412735410984519322L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new RangeSliderOption("AimSpeed", new double[]{2.0, 4.0}, 0.1, 5.0, 0.1, "Aim speed", this::a);
        this.A = new RangeSliderOption("SwapDelay", new double[]{1.5, 3.0}, 0.0, 10.0, 0.1, "Delay to swap in ticks", this::a);
        this.B = new RangeSliderOption("PlaceDelay", new double[]{1.5, 3.0}, 0.0, 10.0, 0.1, "Delay to place in ticks", this::a);
        this.C = new ToggleOption("PickUp", false, "Pick up bucket after placing water", this::a);
        this.D = new RangeSliderOption("Delay", new double[]{2.0, 4.0}, 0.0, l3, 10.0, 0.1, "Delay to pick up in ticks", this.C);
        this.E = new ToggleOption("MultiTask", false, "Place blocks while already using items", this::a);
        this.F = new SliderOption("Distance", 3.0, 0.1, 20.0, 0.1, "Minimum fall distance to activate no fall");
        this.G = new ToggleOption("Proximity", false, "Only activate no fall when close to ground", () -> {
            boolean bl;
            long l = S ^ 0x6A0830906B43L;
            long l2 = l ^ 0x51AE8CF14382L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4940994651437014720L, (long)l) != VanillaGrimMode.Grim;
        
            return bl;
        });
        this.H = new SliderOption("Height", 4.0, 0.1, 10.0, 0.1, "Height above ground to activate no fall", l4, this.G);
        this.I = 0.0;
        this.J = new LongState16();
        this.K = false;
        this.L = false;
        this.M = new LongState16();
        this.N = new LongState16();
        this.O = new LongState16();
        this.P = false;
        this.Q = false;
        this.R = null;
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.K = false;
        this.L = false;
        this.I = 0.0;
        this.P = false;
        this.Q = false;
        this.R = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=300)
    public void a(ModuleState4 var1_1) {
        block69: {
            block68: {
                block67: {
                    block66: {
                        block65: {
                            block64: {
                                block63: {
                                    block62: {
                                        block61: {
                                            v0 = var2_2 = NoFall.S ^ 46608002610197L;
                                            v1 = v0 ^ 79476344273669L;
                                            var4_3 = (int)(v1 >>> 32);
                                            var5_4 = (int)(v1 << 32 >>> 48);
                                            var6_5 = (int)(v1 << 48 >>> 48);
                                            var7_6 = v0 ^ 46680351085486L;
                                            var9_7 = v0 ^ 8518883147341L;
                                            var11_8 = v0 ^ 111551624023832L;
                                            var13_9 = v0 ^ 96678104787181L;
                                            var15_10 = v0 ^ 49594275610950L;
                                            var17_11 = v0 ^ 43413629131377L;
                                            v2 = v0 ^ 71638264377442L;
                                            var19_12 = (int)(v2 >>> 32);
                                            var20_13 = (int)(v2 << 32 >>> 48);
                                            var21_14 = (int)(v2 << 48 >>> 48);
                                            var22_15 = v0 ^ 88428060497215L;
                                            var24_16 = v0 ^ 34117494950986L;
                                            var26_17 = v0 ^ 25411850536997L;
                                            var28_18 = ZkmStringPool.a("r", (long)6474195258869429800L, (long)var2_2);
                                            
                                            v3 = new Object[1];
                                            v3[0] = var7_6;
                                            v4 = ClientComponent80.a(v3);
                                        
                                            {
                                                if (v4 == false) return;
                                            }
                                            
                                            
                                            if (ZkmStringPool.a("\u00fd", (Object)this, (long)6628912565598007892L, (long)var2_2) == false) return;
                                        
                                            v8 = var1_1.a(new Object[0]);
                                        
                                            if (v8) {
                                                return;
                                            }
                                            
                                            v10 = NoFall.l.gui.screen();
                                        
                                            {
                                                if (v10 == null) break block61;
                                            }
                                            
                                            if (!(NoFall.l.gui.screen() instanceof ClickGuiScreen)) {
                                                return;
                                            }
                                        
                                        }
                                        v14 = new Object[1];
                                        v14[0] = var15_10;
                                        var29_19 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)6470797023544108434L, (long)var2_2);
                                        var30_20 = this.Q;
                                        
                                        v15 = var29_19;
                                    
                                        {
                                            if (v15 != false || var30_20) break block62;
                                        }
                                        return;
                                    }
                                    
                                    if (var29_19 != false) {
                                    }
                                    ** GOTO lbl111
                                
                                    v20 = new Object[2];
                                    v20[1] = var11_8;
                                    v20[0] = LongState21.a;
                                    var31_21 = ClientComponent118.i(v20);
                                    
                                    
                                    if (var31_21 == -1) break block63;
                                
                                
                                    {
                                        if (NoFall.l.player.getInventory().getSelectedSlot() == var31_21) break block64;
                                    }
                                }
                                this.N.a(new Object[0]);
                                return;
                            }
                            
                            break block65;
lbl111:
                            // 1 sources

                            v24 = new Object[4];
                            v24[3] = (int)((char)var6_5);
                            v24[2] = var5_4;
                            v24[1] = var4_3;
                            v24[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onUpdateMouse$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                            v25 = ClientComponent118.c(v24);
                        
                            var31_21 = v25;
                            
                            v27 = var31_21;
                            v28 = -1;
                        
                            {
                                if (v27 == v28) return;
                            }
                            if (NoFall.l.player.getInventory().getSelectedSlot() != var31_21) {
                                return;
                            }
                        }
                        
                        v31 = GhostRotations.x;
                    
                        {
                            var31_22 = v31.O == null ? new ClientComponent11((Entity)NoFall.l.player) : GhostRotations.x.O;
                        }
                        var32_23 = new ClientComponent11(var31_22.a(new Object[0]), 90.0f);
                        v34 = new Object[3];
                        v34[2] = this.z.a();
                        v34[1] = var9_7;
                        v34[0] = var32_23;
                        var33_24 = var31_22.e(v34);
                        
                        if (var29_19 == false) break block66;
                        v35 = new Object[3];
                        v35[2] = var21_14;
                        v35[1] = (int)((char)var20_13);
                        v35[0] = var19_12;
                        v36 = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v35, (long)6403059489222222460L, (long)var2_2);
                        break block67;
                    
                    }
                    v36 = var34_25 = 0.0;
                }
                if (var34_25 > 0.0) {
                    v38 = new Object[2];
                    v38[1] = var34_25;
                    v38[0] = var32_23;
                    var36_26 = var31_22.f(v38);
                    
                    if (!(Math.abs(90.0f - var36_26.b(new Object[0])) < Math.abs(90.0f - var33_24.b(new Object[0])))) break block68;
                
                    var33_24 = var36_26;
                }
            }
            var36_26 = new ClientComponent11((Entity)NoFall.l.player);
            v40 = new Object[1];
            v40[0] = var13_9;
            var37_27 = var33_24.b(v40);
            var38_28 = var37_27.h(new Object[]{var36_26});
            v41 = new Object[2];
            v41[1] = var38_28;
            v41[0] = var17_11;
            var39_29 = ClientComponent11.a(v41);
            var40_30 = var39_29[0];
            
            if (var29_19 == false) break block69;
        
            for (Pair var44_34 : var39_29) {
                v43 = new Object[3];
                v43[2] = var44_34;
                v43[1] = var36_26;
                v43[0] = var26_17;
                var45_35 = ClientComponent11.l(v43);
                
                v44 = new Object[2];
                v44[1] = var22_15;
                v44[0] = var45_35.a(new Object[0]);
                v45 = new Object[2];
                v45[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)6602121866756061057L, (long)var2_2);
                v45[0] = var24_16;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v45, (long)6407248283450841903L, (long)var2_2) == false) continue;
            
                var40_30 = var44_34;
                
                break;
            
            }
        }
        var1_1.e += ((Double)var40_30.getSecond()).doubleValue();
        var1_1.b(new Object[]{true});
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
        block121: {
            block120: {
                block119: {
                    block118: {
                        block117: {
                            v0 = var2_2 = NoFall.S ^ 57207150225350L;
                            v1 = v0 ^ 94750500382934L;
                            var4_3 = (int)(v1 >>> 32);
                            var5_4 = (int)(v1 << 32 >>> 48);
                            var6_5 = (int)(v1 << 48 >>> 48);
                            var7_6 = v0 ^ 135312747715787L;
                            var9_7 = v0 ^ 56621753438869L;
                            var11_8 = v0 ^ 97863399273432L;
                            var13_9 = v0 ^ 133072835118934L;
                            var15_10 = v0 ^ 131448950577664L;
                            var17_11 = v0 ^ 140609478896607L;
                            var19_12 = v0 ^ 58262289536492L;
                            var21_13 = ZkmStringPool.a("r", (long)723927445459199483L, (long)var2_2);
                            
                            if (ZkmStringPool.a("\u00fd", (Object)this, (long)589336853958222215L, (long)var2_2) == false) {
                                return;
                            }
                        
                            v3 = new Object[1];
                            v3[0] = var9_7;
                            var22_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)729580939078678081L, (long)var2_2);
                            
                            v4 = this.P;
                        
                            {
                                if (!v4) break block117;
                                ** if (var22_14 != false) goto lbl63
                            }
lbl-1000:
                            // 1 sources

                            {
                                v13 = this.C.a();
                                if (v13) {
                                    v14 = new Object[1];
                                    v14[0] = var11_8;
                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)683938577573493375L, (long)var2_2) != false) {
                                        this.Q = true;
                                        this.O.a(new Object[0]);
                                        this.M.a(new Object[0]);
                                    }
                                }
                            }
                        }
                        this.P = var22_14;
                        
                        
                        if (!this.Q) break block118;
                    
                    
                        {
                            if (var22_14 != false) break block118;
                        }
                        v21 = new Object[1];
                        v21[0] = var11_8;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)683938577573493375L, (long)var2_2) == false) {
                            this.Q = false;
                        }
                    }
                    
                    
                    if (var22_14 == false) break block119;
                
                
                    {
                        v27 = new Object[1];
                        v27[0] = var19_12;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)605788767132685682L, (long)var2_2) == false) break block119;
                    }
                    v28 = new Object[2];
                    v28[1] = var13_9;
                    v28[0] = this;
                    ClientComponent124.a(v28);
                    this.M.a(new Object[0]);
                    return;
                }
                
                if (var22_14 != false) {
                }
                ** GOTO lbl-1000
            
                v30 = new Object[2];
                v30[1] = var7_6;
                v30[0] = LongState21.a;
                var23_15 = ClientComponent118.i(v30);
                
                v31 = var23_15;
                v32 = -1;
            
                {
                    if (v31 == v32) break block120;
                    v36 = NoFall.l.player.getInventory().getSelectedSlot();
                }
                
                if (v36 != var23_15) {
                }
                ** GOTO lbl186
            
                {
                    v41 = new Object[2];
                    v41[1] = this.A.d(new Object[0]) * 50.0;
                    v41[0] = var15_10;
                    v42 = this.M.a(v41);
                    if (!v42) break block120;
                }
                v43 = new Object[4];
                v43[3] = var23_15;
                v43[2] = var17_11;
                v43[1] = 300;
                v43[0] = this;
                v44 = ClientComponent124.a(v43);
                
                if (!v44) break block120;
                this.M.a(new Object[0]);
                v45 = this;
            
                
                v45.A.e(new Object[0]);
                break block120;
lbl186:
                // 1 sources

                v47 = new Object[4];
                v47[3] = var23_15;
                v47[2] = var17_11;
                v47[1] = 300;
                v47[0] = this;
                ClientComponent124.a(v47);
            
            }
            
            return;
        
lbl-1000:
            // 1 sources

            {
                v51 = this.Q;
            }
            if (!v51) ** GOTO lbl288
            v52 = new Object[4];
            v52[3] = (int)((char)var6_5);
            v52[2] = var5_4;
            v52[1] = var4_3;
            v52[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$handleHotbar$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
            var23_16 = ClientComponent118.c(v52);
            
            
            if (var23_16 == -1) ** GOTO lbl275
        
        
            {
                if (NoFall.l.player.getInventory().getSelectedSlot() == var23_16) ** GOTO lbl262
            }
            v60 = new Object[2];
            v60[1] = this.A.d(new Object[0]) * 50.0;
            v60[0] = var15_10;
            v61 = this.M.a(v60);
            if (!v61) break block121;
            v62 = new Object[4];
            v62[3] = var23_16;
            v62[2] = var17_11;
            v62[1] = 300;
            v62[0] = this;
            v63 = ClientComponent124.a(v62);
            
            if (!v63) break block121;
            this.M.a(new Object[0]);
            v64 = this;
        
            
            v64.A.e(new Object[0]);
            break block121;
lbl262:
            // 1 sources

            v66 = new Object[4];
            v66[3] = var23_16;
            v66[2] = var17_11;
            v66[1] = 300;
            v66[0] = this;
            ClientComponent124.a(v66);
        
            
            break block121;
lbl275:
            // 1 sources

            this.Q = false;
            v68 = new Object[2];
            v68[1] = var13_9;
            v68[0] = this;
            ClientComponent124.a(v68);
        
            this.M.a(new Object[0]);
        }
        
        return;
lbl288:
        // 1 sources

        v70 = new Object[2];
        v70[1] = var13_9;
        v70[0] = this;
        ClientComponent124.a(v70);
        v71 = this;
    
        v71.M.a(new Object[0]);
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
        block54: {
            block53: {
                block52: {
                    block51: {
                        v0 = var2_2 = NoFall.S ^ 106804686305114L;
                        var4_3 = v0 ^ 108636190562845L;
                        v1 = v0 ^ 3333521143882L;
                        var6_4 = (int)(v1 >>> 32);
                        var7_5 = (int)(v1 << 32 >>> 48);
                        var8_6 = (int)(v1 << 48 >>> 48);
                        var9_7 = v0 ^ 115177681039375L;
                        var11_8 = v0 ^ 50800889941079L;
                        var13_9 = v0 ^ 112544035176969L;
                        var15_10 = v0 ^ 13354892223300L;
                        var17_11 = v0 ^ 29877423117936L;
                        var19_12 = v0 ^ 38112142838428L;
                        var21_13 = v0 ^ 92664913039109L;
                        var23_14 = ZkmStringPool.a("r", (long)1916208016604886375L, (long)var2_2);
                        
                        v2 = new Object[2];
                        v2[1] = var9_7;
                        v2[0] = (boolean)this.E.a();
                        v3 = ZkmStringPool.a("r", (Object)v2, (long)1994681573473879594L, (long)var2_2);
                    
                        {
                            if (v3 != false) return;
                        }
                        v6 = new Object[2];
                        v6[1] = var4_3;
                        v6[0] = SequentialVanillaMode.Vanilla;
                        v7 = var1_1.a(v6);
                        
                        if (v7) {
                            return;
                        }
                    
                        
                        if (ZkmStringPool.a("\u00fd", (Object)this, (long)1779462382993862939L, (long)var2_2) == false) {
                            return;
                        }
                    
                        v10 = new Object[1];
                        v10[0] = var13_9;
                        var24_15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)1910556326829958877L, (long)var2_2);
                        
                        if (var24_15 != false) {
                        }
                        ** GOTO lbl118
                    
                        v12 = new Object[2];
                        v12[1] = var11_8;
                        v12[0] = LongState21.a;
                        var25_16 = ClientComponent118.i(v12);
                        
                        
                        if (var25_16 == -1) break block51;
                    
                    
                        {
                            if (NoFall.l.player.getInventory().getSelectedSlot() == var25_16) break block52;
                        }
                    }
                    this.N.a(new Object[0]);
                    return;
                }
                v16 = new Object[2];
                v16[1] = var17_11;
                v16[0] = NoFall.l.player.getViewVector(1.0f);
                var26_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)1787992390314112206L, (long)var2_2);
                v17 = new Object[2];
                v17[1] = var26_18;
                v17[0] = var21_13;
                var27_19 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)1991810519333525600L, (long)var2_2);
                
                if (var27_19 == false) {
                    return;
                }
            
                
                v19 = new Object[2];
                v19[1] = this.B.d(new Object[0]) * 50.0;
                v19[0] = var19_12;
                v20 = this.N.a(v19);
            
                
                if (!v20) break block53;
                ((KeyBindingAccessor)NoFall.l.options.keyUse).setClickCount(1);
                v22 = this.N;
            
                v22.a(new Object[0]);
                this.B.e(new Object[0]);
            }
            
            return;
lbl118:
            // 1 sources

            v24 = this.Q;
        
            
            
            if (v24 == false) return;
        
            v27 = new Object[4];
            v27[3] = (int)((char)var8_6);
            v27[2] = var7_5;
            v27[1] = var6_4;
            v27[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
            v28 = ClientComponent118.c(v27);
        
            var25_17 = v28;
            
            v30 = var25_17;
            v31 = -1;
        
            {
                if (v30 == v31) return;
                v35 = NoFall.l.player.getInventory().getSelectedSlot();
            }
            if (v35 != var25_17) {
                return;
            }
            v36 = new Object[1];
            v36[0] = var15_10;
            
            
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)1864916477359500003L, (long)var2_2) != false) break block54;
        
            this.Q = false;
            return;
        
        }
        
        v39 = new Object[2];
        v39[1] = this.D.d(new Object[0]) * 50.0;
        v39[0] = var19_12;
        v40 = this.O.a(v39);
    
        
        if (v40 == false) return;
        ((KeyBindingAccessor)NoFall.l.options.keyUse).setClickCount(1);
        v42 = this.O;
    
        v42.a(new Object[0]);
        this.D.e(new Object[0]);
        this.Q = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block61: {
            block62: {
                block68: {
                    block69: {
                        block66: {
                            block67: {
                                block65: {
                                    block64: {
                                        block63: {
                                            block59: {
                                                block60: {
                                                    var2_2 = (Long)var1_1[0];
                                                    var2_2 = NoFall.S ^ var2_2;
                                                    var4_3 = ZkmStringPool.a("r", (long)3692255738110958797L, (long)var2_2);
                                                    
                                                    v0 = NoFall.l.player.isFallFlying();
                                                    if (var4_3 == null) break block59;
                                                
                                                    {
                                                        if (v0 == false) break block60;
                                                        return false;
                                                    }
                                                }
                                                v0 = ZkmStringPool.a("\u00fd", (Object)this, (long)3538652391970298033L, (long)var2_2);
                                            }
                                            
                                            v3 = var4_3;
                                            if (var2_2 > 0L) {
                                                if (v3 == null) break block61;
                                            }
                                            ** GOTO lbl123
                                        
                                            {
                                                if (v0 == false) break block62;
                                                if (var2_2 <= 0L || NoFall.l.level.dimension() != Level.NETHER) break block63;
                                                return false;
                                            }
                                        }
                                        
                                        v7 = this.R;
                                        v8 = var4_3;
                                        if (var2_2 >= 0L) {
                                            if (v8 == null) break block64;
                                        }
                                        ** GOTO lbl55
                                    
                                        {
                                            if (v7 == null) return false;
                                        }
                                        v7 = this.R;
                                    }
                                    
                                    if (var2_2 < 0L) break block65;
                                    v8 = var4_3;
lbl55:
                                    // 2 sources

                                    if (v8 == null) break block65;
                                
                                    {
                                        if (v7.cf() == null) return false;
                                    }
                                    v7 = this.R;
                                }
                                
                                v13 = v7.ce();
                                v14 = var4_3;
                                if (var2_2 >= 0L) {
                                    if (v14 == null) break block66;
                                }
                                ** GOTO lbl85
                            
                                {
                                    if (v13 == 0) break block67;
                                    return false;
                                }
                            }
                            cfr_temp_0 = this.R.ci() - this.F.a(new Object[0]);
                            v13 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                        }
                        
                        v14 = var4_3;
lbl85:
                        // 2 sources

                        if (var2_2 >= 0L) {
                            if (v14 == null) break block68;
                        }
                        ** GOTO lbl101
                    
                        {
                            if (v13 >= 0) break block69;
                            return false;
                        }
                    }
                    v13 = this.G.a().booleanValue();
                }
                
                v14 = var4_3;
lbl101:
                // 2 sources

                if (v14 == null) return (boolean)v13;
            
                {
                    if (v13 == 0) return (boolean)1;
                    cfr_temp_1 = NoFall.l.player.getBoundingBox().minY - this.R.cg() - this.H.a(new Object[0]);
                    v13 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                    if (var4_3 == null) return (boolean)v13;
                }
                if (v13 > 0) return (boolean)0;
                return (boolean)1;
            }
            cfr_temp_2 = this.I - this.F.a(new Object[0]);
            v0 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
        }
        
        v3 = var4_3;
lbl123:
        // 2 sources

        if (v3 == null) return (boolean)v0;
    
        {
            if (v0 < 0) return (boolean)0;
            v27 = this.G.a();
            if (var4_3 == null) return v27;
        }
        if (v27 == false) return true;
        if (NoFall.l.level.noCollision(new AABB(NoFall.l.player.getBoundingBox().minX, NoFall.l.player.getBoundingBox().minY - this.H.a(new Object[0]), NoFall.l.player.getBoundingBox().minZ, NoFall.l.player.getBoundingBox().maxX, NoFall.l.player.getBoundingBox().maxY, NoFall.l.player.getBoundingBox().maxZ)) != false) return (boolean)0;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double a(Object[] objectArray) {
        reference v4;
        reference v1;
        reference var10_7;
        long l;
        block10: {
            int n;
            block11: {
                int n2 = (Integer)objectArray[0];
                n = (Integer)objectArray[1];
                int n3 = (Integer)objectArray[2];
                l = ((long)n2 << 32 | (long)n << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ S;
                long l2 = l ^ 0x851BA1744A7L;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                var10_7 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9006597069010162244L, (long)l);
                CallSite callSite = ZkmStringPool.a("r", (long)-9071961363401478679L, (long)l);
                
                reference cfr_temp_0 = var10_7 - 0.0;
                v1 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                if (callSite == null) break block10;
            
                if (v1 >= 0) break block11;
                return 0.0;
            }
            
            v4 = var10_7;
            if (n < 0) return (double)v4;
            reference cfr_temp_1 = v4 - DoubleState7.a;
            v1 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 < 0 ? -1 : 1);
        
        }
        
        if (v1 <= 0) {
            return 0.5;
        }
    
        v4 = (reference)Math.min(0.5, DoubleState7.a / var10_7);
        return (double)v4;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double b(Object[] objectArray) {
        double d;
        double d2;
        block14: {
            double d3;
            double d4;
            block15: {
                block16: {
                    BlockHelper14 blockHelper14;
                    CallSite callSite;
                    long l;
                    block13: {
                        l = (Long)objectArray[0];
                        l = S ^ l;
                        callSite = ZkmStringPool.a("r", (long)-1360721233276730643L, (long)l);
                        
                        blockHelper14 = this.R;
                        if (callSite == null) break block13;
                    
                        {
                            if (blockHelper14 == null) return -1.0;
                        }
                        blockHelper14 = this.R;
                    }
                    
                    if (blockHelper14.cf() == null) {
                        return -1.0;
                    }
                
                    d2 = -NoFall.l.player.getDeltaMovement().y;
                    
                    d = d2;
                    if (l <= 0L) break block14;
                    d4 = 0.001;
                    if (callSite == null) break block15;
                
                    {
                        if (!(d <= d4)) break block16;
                        return -1.0;
                    }
                }
                d3 = NoFall.l.player.getEyePosition().y - this.R.cg();
                d4 = NoFall.l.player.blockInteractionRange();
            }
            d = d3 - d4;
        }
        double d5 = d;
        return d5 / d2 * 50.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        reference v2;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = l = S ^ l;
                long l3 = l2 ^ 0x63EF46E7B2FAL;
                long l4 = l2 ^ 0x2D8150EF420BL;
                callSite = ZkmStringPool.a("r", (long)8377962538931985332L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                v2 = ZkmStringPool.a("\u00fd", (Object)AutoMace.x, (Object)objectArray2, (long)8575004378587114555L, (long)l);
                if (callSite == null) break block7;
            
                {
                    if (v2 == false) break block8;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                reference cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)8457557866136722401L, (long)l) - 0.0;
                v2 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
            }
            
            if (callSite == null) return (boolean)v2;
            if (v2 <= 0) break block8;
        
            v2 = (reference)true;
            return (boolean)v2;
        }
        v2 = (reference)false;
        return (boolean)v2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private BlockPos a(Object[] objectArray) {
        CallSite callSite;
        BlockPos blockPos;
        long l;
        block20: {
            boolean bl;
            BlockPos blockPos2;
            NoFall noFall;
            BlockPos blockPos3;
            CallSite callSite2;
            long l2;
            block18: {
                block19: {
                    BlockPos blockPos4;
                    BlockHitResult blockHitResult;
                    BlockHitResult blockHitResult2;
                    block16: {
                        block17: {
                            Vec3 vec3 = (Vec3)objectArray[0];
                            l = (Long)objectArray[1];
                            l2 = (l = S ^ l) ^ 0x310F660025A9L;
                            Vec3 vec32 = NoFall.l.player.getEyePosition();
                            callSite2 = ZkmStringPool.a("r", (long)2829661892887988404L, (long)l);
                            Vec3 vec33 = vec32.add(vec3.scale(NoFall.l.player.blockInteractionRange()));
                            blockHitResult2 = NoFall.l.level.clip(new ClipContext(vec32, vec33, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (Entity)NoFall.l.player));
                            
                            blockHitResult = blockHitResult2;
                            if (callSite2 == null) break block16;
                        
                            {
                                if (blockHitResult.getType() == HitResult.Type.BLOCK) break block17;
                                return null;
                            }
                        }
                        blockHitResult = blockHitResult2;
                    }
                    BlockPos blockPos5 = blockHitResult.getBlockPos();
                    blockPos3 = blockPos5.relative(blockHitResult2.getDirection());
                    
                    blockPos4 = NoFall.l.level.getBlockState(blockPos5).getBlock() instanceof LiquidBlockContainer ? blockPos5 : blockPos3;
                
                    blockPos = blockPos4;
                    
                    noFall = this;
                    blockPos2 = blockPos;
                    bl = NoFall.l.player.isShiftKeyDown();
                    if (callSite2 == null) break block18;
                    if (bl) break block19;
                
                    bl = true;
                    break block18;
                }
                bl = false;
            }
            
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l2;
            objectArray2[1] = bl;
            objectArray2[0] = blockPos2;
            callSite = ZkmStringPool.a("\u00fd", (Object)noFall, (Object)objectArray2, (long)2617574517432392063L, (long)l);
            if (l < 0L || callSite2 == null) break block20;
        
            {
                if (callSite != false) return blockPos;
            }
            blockPos = blockPos3;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l2;
            objectArray3[1] = true;
            objectArray3[0] = blockPos;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)2617574517432392063L, (long)l);
        }
        
        if (callSite != false) return blockPos;
        return null;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block24: {
            block21: {
                block23: {
                    block22: {
                        block19: {
                            block20: {
                                var4_2 = (BlockPos)var1_1[0];
                                var5_3 = (Boolean)var1_1[1];
                                var2_4 = (Long)var1_1[2];
                                var2_4 = NoFall.S ^ var2_4;
                                var7_5 = NoFall.l.level.getBlockState(var4_2);
                                var6_6 = ZkmStringPool.a("r", (long)2976482614246655678L, (long)var2_4);
                                
                                v0 = var7_5.isAir();
                                if (var6_6 == null) break block19;
                            
                                {
                                    if (!v0) break block20;
                                    return true;
                                }
                            }
                            v0 = var7_5.canBeReplaced((Fluid)Fluids.WATER);
                        }
                        
                        if (var6_6 == null) break block21;
                        if (v0) break block22;
                    
                        var10_7 = var7_5.getBlock();
                        
                        v4 = var10_7;
                    
                        {
                            if (!(v4 instanceof LiquidBlockContainer)) break block23;
                        }
                        var9_8 = (LiquidBlockContainer)var10_7;
                        
                        if (!var9_8.canPlaceLiquid((LivingEntity)NoFall.l.player, (BlockGetter)NoFall.l.level, var4_2, var7_5, (Fluid)Fluids.WATER)) break block23;
                    
                    }
                    v0 = true;
                    break block21;
                }
                v0 = false;
            }
            var8_9 = v0;
            
            v8 = var8_9;
            v9 = var6_6;
            if (var2_4 >= 0L) {
                if (v9 == null) break block24;
                if (v8 == false) return false;
            }
            ** GOTO lbl65
        
            v8 = var5_3;
        }
        
        v9 = var6_6;
lbl65:
        // 2 sources

        if (v9 == null) return v8;
        if (v8 == false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block43: {
            block42: {
                block40: {
                    block41: {
                        block38: {
                            block39: {
                                block37: {
                                    var2_2 = (Long)var1_1[0];
                                    var4_3 = (BlockPos)var1_1[1];
                                    var2_2 = NoFall.S ^ var2_2;
                                    var5_4 = ZkmStringPool.a("r", (long)-4741809832959094335L, (long)var2_2);
                                    
                                    if (var4_3 == null) return false;
                                
                                    {
                                        v3 = this.R;
                                        if (var2_2 < 0L || var5_4 == null) break block37;
                                        if (v3 == null) return false;
                                    }
                                    v3 = this.R;
                                }
                                
                                v4 = v3.cf();
                                if (var5_4 == null) break block38;
                            
                                {
                                    if (v4 != null) break block39;
                                    return false;
                                }
                            }
                            v4 = this.R.ch();
                        }
                        var6_5 = v4;
                        
                        v7 = var4_3.getX();
                        if (var5_4 == null) return (boolean)v7;
                    
                        {
                            if (v7 != var6_5.getX()) return (boolean)0;
                            v11 = var4_3.getZ();
                            if (var2_2 <= 0L) break block40;
                            if (v11 == var6_5.getZ()) break block41;
                        }
                        return (boolean)0;
                    }
                    v11 = var4_3.getY() - var6_5.getY();
                }
                var7_6 = v11;
                
                v12 = var7_6;
            
                {
                    if (v12 == 0) return true;
                    v16 = var7_6;
                    v17 = 1;
                    if (var2_2 < 0L) break block42;
                }
                if (v16 == v17) {
                    return true;
                }
                
                v16 = var7_6;
                v18 = var5_4;
                if (var2_2 > 0L) {
                    if (v18 == null) break block43;
                    v17 = -1;
                }
                ** GOTO lbl95
            
            }
            
            if (v16 != v17) return (boolean)0;
            v16 = var4_3.equals((Object)this.R.cf());
        
        }
        
        v18 = var5_4;
lbl95:
        // 2 sources

        if (v18 == null) return (boolean)v16;
        if (v16 == 0) return (boolean)0;
        return (boolean)1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] objectArray) {
        Block block;
        Block block2;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = S ^ l;
            BlockPos blockPos = NoFall.l.player.blockPosition();
            CallSite callSite = ZkmStringPool.a("r", (long)5940509003131272576L, (long)l);
            
            block2 = NoFall.l.level.getBlockState(blockPos).getBlock();
            block = Blocks.WATER;
            if (callSite == null) break block7;
        
            {
                if (block2 == block) return true;
            }
            block2 = NoFall.l.level.getBlockState(blockPos.below()).getBlock();
            block = Blocks.WATER;
        }
        
        if (block2 != block) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ClientComponent5 var1_1) {
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            var2_2 = NoFall.S ^ 128759565858414L;
                            var4_3 = var2_2 ^ 4153957055830L;
                            var6_4 = ZkmStringPool.a("r", (long)1991621491001750611L, (long)var2_2);
                            
                            if (var1_1.a(new Object[0]) != NCPGrimMode4.Grim) {
                                return;
                            }
                        
                            
                            v1 = NoFall.l.player.isFallFlying();
                            if (var6_4 == null) break block15;
                        
                            {
                                if (v1 != 0) ** GOTO lbl-1000
                            }
                            cfr_temp_0 = NoFall.l.player.getY() - NoFall.l.player.yo;
                            v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                        }
                        
                        if (v1 < 0) break block16;
                    
lbl-1000:
                        // 2 sources

                        {
                            this.I = 0.0;
                            if (var6_4 != null) break block17;
                        }
                    }
                    this.I += NoFall.l.player.yo - NoFall.l.player.getY();
                }
                
                v6 = this;
                if (ZkmStringPool.a("\u00fd", (Object)this, (long)1839157101462089775L, (long)var2_2) == false) break block18;
                v7 = new Object[1];
                v7[0] = var4_3;
                v8 = ClientComponent128.a(v7);
                break block19;
            
            }
            v8 = null;
        }
        v6.R = v8;
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(ModuleState20 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [38[CATCHBLOCK], 37[CATCHBLOCK]], but top level block is 8[TRYBLOCK]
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

    @EventHandler
    private void a(ModuleState10 moduleState10) {
        long l = S ^ 0x722EADFD5CABL;
        
        if (moduleState10.c instanceof ClientboundPlayerPositionPacket) {
            this.J.a(new Object[0]);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(YC2wNbState yC2wNbState) {
        block15: {
            Object object;
            ServerboundMovePlayerPacket serverboundMovePlayerPacket;
            long l;
            block16: {
                Packet packet;
                CallSite callSite;
                block14: {
                    l = S ^ 0x5503905C9D11L;
                    Packet packet2 = yC2wNbState.c;
                    callSite = ZkmStringPool.a("r", (long)-5702532218597744852L, (long)l);
                    
                    packet = packet2;
                    if (callSite == null) break block14;
                
                    {
                        if (!(packet instanceof ServerboundMovePlayerPacket)) break block15;
                    }
                    packet = packet2;
                }
                serverboundMovePlayerPacket = (ServerboundMovePlayerPacket)packet;
                
                object = this.L;
                if (callSite == null) break block16;
            
                {
                    if (!object) break block15;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)-5549877596348785840L, (long)l);
                }
            }
            if (!object) {
                this.L = false;
                NoFall.l.getConnection().send((Packet)new ServerboundMovePlayerPacket.PosRot((double)ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (double)NoFall.l.player.getX(), (long)-5519764856987021184L, (long)l), (double)(ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (double)NoFall.l.player.getY(), (long)-5646059170842709242L, (long)l) + 1.00001E-9), (double)ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (double)NoFall.l.player.getZ(), (long)-5623992655653954293L, (long)l), (float)(ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (float)NoFall.l.player.getYRot(), (long)-5517264267035938936L, (long)l) + 1337.0f), (float)ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (float)NoFall.l.player.getXRot(), (long)-5755356857189915858L, (long)l), (boolean)ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (long)-5750140206773063597L, (long)l), NoFall.l.player.horizontalCollision));
            }
        }
    }

    private static /* synthetic */ boolean lambda$onSendMovementPackets$0(ItemStack itemStack) {
        return itemStack.getItem() instanceof BlockItem;
    }

    private static /* synthetic */ boolean lambda$onInteract$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x7D45805579C7L;
        
        bl = itemStack.getItem() == Items.BUCKET;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$handleHotbar$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0xBB8268F823FL;
        
        bl = itemStack.getItem() == Items.BUCKET;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$onUpdateMouse$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0xAB532BEEC81L;
        
        bl = itemStack.getItem() == Items.BUCKET;
    
        return bl;
    }

    static {
        S = 101543097412515L;
        V = new HashMap(13);
        x = new NoFall();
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

