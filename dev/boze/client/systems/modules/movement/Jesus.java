/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Streams
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.material.Fluids
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.shapes.Shapes
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package dev.boze.client.systems.modules.movement;

import com.google.common.collect.Streams;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.StrictDolphinMode;
import dev.boze.client.enums.WaterLavaMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.mixininterfaces.IVec3d;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.BlockHelper2;
import dev.boze.client.utils.data.SingletonHolder7;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState8;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class Jesus
extends Module {
    public static final Jesus x;
    private ToggleOption y;
    private ModeOption z;
    private ToggleOption A;
    private ToggleOption B;
    private ModeOption C;
    private ModeOption D;
    private ValueSetting2 E;
    private SliderOption F;
    public ToggleOption G;
    private final BlockPos.MutableBlockPos H;
    private int I;
    private int J;
    private boolean K;
    private boolean L;
    private boolean M;
    private static final long N;
    private static final Map Q;

    public Jesus() {
        long l;
        long l2 = l = N ^ 0x3D697D973503L;
        long l3 = l2 ^ 0x2FB6A3274274L;
        long l4 = l2 ^ 0x5F42AE2E0C4BL;
        long l5 = l2 ^ 0x1D078C1DD75BL;
        long l6 = l2 ^ 0x363554E3D656L;
        int n = (int)(l6 >>> 32);
        int n2 = (int)(l6 << 32 >>> 48);
        int n3 = (int)(l6 << 48 >>> 48);
        super("Jesus", "Allows you to walk on water and more", HudGraphMode.Movement, l5);
        this.y = new ToggleOption("Water", true, "Walk on water");
        this.z = new ModeOption("Mode", StrictDolphinMode.Normal, "Water jesus mode", l3, (OptionBase)this.y);
        this.A = new ToggleOption("Extinguish", true, l4, "Extinguish fire when walking on water", (OptionBase)this.y);
        this.B = new ToggleOption("Lava", true, "Walk on lava");
        this.C = new ModeOption("Mode", StrictDolphinMode.Normal, "Lava jesus mode", l3, (OptionBase)this.B);
        this.D = new ModeOption("NoSetback", WaterLavaMode.Water, "Don't jesus when falling into liquid at high speeds");
        this.E = new ValueSetting2(n, (short)n2, "Height", 10, (char)n3, 1, 50, 1, "Min height for NoSetback", this.D);
        this.F = new SliderOption("Strength", 0.1, 0.01, 0.2, 0.01, "Upward motion applied each tick in Dolphin mode\n", () -> {
            StrictDolphinMode strictDolphinMode;
            Enum enum_;
            long l;
            block7: {
                l = N ^ 0x50093C850FC4L;
                CallSite callSite = ZkmStringPool.a("r", (long)3044019726677853646L, (long)l);
                
                enum_ = this.z.a();
                strictDolphinMode = StrictDolphinMode.Dolphin;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == strictDolphinMode) return true;
                }
                enum_ = this.C.a();
                strictDolphinMode = StrictDolphinMode.Dolphin;
            }
            
            if (enum_ != strictDolphinMode) return false;
            return true;
        
        });
        this.G = new ToggleOption("Snow", true, "Walk on powdered snow");
        this.H = new BlockPos.MutableBlockPos();
        this.I = 10;
        this.J = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block11: {
            boolean bl;
            Jesus jesus;
            long l;
            long l2;
            long l3;
            block10: {
                l3 = (Long)objectArray[0];
                long l4 = l3;
                long l5 = l4 ^ 0x6F0EA9EC19B3L;
                l2 = l4 ^ 0x3A0DF4F21C33L;
                long l6 = l4 ^ 0x5C3B0B1052DEL;
                l = l4 ^ 0x13F9C8F03446L;
                this.M = BaritoneBlockHelper.a();
                CallSite callSite = ZkmStringPool.a("r", (long)-452416080885410232L, (long)l3);
                
                jesus = this;
                if (callSite == null) break block10;
            
                {
                    if (!jesus.M) break block11;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                this.K = BaritoneBlockHelper.h(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l6;
                this.L = BaritoneBlockHelper.i(objectArray3);
                jesus = this;
            }
            
            bl = jesus.z.a() == StrictDolphinMode.Normal;
        
            
            if (l3 > 0L) {
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l;
                objectArray4[0] = bl;
                BaritoneBlockHelper.i(objectArray4);
                bl = this.C.a() == StrictDolphinMode.Normal;
            }
        
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l2;
            objectArray5[0] = bl;
            BaritoneBlockHelper.j(objectArray5);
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
        block8: {
            boolean bl;
            long l;
            block9: {
                CallSite callSite;
                long l2;
                long l3;
                block7: {
                    long l4 = l3 = N ^ 0x232886412214L;
                    l = l4 ^ 0x7F04BFFAE265L;
                    l2 = l4 ^ 0x56F083F8CA10L;
                    callSite = ZkmStringPool.a("r", (long)571663522861049886L, (long)l3);
                    
                    bl = this.M;
                    if (callSite == null) break block7;
                    if (!bl) break block8;
                
                    bl = BaritoneBlockHelper.a();
                }
                
                if (callSite == null) break block9;
            
                {
                    if (!bl) break block8;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = this.K;
                BaritoneBlockHelper.i(objectArray);
                bl = this.L;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = bl;
            BaritoneBlockHelper.j(objectArray);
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
    private void a(SingletonHolder7 var1_1) {
        block109: {
            block108: {
                block107: {
                    block106: {
                        block105: {
                            block102: {
                                block104: {
                                    block103: {
                                        block101: {
                                            block100: {
                                                v0 = var2_2 = Jesus.N ^ 10847336460041L;
                                                var4_3 = v0 ^ 891029809683L;
                                                var6_4 = v0 ^ 2444710707333L;
                                                var8_5 = v0 ^ 118523106747909L;
                                                var10_6 = v0 ^ 87355519112003L;
                                                var12_7 = ZkmStringPool.a("r", (long)-3822467546006838013L, (long)var2_2);
                                                
                                                v1 = new Object[1];
                                                v1[0] = var6_4;
                                                if (!ClientComponent80.a(v1)) {
                                                    return;
                                                }
                                            
                                                
                                                v3 = new Object[1];
                                                v3[0] = var4_3;
                                                v4 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-3756646350550770439L, (long)var2_2);
                                            
                                                if (v4 != false) {
                                                    return;
                                                }
                                                
                                                v6 = this.z.a();
                                                v7 = StrictDolphinMode.Strict;
                                            
                                                {
                                                    if (v6 != v7) break block100;
                                                    if (Jesus.l.player.isInWater()) break block101;
                                                }
                                            }
                                            
                                            if (this.C.a() != StrictDolphinMode.Strict) break block102;
                                        
                                            {
                                                v16 = Jesus.l.player.isInLava();
                                                if (!v16) break block102;
                                            }
                                        }
                                        v17 = Jesus.l.player.isInLava();
                                        if (!v17) ** GOTO lbl67
                                        var13_8 = Jesus.l.player.getFluidHeight(FluidTags.LAVA);
                                        
                                        break block103;
lbl67:
                                        // 1 sources

                                        v18 = Jesus.l.player;
                                    
                                        var13_8 = v18.getFluidHeight(FluidTags.WATER);
                                    }
                                    var15_9 = Jesus.l.player.getFluidJumpThreshold();
                                    
                                    v20 = Jesus.l.player.isInWater();
                                
                                    {
                                        if (!v20) ** GOTO lbl-1000
                                        if ((var13_8 == var15_9 ? 0 : (var13_8 > var15_9 ? 1 : -1)) <= 0) ** GOTO lbl-1000
                                    }
                                    ((LivingEntityAccessor)Jesus.l.player).swimUpwards(FluidTags.WATER);
                                    break block102;
lbl-1000:
                                    // 2 sources

                                    {
                                        v27 = Jesus.l.player.onGround();
                                    }
                                    
                                    if (!v27) break block104;
                                
                                    {
                                        if ((var13_8 == var15_9 ? 0 : (var13_8 < var15_9 ? -1 : 1)) > 0) break block104;
                                    }
                                    
                                    if (((LivingEntityAccessor)Jesus.l.player).getJumpCooldown() != 0) break block104;
                                    Jesus.l.player.jumpFromGround();
                                    ((LivingEntityAccessor)Jesus.l.player).setJumpCooldown(10);
                                    break block102;
                                
                                }
                                ((LivingEntityAccessor)Jesus.l.player).swimUpwards(FluidTags.LAVA);
                            }
                            
                            
                            if (!Jesus.l.player.isInWater()) break block105;
                        
                        
                            {
                                v37 = new Object[1];
                                v37[0] = var10_6;
                                ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)-3863664854438560581L, (long)var2_2) != false) goto lbl143
                            }
lbl142:
                            // 1 sources

                            return;
                        }
                        
                        
                        if (!Jesus.l.player.isInLava()) break block106;
                    
                    
                        {
                            v41 = new Object[1];
                            v41[0] = var8_5;
                            ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)-4005023788757118911L, (long)var2_2) != false) goto lbl160
                        }
lbl159:
                        // 1 sources

                        return;
                    }
                    
                    v42 = Jesus.l.player.isInWater();
                
                    
                    if (v42) break block107;
                
                    {
                        v47 = Jesus.l.player.isInLava();
                        if (!v47) break block108;
                    }
                }
                ((IVec3d)Jesus.l.player.getDeltaMovement()).setY(0.11);
                this.I = 0;
                return;
            }
            
            
            if (this.I == 0) {
            }
            ** GOTO lbl-1000
        
            ((IVec3d)Jesus.l.player.getDeltaMovement()).setY(0.3);
            break block109;
        
lbl-1000:
            // 1 sources

            {
                v52 = this.I;
            }
            
            if (v52 == 1) {
                ((IVec3d)Jesus.l.player.getDeltaMovement()).setY(0.0);
            }
        
        }
        ++this.I;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block118: {
            block117: {
                block115: {
                    block116: {
                        block112: {
                            block114: {
                                block113: {
                                    block109: {
                                        block111: {
                                            block110: {
                                                block106: {
                                                    block107: {
                                                        block108: {
                                                            block105: {
                                                                block103: {
                                                                    block104: {
                                                                        block102: {
                                                                            block101: {
                                                                                block100: {
                                                                                    block99: {
                                                                                        block98: {
                                                                                            block97: {
                                                                                                var2_2 = (Long)var1_1[0];
                                                                                                v0 = var2_2 = Jesus.N ^ var2_2;
                                                                                                var4_3 = v0 ^ 32282811006800L;
                                                                                                var6_4 = v0 ^ 114923147259912L;
                                                                                                var8_5 = v0 ^ 126232648534670L;
                                                                                                var10_6 = v0 ^ 111671377772829L;
                                                                                                var12_7 = ZkmStringPool.a("r", (long)248974934427004036L, (long)var2_2);
                                                                                                
                                                                                                v1 = this;
                                                                                                if (var12_7 == null) break block97;
                                                                                                if (!v1.y.a().booleanValue()) break block98;
                                                                                                ** GOTO lbl18
                                                                                            
                                                                                            }
                                                                                            
                                                                                            if (v1.z.a() != StrictDolphinMode.Dolphin) break block98;
                                                                                            v4 = Jesus.l.player.isInWater();
                                                                                            if (var12_7 == null) break block99;
                                                                                            ** GOTO lbl31
                                                                                        
                                                                                            v4 = true;
                                                                                            break block99;
                                                                                        }
                                                                                        v4 = false;
                                                                                    }
                                                                                    var13_8 = v4;
                                                                                    
                                                                                    v7 = this;
                                                                                    if (var2_2 <= 0L || var12_7 == null) break block100;
                                                                                    if (!v7.B.a().booleanValue()) break block101;
                                                                                    ** GOTO lbl49
                                                                                
                                                                                }
                                                                                
                                                                                if (v7.C.a() != StrictDolphinMode.Dolphin) break block101;
                                                                                v10 = Jesus.l.player.isInLava();
                                                                                if (var12_7 == null) break block102;
                                                                                ** GOTO lbl62
                                                                            
                                                                                v10 = true;
                                                                                break block102;
                                                                            }
                                                                            v10 = false;
                                                                        }
                                                                        var14_9 = v10;
                                                                        
                                                                        v13 = var13_8;
                                                                        if (var12_7 == null) break block103;
                                                                        if (v13) break block104;
                                                                        ** GOTO lbl80
                                                                    
                                                                    }
                                                                    v13 = Jesus.l.options.keyShift.isDown();
                                                                }
                                                                
                                                                if (var2_2 <= 0L) break block105;
                                                                v15 = var12_7;
lbl104:
                                                                // 2 sources

                                                                if (v15 == null) break block105;
                                                                if (v13) {
                                                                    return false;
                                                                }
                                                            
                                                                
                                                                v21 = this;
                                                                if (var12_7 == null) break block106;
                                                                v13 = v21.A.a();
                                                            
                                                            }
                                                            
                                                            if (var2_2 > 0L) {
                                                                if (!v13) break block107;
                                                                v13 = var13_8;
                                                            }
                                                            v23 = var12_7;
                                                            if (var2_2 <= 0L) ** GOTO lbl145
                                                            if (v23 == null) break block108;
                                                            ** GOTO lbl132
                                                        
                                                        }
                                                        
                                                        v23 = var12_7;
lbl145:
                                                        // 2 sources

                                                        if (v23 == null) return v13;
                                                        if (!v13) break block107;
                                                        return false;
                                                    
                                                    }
                                                    v21 = this;
                                                }
                                                var15_10 = (WaterLavaMode)v21.D.a();
                                                
                                                if (var2_2 <= 0L || !var13_8) break block109;
                                                v28 = var15_10;
                                                v29 = WaterLavaMode.Water;
                                                if (var2_2 < 0L || var12_7 == null) break block110;
                                                ** GOTO lbl163
                                            
                                            }
                                            
                                            if (v28 != v29) break block111;
lbl177:
                                            // 2 sources

                                            v33 = 1;
                                            break block112;
                                        
                                        }
                                        v33 = 0;
                                        break block112;
                                    }
                                    
                                    v35 = var15_10;
                                    v36 = WaterLavaMode.Lava;
                                    if (var2_2 <= 0L || var12_7 == null) break block113;
                                    if (v35 == v36) ** GOTO lbl202
                                    ** GOTO lbl194
                                
                                }
                                
                                if (v35 != v36) break block114;
lbl202:
                                // 2 sources

                                v33 = 1;
                                break block112;
                            
                            }
                            v33 = 0;
                        }
                        var16_11 = v33;
                        
                        v40 /* !! */  = var16_11;
                        if (var12_7 == null) break block115;
                        if (v40 /* !! */  == 0) break block116;
                        ** GOTO lbl218
                    
                    }
                    v46 = new Object[3];
                    v46[2] = var14_9;
                    v46[1] = 1.0E-4;
                    v46[0] = var4_3;
                    v40 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)75607233110332836L, (long)var2_2);
                }
                
                v42 = var12_7;
