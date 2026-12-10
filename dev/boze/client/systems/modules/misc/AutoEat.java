/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.InputConstants
 *  com.mojang.blaze3d.platform.InputConstants$Key
 *  com.mojang.blaze3d.platform.Window
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.misc;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.ItemHelper6;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.state.BooleanState4;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState22;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoEat
extends Module {
    public static final AutoEat x;
    public ValueSetting9 y;
    public ToggleOption z;
    public ToggleOption A;
    public ValueSetting9 B;
    public ValueSetting9 C;
    public ModeOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private LongState16 G;
    public boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private static final long L;
    private static final Map O;

    public AutoEat() {
        long l = L ^ 0x7CA55813E15AL;
        long l2 = l ^ 0x4224F20E62F6L;
        super("AutoEat", "Automatically eats food when you're hungry", HudGraphMode.Misc, l2);
        this.y = new ValueSetting9("Delay", 5.0f, 0.0f, 10.0f, 1.0f, "Delay");
        this.z = new ToggleOption("PreferGaps", true, "Prefer golden apples");
        this.A = new ToggleOption("EatChorus", false, "Eat chorus");
        this.B = new ValueSetting9("Health", 15.0f, 0.0f, 19.0f, 1.0f, "Health");
        this.C = new ValueSetting9("Hunger", 19.0f, 0.0f, 19.0f, 1.0f, "Hunger");
        this.D = new ModeOption("Swap", SilentAltMode.Normal, "Swap mode for eating");
        this.E = new ToggleOption("PauseBaritone", false, "Pause baritone while eating", BaritoneBlockHelper::a);
        this.F = new ToggleOption("PauseModules", false, "Pause modules while eating\nApplies to modules with disabled MultiTask\n");
        this.G = new LongState16();
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = false;
        this.q = true;
    }

    public boolean a(Object[] objectArray) {
        return this.K;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block20: {
            boolean bl;
            long l;
            long l2;
            block19: {
                CallSite callSite;
                block17: {
                    block18: {
                        block15: {
                            block16: {
                                long l3 = l2 = L ^ 0x3DC7DDD643E0L;
                                long l4 = l3 ^ 0x7283267F926CL;
                                long l5 = l3 ^ 0x6EF869312ABEL;
                                l = l3 ^ 0x7ADE647C0106L;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)482316278120465566L, (long)l2);
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l4;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)403236995115108631L, (long)l2);
                                callSite = callSite2;
                                
                                bl = this.J;
                                if (callSite == null) break block15;
                            
                                {
                                    if (!bl) break block16;
                                }
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l5;
                                objectArray2[0] = this;
                                PacketComponent2.i(objectArray2);
                                this.J = false;
                            }
                            this.H = false;
                            bl = this.I;
                        }
                        
                        if (callSite == null) break block17;
                    
                        {
                            if (!bl) break block18;
                        }
                        KeyMapping.set((InputConstants.Key)AutoEat.l.options.keyUse.getDefaultKey(), (boolean)InputConstants.isKeyDown((Window)AutoEat.l.getWindow(), (int)AutoEat.l.options.keyUse.getDefaultKey().getValue()));
                        this.I = false;
                    }
                    bl = this.K;
                }
                
                if (callSite == null) break block19;
                if (!bl) break block20;
            
                bl = BaritoneBlockHelper.a();
            }
            
            if (bl) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = "resume";
                BaritoneBlockHelper.a(objectArray);
            }
        
            this.K = false;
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
    public void a(PlayerHelper3 var1_1) {
        block163: {
            block162: {
                block159: {
                    block161: {
                        block160: {
                            block158: {
                                block157: {
                                    block156: {
                                        block155: {
                                            block154: {
                                                block153: {
                                                    v0 = var2_2 = AutoEat.L ^ 124735723018684L;
                                                    var4_3 = v0 ^ 99173729538317L;
                                                    var6_4 = v0 ^ 132426418829364L;
                                                    var8_5 = v0 ^ 90535608009348L;
                                                    var10_6 = v0 ^ 68404734052400L;
                                                    var12_7 = v0 ^ 122459046502636L;
                                                    var14_8 = v0 ^ 95725453012542L;
                                                    var16_9 = v0 ^ 41913838577164L;
                                                    var18_10 = v0 ^ 20652832500554L;
                                                    var20_11 = v0 ^ 43860865519033L;
                                                    var22_12 = v0 ^ 37718278107362L;
                                                    var24_13 = v0 ^ 59837314259802L;
                                                    var26_14 = ZkmStringPool.a("r", (long)6696224467932290754L, (long)var2_2);
                                                    
                                                    v1 = new Object[2];
                                                    v1[1] = (double)(this.y.a(new Object[0]).floatValue() * 100.0f);
                                                    v1[0] = var20_11;
                                                    if (!this.G.a(v1)) {
                                                        return;
                                                    }
                                                
                                                    
                                                    if (AutoEat.l.player.isCreative()) {
                                                        return;
                                                    }
                                                
                                                    v4 = new Object[1];
                                                    v4[0] = var6_4;
                                                    
                                                    
                                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)6732392415759625193L, (long)var2_2) == false) ** GOTO lbl374
                                                
                                                
                                                    {
                                                        this.H = true;
                                                        v10 = new Object[2];
                                                        v10[1] = AutoEat.l.player.getMainHandItem();
                                                        v10[0] = var18_10;
                                                        if (ItemHelper6.a(v10)) ** GOTO lbl-1000
                                                    }
                                                    v11 = new Object[2];
                                                    v11[1] = AutoEat.l.player.getOffhandItem();
                                                    v11[0] = var18_10;
                                                    v12 = ItemHelper6.a(v11);
                                                    if (v12) lbl-1000:
                                                    // 2 sources

                                                    {
                                                        v13 = true;
                                                    } else {
                                                        v13 = false;
                                                    }
                                                    var27_15 = v13;
                                                    
                                                    if (!var27_15) {
                                                    }
                                                    ** GOTO lbl123
                                                
                                                    v15 = new Object[1];
                                                    v15[0] = var14_8;
                                                    var28_16 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)6777757265540736334L, (long)var2_2);
                                                    
                                                    v16 = var28_16 /* !! */ ;
                                                
                                                    {
                                                        if (v16 != -1) break block153;
                                                    }
                                                    this.H = false;
                                                    v19 = new Object[1];
                                                    v19[0] = var10_6;
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)6900879520606294859L, (long)var2_2);
                                                    return;
                                                }
                                                
                                                v20 = new Object[5];
                                                v20[4] = (int)var28_16 /* !! */ ;
                                                v20[3] = var16_9;
                                                v20[2] = (SilentAltMode)this.D.a();
                                                v20[1] = 105;
                                                v20[0] = this;
                                                v21 = PacketComponent2.f(v20);
                                            
                                                
                                                if (!v21) {
                                                    this.H = false;
                                                    v23 = new Object[1];
                                                    v23[0] = var10_6;
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)6900879520606294859L, (long)var2_2);
                                                    return;
                                                }
                                            
                                                
                                                this.J = true;
                                                break block154;
lbl123:
                                                // 1 sources

                                                v25 = this.J;
                                            
                                                
                                                if (!v25) break block154;
                                            
                                                v28 = new Object[1];
                                                v28[0] = var14_8;
                                                var28_16 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)6777757265540736334L, (long)var2_2);
                                                
                                                v29 = var28_16 /* !! */ ;
                                            
                                                {
                                                    if (v29 == -1) break block154;
                                                }
                                                v32 = new Object[5];
                                                v32[4] = (int)var28_16 /* !! */ ;
                                                v32[3] = var16_9;
                                                v32[2] = (SilentAltMode)this.D.a();
                                                v32[1] = 105;
                                                v32[0] = this;
                                                PacketComponent2.f(v32);
                                            }
                                            v33 = new Object[2];
                                            v33[1] = AutoEat.l.player.getOffhandItem();
                                            v33[0] = var18_10;
                                            var29_17 = ItemHelper6.a(v33);
                                            
                                            v34 = this.J;
                                        
                                            {
                                                if (!v34) ** GOTO lbl188
                                                v38 = new Object[1];
                                                v38[0] = var8_5;
                                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)6896877643452789736L, (long)var2_2) == false) ** GOTO lbl188
                                            }
                                            v39 = new Object[1];
                                            v39[0] = var4_3;
                                            v40 = new Object[2];
                                            v40[1] = PacketComponent2.c(v39);
                                            v40[0] = var18_10;
                                            var28_16 /* !! */  = (CallSite)ItemHelper6.a(v40);
                                            
                                            break block155;
