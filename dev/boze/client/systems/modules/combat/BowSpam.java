/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ArrowItem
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
import dev.boze.client.enums.AnarchyGhostMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent100;
import dev.boze.client.gui.components.ClientComponent101;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.mixin.CrossbowItemAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.FastProjectile;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArrowItem;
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
public class BowSpam
extends Module {
    public static final BowSpam x;
    private final ModeOption y;
    private final ValueSetting2 z;
    private final Value0Setting A;
    private final ToggleOption B;
    private final Value0Setting C;
    private final ToggleOption D;
    private final ValueSetting2 E;
    private final Value0Setting F;
    private final TargetComponent1 G;
    private boolean H;
    private boolean I;
    private int J;
    private int K;
    private Entity L;
    private final ClientComponent101 M;
    private static final long N;
    private static final Map Q;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        Object object;
        block8: {
            long l = N ^ 0x1C27891333AL;
            long l2 = l ^ 0x460F08C129E4L;
            CallSite callSite = ZkmStringPool.a("r", (long)-3852374802080931623L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-3908559160372962109L, (long)l);
            if (callSite != null) return (boolean)object;
        
            {
                if (object == false && this.y.a() != AnarchyGhostMode.Ghost) break block8;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    private boolean b() {
        Object object;
        block2: {
            block3: {
                long l = N ^ 0x581BAFCAD7D6L;
                CallSite callSite = ZkmStringPool.a("r", (long)3343294210342585397L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (long)3309461998818422225L, (long)l);
                if (callSite != null) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    public BowSpam() {
        long l;
        long l2 = l = N ^ 0x3AB8564FE089L;
        long l3 = l2 ^ 0x5BEB15D5117FL;
        long l4 = l2 ^ 0x382C2E2343EBL;
        long l5 = l2 ^ 0x50626BC9DD9AL;
        long l6 = l2 ^ 0x7B50B337DC97L;
        int n = (int)(l6 >>> 32);
        int n2 = (int)(l6 << 32 >>> 48);
        int n3 = (int)(l6 << 48 >>> 48);
        super("BowSpam", "Spams your bow\nCan also be used as perfect bow release\nCan be used with tridents - requires Charge/Delay 11\n", HudGraphMode.Combat, l5);
        this.y = new ModeOption("Mode", AnarchyGhostMode.Anarchy, "Mode for bow spamming", () -> {
            Object object;
            block2: {
                block3: {
                    long l = N ^ 0x5F09DB8D1223L;
                    long l2 = l ^ 0x18C4ABDD08FDL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1472462344292351552L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-1667637062737396262L, (long)l);
                    if (callSite != null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ValueSetting2("Charge", 10, 4, 20, 1, "Bow charge, in ticks", this::b);
        this.A = new Value0Setting("Delay", new int[]{19, 21}, 4, 25, 1, "Delay to release bow in ticks", this::a);
        this.B = new ToggleOption("Pull", false, "Automatically pull bow", this::a);
        this.C = new Value0Setting("Delay", new int[]{2, 4}, 0, 10, 1, l3, "Delay to pull bow in ticks", this::a, (OptionBase)this.B);
        this.D = new ToggleOption("SmartRelease", false, "Only release the bow when the arrow would hit a valid target\nSimulates the arrow trajectory from your current rotation\nTargets are filtered by the Targets parent\n");
        this.E = new ValueSetting2(n, (short)n2, "Extrapolation", 0, (char)n3, 0, 20, 1, "Ticks of movement extrapolation for the target\nHelps account for target movement during arrow flight\n", this.D);
        this.F = new Value0Setting("CrossbowDelay", new int[]{1, 2}, 1, 10, 1, "Ticks to wait after a crossbow finishes charging before firing\nCrossbows fire by releasing right click then clicking again, so a delay helps\n");
        this.G = new TargetComponent1(this.D::a, l4);
        this.H = false;
        this.I = false;
        this.J = 0;
        this.K = 0;
        this.L = null;
        this.M = new ClientComponent101();
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.H = false;
        this.I = false;
        this.J = this.C.g(new Object[0]);
        this.K = 0;
        this.L = null;
    }

    @Override
    public void l() {
        long l = N ^ 0x699C4A4DFD5FL;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{false}, (long)555187738494811938L, (long)l);
        this.L = null;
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
        
        entity = this.L;
        if (callSite != null) return entity.getScoreboardName();
    
        {
            if (entity == null) return "";
        }
        entity = this.L;
        return entity.getScoreboardName();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block37: {
            block36: {
                block34: {
                    block35: {
                        block32: {
                            block33: {
                                block30: {
                                    block31: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (var2_2 = BowSpam.N ^ var2_2) ^ 130148572157486L;
                                        var6_4 = ZkmStringPool.a("r", (long)3545336237262510947L, (long)var2_2);
                                        
                                        v0 = BowSpam.l.player.getMainHandItem();
                                        if (var6_4 != null) break block30;
                                    
                                        {
                                            if (v0.getItem() == Items.CROSSBOW) break block31;
                                            return false;
                                        }
                                    }
                                    v0 = BowSpam.l.player.getMainHandItem();
                                }
                                
                                v3 /* !! */  = CrossbowItem.isCharged((ItemStack)v0);
                                v4 = var6_4;
                                if (var2_2 >= 0L) {
                                    if (v4 != null) break block32;
                                }
                                ** GOTO lbl41
                            
                                {
                                    if (v3 /* !! */  != 0) break block33;
                                }
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{true}, (long)3633007495597296381L, (long)var2_2);
                                this.K = 0;
                                return true;
                            }
                            v3 /* !! */  = this.K;
                        }
                        
                        v4 = var6_4;
lbl41:
                        // 2 sources

                        if (var2_2 >= 0L) {
                            if (v4 != null) break block34;
                        }
                        ** GOTO lbl59
                    
                        {
                            if (v3 /* !! */  >= this.F.f(new Object[0])) break block35;
                        }
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{false}, (long)3633007495597296381L, (long)var2_2);
                        ++this.K;
                        return true;
                    }
                    v3 /* !! */  = (int)this.D.a().booleanValue();
                }
                
                v4 = var6_4;
lbl59:
                // 2 sources

                if (v4 != null) return (boolean)v3 /* !! */ ;
            
                {
                    if (v3 /* !! */  == 0) break block36;
                    v13 = new Object[1];
                    v13[0] = var4_3;
                    v3 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)3643761583247367631L, (long)var2_2);
                    if (var6_4 != null) return (boolean)v3 /* !! */ ;
                }
                if (var2_2 >= 0L) {
                    if (v3 /* !! */  == 0) {
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{false}, (long)3633007495597296381L, (long)var2_2);
                        return true;
                    } else {
                        ** GOTO lbl83
                    }
                }
                break block37;
            }
            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{true}, (long)3633007495597296381L, (long)var2_2);
            this.F.g(new Object[0]);
        }
        this.K = 0;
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
    public void a(ClientComponent8 var1_1) {
        block66: {
            block67: {
                block65: {
                    block64: {
                        block63: {
                            block62: {
                                v0 = var2_2 = BowSpam.N ^ 29782808105769L;
                                var4_3 = v0 ^ 11855804802934L;
                                var6_4 = v0 ^ 107252201295239L;
                                var8_5 = v0 ^ 103379508235773L;
                                var10_6 = ZkmStringPool.a("r", (long)7681600905479667914L, (long)var2_2);
                                
                                if (ZkmStringPool.a("\u00fd", (Object)this, (long)7638823668162831921L, (long)var2_2) != false) return;
                            
                                {
                                    if (var1_1.b == SequentialVanillaMode.Vanilla) break block62;
                                    return;
                                }
                            }
                            
                            v3 = new Object[1];
                            v3[0] = var4_3;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)7693611086559607026L, (long)var2_2) != false) {
                                return;
                            }
                        
                            
                            v5 = BowSpam.l.player.getMainHandItem().getItem() == Items.TRIDENT;
                        
                            var11_7 = v5;
                            
                            v7 = var11_7;
                        
                            {
                                if (v7) break block63;
                                v11 = BowSpam.l.player.getAbilities().instabuild;
                            }
                            
                            if (v11) break block63;
                        
                            {
                                v14 = new Object[2];
                                v14[1] = var8_5;
                                v14[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                                if (ClientComponent118.d(v14) != -1) break block63;
                                return;
                            }
                        }
                        
                        if (BowSpam.l.player.getMainHandItem().getItem() == Items.BOW) break block64;
                    
                        {
                            if (!var11_7) break block65;
                        }
                    }
                    v17 = true;
                    break block67;
                }
                v17 = false;
            }
            var12_8 = v17;
            
            if (!var12_8) {
                return;
            }
        
            
            
            if (!BowSpam.l.options.keyUse.isDown()) ** GOTO lbl119
        
        
            {
                if (BowSpam.l.player.getTicksUsingItem() < this.A.f(new Object[0])) return;
            }
            
            
            if (!this.D.a().booleanValue()) break block66;
        
        
            {
                v26 = new Object[1];
                v26[0] = var6_4;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)7581856219637859942L, (long)var2_2) != false) break block66;
            }
            return;
        }
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{false}, (long)7620687349099123028L, (long)var2_2);
        this.A.g(new Object[0]);
        
        return;
