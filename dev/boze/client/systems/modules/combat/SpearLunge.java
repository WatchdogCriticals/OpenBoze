/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.boss.enderdragon.EnderDragonPart
 *  net.minecraft.world.entity.projectile.ProjectileUtil
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.component.AttackRange
 *  net.minecraft.world.item.component.KineticWeapon
 *  net.minecraft.world.item.component.KineticWeapon$Condition
 *  net.minecraft.world.item.component.PiercingWeapon
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.state.ModuleState17;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.boss.enderdragon.EnderDragonPart;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SpearLunge
extends Module {
    public static final SpearLunge x;
    public static boolean y;
    private final SliderOption z;
    private final ValueSetting2 A;
    private final ToggleOption B;
    private final SliderOption C;
    private final SliderOption D;
    private final SliderOption E;
    private final TargetComponent1 F;
    private Entity G;
    private float[] H;
    private Vec3 I;
    private boolean J;
    private boolean K;
    private static final long L;
    private static final Map O;

    private SpearLunge() {
        long l = L ^ 0x7CC0FF85DFA4L;
        long l2 = l ^ 0x38FE85BC7792L;
        super("SpearLunge", "Automatically lunges at enemies with a spear", HudGraphMode.Combat, l2);
        this.z = new SliderOption("Range", 12.0, 0.0, 64.0, 1.0, "How far in blocks a target can be selected from");
        this.A = new ValueSetting2("FOV", 180, 1, 180, 1, "Only target entities within this FOV of your camera");
        this.B = new ToggleOption("AutoCharge", true, "Hold use to charge the spear automatically when a target is present");
        this.C = new SliderOption("Strength", 4.0, 0.0, 10.0, 0.1, "Lunge speed toward the target, in blocks per tick");
        this.D = new SliderOption("MinDistance", 2.0, 0.0, 10.0, 0.1, "Only start a lunge when the horizontal gap to the target hitbox is at least this\nOnce a lunge starts it ignores this and goes all the way to the target\n");
        this.E = new SliderOption("ReadyDelay", 100.0, 0.0, 100.0, 1.0, "Wait this % of the spear's charge time before lunging");
        this.F = new TargetComponent1();
        this.J = false;
        this.K = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = L ^ l;
            
            if (!y) return;
        
            if (SpearLunge.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lH.a>" + SpearLunge.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lH.a>" + string);
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-498228464040923949L, (long)l);
    }

    @Override
    public void l() {
        long l = L ^ 0x47780DF2687AL;
        long l2 = l ^ 0x4FD6BD91B4ADL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)370454694115922195L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)523449806208815749L, (long)l);
    }

    private void b(Object[] objectArray) {
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = false;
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
        long l;
        block5: {
            l = (Long)objectArray[0];
            CallSite callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l);
            
            entity = this.G;
            if (callSite != null) break block5;
        
            {
                if (entity == null) return "";
            }
            entity = this.G;
        }
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)entity.getName(), (long)-5157826982340674212L, (long)l);
        return callSite;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper3 var1_1) {
        block86: {
            block84: {
                block85: {
                    block82: {
                        block83: {
                            block80: {
                                block81: {
                                    block78: {
                                        block79: {
                                            block76: {
                                                block77: {
                                                    block74: {
                                                        block75: {
                                                            v0 = var2_2 = SpearLunge.L ^ 39629261389899L;
                                                            var4_3 = v0 ^ 74061391459554L;
                                                            var6_4 = v0 ^ 30661159431067L;
                                                            var8_5 = v0 ^ 13367720485081L;
                                                            var10_6 = v0 ^ 84958540537912L;
                                                            var12_7 = v0 ^ 9107739869702L;
                                                            var14_8 = v0 ^ 90369591515551L;
                                                            var16_9 = v0 ^ 17603561928203L;
                                                            var18_10 = v0 ^ 19408878592451L;
                                                            var20_11 = v0 ^ 7131639184571L;
                                                            var22_12 = v0 ^ 83282637153705L;
                                                            var24_13 = v0 ^ 58484239118752L;
                                                            var26_14 = v0 ^ 97591708251201L;
                                                            var28_15 = v0 ^ 40757652045121L;
                                                            var30_16 = ZkmStringPool.a("r", (long)3232905772655314573L, (long)var2_2);
                                                            
                                                            if (var30_16 != null) break block74;
                                                        
                                                            {
                                                                v3 = new Object[1];
                                                                v3[0] = var22_12;
                                                                if (ClientComponent80.a(v3)) break block75;
                                                                return;
                                                            }
                                                        }
                                                        this.H = null;
                                                        this.I = null;
                                                    }
                                                    
                                                    v4 = this.G;
                                                    if (var30_16 != null) break block76;
                                                
                                                    {
                                                        if (v4 == null) break block77;
                                                        v11 = this;
                                                    }
                                                    v12 = new Object[2];
                                                    v12[1] = var24_13;
                                                    v12[0] = this.G;
                                                    if (ZkmStringPool.a("\u00fd", (Object)v11, (Object)v12, (long)3439427231039857559L, (long)var2_2) == false) {
                                                        if (this.J) {
                                                            v13 = new Object[2];
                                                            v13[1] = "disable: target lost mid-lunge";
                                                            v13[0] = var14_8;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)3174305304355156490L, (long)var2_2);
                                                            v14 = new Object[2];
                                                            v14[1] = var6_4;
                                                            v14[0] = false;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)3188323989053251163L, (long)var2_2);
                                                            return;
                                                        }
                                                        this.G = null;
                                                    }
                                                }
                                                v4 = this.G;
                                            }
                                            
                                            if (var30_16 != null) break block78;
                                        
                                            {
                                                if (v4 != null) break block79;
                                                v19 = new Object[1];
                                                v19[0] = var4_3;
                                                this.G = ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)3184213345138131084L, (long)var2_2);
                                                ** if (this.G == null) goto lbl105
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                v20 = new Object[2];
                                                v20[1] = "target -> " + (String)ZkmStringPool.a("\u00fd", (Object)this.G.getName(), (long)3248162456553662500L, (long)var2_2);
                                                v20[0] = var14_8;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)3174305304355156490L, (long)var2_2);
                                            }
                                        }
                                        
                                        v4 = this.G;
                                    
                                    }
                                    if (v4 == null) {
                                        return;
                                    }
                                    
                                    v22 /* !! */  = this.J;
                                    if (var30_16 != null) break block80;
                                
                                    {
                                        if (v22 /* !! */ ) break block81;
                                        v27 = new Object[1];
                                        v27[0] = var16_9;
                                        cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)3359018704341198551L, (long)var2_2) - this.D.a(new Object[0]);
                                        ** if ((cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1)) >= 0) goto lbl147
                                    }