lbl188:
                                            // 2 sources

                                            v41 = new Object[2];
                                            v41[1] = AutoEat.l.player.getMainHandItem();
                                            v41[0] = var18_10;
                                            v42 = ItemHelper6.a(v41);
                                        
                                            var28_16 /* !! */  = (CallSite)v42;
                                        }
                                        
                                        v44 /* !! */  = var28_16 /* !! */ ;
                                    
                                        {
                                            if (v44 /* !! */  == false) ** GOTO lbl263
                                            v49 = this.J;
                                        }
                                        if (v49) {
                                            v50 = new Object[1];
                                            v50[0] = var8_5;
                                            
                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v50, (long)6896877643452789736L, (long)var2_2) == false) break block156;
                                        
                                            BooleanState4.m = true;
                                        }
                                    }
                                    
                                    v52 = AutoEat.l;
                                
                                    {
                                        if (v52.gui.screen() == null) break block157;
                                        v57 = AutoEat.l;
                                    }
                                    if (!(v57.gui.screen() instanceof InventoryScreen)) break block158;
                                }
                                v58 = AutoEat.l;
                                
                                
                                if (!v58.isWindowActive()) break block158;
                            
                                ((MinecraftClientAccessor)AutoEat.l).callPick(1.0f);
                                KeyMapping.set((InputConstants.Key)AutoEat.l.options.keyUse.getDefaultKey(), (boolean)true);
                                break block159;
                            
                            }
                            
                            AutoEat.l.gameMode.useItem((Player)AutoEat.l.player, InteractionHand.MAIN_HAND);
                            break block159;
