/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.CrossbowItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.component.ChargedProjectiles
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.DistanceHealthMode2;
import dev.boze.client.enums.FeetBodyMode2;
import dev.boze.client.enums.HighestLowestMode2;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode3;
import dev.boze.client.gui.components.ClientComponent100;
import dev.boze.client.gui.components.ClientComponent101;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.mixin.CrossbowItemAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.FastProjectile;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.state.BooleanState2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BowAim
extends Module {
    public static final BowAim x;
    private final ModeOption y;
    private final ModeOption z;
    private final RangeSliderOption A;
    private final ModeOption B;
    private final ModeOption C;
    private final ValueSetting2 D;
    private final ValueSetting2 E;
    private final ToggleOption F;
    private final TargetComponent1 G;
    private Entity H;
    private float[] I;
    private final ClientComponent101 J;
    private static final long K;
    private static final Map N;

    public BowAim() {
        long l = K ^ 0x667BDAB5D5FBL;
        long l2 = l ^ 0xA99A0C3D9C1L;
        super("BowAim", "Aims your bow at enemies", HudGraphMode.Combat, l2);
        this.y = new ModeOption("Mode", NCPGrimMode3.NCP, "Interaction mode", () -> {
            Object object;
            block2: {
                block3: {
                    long l = K ^ 0x6E1550CA86CFL;
                    long l2 = l ^ 0x2FE0676AAD38L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5644686436900234245L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)5556997503434709023L, (long)l);
                    if (callSite != null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ModeOption("Aim", FeetBodyMode2.Body, "Where to aim at");
        this.A = new RangeSliderOption("AimSpeed", new double[]{2.0, 4.0}, 0.1, 10.0, 0.1, "Aim speed", () -> {
            Object object;
            block8: {
                long l = K ^ 0x512FE878416CL;
                long l2 = l ^ 0x10DADFD86A9BL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8505387289246587994L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-8449503922262401092L, (long)l);
                if (callSite != null) return (boolean)object;
            
                {
                    if (object == false && this.y.a() != NCPGrimMode3.Ghost) break block8;
                }
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.B = new ModeOption("Target", DistanceHealthMode2.Health, "Target algorithm");
        this.C = new ModeOption("Priority", HighestLowestMode2.Lowest, "Target priority");
        this.D = new ValueSetting2("FOV", 180, 1, 180, 1, "The maximum FOV to target within");
        this.E = new ValueSetting2("Extrapolation", 0, 0, 20, 1, "Extrapolation ticks\nThis is in addition to flight ticks\n");
        this.F = new ToggleOption("RayCast", false, "Simulate arrow trajectory and verify it hits the target\nSkips targets where the arrow would miss\n");
        this.G = new TargetComponent1();
        this.H = null;
        this.I = null;
        this.J = new ClientComponent101();
        this.p = true;
    }

    private NCPGrimMode3 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = K ^ l) ^ 0x1A0B68B92763L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-4087757584262049212L, (long)l) != false) {
            return NCPGrimMode3.Ghost;
        }
    
        return (NCPGrimMode3)this.y.a();
    }

    @Override
    public void l() {
        this.H = null;
        this.I = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        Entity entity;
        long l = (Long)objectArray[0];
        CallSite callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l);
        
        entity = this.H;
        if (callSite != null) return entity.getScoreboardName();
    
        {
            if (entity == null) return "";
        }
        entity = this.H;
        return entity.getScoreboardName();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=20)
    public void a(BooleanState2 booleanState2) {
        ClientComponent11 clientComponent11;
        ClientComponent11 clientComponent112;
        long l;
        long l2;
        block17: {
            GhostRotations ghostRotations;
            block15: {
                block16: {
                    BowAim bowAim;
                    CallSite callSite;
                    long l3;
                    long l4;
                    block13: {
                        block14: {
                            long l5 = l4 = K ^ 0x2ECA7CE8163BL;
                            l2 = l5 ^ 0x4469BC157A36L;
                            long l6 = l5 ^ 0x6E110B3CD759L;
                            l3 = l5 ^ 0x4E805DEBDB4L;
                            l = l5 ^ 0x143B69026C96L;
                            callSite = ZkmStringPool.a("r", (long)-2404442025823439631L, (long)l4);
                            
                            if (booleanState2.a(new Object[0])) {
                                return;
                            }
                        
                            
                            bowAim = this;
                            if (callSite != null) break block13;
                        
                            {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l6;
                                if (ZkmStringPool.a("\u00fd", (Object)bowAim, (Object)objectArray, (long)-2536497322152629531L, (long)l4) == NCPGrimMode3.Ghost) break block14;
                                return;
                            }
                        }
                        bowAim = this;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)bowAim, (Object)objectArray, (long)-2469478405316445439L, (long)l4);
                    if (callSite2 == null) return;
                    clientComponent112 = new ClientComponent11((float)callSite2[0], (float)callSite2[1]);
                    
                    ghostRotations = GhostRotations.x;
                    if (callSite != null) break block15;
                
                    {
                        if (ghostRotations.O != null) break block16;
                    }
                    clientComponent11 = new ClientComponent11((Entity)BowAim.l.player);
                    break block17;
                }
                ghostRotations = GhostRotations.x;
            }
            clientComponent11 = ghostRotations.O;
        }
        ClientComponent11 clientComponent113 = clientComponent11;
        Object[] objectArray = new Object[3];
        objectArray[2] = this.A.a();
        objectArray[1] = l2;
        objectArray[0] = clientComponent112;
        ClientComponent11 clientComponent114 = clientComponent113.e(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        booleanState2.a(new Object[]{clientComponent114.b(objectArray2)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=20)
    private void a(ClientComponent5 var1_1) {
        v0 = var2_2 = BowAim.K ^ 7991005326498L;
        var4_3 = v0 ^ 78752434122176L;
        var6_4 = v0 ^ 56615258743010L;
        var8_5 = v0 ^ 49920207619885L;
        var10_6 = ZkmStringPool.a("r", (long)7221694873012096616L, (long)var2_2);
        
        v1 = new Object[1];
        v1[0] = var4_3;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)7373980908283252860L, (long)var2_2) == NCPGrimMode3.Ghost) {
            return;
        }
    
        
        v3 = new Object[1];
        v3[0] = var4_3;
        v4 = new Object[3];
        v4[2] = true;
        v4[1] = var6_4;
        v4[0] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)7373980908283252860L, (long)var2_2).interactMode;
        if (var1_1.b(v4)) {
            return;
        }
    
        v6 = new Object[1];
        v6[0] = var8_5;
        var11_7 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)7431942103652745624L, (long)var2_2);
        
        v7 = var11_7;
    
        {
            if (v7 == null) ** GOTO lbl-1000
        }
        var1_1.e = (float)var11_7[0];
        var1_1.f = (float)var11_7[1];
        var1_1.b(new Object[]{true});
        this.I = (float[])var11_7;
        return;