lbl119:
        // 1 sources

        v27 = this.B.a();
    
        
        
        if (v27 == false) return;
    
    
        {
            v32 = this.J;
        }
        
        if (v32 > 0) {
            --this.J;
            return;
        }
    
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{true}, (long)7620687349099123028L, (long)var2_2);
        this.J = this.C.g(new Object[0]);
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
        block77: {
            block76: {
                block75: {
                    v0 = var2_2 = BowSpam.N ^ 91919081824410L;
                    var4_3 = v0 ^ 72875537224901L;
                    var6_4 = v0 ^ 45098579983924L;
                    var8_5 = v0 ^ 24782621343310L;
                    var10_6 = ZkmStringPool.a("r", (long)-7410163164556971143L, (long)var2_2);
                    
                    if (var1_1.a(new Object[0]) == NCPGrimMode4.Grim) {
                        return;
                    }
                
                    
                    if (ZkmStringPool.a("\u00fd", (Object)this, (long)-7304388184810759523L, (long)var2_2) != false) {
                        return;
                    }
                
                    v3 = new Object[1];
                    v3[0] = var4_3;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-7388583953073009855L, (long)var2_2) != false) {
                        return;
                    }
                    
                    v4 = BowSpam.l.player.getMainHandItem().getItem() == Items.TRIDENT;
                
                    var11_7 = v4;
                    
                    v6 = var11_7;
                
                    {
                        if (v6) break block75;
                        ** if (BowSpam.l.player.getAbilities().instabuild) goto lbl57
                    }
lbl-1000:
                    // 1 sources

                    {
                        v13 = new Object[2];
                        v13[1] = var8_5;
                        v13[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRotate$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                        if (ClientComponent118.d(v13) == -1) {
                            return;
                        }
                    }
                }
                
                
                if (!BowSpam.l.options.keyUse.isDown()) ** GOTO lbl-1000
            
            
                {
                    var12_8 = BowSpam.l.player.getMainHandItem().getItem() == Items.BOW || var11_7 != false;
                }
                
                v18 = var12_8;
            
                {
                    if (v18) break block76;
                    v23 = this.H;
                }
                if (v23) {
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{false}, (long)-7317973037786651929L, (long)var2_2);
                }
            }
            this.H = var12_8;
            
            if (!var12_8) {
                return;
            }
        
            
            
            if (BowSpam.l.player.getTicksUsingItem() < this.z.a(new Object[0])) break block77;
        
            v26 = this.D.a();
        
            
            
            if (!v26) ** GOTO lbl128
        
        
            {
                v31 = this;
            }
            v32 = new Object[1];
            v32[0] = var6_4;
            if (ZkmStringPool.a("\u00fd", (Object)v31, (Object)v32, (long)-7310641266196007467L, (long)var2_2) != false) ** GOTO lbl128
            
            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{true}, (long)-7317973037786651929L, (long)var2_2);