lbl263:
                            // 1 sources

                            v62 = var29_17;
                        
                            
                            
                            if (!v62) ** GOTO lbl-1000
                        
                        
                            {
                                if (AutoEat.l.gui.screen() == null) break block160;
                            }
                            v70 = AutoEat.l;
                            if (!(v70.gui.screen() instanceof InventoryScreen)) break block161;
                        }
                        v71 = AutoEat.l;
                        
                        
                        if (!v71.isWindowActive()) break block161;
                    
                        ((MinecraftClientAccessor)AutoEat.l).callPick(1.0f);
                        KeyMapping.set((InputConstants.Key)AutoEat.l.options.keyUse.getDefaultKey(), (boolean)true);
                        break block159;
                    
                    }
                    
                    AutoEat.l.gameMode.useItem((Player)AutoEat.l.player, InteractionHand.OFF_HAND);
                
lbl-1000:
                    // 1 sources

                    {
                        this.H = false;
                        v77 = new Object[1];
                        v77[0] = var10_6;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v77, (long)6900879520606294859L, (long)var2_2);
                        v78 = this.J;
                    }
                    
                    if (v78 == false) return;
                    v79 = new Object[2];
                    v79[1] = var22_12;
                    v79[0] = this;
                    PacketComponent2.i(v79);
                    v80 = this;
                
                    v80.J = false;
                    return;
                }
                
                v82 = this;
            
                {
                    if (!v82.E.a().booleanValue()) break block162;
                    v88 = new Object[1];
                    v88[0] = var12_7;
                    v89 = BaritoneBlockHelper.b(v88);
                }
                if (v89) {
                    
                    if (!this.K) {
                        v90 = new Object[2];
                        v90[1] = var24_13;
                        v90[0] = "pause";
                        BaritoneBlockHelper.a(v90);
                        this.K = true;
                    }
                
                }
            }
            
            this.I = true;
            return;