lbl248:
                // 2 sources

                if (var2_2 > 0L) {
                    if (v42 == null) break block117;
                    if (v40 /* !! */  == 0) {
                        return true;
                    }
                }
                ** GOTO lbl269
            
                v49 = new Object[3];
                v49[2] = var14_9;
                v49[1] = 0.2;
                v49[0] = var4_3;
                v40 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v49, (long)75607233110332836L, (long)var2_2);
            }
            
            v42 = var12_7;
lbl269:
            // 2 sources

            if (v42 == null) break block118;
            if (v40 /* !! */  == 0) ** GOTO lbl282
            ** GOTO lbl275
        
        }
        if (v40 /* !! */  == 0) ** GOTO lbl304
        v54 = new Object[1];
        v54[0] = var10_6;
        v55 = new Object[2];
        v55[1] = var6_4;
        v55[0] = ClientComponent94.a(v54);
        var17_12 = ClientComponent94.a(v55);
        
        ((IVec3d)Jesus.l.player.getDeltaMovement()).set(var17_12.x, this.F.a(new Object[0]), var17_12.z);
        if (var2_2 <= 0L) return true;
        if (var12_7 != null) return true;
lbl304:
        // 2 sources

        ((IVec3d)Jesus.l.player.getDeltaMovement()).setY(this.F.a(new Object[0]));
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        var3_2 = (Long)var1_1[0];
        var5_3 = (Double)var1_1[1];
        var2_4 = (Boolean)var1_1[2];
        var3_2 = Jesus.N ^ var3_2;
        var8_5 = Jesus.l.player.getBoundingBox();
        var9_6 = var8_5.minY + var5_3;
        var11_7 = 0;
        var7_8 = ZkmStringPool.a("r", (long)6895226086875279424L, (long)var3_2);
        block24: do {
            block27: {
                if (var11_7 >= 2) return (boolean)1;
                v0 = 0;
                if (var7_8 == null) return (boolean)v0;
                block25: for (var12_9 = v4585763; var12_9 < 2; ++var12_9) {
                    while (true) {
                        block30: {
                            block28: {
                                block29: {
                                    
                                    v1 = var7_8;
                                    if (var3_2 <= 0L) continue block24;
                                    if (v1 == null) break block27;
                                
                                    {
                                        v4 = this.H;
                                        v5 = var11_7 == 0 ? var8_5.minX : var8_5.maxX;
                                    }
                                    
                                    v6 = var9_6;
                                    v7 = var12_9 == 0 ? var8_5.minZ : var8_5.maxZ;
                                
                                    v4.set(v5, v6, v7);
                                    var13_10 = Jesus.l.level.getBlockState((BlockPos)this.H);
                                    
                                    if (var3_2 <= 0L || !var2_4) break block28;
                                
                                    {
                                        v12 = var13_10.getFluidState().getType();
                                        v13 = Fluids.LAVA;
                                        if (var3_2 < 0L) break block29;
                                        if (v12 == v13) continue block25;
                                    }
                                    v12 = var13_10.getFluidState().getType();
                                    v13 = Fluids.FLOWING_LAVA;
                                }
                                
                                if (v12 == v13) continue block25;
                                return false;
                            
                            }
                            
                            v15 = var13_10.getFluidState().getType();
                            v16 = Fluids.WATER;
                            if (var3_2 < 0L) break block30;
                        
                            {
                                if (v15 == v16) continue block25;
                            }
                            v15 = var13_10.getFluidState().getType();
                            v16 = Fluids.FLOWING_WATER;
                        }
                        
                        if (v15 == v16) continue block25;
                        return false;
                    
                        break;
                    }
                }
                if (var3_2 < 0L) ** continue;
                ++var11_7;
            }
            v1 = var7_8;
        } while (v1 != null);
        return (boolean)1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState8 var1_1) {
        block24: {
            v0 = var2_2 = Jesus.N ^ 38896312411488L;
            var4_3 = v0 ^ 71975480093804L;
            var6_4 = v0 ^ 111939161102634L;
            var8_5 = ZkmStringPool.a("r", (long)4655302241279618922L, (long)var2_2);
            
            v1 = var1_1.d.getType();
            v2 = Fluids.WATER;
        
            {
                if (v1 == v2) ** GOTO lbl-1000
            }
            
            
            if (var1_1.d.getType() != Fluids.FLOWING_WATER) break block24;
        
        
lbl-1000:
            // 2 sources

            {
                v9 = new Object[1];
                v9[0] = var6_4;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)4614126885977700050L, (long)var2_2) == false) break block24;
            }
            var1_1.b(new Object[]{true});
            return;
        }
        
        
        if (var1_1.d.getType() != Fluids.LAVA) {
        }
        ** GOTO lbl-1000
    
        v11 = var1_1.d.getType();
        v12 = Fluids.FLOWING_LAVA;
    
        
        if (v11 != v12) return;
    