lbl-1000:
                                    // 1 sources

                                    {
                                        v28 = new Object[2];
                                        v28[1] = "disable: target inside MinDistance, cannot lunge";
                                        v28[0] = var14_8;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)3174305304355156490L, (long)var2_2);
                                        v29 = new Object[2];
                                        v29[1] = var6_4;
                                        v29[0] = false;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)3188323989053251163L, (long)var2_2);
                                        return;
                                    }
                                }
                                v30 = new Object[1];
                                v30[0] = var12_7;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)3437350683773847861L, (long)var2_2);
                                v31 = new Object[1];
                                v31[0] = var8_5;
                                v22 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)3228091877089426205L, (long)var2_2);
                            }
                            if (!v22 /* !! */ ) {
                                return;
                            }
                            var31_17 = SpearLunge.l.player.getEyePosition();
                            var32_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.G}, (long)3233149165039923729L, (long)var2_2);
                            
                            v32 = new Object[3];
                            v32[2] = var18_10;
                            v32[1] = var32_18;
                            v32[0] = var31_17;
                            this.H = ClientComponent102.b(v32);
                            v33 /* !! */  = this.J;
                            if (var30_16 != null) break block82;
                        
                            {
                                if (v33 /* !! */  == 0) break block83;
                                v38 = new Object[2];
                                v38[1] = var10_6;
                                v38[0] = this.G;
                                ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)3382114269075592551L, (long)var2_2) == false) goto lbl200
                            }