lbl-1000:
        // 1 sources

        {
            v12 = this.I;
        }
        
        if (v12 == null) return;
        var1_1.e = this.I[0];
        var1_1.f = this.I[1];
        var1_1.b(new Object[]{true});
        v13 = this;
    
        v13.I = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float[] a(Object[] var1_1) {
        block74: {
            block67: {
                block68: {
                    block76: {
                        block75: {
                            block64: {
                                block65: {
                                    block66: {
                                        block63: {
                                            block62: {
                                                block61: {
                                                    block60: {
                                                        block59: {
                                                            block58: {
                                                                block57: {
                                                                    block56: {
                                                                        block55: {
                                                                            var2_2 = (Long)var1_1[0];
                                                                            v0 = var2_2 = BowAim.K ^ var2_2;
                                                                            var4_3 = v0 ^ 90586916215707L;
                                                                            var6_4 = v0 ^ 3610286809155L;
                                                                            var8_5 = v0 ^ 78168905522991L;
                                                                            var10_6 = v0 ^ 65840370298218L;
                                                                            this.H = null;
                                                                            var12_7 = ZkmStringPool.a("r", (long)-5844639349532621645L, (long)var2_2);
                                                                            
                                                                            v1 = BowAim.l.player;
                                                                            if (var12_7 != null) break block55;
                                                                        
                                                                            {
                                                                                if (!v1.isUsingItem()) break block56;
                                                                            }
                                                                            v1 = BowAim.l.player;
                                                                        }
                                                                        
                                                                        if (v1.getUseItem().getItem() != Items.BOW) break block56;
                                                                        v4 = 1;
                                                                        break block57;
                                                                    
                                                                    }
                                                                    v4 = 0;
                                                                }
                                                                var13_8 = v4;
                                                                
                                                                v6 = BowAim.l.player.getMainHandItem();
                                                                if (var2_2 <= 0L || var12_7 != null) break block58;
                                                            
                                                                {
                                                                    if (v6.getItem() != Items.CROSSBOW) break block59;
                                                                }
                                                                v6 = BowAim.l.player.getMainHandItem();
                                                            }
                                                            
                                                            v9 = CrossbowItem.isCharged((ItemStack)v6);
                                                            if (var12_7 != null) break block60;
                                                            if (v9 == 0) break block59;
                                                        
                                                            v9 = 1;
                                                            break block60;
                                                        }
                                                        v9 = 0;
                                                    }
                                                    var14_9 = v9;
                                                    
                                                    v11 = var13_8;
                                                    if (var12_7 != null) break block61;
                                                    if (v11 != 0) break block62;
                                                
                                                    v11 = var14_9;
                                                }
                                                if (v11 == 0) break block74;
                                            }
                                            var15_10 = 0.0f;
                                            
                                            v13 /* !! */  = var13_8;
                                            v14 = var12_7;
                                            if (var2_2 > 0L) {
                                                if (v14 != null) break block63;
                                                if (v13 /* !! */  == 0) break block64;
                                            }
                                            ** GOTO lbl85
                                        
                                            var15_10 = BowAim.l.player.getUseItem().getUseDuration((LivingEntity)BowAim.l.player) - BowAim.l.player.getTicksUsingItem();
                                            v13 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)FastProjectile.x, (Object)new Object[0], (long)-5976049075620248435L, (long)var2_2);
                                        }
                                        
                                        v14 = var12_7;
lbl85:
                                        // 2 sources

                                        if (v14 != null) break block65;
                                        if (v13 /* !! */  == 0) break block66;
                                    
                                        var15_10 = (float)((double)var15_10 + FastProjectile.x.H.a(new Object[0]) * 10.0);
                                    }
                                    var15_10 /= 20.0f;
                                    var15_10 = (var15_10 * var15_10 + var15_10 * 2.0f) / 3.0f;
                                    
                                    v17 = var15_10;
                                    if (var2_2 < 0L) break block67;
                                    v18 = 1.0f;
                                    if (var12_7 != null) break block68;
                                    cfr_temp_0 = v17 - v18;
                                    v13 /* !! */  = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                
                                }
                                if (v13 /* !! */  < 0) break block75;
                                v20 = 1.0f;
                                if (var2_2 < 0L) break block76;
                                var15_10 = v20;
                                if (var12_7 == null) break block75;
                            }
                            var15_10 = CrossbowItemAccessor.getSpeed((ChargedProjectiles)BowAim.l.player.getMainHandItem().get(DataComponents.CHARGED_PROJECTILES));
                        }
                        v20 = var15_10;
                    }
                    v18 = 3.0f;
                }
                v17 = v20 * v18;
            }
            var16_11 = v17;
            var18_12 = 0.05000000074505806;
            v21 = new Object[1];
            v21[0] = var4_3;
            var20_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)-5827681141415848868L, (long)var2_2);
            var21_14 = var20_13.iterator();
            while (var21_14.hasNext()) {
                block73: {
                    block69: {
                        block70: {
                            block72: {
                                block71: {
                                    var22_15 = (LivingEntity)var21_14.next();
                                    v22 = new Object[4];
                                    v22[3] = var18_12;
                                    v22[2] = var16_11;
                                    v22[1] = var8_5;
                                    v22[0] = var22_15;
                                    var23_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)-6015479833129167478L, (long)var2_2);
                                    
                                    if (var2_2 > 0L && var23_16 == null) {
                                        continue;
                                    }
                                
                                    
                                    v24 = this;
                                    if (var12_7 != null) break block69;
                                
                                    {
                                        if (!v24.F.a().booleanValue()) break block70;
                                        var24_17 = var13_8 != 0 ? (double)var15_10 * 3.0 : (double)var15_10;
                                    }
                                    var26_18 /* !! */  = var22_15.position();
                                    
                                    v28 = this.E.a(new Object[0]);
                                
                                    {
                                        if (v28 <= 0) break block71;
                                        v32 /* !! */  = var22_15 instanceof Player;
                                        if (var2_2 <= 0L) break block72;
                                    }
                                    if (v32 /* !! */ ) {
                                        var27_19 = (Player)var22_15;
                                        v33 = new Object[3];
                                        v33[2] = (int)this.E.a(new Object[0]);
                                        v33[1] = var6_4;
                                        v33[0] = var27_19;
                                        var26_18 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)-5975152377448949624L, (long)var2_2);
                                    }
                                }
                                
                                if (var2_2 <= 0L) break block73;
                                v34 = new Object[6];
                                v34[5] = var26_18 /* !! */ ;
                                v34[4] = var24_17;
                                v34[3] = Float.valueOf((float)var23_16[1]);
                                v34[2] = var10_6;
                                v34[1] = Float.valueOf((float)var23_16[0]);
                                v34[0] = var22_15;
                                v32 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v34, (long)-5904929505759748837L, (long)var2_2);
                            
                            }
                            
                            if (!v32 /* !! */ ) {
                                continue;
                            }
                        
                        }
                        v24 = this;
                    }
                    v24.H = var22_15;
                }
                return var23_16;
            }
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float[] b(Object[] var1_1) {
        block30: {
            block29: {
                block27: {
                    block28: {
                        var2_2 = (LivingEntity)var1_1[0];
                        var3_3 = (Long)var1_1[1];
                        var5_4 = (Double)var1_1[2];
                        var7_5 = (Double)var1_1[3];
                        v0 = var3_3 = BowAim.K ^ var3_3;
                        var9_6 = v0 ^ 75190304786763L;
                        var11_7 = v0 ^ 104958813385370L;
                        var14_8 /* !! */  = var2_2.position();
                        var15_9 /* !! */  = BowAim.l.player.position();
                        var13_10 = ZkmStringPool.a("r", (long)-271632941446867350L, (long)var3_3);
                        
                        v1 = this;
                        if (var13_10 != null) break block27;
                    
                        {
                            if (v1.E.a(new Object[0]) <= 0) break block28;
                            v6 = var2_2;
                        }
                        if (v6 instanceof Player) {
                            var16_11 = (Player)var2_2;
                            v7 = new Object[3];
                            v7[2] = (int)this.E.a(new Object[0]);
                            v7[1] = var11_7;
                            v7[0] = var16_11;
                            var14_8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-15020775395931567L, (long)var3_3);
                            v8 = new Object[3];
                            v8[2] = (int)this.E.a(new Object[0]);
                            v8[1] = var11_7;
                            v8[0] = BowAim.l.player;
                            var15_9 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-15020775395931567L, (long)var3_3);
                        }
                    }
                    v1 = this;
                }
                v9 = new Object[6];
                v9[5] = var9_6;
                v9[4] = var15_9 /* !! */ ;
                v9[3] = var14_8 /* !! */ ;
                v9[2] = var7_5;
                v9[1] = var5_4;
                v9[0] = var2_2;
                var16_12 = (float)(-Math.toDegrees((double)ZkmStringPool.a("\u00fd", (Object)v1, (Object)v9, (long)-269242648600792045L, (long)var3_3)));
                
                if (Float.isNaN(var16_12)) {
                    return null;
                }
            
                var17_13 = var2_2.getX() - var2_2.xo;
                var19_14 = var2_2.getZ() - var2_2.zo;
                var21_15 = BowAim.l.player.distanceTo((Entity)var2_2);
                var21_15 -= var21_15 % 2.0;
                
                v11 = var21_15 / 2.0;
                if (var3_3 >= 0L) {
                    v12 = var17_13;
                    if (var13_10 != null) break block29;
                }
                ** GOTO lbl83
            
                {
                    v11 = v11 * v12;
lbl83:
                    // 2 sources

                    v12 = BowAim.l.player.isSprinting() != false ? 1.3 : 1.1;
                }
            }
            var17_13 = v11 * v12;
            
            v15 = var21_15 / 2.0;
            if (var3_3 >= 0L) {
                v16 = var19_14;
                if (var13_10 != null) break block30;
            }
            ** GOTO lbl99
        
            {
                v15 = v15 * v16;
lbl99:
                // 2 sources

                v16 = BowAim.l.player.isSprinting() != false ? 1.3 : 1.1;
            }
        }
        var19_14 = v15 * v16;
        var23_16 = (float)Math.toDegrees(Math.atan2(var14_8 /* !! */ .z() + var19_14 - var15_9 /* !! */ .z(), var14_8 /* !! */ .x() + var17_13 - var15_9 /* !! */ .x())) - 90.0f;
        return new float[]{var23_16, var16_12};
    }

    private boolean a(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[2];
        float f2 = ((Float)objectArray[3]).floatValue();
        double d = (Double)objectArray[4];
        Vec3 vec3 = (Vec3)objectArray[5];
        long l2 = l = K ^ l;
        long l3 = l2 ^ 0x1B2C6DC9C5D9L;
        long l4 = l2 ^ 0x781CC2377E3DL;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = 0.0;
        objectArray2[8] = 0.6;
        objectArray2[7] = (double)0.05f;
        objectArray2[6] = 0.0;
        objectArray2[5] = d;
        objectArray2[4] = 0.0;
        objectArray2[3] = l3;
        objectArray2[2] = (double)f2;
        objectArray2[1] = (double)f;
        objectArray2[0] = BowAim.l.player;
        this.J.b(objectArray2);
        AABB aABB = livingEntity.getBoundingBox().inflate((double)livingEntity.getPickRadius());
        Vec3 vec32 = livingEntity.position();
        CallSite callSite = ZkmStringPool.a("r", (long)5656393308884788271L, (long)l);
        AABB aABB2 = aABB.move(vec3.x - vec32.x, vec3.y - vec32.y, vec3.z - vec32.z);
        for (int i = 0; i < 200; ++i) {
            HitResult hitResult;
            block7: {
                Vec3 vec33 = new Vec3(this.J.d.x, this.J.d.y, this.J.d.z);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                hitResult = this.J.a(objectArray3);
                Vec3 vec34 = new Vec3(this.J.d.x, this.J.d.y, this.J.d.z);
                
                boolean bl;
                
                bl = aABB2.clip(vec33, vec34).isPresent();
            
                if (!bl) break block7;
            
                return true;
            }
            
            if (hitResult == null) continue;
            return false;
        
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Vec3 a(Object[] var1_1) {
        block26: {
            block24: {
                block25: {
                    var4_2 = (Player)var1_1[0];
                    var2_3 = (Long)var1_1[1];
                    var5_4 = (Integer)var1_1[2];
                    var6_5 = (var2_3 = BowAim.K ^ var2_3) ^ 62681615883188L;
                    var8_6 = ZkmStringPool.a("r", (long)-8982795491355416314L, (long)var2_3);
                    
                    cfr_temp_0 = var4_2.xo - var4_2.getX();
                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    if (var8_6 != null) break block24;
                
                    {
                        if (v0 != false) break block25;
                        cfr_temp_1 = var4_2.yo - var4_2.getY();
                        ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) != false) goto lbl36
                    }
lbl-1000:
                    // 1 sources

                    {
                        cfr_temp_2 = var4_2.zo - var4_2.getZ();
                        if ((cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1)) == 0) {
                            return new Vec3(var4_2.getX(), var4_2.getY(), var4_2.getZ());
                        }
                    }
                }
                v0 = var5_4;
            }
            v7 = new Object[3];
            v7[2] = var6_5;
            v7[1] = var4_2;
            v7[0] = (int)v0;
            var9_7 = ClientComponent100.a(v7);
            
            v8 /* !! */  = var9_7;
            if (var8_6 != null) break block26;
        
            {
                if (v8 /* !! */  == null) return var4_2.position();
            }
            v8 /* !! */  = var9_7.getFirst();
        }
        var10_8 = ((LocalPlayer)v8 /* !! */ ).position();
        return new Vec3(var10_8.x, var10_8.y, var10_8.z);
    }

    private float a(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        Vec3 vec3 = (Vec3)objectArray[3];
        Vec3 vec32 = (Vec3)objectArray[4];
        long l = (Long)objectArray[5];
        long l2 = (l = K ^ l) ^ 0x3DD0EA475D13L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        double d3 = vec3.y() + (double)(livingEntity.getEyeHeight(livingEntity.getPose()) / ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8839764064183336807L, (long)l)) - (vec32.y() + (double)BowAim.l.player.getEyeHeight(BowAim.l.player.getPose()));
        double d4 = vec3.x() - vec32.x();
        double d5 = vec3.z() - vec32.z();
        double d6 = Math.sqrt(d4 * d4 + d5 * d5);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = d3;
        objectArray3[2] = d6;
        objectArray3[1] = d2;
        objectArray3[0] = d;
        return (float)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)8851577548177190942L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private float b(Object[] objectArray) {
        FeetBodyMode2 feetBodyMode2;
        Enum enum_;
        long l;
        block7: {
            block8: {
                l = (Long)objectArray[0];
                l = K ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1701640525889879502L, (long)l);
                
                enum_ = this.z.a();
                feetBodyMode2 = FeetBodyMode2.Feet;
                if (callSite != null) break block7;
            
                if (enum_ != feetBodyMode2) break block8;
                return 10.0f;
            }
            enum_ = this.z.a();
            feetBodyMode2 = FeetBodyMode2.Body;
        }
        
        if (enum_ != feetBodyMode2) return 1.0f;
        return 2.0f;
    
    }

    private float c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        double d5 = d2 * (d3 * d3);
        d4 = 2.0 * d4 * (d * d);
        d4 = d2 * (d5 + d4);
        d4 = Math.sqrt(d * d * d * d - d4);
        d = d * d - d4;
        d4 = Math.atan2(d * d + d4, d2 * d3);
        d = Math.atan2(d, d2 * d3);
        return (float)Math.min(d4, d);
    }

    /*
     * Exception decompiling
     */
    private List c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [18[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    private static /* synthetic */ Double lambda$getTargets$2(LivingEntity livingEntity) {
        return livingEntity.distanceTo((Entity)BowAim.l.player);
    }

    private static /* synthetic */ Double lambda$getTargets$1(LivingEntity livingEntity) {
        Object[] objectArray = new Object[2];
        objectArray[1] = livingEntity.getEyePosition();
        objectArray[0] = BowAim.l.player.getEyePosition();
        return VectorHelper.a(objectArray).c(new Object[]{new ClientComponent11((Entity)BowAim.l.player)});
    }

    private static /* synthetic */ Float lambda$getTargets$0(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.getHealth() + livingEntity.getAbsorptionAmount());
    }

    static {
        K = 29846412316150L;
        N = new HashMap(13);
        x = new BowAim();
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