lbl-1000:
        // 2 sources

        {
            v16 = new Object[1];
            v16[0] = var4_3;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)4756477031374658088L, (long)var2_2) == false) return;
        }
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
    private void a(BlockHelper2 var1_1) {
        v0 = var2_2 = Jesus.N ^ 67896779633397L;
        var4_3 = v0 ^ 59531750120825L;
        var6_4 = v0 ^ 105373455383545L;
        var8_5 = v0 ^ 135716376088255L;
        var10_6 = ZkmStringPool.a("r", (long)6273490199280433407L, (long)var2_2);
        
        v1 = new Object[1];
        v1[0] = var4_3;
        if (!ClientComponent80.a(v1)) {
            return;
        }
    
        
        v3 = var1_1.b.getFluidState().isEmpty();
    
        if (v3) {
            return;
        }
        
        v5 = var1_1.b.getBlock() == Blocks.WATER;
    
        
        v7 = var1_1.b.getFluidState().getType() == Fluids.WATER;
    
        
        v9 = v5 | v7;
    
        {
            if (!v9) ** GOTO lbl-1000
        }
        
        
        if (!Jesus.l.player.isInWater()) {
        }
        ** GOTO lbl-1000
    
        v13 = new Object[1];
        v13[0] = var8_5;
        v14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)6313401629065060679L, (long)var2_2);
    
        
        if (v14 != false) {
            var1_1.d = Shapes.block();
            return;
        }
    