lbl128:
            // 2 sources

            BowSpam.l.player.releaseUsingItem();
            BowSpam.l.gameMode.releaseUsingItem((Player)BowSpam.l.player);
        
        }
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{true}, (long)-7317973037786651929L, (long)var2_2);
        
        this.I = BowSpam.l.options.keyUse.isDown();
        return;
    
lbl-1000:
        // 1 sources

        {
            v37 = this.I;
        }
        
        if (v37 == false) return;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{false}, (long)-7317973037786651929L, (long)var2_2);
        v38 = this;
    
        v38.I = false;
    }

    private void a(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BowSpam.l.options.keyUse.setDown(bl);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block86: {
            block92: {
                block90: {
                    block91: {
                        block88: {
                            block89: {
                                block87: {
                                    block84: {
                                        block85: {
                                            block82: {
                                                block83: {
                                                    block81: {
                                                        var2_2 = (Long)var1_1[0];
                                                        v0 = var2_2 = BowSpam.N ^ var2_2;
                                                        var4_3 = v0 ^ 5637957715760L;
                                                        var6_4 = v0 ^ 69799661241397L;
                                                        var8_5 = v0 ^ 81679031902267L;
                                                        this.L = null;
                                                        var10_6 = ZkmStringPool.a("r", (long)-7222934024878116462L, (long)var2_2);
                                                        
                                                        v1 = BowSpam.l.player.getMainHandItem().getItem() == Items.TRIDENT ? 1 : 0;
                                                    
                                                        var11_7 = v1;
                                                        
                                                        v3 = BowSpam.l.player.getMainHandItem().getItem() == Items.CROSSBOW ? 1 : 0;
                                                    
                                                        var12_8 = v3;
                                                        
                                                        if (BowSpam.l.player.getMainHandItem().getItem() != Items.BOW) {
                                                        }
                                                        ** GOTO lbl-1000
                                                    
                                                        {
                                                            v9 = var11_7;
                                                            ** if (var10_6 != null) goto lbl-1000
                                                        }
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            ** if (v9 == 0 && var12_8 == 0) goto lbl-1000
                                                        }
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            break block81;
                                                        }
lbl-1000:
                                                        // 2 sources

                                                        {
                                                            v9 = 1;
                                                            ** GOTO lbl42
                                                        }
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            v9 = 0;
                                                        }
                                                    }
                                                    var13_9 = v9;
                                                    
                                                    v10 = var13_9;
                                                    v11 = var10_6;
                                                    if (var2_2 > 0L) {
                                                        if (v11 != null) break block82;
                                                    }
                                                    ** GOTO lbl63
                                                
                                                    {
                                                        if (v10 != 0) break block83;
                                                        return false;
                                                    }
                                                }
                                                v10 = var12_8;
                                            }
                                            
                                            v11 = var10_6;
lbl63:
                                            // 2 sources

                                            if (var2_2 > 0L) {
                                                if (v11 != null) break block84;
                                            }
                                            ** GOTO lbl97
                                        
                                            {
                                                if (v10 == 0) ** GOTO lbl90
                                                v18 /* !! */  = BowSpam.l.player.getMainHandItem();
                                                if (var10_6 != null) break block85;
                                            }
                                            if (var2_2 >= 0L) {
                                                if (!CrossbowItem.isCharged((ItemStack)v18 /* !! */ )) {
                                                    return false;
                                                }
                                                v19 = BowSpam.l.player.getMainHandItem();
                                            }
                                            v18 /* !! */  = v19.get(DataComponents.CHARGED_PROJECTILES);
                                        }
                                        var14_10 = CrossbowItemAccessor.getSpeed((ChargedProjectiles)v18 /* !! */ );
                                        
                                        if (var10_6 == null) break block86;
lbl90:
                                        // 2 sources

                                        v10 = var11_7;
                                    
                                    }
                                    
                                    v11 = var10_6;
lbl97:
                                    // 2 sources

                                    if (v11 != null) break block87;
                                    if (v10 != 0) {
                                    }
                                    ** GOTO lbl106
                                
                                    var14_10 = 2.5;
                                    
                                    if (var10_6 == null) break block86;
lbl106:
                                    // 2 sources

                                    v10 = BowSpam.l.player.getUseItem().getUseDuration((LivingEntity)BowSpam.l.player) - BowSpam.l.player.getTicksUsingItem();
                                
                                }
                                var16_11 = v10;
                                
                                v23 /* !! */  = ZkmStringPool.a("\u00fd", (Object)FastProjectile.x, (Object)new Object[0], (long)-7480021891071954516L, (long)var2_2);
                                v24 = var10_6;
                                if (var2_2 > 0L) {
                                    if (v24 != null) break block88;
                                    if (v23 /* !! */  == false) break block89;
                                }
                                ** GOTO lbl132
                            
                                var16_11 = (float)((double)var16_11 + FastProjectile.x.H.a(new Object[0]) * 10.0);
                            }
                            var16_11 /= 20.0f;
                            var16_11 = (var16_11 * var16_11 + var16_11 * 2.0f) / 3.0f;
                            cfr_temp_0 = var16_11 - 1.0f;
                            v23 /* !! */  = (CallSite)(cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1));
                        }
                        
                        if (var2_2 < 0L) break block90;
                        v24 = var10_6;
lbl132:
                        // 2 sources

                        if (v24 != null) break block90;
                        if (v23 /* !! */  < 0) break block91;
                    
                        var16_11 = 1.0f;
                    }
                    
                    v27 = var16_11;
                    if (var10_6 != null) break block92;
                    cfr_temp_1 = v27 - 0.0f;
                    v23 /* !! */  = (CallSite)(cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1));
                
                }
                
                if (var2_2 <= 0L) return (boolean)v23 /* !! */ ;
                if (v23 /* !! */  <= 0) {
                    v23 /* !! */  = (CallSite)false;
                    return (boolean)v23 /* !! */ ;
                }
            
                v27 = var16_11;
            }
            var14_10 = (double)v27 * 3.0;
        }
        var16_11 = BowSpam.l.player.getYRot();
        var17_12 = BowSpam.l.player.getXRot();
        v30 = new Object[1];
        v30[0] = var8_5;
        var18_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)-7385548657385102293L, (long)var2_2).iterator();
        do {
            block93: {
                block94: {
                    if (var18_13.hasNext() == false) return (boolean)0;
                    var19_14 = (LivingEntity)var18_13.next();
                    var20_15 /* !! */  = var19_14.position();
                    
                    v31 = this.E.a(new Object[0]);
                    v32 = var10_6;
                    if (var2_2 >= 0L) {
                        if (v32 != null) return (boolean)v31;
                    }
                    ** GOTO lbl189
                
                    {
                        v32 = var10_6;
lbl189:
                        // 2 sources

                        if (v32 != null) break block93;
                        if (v31 <= 0) break block94;
                    }
                    v37 /* !! */  = var19_14 instanceof Player;
                    v38 = var10_6;
                    if (var2_2 <= 0L) ** GOTO lbl218
                    if (v38 != null) break block93;
                    if (v37 /* !! */ ) {
                        var21_16 = (Player)var19_14;
                        v39 = new Object[3];
                        v39[2] = (int)this.E.a(new Object[0]);
                        v39[1] = var4_3;
                        v39[0] = var21_16;
                        var20_15 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)-7362466543157833772L, (long)var2_2);
                    }
                }
                v40 = new Object[6];
                v40[5] = var20_15 /* !! */ ;
                v40[4] = var14_10;
                v40[3] = Float.valueOf(var17_12);
                v40[2] = var6_4;
                v40[1] = Float.valueOf(var16_11);
                v40[0] = var19_14;
                v37 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v40, (long)-7485998254078640691L, (long)var2_2);
            }
            
            v38 = var10_6;