lbl-1000:
                            // 1 sources

                            {
                                v39 = new Object[2];
                                v39[1] = "disable: predicted spear hit";
                                v39[0] = var14_8;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)3174305304355156490L, (long)var2_2);
                                v40 = new Object[2];
                                v40[1] = var6_4;
                                v40[0] = false;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v40, (long)3188323989053251163L, (long)var2_2);
                                return;
                            }
                        }
                        v41 = new Object[1];
                        v41[0] = var28_15;
                        v33 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)3299951325007322201L, (long)var2_2);
                    }
                    var33_19 = v33 /* !! */ ;
                    
                    v42 = SpearLunge.l.player;
                    if (var30_16 != null) break block84;
                
                    {
                        if (v42.getTicksUsingItem() > var33_19) break block85;
                    }
                    v45 = new Object[2];
                    v45[1] = "charging " + SpearLunge.l.player.getTicksUsingItem() + "/" + var33_19;
                    v45[0] = var14_8;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v45, (long)3174305304355156490L, (long)var2_2);
                    return;
                }
                this.J = true;
                v42 = SpearLunge.l.player;
            }
            var34_20 = v42.getAttackRangeWith(SpearLunge.l.player.getUseItem());
            var35_21 = var34_20.effectiveMinRange((Entity)SpearLunge.l.player);
            var37_22 = var34_20.effectiveMaxRange((Entity)SpearLunge.l.player);
            var39_23 = Math.min(var35_21 + 0.3, var37_22 - 0.25);
            var41_24 = var31_17.y - var32_18.y;
            var43_25 = Math.sqrt(Math.max(0.04, var39_23 * var39_23 - var41_24 * var41_24));
            v46 = new Object[1];
            v46[0] = var20_11;
            var45_26 = Math.max(0.0, (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)3289308404657971171L, (long)var2_2) - var43_25));
            var47_27 = Math.min(this.C.a(new Object[0]), var45_26);
            
            if (var30_16 != null) return;
        
            {
                if (!(var47_27 <= 0.001)) break block86;
            }
            v49 = new Object[2];
            v49[1] = "disable: reached standoff, nothing more to do";
            v49[0] = var14_8;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v49, (long)3174305304355156490L, (long)var2_2);
            v50 = new Object[2];
            v50[1] = var6_4;
            v50[0] = false;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v50, (long)3188323989053251163L, (long)var2_2);
            return;
        }
        v51 = new Object[1];
        v51[0] = var26_14;
        this.I = ZkmStringPool.a("\u00fd", (Object)this, (Object)v51, (long)3435821328558940317L, (long)var2_2).scale(var47_27);
        var49_28 = String.format("%.2f", new Object[]{var47_27});
        var50_29 = String.format("%.2f", new Object[]{var43_25});
        var51_30 = String.format("%.2f", new Object[]{var45_26});
        v52 = new Object[2];
        v52[1] = "dash: gap=" + var51_30 + " hStop=" + var50_29 + " speed=" + var49_28;
        v52[0] = var14_8;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)3174305304355156490L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState17 moduleState17) {
        ModuleState17 moduleState172;
        long l;
        block11: {
            block12: {
                l = L ^ 0x3D526AD6F1C5L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7110181111074605309L, (long)l);
                
                if (this.I == null) return;
            
                {
                    moduleState172 = moduleState17;
                    if (callSite != null) break block11;
                    if (!moduleState172.f) break block12;
                    return;
                }
            }
            moduleState172 = moduleState17;
        }
        
        if (moduleState172.d != MoverType.SELF) {
            return;
        }
    
        Vec3 vec3 = this.I;
        this.I = null;
        moduleState17.e = new Vec3(vec3.x, moduleState17.e.y, vec3.z);
        moduleState17.f = true;
        SpearLunge.l.player.setDeltaMovement(vec3.x, SpearLunge.l.player.getDeltaMovement().y, vec3.z);
    }

    @EventHandler(priority=20)
    private void a(ClientComponent5 clientComponent5) {
        long l = L ^ 0x40864E56BDL;
        long l2 = l ^ 0x1CA5CF6BBEF1L;
        
        Object[] objectArray = new Object[3];
        objectArray[2] = true;
        objectArray[1] = l2;
        objectArray[0] = NCPGrimMode4.NCP;
        if (clientComponent5.b(objectArray)) {
            return;
        }
    
        
        if (this.H == null) {
            return;
        }
    
        clientComponent5.e = this.H[0];
        clientComponent5.f = this.H[1];
        clientComponent5.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        int n;
        int n2;
        KineticWeapon kineticWeapon;
        ItemStack itemStack;
        long l;
        Entity entity2;
        block26: {
            block27: {
                int n3;
                block25: {
                    boolean bl;
                    entity2 = (Entity)objectArray[0];
                    l = (Long)objectArray[1];
                    l = L ^ l;
                    itemStack = SpearLunge.l.player.getUseItem();
                    kineticWeapon = (KineticWeapon)itemStack.get(DataComponents.KINETIC_WEAPON);
                    CallSite callSite = ZkmStringPool.a("r", (long)7286797904106049359L, (long)l);
                    
                    if (kineticWeapon == null) return false;
                
                    
                    bl = kineticWeapon.damageConditions().isEmpty();
                
                    {
                        if (!bl) break block25;
                        return false;
                    }
                }
                n2 = SpearLunge.l.player.getTicksUsingItem();
                
                n = n2;
                if (l <= 0L) break block26;
                n3 = kineticWeapon.delayTicks();
            
                {
                    if (n >= n3) break block27;
                    return false;
                }
            }
            n = n2 - kineticWeapon.delayTicks();
        }
        n2 = n;
        Vec3 vec3 = SpearLunge.l.player.getLookAngle();
        double d = vec3.dot(KineticWeapon.getMotion((Entity)SpearLunge.l.player));
        AttackRange attackRange = SpearLunge.l.player.getAttackRangeWith(itemStack);
        Collection collection = (Collection)ProjectileUtil.getHitEntitiesAlong((Entity)SpearLunge.l.player, (AttackRange)attackRange, entity -> PiercingWeapon.canHitEntity((Entity)SpearLunge.l.player, (Entity)entity), (ClipContext.Block)ClipContext.Block.COLLIDER).map(blockHitResult -> List.of(), (Function<Collection, Collection>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$predictsSpearHit$2(java.util.Collection ), (Ljava/util/Collection;)Ljava/util/Collection;)());
        Iterator iterator = collection.iterator();
        while (iterator.hasNext()) {
            Entity entity3;
            Entity entity4;
            block28: {
                boolean bl;
                EntityHitResult entityHitResult = (EntityHitResult)iterator.next();
                entity4 = entityHitResult.getEntity();
                
                entity3 = entity4;
                if (l < 0L) break block28;
            
                {
                    bl = entity3 instanceof EnderDragonPart;
                }
                if (bl) {
                    EnderDragonPart enderDragonPart = (EnderDragonPart)entity4;
                    entity4 = enderDragonPart.parentMob;
                }
                entity3 = entity4;
            }
            
            if (entity3 != entity2) {
                continue;
            }
        
            double d2 = vec3.dot(KineticWeapon.getMotion((Entity)entity4));
            double d3 = Math.max(0.0, d - d2);
            if (((KineticWeapon.Condition)kineticWeapon.damageConditions().get()).test(n2, d, d3, 1.0)) return true;
        }
        return false;
        catch (MatchException matchException) {
            throw ZkmStringPool.a("r", (Object)matchException, (long)7445426484439594019L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l;
        long l2;
        block16: {
            SpearLunge spearLunge;
            block15: {
                boolean bl;
                l2 = (Long)objectArray[0];
                l = (l2 = L ^ l2) ^ 0x1715FF747760L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4097803857466888847L, (long)l2);
                
                bl = this.B.a();
            
                {
                    if (bl) break block15;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4113679442419510562L, (long)l2);
                return;
            }
            boolean bl = SpearLunge.l.player.getMainHandItem().has(DataComponents.KINETIC_WEAPON);
            
            spearLunge = this;
        
            {
                if (spearLunge.G == null || !bl) break block16;
            }
            SpearLunge.l.options.keyUse.setDown(true);
            this.K = true;
            return;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-4113679442419510562L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        block6: {
            block5: {
                SpearLunge spearLunge;
                long l = (Long)objectArray[0];
                l = L ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2757458654570220565L, (long)l);
                
                spearLunge = this;
                if (callSite != null) break block5;
            
                {
                    if (!spearLunge.K) break block6;
                }
                SpearLunge.l.options.keyUse.setDown(false);
                spearLunge = this;
            }
            spearLunge.K = false;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double a(Object[] objectArray) {
        Entity entity;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                l = L ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8299207570248325500L, (long)l);
                
                entity = this.G;
                if (callSite != null) break block5;
            
                if (entity != null) break block6;
                return Double.MAX_VALUE;
            }
            entity = this.G;
        }
        AABB aABB = entity.getBoundingBox();
        double d = SpearLunge.l.player.getX();
        double d2 = SpearLunge.l.player.getZ();
        double d3 = Math.max(Math.max(aABB.minX - d, d - aABB.maxX), 0.0);
        double d4 = Math.max(Math.max(aABB.minZ - d2, d2 - aABB.maxZ), 0.0);
        return Math.sqrt(d3 * d3 + d4 * d4);
    }

    private Vec3 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = L ^ l;
        Vec3 vec3 = this.G.getBoundingBox().getCenter();
        double d = vec3.x - SpearLunge.l.player.getX();
        double d2 = vec3.z - SpearLunge.l.player.getZ();
        double d3 = Math.sqrt(d * d + d2 * d2);
        
        if (d3 < 1.0E-4) {
            return Vec3.ZERO;
        }
    
        return new Vec3(d / d3, 0.0, d2 / d3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double b(Object[] objectArray) {
        Entity entity;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                l = L ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5071999659321486388L, (long)l);
                
                entity = this.G;
                if (callSite != null) break block5;
            
                if (entity != null) break block6;
                return Double.MAX_VALUE;
            }
            entity = this.G;
        }
        Vec3 vec3 = entity.getBoundingBox().getCenter();
        double d = vec3.x - SpearLunge.l.player.getX();
        double d2 = vec3.z - SpearLunge.l.player.getZ();
        return Math.sqrt(d * d + d2 * d2);
    }

    private Vec3 b(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        AABB aABB = entity.getBoundingBox();
        double d = Math.min(0.1, (aABB.maxY - aABB.minY) * 0.2);
        double d2 = Mth.clamp((double)SpearLunge.l.player.getEyePosition().y, (double)(aABB.minY + d), (double)(aABB.maxY - d));
        Vec3 vec3 = aABB.getCenter();
        return new Vec3(vec3.x, d2, vec3.z);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ItemStack a(Object[] objectArray) {
        ItemStack itemStack;
        ItemStack itemStack2;
        CallSite callSite;
        long l;
        block10: {
            block11: {
                l = (Long)objectArray[0];
                l = L ^ l;
                ItemStack itemStack3 = SpearLunge.l.player.getUseItem();
                callSite = ZkmStringPool.a("r", (long)-1274930383888071650L, (long)l);
                
                itemStack2 = itemStack3;
                if (callSite != null) break block10;
            
                {
                    if (!itemStack2.has(DataComponents.ATTACK_RANGE)) break block11;
                    return itemStack3;
                }
            }
            itemStack2 = SpearLunge.l.player.getMainHandItem();
        }
        ItemStack itemStack4 = itemStack2;
        
        itemStack = itemStack4;
        if (callSite != null) return itemStack;
    
        {
            if (!itemStack.has(DataComponents.ATTACK_RANGE)) return null;
        }
        itemStack = itemStack4;
        return itemStack;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        boolean bl;
        Vec3 vec3;
        Vec3 vec32;
        AttackRange attackRange;
        long l;
        Entity entity;
        block43: {
            BlockHitResult blockHitResult;
            block44: {
                double d;
                Vec3 vec33;
                Vec3 vec34;
                double d2;
                double d3;
                double d4;
                double d5;
                block42: {
                    double d6;
                    Vec3 vec35;
                    double d7;
                    double d8;
                    double d9;
                    Vec3 vec36;
                    Vec3 vec37;
                    double d10;
                    CallSite callSite;
                    block39: {
                        double d11;
                        double d12;
                        block40: {
                            double d13;
                            block41: {
                                AttackRange attackRange2;
                                block37: {
                                    block38: {
                                        Object object;
                                        block35: {
                                            CallSite callSite2;
                                            block36: {
                                                entity = (Entity)objectArray[0];
                                                l = (Long)objectArray[1];
                                                long l2 = (l = L ^ l) ^ 0x79385C38423EL;
                                                Object[] objectArray2 = new Object[1];
                                                objectArray2[0] = l2;
                                                callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4310140384629909149L, (long)l);
                                                callSite = ZkmStringPool.a("r", (long)-4212339738351898662L, (long)l);
                                                
                                                object = callSite2;
                                                if (callSite != null) break block35;
                                            
                                                {
                                                    if (object != null) break block36;
                                                    return false;
                                                }
                                            }
                                            object = callSite2.get(DataComponents.ATTACK_RANGE);
                                        }
                                        attackRange = (AttackRange)object;
                                        
                                        attackRange2 = attackRange;
                                        if (callSite != null) break block37;
                                    
                                        {
                                            if (attackRange2 != null) break block38;
                                            return false;
                                        }
                                    }
                                    attackRange2 = attackRange;
                                }
                                d5 = attackRange2.effectiveMinRange((Entity)SpearLunge.l.player);
                                d4 = attackRange.effectiveMaxRange((Entity)SpearLunge.l.player);
                                d10 = Math.min(d4 - 0.25, (d5 + d4) * 0.5);
                                vec37 = SpearLunge.l.player.getEyePosition();
                                vec36 = entity.getBoundingBox().getCenter();
                                d13 = vec36.x - vec37.x;
                                d9 = vec36.z - vec37.z;
                                d8 = Math.sqrt(d13 * d13 + d9 * d9);
                                
                                d7 = d8;
                                if (l < 0L) break block39;
                                d12 = 1.0E-4;
                                if (callSite != null) break block40;
                            
                                {
                                    if (!(d7 < d12)) break block41;
                                    return false;
                                }
                            }
                            d11 = d13;
                            d12 = d8;
                        }
                        d7 = d11 / d12;
                    }
                    d3 = d7;
                    d2 = d9 / d8;
                    double d14 = vec37.y - vec36.y;
                    double d15 = Math.sqrt(Math.max(0.0, d10 * d10 - d14 * d14));
                    
                    vec35 = d8 > d15 ? new Vec3(vec36.x - d3 * d15, vec37.y, vec36.z - d2 * d15) : vec37;
                
                    vec34 = vec35;
                    vec33 = vec36.subtract(vec34);
                    d = vec33.length();
                    
                    double d16 = d - 1.0E-4;
                    d6 = d16 == 0.0 ? 0 : (d16 < 0.0 ? -1 : 1);
                    if (callSite != null) return (boolean)d6;
                    if (d6 >= 0) break block42;
                
                    d6 = 0.0;
                    return (boolean)d6;
                }
                Vec3 vec38 = vec33.scale(1.0 / d);
                Vec3 vec39 = new Vec3(d3, 0.0, d2).scale(this.C.a(new Object[0]).doubleValue());
                vec32 = vec34.add(vec38.scale(d5));
                double d17 = vec39.dot(vec38);
                vec3 = vec34.add(vec38.scale(d4 + Math.max(0.0, d17)));
                blockHitResult = SpearLunge.l.level.clipIncludingBorder(new ClipContext(vec34, vec3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)SpearLunge.l.player));
                
                if (l >= 0L && blockHitResult.getType() == HitResult.Type.MISS) break block43;
            
                {
                    Vec3 vec310 = vec34;
                    if (!(vec310.distanceToSqr(blockHitResult.getLocation()) < vec34.distanceToSqr(vec32))) break block44;
                    return false;
                }
            }
            vec3 = blockHitResult.getLocation();
        }
        AABB aABB = entity.getBoundingBox().inflate((double)attackRange.hitboxMargin());
        
        bl = aABB.contains(vec32);
    
        {
            if (bl) return true;
            if (!aABB.clip(vec32, vec3).isPresent()) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Entity a(Object[] var1_1) {
        block43: {
            block44: {
                block42: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = SpearLunge.L ^ var2_2;
                    var4_3 = v0 ^ 30140321127955L;
                    var6_4 = v0 ^ 24890539646389L;
                    var8_5 = ZkmStringPool.a("r", (long)-5636846432238330987L, (long)var2_2);
                    
                    v1 = SpearLunge.l;
                    if (var8_5 != null) break block42;
                
                    {
                        if (v1.player == null) return null;
                    }
                    v1 = SpearLunge.l;
                }
                
                if (var8_5 != null) break block43;
            
                {
                    if (v1.level != null) break block44;
                    return null;
                }
            }
            v1 = SpearLunge.l;
        }
        var9_6 = v1.player.getEyePosition();
        var10_7 = SpearLunge.l.player.getViewVector(1.0f);
        var11_8 = null;
        var12_9 = 1.7976931348623157E308;
        var14_10 = SpearLunge.l.level.entitiesForRendering().iterator();
        block29: while (true) {
            v6 = var14_10.hasNext();
            while (v6) {
                block57: {
                    block55: {
                        block56: {
                            block53: {
                                block54: {
                                    block51: {
                                        block52: {
                                            block49: {
                                                block50: {
                                                    block47: {
                                                        block48: {
                                                            block46: {
                                                                block45: {
                                                                    var15_11 = (Entity)var14_10.next();
                                                                    
                                                                    v7 = var15_11;
                                                                    if (var2_2 < 0L) return v7;
                                                                    v8 = var8_5;
                                                                    if (var2_2 > 0L) {
                                                                        if (v8 != null) return v7;
                                                                    }
                                                                    ** GOTO lbl56
                                                                
                                                                    {
                                                                        v8 = var8_5;
lbl56:
                                                                        // 2 sources

                                                                        if (v8 != null) break block45;
                                                                    }
                                                                    v6 = v7 instanceof LivingEntity;
                                                                    if (var2_2 < 0L) continue;
                                                                    if (!v6) continue block29;
                                                                    v11 = var15_11;
                                                                }
                                                                var16_12 = (LivingEntity)v11;
                                                                
                                                                if (var2_2 > 0L && var15_11 == SpearLunge.l.player) {
                                                                    continue block29;
                                                                }
                                                            
                                                                
                                                                v13 /* !! */  = var16_12.isAlive();
                                                                v14 = var8_5;
                                                                if (var2_2 >= 0L) {
                                                                    if (v14 != null) break block46;
                                                                    if (v13 /* !! */  == 0) continue block29;
                                                                }
                                                                ** GOTO lbl84
                                                            
                                                                cfr_temp_0 = var16_12.getHealth() + var16_12.getAbsorptionAmount() - 0.0f;
                                                                v13 /* !! */  = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                            }
                                                            
                                                            v14 = var8_5;
lbl84:
                                                            // 2 sources

                                                            if (var2_2 > 0L) {
                                                                if (v14 != null) break block47;
                                                                if (v13 /* !! */  > 0) break block48;
                                                            }
                                                            ** GOTO lbl101
                                                        
                                                            if (var2_2 >= 0L) continue block29;
                                                        }
                                                        v17 = new Object[2];
                                                        v17[1] = var15_11;
                                                        v17[0] = var4_3;
                                                        v13 /* !! */  = (int)this.F.b(v17);
                                                    }
                                                    
                                                    v14 = var8_5;
lbl101:
                                                    // 2 sources

                                                    if (v14 != null) break block49;
                                                    if (v13 /* !! */  != 0) break block50;
                                                
                                                    if (var2_2 > 0L) continue block29;
                                                }
                                                v19 = new Object[2];
                                                v19[1] = var6_4;
                                                v19[0] = var15_11;
                                                v13 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-5724580516735540130L, (long)var2_2);
                                            }
                                            if (v13 /* !! */  == 0) continue block29;
                                            var17_13 = var15_11.getBoundingBox().getCenter();
                                            var18_14 = var9_6.distanceTo(var17_13);
                                            
                                            cfr_temp_1 = var18_14 - this.z.a(new Object[0]);
                                            v20 /* !! */  = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                            v21 = var8_5;
                                            if (var2_2 > 0L) {
                                                if (v21 != null) break block51;
                                                if (v20 /* !! */  <= 0) break block52;
                                            }
                                            ** GOTO lbl139
                                        
                                            if (var2_2 >= 0L) continue block29;
                                        }
                                        v23 = new Object[3];
                                        v23[2] = var17_13;
                                        v23[1] = var9_6;
                                        v23[0] = var10_7;
                                        cfr_temp_2 = ZkmStringPool.a("r", (Object)v23, (long)-5571749293160095040L, (long)var2_2) - (double)this.A.a(new Object[0]).intValue();
                                        v20 /* !! */  = cfr_temp_2 == 0 ? 0 : (cfr_temp_2 > 0 ? 1 : -1);
                                    }
                                    
                                    v21 = var8_5;
lbl139:
                                    // 2 sources

                                    if (v21 != null) break block53;
                                    if (v20 /* !! */  <= 0) break block54;
                                
                                    if (var2_2 >= 0L) continue block29;
                                }
                                
                                if (var2_2 <= 0L) break block55;
                                v25 = var18_14;
                                if (var8_5 != null) break block56;
                                cfr_temp_3 = v25 - var12_9;
                                v20 /* !! */  = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                            
                            }
                            if (v20 /* !! */  >= 0) break block57;
                            v25 = var18_14;
                        }
                        var12_9 = v25;
                    }
                    var11_8 = var15_11;
                }
                if (var8_5 != null) break block29;
                continue block29;
            }
            break;
        }
        v7 = var11_8;
        return v7;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block21: {
            block22: {
                block20: {
                    block19: {
                        var2_2 = (Entity)var1_1[0];
                        var3_3 = (Long)var1_1[1];
                        v0 = var3_3 = SpearLunge.L ^ var3_3;
                        var5_4 = v0 ^ 119858469772113L;
                        var7_5 = v0 ^ 106413878139127L;
                        var9_6 = ZkmStringPool.a("r", (long)8396838781635813079L, (long)var3_3);
                        
                        v1 = var2_2;
                        if (var9_6 != null) break block19;
                        if (v1 == null) return false;
                    
                        v1 = var2_2;
                    }
                    
                    v3 = v1.isAlive();
                    if (var9_6 != null) return v3;
                
                    {
                        if (v3 == false) return false;
                        v7 = new Object[2];
                        v7[1] = var2_2;
                        v7[0] = var5_4;
                        v8 /* !! */  = this.F.b(v7);
                        v9 = var9_6;
                        if (var3_3 < 0L) ** GOTO lbl49
                        if (v9 != null) break block20;
                    }
                    if (!v8 /* !! */ ) {
                        return false;
                    }
                    v10 = new Object[2];
                    v10[1] = var7_5;
                    v10[0] = var2_2;
                    v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)8488232182575980828L, (long)var3_3);
                }
                
                v9 = var9_6;