lbl-1000:
        // 3 sources

        {
            if (var1_1.b.getBlock() != Blocks.LAVA) return;
            if (Jesus.l.player.isInLava() != false) return;
        }
        v21 = new Object[1];
        v21[0] = var6_4;
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)6167530192859827645L, (long)var2_2) == false) return;
        var1_1.d = Shapes.block();
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState11 moduleState11) {
        int n;
        ServerboundMovePlayerPacket serverboundMovePlayerPacket;
        long l;
        block65: {
            CallSite callSite;
            double d;
            boolean bl;
            long l2;
            block64: {
                block63: {
                    long l3;
                    block62: {
                        boolean bl2;
                        Packet packet;
                        long l4 = l = N ^ 0x3091198C7FB1L;
                        long l5 = l4 ^ 0x3B75BA33903DL;
                        l3 = l4 ^ 0x5287418276BDL;
                        l2 = l4 ^ 0x12924B0B5A09L;
                        long l6 = l4 ^ 0x763F848103FBL;
                        CallSite callSite2 = ZkmStringPool.a("r", (long)6506548384783087035L, (long)l);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l5;
                        if (!ClientComponent80.a(objectArray)) {
                            return;
                        }
                    
                        Packet packet2 = moduleState11.c;
                        
                        packet = packet2;
                    
                        {
                            if (!(packet instanceof ServerboundMovePlayerPacket)) return;
                        }
                        serverboundMovePlayerPacket = (ServerboundMovePlayerPacket)packet2;
                        
                    
                        
                        bl2 = Jesus.l.player.isInWater();
                    
                        {
                            if (!bl2) break block62;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l6;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6546465867560496131L, (long)l) != false) break block62;
                        }
                        return;
                    }
                    
                    
                    if (!Jesus.l.player.isInLava()) break block63;
                
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6400588524362006777L, (long)l) != false) break block63;
                    }
                    return;
                }
                
                
                if (serverboundMovePlayerPacket instanceof ServerboundMovePlayerPacket.Pos) break block64;
            
            
                {
                    if (serverboundMovePlayerPacket instanceof ServerboundMovePlayerPacket.PosRot) break block64;
                }
                return;
            }
            
            
            if (Jesus.l.player.isInWater()) return;
        
            bl = Jesus.l.player.isInLava();
        
            
            
            if (bl) return;
        
            double d2 = Jesus.l.player.fallDistance - 3.0;
            d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
        
            
            
            if (d > 0) return;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6570149320577962753L, (long)l);
        
            
            if (callSite == false) {
                return;
            }
        
            
            
            if (Jesus.l.player.input.getMoveVector().y != 0.0f) break block65;
        
        
            {
                if (Jesus.l.player.input.getMoveVector().x != 0.0f) break block65;
            }
            moduleState11.a(new Object[0]);
            return;
        }
        
        int n2 = this.J;
        n = n2;
        this.J = n2 + 1;
    
        
        if (n < 4) {
            return;
        }
    
        this.J = 0;
        moduleState11.a(new Object[0]);
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (double)0.0, (long)6481442353444518423L, (long)l);
        reference var16_11 = ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (double)0.0, (long)6571391189456820625L, (long)l) + 0.05;
        CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (double)0.0, (long)6585667948767541148L, (long)l);
        Object object = serverboundMovePlayerPacket instanceof ServerboundMovePlayerPacket.Pos ? new ServerboundMovePlayerPacket.Pos((double)callSite, (double)var16_11, (double)callSite3, true, Jesus.l.player.horizontalCollision) : new ServerboundMovePlayerPacket.PosRot((double)callSite, (double)var16_11, (double)callSite3, (float)ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (float)0.0f, (long)6483445135764620575L, (long)l), (float)ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (float)0.0f, (long)6536890261312096697L, (long)l), true, Jesus.l.player.horizontalCollision);
        Jesus.l.player.connection.send((Packet)object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block31: {
            var2_2 = (Long)var1_1[0];
            var2_2 = Jesus.N ^ var2_2;
            var5_3 = false;
            var4_4 = ZkmStringPool.a("r", (long)2582430053511547942L, (long)var2_2);
            var6_5 = false;
            var7_6 = Streams.stream((Iterable)Jesus.l.level.getBlockCollisions((Entity)Jesus.l.player, Jesus.l.player.getBoundingBox().move(0.0, -0.5, 0.0))).map((Function<VoxelShape, AABB>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, bounds(), (Lnet/minecraft/world/phys/shapes/VoxelShape;)Lnet/minecraft/world/phys/AABB;)()).collect(Collectors.toCollection((Supplier<ArrayList>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, <init>(), ()Ljava/util/ArrayList;)()));
            for (AABB var9_8 : var7_6) {
                block29: {
                    block30: {
                        block32: {
                            block28: {
                                this.H.set(Mth.lerp((double)0.5, (double)var9_8.minX, (double)var9_8.maxX), Mth.lerp((double)0.5, (double)var9_8.minY, (double)var9_8.maxY), Mth.lerp((double)0.5, (double)var9_8.minZ, (double)var9_8.maxZ));
                                var10_9 = Jesus.l.level.getBlockState((BlockPos)this.H);
                                
                                if (var4_4 == null) return false;
                            
                                {
                                    v2 = var10_9.getBlock() == Blocks.WATER;
                                }
                                
                                v3 = var10_9.getFluidState().getType() == Fluids.WATER;
                            
                                
                                v5 = v2 | v3;
                            
                                {
                                    if (v5) break block28;
                                    v10 = var10_9;
                                }
                                if (var2_2 < 0L || var2_2 <= 0L) break block32;
                                if (v10.getBlock() != Blocks.LAVA) ** GOTO lbl49
                            }
                            var5_3 = true;
                            
                            v11 = var4_4;
                            if (var2_2 <= 0L) break block29;
                            if (v11 != null) break block30;
lbl49:
                            // 2 sources

                            v10 = var10_9;
                        
                        }
                        
                        if (v10.isAir()) break block30;
                    
                        var6_5 = true;
                    }
                    v11 = var4_4;
                }
                if (v11 != null) continue;
            }
            
            v14 = var5_3;
            if (var2_2 <= 0L) return v14;
            v15 = var4_4;
            if (var2_2 >= 0L) {
                if (v15 == null) break block31;
                if (v14 == false) return false;
            }
            ** GOTO lbl79
        
            v14 = var6_5;
        }
        
        v15 = var4_4;
lbl79:
        // 2 sources

        if (v15 == null) return v14;
        if (v14 != false) return false;
        return true;
    
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block40: {
            block41: {
                block39: {
                    block38: {
                        block36: {
                            block37: {
                                block35: {
                                    var2_2 = (Long)var1_1[0];
                                    var2_2 = Jesus.N ^ var2_2;
                                    var4_3 = ZkmStringPool.a("r", (long)8801378229703349716L, (long)var2_2);
                                    
                                    v0 = this.y.a();
                                    if (var4_3 == null) break block35;
                                    if (!v0) {
                                        return false;
                                    }
                                
                                    v0 = this.A.a();
                                }
                                
                                if (var4_3 == null) break block36;
                                if (!v0) break block37;
                                ** GOTO lbl25
                            
                            }
                            v0 = Jesus.l.options.keyShift.isDown();
                        }
                        
                        v4 = var4_3;
lbl48:
                        // 2 sources

                        if (v4 == null) return v0;
                        if (!v0) break block38;
                        return false;
                    
                    }
                    
                    v9 = this.D.a();
                    v10 = WaterLavaMode.Water;
                    if (var2_2 < 0L || var4_3 == null) break block39;
                    if (v9 == v10) ** GOTO lbl77
                    ** GOTO lbl63
                
                }
                
                if (v9 != v10) break block41;
lbl77:
                // 2 sources

                v14 = (cfr_temp_0 = Jesus.l.player.fallDistance - (double)this.E.a(new Object[0]).intValue()) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                if (var4_3 == null) return (boolean)v14;
                ** GOTO lbl83
            
                v14 = (double)false;
                return (boolean)v14;
            }
            v9 = this.z.a();
        }
        
        if (v9 != StrictDolphinMode.Normal) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] var1_1) {
        block27: {
            block28: {
                block26: {
                    block25: {
                        block23: {
                            block24: {
                                var2_2 = (Long)var1_1[0];
                                var2_2 = Jesus.N ^ var2_2;
                                var4_3 = ZkmStringPool.a("r", (long)1108697388254519442L, (long)var2_2);
                                
                                v0 = this.B.a();
                                if (var4_3 == null) break block23;
                            
                                {
                                    if (v0) break block24;
                                    return false;
                                }
                            }
                            v0 = Jesus.l.options.keyShift.isDown();
                        }
                        
                        if (var4_3 == null) return v0;
                        if (!v0) break block25;
                        return false;
                    
                    }
                    
                    v4 = this.D.a();
                    v5 = WaterLavaMode.Lava;
                    if (var2_2 <= 0L) break block26;
                
                    {
                        if (v4 == v5) ** GOTO lbl-1000
                        v4 = this.D.a();
                        if (var2_2 <= 0L) break block27;
                    }
                    v5 = WaterLavaMode.Both;
                }
                
                if (v4 != v5) break block28;
            
lbl-1000:
                // 2 sources

                {
                    ** if (((cfr_temp_0 = Jesus.l.player.fallDistance - (double)this.E.a((Object[])new Object[0]).intValue()) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) <= 0) goto lbl54
                }
lbl53:
                // 1 sources

                return false;
            }
            v4 = this.C.a();
        }
        
        if (v4 != StrictDolphinMode.Normal) return false;
        return true;
    
    }

    static {
        N = 96386098996116L;
        Q = new HashMap(13);
        x = new Jesus();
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