lbl374:
            // 1 sources

            this.H = false;
            v92 = new Object[1];
            v92[0] = var10_6;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v92, (long)6900879520606294859L, (long)var2_2);
            v93 = this.J;
        
            
            
            if (!v93) break block163;
        
            v96 = new Object[2];
            v96[1] = var22_12;
            v96[0] = this;
            PacketComponent2.i(v96);
            this.J = false;
        
        }
        
        
        if (this.I == false) return;
    
        this.G.a(new Object[0]);
        KeyMapping.set((InputConstants.Key)AutoEat.l.options.keyUse.getDefaultKey(), (boolean)InputConstants.isKeyDown((Window)AutoEat.l.getWindow(), (int)AutoEat.l.options.keyUse.getDefaultKey().getValue()));
        this.I = false;
        v99 = this.K;
    
        
        if (v99 == false) return;
    
        
        if (BaritoneBlockHelper.a() == false) return;
        v102 = new Object[2];
        v102[1] = var24_13;
        v102[0] = "resume";
        BaritoneBlockHelper.a(v102);
        this.K = false;
        return;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ModuleState22 moduleState22) {
        block5: {
            long l = L ^ 0x20D602CA08C4L;
            CallSite callSite = ZkmStringPool.a("r", (long)5590538376825409466L, (long)l);
            
            if (callSite == null) return;
        
            if (this.H) break block5;
            return;
        }
        moduleState22.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] var0) {
        block23: {
            block25: {
                block24: {
                    block22: {
                        var1_1 = (Long)var0[0];
                        v0 = var1_1 = AutoEat.L ^ var1_1;
                        var3_2 = v0 ^ 114159598526248L;
                        var5_3 = v0 ^ 79907437218082L;
                        var7_4 = ZkmStringPool.a("r", (long)4319474378796726750L, (long)var1_1);
                        
                        v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)AutoEat.x, (Object)new Object[0], (long)4206294650191483842L, (long)var1_1);
                        if (var7_4 == null) break block22;
                    
                        {
                            if (v1 /* !! */  == false) break block23;
                        }
                        v1 /* !! */  = (CallSite)AutoEat.x.F.a();
                    }
                    
                    v4 = var7_4;
                    if (var1_1 >= 0L) {
                        if (v4 == null) break block24;
                    }
                    ** GOTO lbl39
                
                    {
                        if (v1 /* !! */  == false) break block23;
                    }
                    v7 = new Object[1];
                    v7[0] = var3_2;
                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)AutoEat.x, (Object)v7, (long)4211530410692480245L, (long)var1_1);
                }
                
                v4 = var7_4;
lbl39:
                // 2 sources

                if (var1_1 >= 0L) {
                    if (v4 == null) break block25;
                }
                ** GOTO lbl56
            
                {
                    if (v1 /* !! */  == false) break block23;
                }
                v10 = new Object[1];
                v10[0] = var5_3;
                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)AutoEat.x, (Object)v10, (long)4112756167264338514L, (long)var1_1);
            }
            
            v4 = var7_4;