lbl49:
                // 2 sources

                if (var3_3 > 0L) {
                    if (v9 != null) break block21;
                }
                ** GOTO lbl66
            
                {
                    if (v8 /* !! */ ) break block22;
                    return false;
                }
            }
            cfr_temp_0 = SpearLunge.l.player.getEyePosition().distanceTo(var2_2.getBoundingBox().getCenter()) - this.z.a(new Object[0]);
            v8 /* !! */  = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        }
        
        v9 = var9_6;
lbl66:
        // 2 sources

        if (v9 != null) return v8 /* !! */ ;
        if (v8 /* !! */  > false) return false;
        return true;
    
    }

    private static double c(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        Vec3 vec33 = (Vec3)objectArray[2];
        Vec3 vec34 = vec33.subtract(vec32).normalize();
        double d = Mth.clamp((double)vec3.dot(vec34), (double)-1.0, (double)1.0);
        return Math.toDegrees(Math.acos(d));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        int n;
        block12: {
            block10: {
                KineticWeapon kineticWeapon;
                block9: {
                    ItemStack itemStack;
                    CallSite callSite;
                    long l;
                    block11: {
                        LocalPlayer localPlayer;
                        block7: {
                            block8: {
                                l = (Long)objectArray[0];
                                l = L ^ l;
                                callSite = ZkmStringPool.a("r", (long)8675762759082922550L, (long)l);
                                
                                localPlayer = SpearLunge.l.player;
                                if (callSite != null) break block7;
                            
                                {
                                    if (!localPlayer.isUsingItem()) break block8;
                                }
                                itemStack = SpearLunge.l.player.getUseItem();
                                break block11;
                            }
                            localPlayer = SpearLunge.l.player;
                        }
                        itemStack = localPlayer.getMainHandItem();
                    }
                    ItemStack itemStack2 = itemStack;
                    KineticWeapon kineticWeapon2 = (KineticWeapon)itemStack2.get(DataComponents.KINETIC_WEAPON);
                    
                    kineticWeapon = kineticWeapon2;
                    if (callSite != null) break block9;
                    if (kineticWeapon == null) break block10;
                
                    kineticWeapon = kineticWeapon2;
                }
                n = kineticWeapon.delayTicks();
                break block12;
            }
            n = 0;
        }
        int n2 = n;
        return Math.round((float)n2 * (float)(this.E.a(new Object[0]) / 100.0));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean d(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = L ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7349497986215792558L, (long)l);
            
            bl = SpearLunge.l.player.isUsingItem();
            if (callSite != null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = SpearLunge.l.player.getUseItem().has(DataComponents.KINETIC_WEAPON);
        return bl;
    }

    static {
        L = 57145219508730L;
        O = new HashMap(13);
        x = new SpearLunge();
        y = false;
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