lbl218:
            // 2 sources

            if (v38 != null) return v37 /* !! */ ;
        
            {
                if (!v37 /* !! */ ) continue;
            }
            this.L = var19_14;
            return true;
        } while (var10_6 == null);
        return (boolean)0;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private List c(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (var2_2 = BowSpam.N ^ var2_2) ^ 90097470810352L;
        var7_4 = new ArrayList<E>();
        var8_5 = BowSpam.l.level.entitiesForRendering().iterator();
        var6_6 = ZkmStringPool.a("r", (long)-4096397068424319626L, (long)var2_2);
        block8: while (true) {
            v0 = var8_5.hasNext();
            while (v0) {
                block17: {
                    block18: {
                        block15: {
                            block16: {
                                block13: {
                                    block14: {
                                        block12: {
                                            var9_7 = (Entity)var8_5.next();
                                            
                                            v1 = var9_7;
                                            if (var6_6 != null) break block12;
                                            v0 = v1 instanceof LivingEntity;
                                            if (var2_2 <= 0L) continue;
                                            if (!v0) continue block8;
                                        
                                            v1 = var9_7;
                                        }
                                        var10_8 = (LivingEntity)v1;
                                        
                                        v3 = new Object[2];
                                        v3[1] = var9_7;
                                        v3[0] = var4_3;
                                        v4 = this.G.b(v3);
                                        v5 = var6_6;
                                        if (var2_2 >= 0L) {
                                            if (v5 != null) break block13;
                                            if (v4 != 0) break block14;
                                        }
                                        ** GOTO lbl44
                                    
                                        if (var2_2 >= 0L) continue block8;
                                    }
                                    v4 = var10_8.isDeadOrDying();
                                }
                                
                                v5 = var6_6;
lbl44:
                                // 2 sources

                                if (var2_2 > 0L) {
                                    if (v5 != null) break block15;
                                    if (v4 == 0) break block16;
                                }
                                ** GOTO lbl57
                            
                                if (var2_2 >= 0L) continue block8;
                            }
                            v4 = (cfr_temp_0 = var10_8.getHealth() + var10_8.getAbsorptionAmount() - 0.0f) == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                        }
                        
                        v5 = var6_6;
lbl57:
                        // 2 sources

                        if (v5 != null) break block17;
                        if (v4 > 0) break block18;
                    
                        if (var2_2 >= 0L) continue block8;
                    }
                    v4 = (int)var7_4.add(var10_8);
                }
                if (var6_6 != null) break block8;
                continue block8;
            }
            break;
        }
        return var7_4;
    }

    private boolean a(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[2];
        float f2 = ((Float)objectArray[3]).floatValue();
        double d = (Double)objectArray[4];
        Vec3 vec3 = (Vec3)objectArray[5];
        long l2 = l = N ^ l;
        long l3 = l2 ^ 0x4931B400688EL;
        long l4 = l2 ^ 0x2A011BFED36AL;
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
        objectArray2[0] = BowSpam.l.player;
        this.M.b(objectArray2);
        AABB aABB = livingEntity.getBoundingBox().inflate((double)livingEntity.getPickRadius());
        Vec3 vec32 = livingEntity.position();
        AABB aABB2 = aABB.move(vec3.x - vec32.x, vec3.y - vec32.y, vec3.z - vec32.z);
        CallSite callSite = ZkmStringPool.a("r", (long)-2078171933858281096L, (long)l);
        for (int i = 0; i < 200; ++i) {
            HitResult hitResult;
            block7: {
                Vec3 vec33 = new Vec3(this.M.d.x, this.M.d.y, this.M.d.z);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                hitResult = this.M.a(objectArray3);
                Vec3 vec34 = new Vec3(this.M.d.x, this.M.d.y, this.M.d.z);
                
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
                    var5_2 = (Player)var1_1[0];
                    var2_3 = (Long)var1_1[1];
                    var4_4 = (Integer)var1_1[2];
                    var6_5 = (var2_3 = BowSpam.N ^ var2_3) ^ 116470536321231L;
                    var8_6 = ZkmStringPool.a("r", (long)-2292925980093396355L, (long)var2_3);
                    
                    cfr_temp_0 = var5_2.xo - var5_2.getX();
                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    if (var8_6 != null) break block24;
                
                    {
                        if (v0 != false) break block25;
                        cfr_temp_1 = var5_2.yo - var5_2.getY();
                        ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) != false) goto lbl36
                    }
lbl-1000:
                    // 1 sources

                    {
                        cfr_temp_2 = var5_2.zo - var5_2.getZ();
                        if ((cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1)) == 0) {
                            return new Vec3(var5_2.getX(), var5_2.getY(), var5_2.getZ());
                        }
                    }
                }
                v0 = var4_4;
            }
            v7 = new Object[3];
            v7[2] = var6_5;
            v7[1] = var5_2;
            v7[0] = (int)v0;
            var9_7 = ClientComponent100.a(v7);
            
            v8 /* !! */  = var9_7;
            if (var8_6 != null) break block26;
        
            {
                if (v8 /* !! */  == null) return var5_2.position();
            }
            v8 /* !! */  = var9_7.getFirst();
        }
        var10_8 = ((LocalPlayer)v8 /* !! */ ).position();
        return new Vec3(var10_8.x, var10_8.y, var10_8.z);
    }

    private static /* synthetic */ boolean lambda$onRotate$0(ItemStack itemStack) {
        return itemStack.getItem() instanceof ArrowItem;
    }

    private static /* synthetic */ boolean lambda$onInteract$0(ItemStack itemStack) {
        return itemStack.getItem() instanceof ArrowItem;
    }

    static {
        N = 32012257590495L;
        Q = new HashMap(13);
        x = new BowSpam();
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