lbl56:
            // 2 sources

            if (v4 == null) return (boolean)v1 /* !! */ ;
        
            {
                if (v1 /* !! */  == -1) break block23;
            }
            v1 /* !! */  = (CallSite)true;
            return (boolean)v1 /* !! */ ;
        }
        v1 /* !! */  = (CallSite)false;
        return (boolean)v1 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        float f;
        block10: {
            block9: {
                long l = (Long)objectArray[0];
                l = L ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2790531490174428310L, (long)l);
                
                float f2 = AutoEat.l.player.getHealth() + AutoEat.l.player.getAbsorptionAmount() - this.B.a(new Object[0]).floatValue();
                f = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
                if (callSite == null) return (boolean)f;
            
                {
                    if (f <= 0) break block9;
                    float f3 = (float)AutoEat.l.player.getFoodData().getFoodLevel() - this.C.a(new Object[0]).floatValue();
                    if ((f3 == 0.0f ? 0 : (f3 < 0.0f ? -1 : 1)) > 0) break block10;
                }
            }
            f = 1.0f;
            return (boolean)f;
        }
        f = 0.0f;
        return (boolean)f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        SilentAltMode silentAltMode;
        Enum enum_;
        CallSite callSite;
        long l;
        block13: {
            block14: {
                l = (Long)objectArray[0];
                l = L ^ l;
                callSite = ZkmStringPool.a("r", (long)6632077930816413222L, (long)l);
                
                enum_ = this.D.a();
                silentAltMode = SilentAltMode.Silent;
                if (callSite == null) break block13;
            
                {
                    if (enum_ != silentAltMode) break block14;
                    return true;
                }
            }
            enum_ = this.D.a();
            silentAltMode = SilentAltMode.Alt;
        }
        
        if (enum_ != silentAltMode) return false;
    
        {
            boolean bl = AntiCheat.x.O.a();
            if (callSite == null) return bl;
            if (!bl) return false;
            return true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        block8: {
            Object object;
            block9: {
                CallSite callSite;
                long l;
                block7: {
                    l = (Long)objectArray[0];
                    long l2 = (l = L ^ l) ^ 0x252739B8C8D4L;
                    callSite = ZkmStringPool.a("r", (long)-2973022418767211374L, (long)l);
                    
                    object = this.J;
                    if (callSite == null) break block7;
                
                    {
                        if (!object) break block8;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3033501055885264456L, (long)l);
                }
                
                if (callSite == null) break block9;
                if (!object) break block8;
            
                object = false;
            }
            BooleanState4.m = object;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = var2_2 = AutoEat.L ^ var2_2;
        var4_3 = v0 ^ 118256457512461L;
        var6_4 = v0 ^ 13751235872532L;
        var9_5 = -1;
        var10_6 = 0.0f;
        var8_7 = ZkmStringPool.a("r", (long)8121075233422258844L, (long)var2_2);
        var11_8 = 0;
        var12_9 = this.D.a() == SilentAltMode.Alt ? AutoEat.l.player.getInventory().getContainerSize() : 8;
        var13_10 = var11_8;
        while (var13_10 <= var12_9) {
            block25: {
                var14_11 = AutoEat.l.player.getInventory().getItem(var13_10);
                
                
                v1 = new Object[2];
                v1[1] = var14_11;
                v1[0] = var6_4;
                v2 = ItemHelper6.a(v1);
            
            
                if (!v2 || var14_11.getItem() == Items.CHORUS_FRUIT && !this.A.a().booleanValue()) break block25;
                
                if (this.z.a().booleanValue()) {
                }
                ** GOTO lbl51
            
                {
                    if (var14_11.getItem() != Items.ENCHANTED_GOLDEN_APPLE) ** GOTO lbl51
                }
                var9_5 = var13_10;
                
                return var9_5;
lbl51:
                // 2 sources

                v10 = var14_11;
            
                v12 = new Object[2];
                v12[1] = var4_3;
                v12[0] = v10;
                var15_12 = ItemHelper6.a(v12);
                
                if (!(var15_12 > var10_6)) break block25;
            
                var10_6 = var15_12;
                var9_5 = var13_10;
            }
            ++var13_10;
        }
        return var9_5;
    }

    static {
        L = 80569168183904L;
        O = new HashMap(13);
        x = new AutoEat();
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

