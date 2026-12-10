/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.DistanceHealthMode;
import dev.boze.client.enums.FeetBodyMode;
import dev.boze.client.enums.HighestLowestMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode3;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent100;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Blower
extends Module {
    public static final Blower x;
    private final ModeOption y;
    private final ToggleOption z;
    private final ModeOption A;
    private final ToggleOption B;
    private final Value0Setting C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final ModeOption F;
    private final RangeSliderOption G;
    private final ModeOption H;
    private final ModeOption I;
    private final ValueSetting2 J;
    private final ValueSetting2 K;
    private final ValueSetting2 L;
    private final TargetComponent1 M;
    private Entity N;
    private float[] O;
    private final LongState16 P;
    private final LongState16 Q;
    private int R;
    private static final long S;
    private static final Map V;

    private NCPGrimMode3 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = S ^ l) ^ 0x33FB26598DE9L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)7912674817374320846L, (long)l) != false) {
            return NCPGrimMode3.Ghost;
        }
    
        return (NCPGrimMode3)this.y.a();
    }

    public boolean a() {
        boolean bl;
        long l = S ^ 0x566CF666E319L;
        long l2 = l ^ 0x3F47CF5288F1L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3644995043093273980L, (long)l) != NCPGrimMode3.Ghost;
    
        return bl;
    }

    public boolean b() {
        boolean bl;
        long l = S ^ 0x3536516ECF70L;
        long l2 = l ^ 0x5C1D685AA498L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2232937654543610131L, (long)l) == NCPGrimMode3.Ghost;
    
        return bl;
    }

    public Blower() {
        long l = S ^ 0x28D7E73504A0L;
        long l2 = l ^ 0x1A15F6FDED13L;
        super("Blower", "Gone with the wind", HudGraphMode.Combat, l2);
        this.y = new ModeOption("Mode", NCPGrimMode3.NCP, "Interaction mode", () -> {
            Object object;
            block2: {
                block3: {
                    long l = S ^ 0x67DD3ED09FFEL;
                    long l2 = l ^ 0x780862CE5180L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5553602993879541571L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-5645758968210807641L, (long)l);
                    if (callSite != null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ToggleOption("MultiTask", false, "Blow while already using items", this::a);
        this.A = new ModeOption("Swap", SilentAltMode.Silent, "Mode for swapping to blocks\nHot-bar only modes:\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to block and back\nWhole inventory modes (you don't need to keep the block(s) in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n", this::a);
        this.B = new ToggleOption("SwapBack", false, "Swap back to the original slot once there's no target\nDisable to stay on the wind charge after the fight ends\n", this::b);
        this.C = new Value0Setting("Delay", new int[]{0, 3}, 0, 20, 1, "Delay in ticks, before using charge again\nApplied on top of 0.5s wind charge delay\n", this::b);
        this.D = new ToggleOption("AwaitGround", false, "Await till target is on ground");
        this.E = new ToggleOption("AutoDisable", false, "Disable after one charge");
        this.F = new ModeOption("Aim", FeetBodyMode.Feet, "Where to aim at");
        this.G = new RangeSliderOption("AimSpeed", new double[]{2.0, 4.0}, 0.1, 10.0, 0.1, "Aim speed", this::b);
        this.H = new ModeOption("Target", DistanceHealthMode.Health, "Target algorithm");
        this.I = new ModeOption("Priority", HighestLowestMode.Lowest, "Target priority");
        this.J = new ValueSetting2("Range", 20, 1, 100, 1, "The maximum range to target within");
        this.K = new ValueSetting2("FOV", 180, 1, 180, 1, "The maximum FOV to target within");
        this.L = new ValueSetting2("Extrapolation", 0, 0, 20, 1, "Extrapolation ticks");
        this.M = new TargetComponent1().a(new Object[0]);
        this.N = null;
        this.O = null;
        this.P = new LongState16();
        this.Q = new LongState16();
        this.R = -1;
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block30: {
            Blower blower;
            long l;
            block31: {
                long l2 = S ^ 0x3184660329FFL;
                l = l2 ^ 0x65DB81FF0AB3L;
                CallSite callSite = ZkmStringPool.a("r", (long)354928783256465084L, (long)l2);
                
                blower = this;
                if (callSite != null) break block30;
            
                {
                    if (!blower.B.a().booleanValue()) break block31;
                    if (this.R < 0) break block31;
                }
                if (this.R <= 8) {
                    if (Blower.l.player != null) {
                        Minecraft minecraft;
                        
                        if (Blower.l.player.getInventory().getSelectedSlot() == this.R) break block31;
                        minecraft = Blower.l;
                    
                        ((KeyBindingAccessor)minecraft.options.keyHotbarSlots[this.R]).setClickCount(1);
                    }
                }
            }
            this.R = -1;
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = this;
            ClientComponent124.a(objectArray);
            this.N = null;
            blower = this;
        }
        blower.O = null;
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
        
        entity = this.N;
        if (callSite != null) return entity.getScoreboardName();
    
        {
            if (entity == null) return "";
        }
        entity = this.N;
        return entity.getScoreboardName();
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
        block81: {
            block80: {
                block79: {
                    block78: {
                        v0 = var2_2 = Blower.S ^ 101459980110343L;
                        var4_3 = v0 ^ 304684655389L;
                        var6_4 = v0 ^ 71964760461236L;
                        var8_5 = v0 ^ 8903902292299L;
                        var10_6 = v0 ^ 7229218403357L;
                        var12_7 = v0 ^ 107579654595347L;
                        var14_8 = v0 ^ 16476651472322L;
                        var16_9 = ZkmStringPool.a("r", (long)-1795643107157357244L, (long)var2_2);
                        
                        v1 = this;
                    
                        {
                            if (ZkmStringPool.a("\u00fd", (Object)v1, (long)-1862634792483108878L, (long)var2_2) == false) break block78;
                            return;
                        }
                    }
                    
                    v4 = this.N;
                
                    {
                        if (v4 == null) ** GOTO lbl130
                        v8 = this;
                    }
                    v9 = new Object[2];
                    v9[1] = 350.0;
                    v9[0] = var10_6;
                    if (!v8.P.a(v9)) ** GOTO lbl130
                    v10 = new Object[3];
                    v10[2] = var6_4;
                    v10[1] = (SilentAltMode)this.A.a();
                    v10[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$handleHotbar$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                    var17_10 = ClientComponent118.b(v10);
                    
                    v11 = var17_10;
                    v12 = -1;
                
                    {
                        if (v11 != v12) break block79;
                    }
                    v15 = new Object[2];
                    v15[1] = var12_7;
                    v15[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)-1913171888236906733L, (long)var2_2), "No wind charges found", GuiIcon.WARNING, YellowRedMode.Yellow);
                    ClientComponent145.a(v15);
                    v16 = new Object[1];
                    v16[0] = var4_3;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-1752706980552182761L, (long)var2_2);
                    return;
                }
                
                
                if (this.R != -1) break block80;
            
                this.R = Blower.l.player.getInventory().getSelectedSlot();
            
            }
            
            v19 = Blower.l.player.getInventory().getSelectedSlot();
            v20 = var17_10;
        
            
            if (v19 != v20) {
            }
            ** GOTO lbl117
        
            {
                v26 = new Object[2];
                v26[1] = 100.0;
                v26[0] = var10_6;
                v27 = this.Q.a(v26);
                if (!v27) break block81;
            }
            v28 = new Object[4];
            v28[3] = var17_10;
            v28[2] = var14_8;
            v28[1] = 15;
            v28[0] = this;
            v29 = ClientComponent124.a(v28);
            if (!v29) break block81;
            
            this.Q.a(new Object[0]);
            break block81;
lbl117:
            // 1 sources

            v30 = new Object[4];
            v30[3] = var17_10;
            v30[2] = var14_8;
            v30[1] = 15;
            v30[0] = this;
            ClientComponent124.a(v30);
        
        }
        
        return;
lbl130:
        // 2 sources

        v32 = this;
    
        
        
        if (v32.N != null) ** GOTO lbl193
    
    
        {
            v46 = this;
            if (!v46.B.a().booleanValue()) ** GOTO lbl193
        }
        if (this.R < 0) ** GOTO lbl193
        if (this.R > 8) ** GOTO lbl193
        if (Blower.l.player.getInventory().getSelectedSlot() == this.R) ** GOTO lbl193
        v47 = new Object[2];
        v47[1] = 100.0;
        v47[0] = var10_6;
        if (this.Q.a(v47) == false) return;
        ((KeyBindingAccessor)Blower.l.options.keyHotbarSlots[this.R]).setClickCount(1);
        
        this.Q.a(new Object[0]);
        v48 = new Object[2];
        v48[1] = var8_5;
        v48[0] = this;
        ClientComponent124.a(v48);
        this.R = -1;
        return;
lbl193:
        // 5 sources

        v49 = new Object[2];
        v49[1] = var8_5;
        v49[0] = this;
        ClientComponent124.a(v49);
        v50 = this;
    
        
        v52 = v50.N;
    
        if (v52 != null) return;
        this.R = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=20)
    public void a(BooleanState2 booleanState2) {
        block20: {
            ClientComponent11 clientComponent11;
            ClientComponent11 clientComponent112;
            long l;
            long l2;
            block21: {
                GhostRotations ghostRotations;
                block17: {
                    block18: {
                        CallSite callSite;
                        long l3;
                        long l4;
                        block19: {
                            block16: {
                                Object object;
                                block15: {
                                    long l5 = l4 = S ^ 0x7F60CE8C2DBDL;
                                    l2 = l5 ^ 0x4BE365CFA439L;
                                    l = l5 ^ 0x1BB1B0D8B299L;
                                    l3 = l5 ^ 0x173A225E7D5DL;
                                    callSite = ZkmStringPool.a("r", (long)49182519402113790L, (long)l4);
                                    
                                    object = booleanState2.a(new Object[0]);
                                    if (callSite != null) break block15;
                                
                                    {
                                        if (object) break block16;
                                        object = ZkmStringPool.a("\u00fd", (Object)this, (long)116166291560865864L, (long)l4);
                                    }
                                }
                                if (!object) break block19;
                            }
                            return;
                        }
                        this.N = null;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)244737181081097888L, (long)l4);
                        if (callSite2 == null) break block20;
                        clientComponent112 = new ClientComponent11((float)callSite2[0], (float)callSite2[1]);
                        
                        ghostRotations = GhostRotations.x;
                        if (callSite != null) break block17;
                    
                        {
                            if (ghostRotations.O != null) break block18;
                        }
                        clientComponent11 = new ClientComponent11((Entity)Blower.l.player);
                        break block21;
                    }
                    ghostRotations = GhostRotations.x;
                }
                clientComponent11 = ghostRotations.O;
            }
            ClientComponent11 clientComponent113 = clientComponent11;
            Object[] objectArray = new Object[3];
            objectArray[2] = this.G.a();
            objectArray[1] = l2;
            objectArray[0] = clientComponent112;
            ClientComponent11 clientComponent114 = clientComponent113.e(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            booleanState2.a(new Object[]{clientComponent114.b(objectArray2)});
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=19)
    public void a(ClientComponent5 var1_1) {
        block25: {
            v0 = var2_2 = Blower.S ^ 59748581261833L;
            var4_3 = v0 ^ 116923010018067L;
            var6_4 = v0 ^ 101491924986816L;
            var8_5 = v0 ^ 47700630259642L;
            var10_6 = v0 ^ 104988156242401L;
            var12_7 = v0 ^ 119308220513299L;
            var14_8 = v0 ^ 12946742471453L;
            var16_9 = v0 ^ 103412614304489L;
            var18_10 = ZkmStringPool.a("r", (long)8005977412978689354L, (long)var2_2);
            
            if (ZkmStringPool.a("\u00fd", (Object)this, (long)7939404696730895661L, (long)var2_2) != false) {
                return;
            }
        
            v2 = new Object[1];
            v2[0] = var10_6;
            v3 = new Object[3];
            v3[2] = true;
            v3[1] = var6_4;
            v3[0] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)7816560557360481172L, (long)var2_2).interactMode;
            
            if (var1_1.b(v3)) {
                return;
            }
        
            this.N = null;
            v5 = new Object[2];
            v5[1] = 500.0;
            v5[0] = var12_7;
            
            if (!this.P.a(v5)) {
                return;
            }
        
            v7 = new Object[3];
            v7[2] = var8_5;
            v7[1] = (SilentAltMode)this.A.a();
            v7[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRotate$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
            var19_11 = ClientComponent118.b(v7);
            
            
            if (var19_11 != -1) break block25;
        
            v9 = new Object[2];
            v9[1] = var14_8;
            v9[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)7889574669249199901L, (long)var2_2), "No wind charges found", GuiIcon.WARNING, YellowRedMode.Yellow);
            ClientComponent145.a(v9);
            v10 = new Object[1];
            v10[0] = var4_3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)8044352902849002521L, (long)var2_2);
            return;
        
        }
        v12 = new Object[1];
        v12[0] = var16_9;
        var20_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)7841103525958465812L, (long)var2_2);
        
        v13 = var20_12;
    
        {
            if (v13 == null) ** GOTO lbl-1000
        }
        var1_1.e = (float)var20_12[0];
        var1_1.f = (float)var20_12[1];
        var1_1.b(new Object[]{true});
        this.O = (float[])var20_12;
        return;
lbl-1000:
        // 1 sources

        {
            v18 = this.O;
        }
        
        if (v18 == null) return;
        var1_1.e = this.O[0];
        var1_1.f = this.O[1];
        var1_1.b(new Object[]{true});
        v19 = this;
    
        v19.O = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=19)
    public void a(ClientComponent8 clientComponent8) {
        boolean bl;
        long l;
        long l2;
        block55: {
            Object object;
            CallSite callSite;
            long l3;
            long l4;
            long l5;
            block54: {
                long l6;
                block51: {
                    long l7;
                    block52: {
                        Blower blower;
                        Minecraft minecraft;
                        block53: {
                            Blower blower2;
                            block49: {
                                block50: {
                                    SequentialVanillaMode sequentialVanillaMode;
                                    ClientComponent8 clientComponent82;
                                    Object object2;
                                    long l8;
                                    long l9;
                                    block48: {
                                        block47: {
                                            block46: {
                                                long l10 = l2 = S ^ 0x6D836BD26DD1L;
                                                l9 = l10 ^ 0x7732C20E034AL;
                                                l = l10 ^ 0x3183655E44CBL;
                                                l8 = l10 ^ 0x7D3FF341E958L;
                                                l5 = l10 ^ 0x7E9236BA0792L;
                                                l6 = l10 ^ 0x70B60C3B6862L;
                                                l4 = l10 ^ 0x36AC4F04B87EL;
                                                l7 = l10 ^ 0x3756BB3E13CBL;
                                                l3 = l10 ^ 0x32FF64E06E90L;
                                                callSite = ZkmStringPool.a("r", (long)4666478934911707794L, (long)l2);
                                                
                                                object2 = this.z.a();
                                                if (callSite != null) break block46;
                                            
                                                {
                                                    if (!object2) break block47;
                                                }
                                                object2 = ZkmStringPool.a("\u00fd", (Object)this, (long)4751480416958046244L, (long)l2);
                                            }
                                            
                                            if (callSite != null) break block48;
                                            if (!object2) break block47;
                                        
                                            object2 = true;
                                            break block48;
                                        }
                                        object2 = false;
                                    }
                                    
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = l8;
                                    objectArray[0] = object2;
                                    if (ZkmStringPool.a("r", (Object)objectArray, (long)4826061845103107965L, (long)l2) != false) return;
                                
                                    {
                                        clientComponent82 = clientComponent8;
                                        sequentialVanillaMode = ZkmStringPool.a("\u00fd", (Object)this, (long)4753045099742669557L, (long)l2) != false ? SequentialVanillaMode.Vanilla : SequentialVanillaMode.Sequential;
                                    }
                                    
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = l9;
                                    objectArray[0] = sequentialVanillaMode;
                                    if (clientComponent82.a(objectArray)) {
                                        return;
                                    }
                                
                                    
                                    blower2 = this;
                                    if (callSite != null) break block49;
                                
                                    {
                                        if (blower2.N != null) break block50;
                                        return;
                                    }
                                }
                                blower2 = this;
                            }
                            
                            object = ZkmStringPool.a("\u00fd", (Object)blower2, (long)4753045099742669557L, (long)l2);
                            if (callSite != null) break block51;
                        
                            {
                                if (object == false) break block52;
                                Object[] objectArray = new Object[2];
                                objectArray[1] = (double)(500 + this.C.f(new Object[0]) * 50);
                                objectArray[0] = l7;
                                if (this.P.a(objectArray)) break block53;
                                return;
                            }
                        }
                        
                        minecraft = Blower.l;
                    
                        {
                            if (minecraft.player.getMainHandItem().getItem() != Items.WIND_CHARGE) return;
                        }
                        
                        ((KeyBindingAccessor)Blower.l.options.keyUse).setClickCount(1);
                        this.P.a(new Object[0]);
                        this.C.g(new Object[0]);
                        blower = this;
                    
                        {
                            if (blower.E.a() == false) return;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4646328932597388225L, (long)l2);
                        return;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = 500.0;
                    objectArray[0] = l7;
                    object = this.P.a(objectArray);
                }
                
                if (callSite != null) break block54;
                if (object == false) {
                    return;
                }
            
                Object[] objectArray = new Object[3];
                objectArray[2] = l6;
                objectArray[1] = (SilentAltMode)this.A.a();
                objectArray[0] = itemStack -> {
                    boolean bl;
                    long l = S ^ 0x15A99EA064FFL;
                    
                    bl = itemStack.getItem() == Items.WIND_CHARGE;
                
                    return bl;
                };
                object = ClientComponent118.b(objectArray);
            }
            CallSite callSite2 = object;
            
            Object[] objectArray = new Object[5];
            objectArray[4] = (int)callSite2;
            objectArray[3] = l4;
            objectArray[2] = (SilentAltMode)this.A.a();
            objectArray[1] = 15;
            objectArray[0] = this;
            bl = PacketComponent2.f(objectArray);
            if (callSite != null) break block55;
            if (!bl) {
                return;
            }
        
            
            Object[] objectArray = new Object[2];
            objectArray[1] = l5;
            objectArray[0] = InteractionHand.MAIN_HAND;
            ClientComponent140.a(objectArray);
            Blower.l.player.swing(InteractionHand.MAIN_HAND);
            this.P.a(new Object[0]);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l3;
            objectArray2[0] = this;
            PacketComponent2.i(objectArray2);
            bl = this.E.a();
        
        }
        if (!bl) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4646328932597388225L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float[] a(Object[] objectArray) {
        Object object;
        Blower blower;
        Object object2;
        CallSite callSite;
        long l;
        block20: {
            block21: {
                CallSite callSite2;
                CallSite callSite3;
                CallSite callSite4;
                long l2;
                long l3;
                block18: {
                    block19: {
                        l3 = (Long)objectArray[0];
                        long l4 = l3 = S ^ l3;
                        long l5 = l4 ^ 0x38D5DB681881L;
                        l = l4 ^ 0x2DA4F211F5EFL;
                        l2 = l4 ^ 0x3D229DE3EF0FL;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6204676861197012081L, (long)l3);
                        callSite4 = ZkmStringPool.a("r", (long)6164558188104548316L, (long)l3);
                        
                        callSite3 = callSite;
                        if (callSite4 != null) break block18;
                    
                        {
                            if (callSite3 != null) break block19;
                            return null;
                        }
                    }
                    callSite3 = callSite;
                }
                object2 = callSite3.position();
                
                blower = this;
                if (callSite4 != null) break block20;
            
                {
                    if (blower.L.a(new Object[0]) <= 0) break block21;
                    callSite2 = callSite;
                }
                if (callSite2 instanceof Player) {
                    object = (Player)callSite;
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l2;
                    objectArray3[1] = (int)this.L.a(new Object[0]);
                    objectArray3[0] = object;
                    object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)6129040079192857646L, (long)l3);
                }
            }
            blower = this;
        }
        if (blower.F.a() == FeetBodyMode.Body) {
            object2 = object2.add(0.0, (double)callSite.getBbHeight() * 0.5, 0.0);
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = object2;
        object = ClientComponent102.a(objectArray4);
        this.N = callSite;
        return object;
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
                    var2_2 = (Player)var1_1[0];
                    var5_3 = (Integer)var1_1[1];
                    var3_4 = (Long)var1_1[2];
                    var6_5 = (var3_4 = Blower.S ^ var3_4) ^ 29896279050782L;
                    var8_6 = ZkmStringPool.a("r", (long)-7855244061511075668L, (long)var3_4);
                    
                    cfr_temp_0 = var2_2.xo - var2_2.getX();
                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    if (var8_6 != null) break block24;
                
                    {
                        if (v0 != false) break block25;
                        cfr_temp_1 = var2_2.yo - var2_2.getY();
                        ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) != false) goto lbl36
                    }
lbl-1000:
                    // 1 sources

                    {
                        cfr_temp_2 = var2_2.zo - var2_2.getZ();
                        if ((cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1)) == 0) {
                            return new Vec3(var2_2.getX(), var2_2.getY(), var2_2.getZ());
                        }
                    }
                }
                v0 = var5_3;
            }
            v7 = new Object[3];
            v7[2] = var6_5;
            v7[1] = var2_2;
            v7[0] = (int)v0;
            var9_7 = ClientComponent100.a(v7);
            
            v8 /* !! */  = var9_7;
            if (var8_6 != null) break block26;
        
            {
                if (v8 /* !! */  == null) return var2_2.position();
            }
            v8 /* !! */  = var9_7.getFirst();
        }
        var10_8 = ((LocalPlayer)v8 /* !! */ ).position();
        return new Vec3(var10_8.x, var10_8.y, var10_8.z);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private LivingEntity a(Object[] var1_1) {
        block63: {
            block64: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (var2_2 = Blower.S ^ var2_2) ^ 116216598006436L;
                var7_4 = new ArrayList<E>();
                var6_5 = ZkmStringPool.a("r", (long)7310068776436322082L, (long)var2_2);
                for (Entity var9_7 : Blower.l.level.entitiesForRendering()) {
                    block62: {
                        block60: {
                            block61: {
                                block58: {
                                    block59: {
                                        block56: {
                                            block57: {
                                                block54: {
                                                    block55: {
                                                        block52: {
                                                            block53: {
                                                                block50: {
                                                                    block51: {
                                                                        
                                                                        v0 = var9_7;
                                                                        if (var2_2 <= 0L) return (LivingEntity)v0;
                                                                        if (var6_5 != null) return (LivingEntity)v0;
                                                                        v1 = v0 instanceof LivingEntity;
                                                                        v2 = var6_5;
                                                                        if (var2_2 < 0L) ** GOTO lbl34
                                                                        if (v2 != null) break block50;
                                                                        ** GOTO lbl20
                                                                    
                                                                        if (var2_2 > 0L) continue;
                                                                    }
                                                                    v5 = new Object[2];
                                                                    v5[1] = var9_7;
                                                                    v5[0] = var4_3;
                                                                    v1 = (int)this.M.b(v5);
                                                                }
                                                                
                                                                v2 = var6_5;
lbl34:
                                                                // 2 sources

                                                                if (var2_2 > 0L) {
                                                                    if (v2 != null) break block52;
                                                                    if (v1 != 0) break block53;
                                                                }
                                                                ** GOTO lbl47
                                                            
                                                                if (var2_2 > 0L) continue;
                                                            }
                                                            v1 = this.D.a().booleanValue();
                                                        }
                                                        
                                                        v2 = var6_5;
lbl47:
                                                        // 2 sources

                                                        if (v2 != null) break block54;
                                                        if (v1 == 0) break block55;
                                                        ** GOTO lbl53
                                                    
                                                        if (var2_2 > 0L) continue;
                                                    }
                                                    v1 = (cfr_temp_0 = Blower.l.player.distanceTo(var9_7) - (float)this.J.a(new Object[0]).intValue()) == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                }
                                                
                                                v8 = var6_5;
lbl72:
                                                // 2 sources

                                                if (var2_2 >= 0L) {
                                                    if (v8 != null) break block56;
                                                    if (v1 <= 0) break block57;
                                                }
                                                ** GOTO lbl85
                                            
                                                if (var2_2 > 0L) continue;
                                            }
                                            v1 = (int)((LivingEntity)var9_7).isDeadOrDying();
                                        }
                                        
                                        v8 = var6_5;
lbl85:
                                        // 2 sources

                                        if (var2_2 > 0L) {
                                            if (v8 != null) break block58;
                                            if (v1 == 0) break block59;
                                        }
                                        ** GOTO lbl98
                                    
                                        if (var2_2 >= 0L) continue;
                                    }
                                    v1 = (cfr_temp_1 = ((LivingEntity)var9_7).getHealth() + ((LivingEntity)var9_7).getAbsorptionAmount() - 0.0f) == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                                }
                                
                                v8 = var6_5;
lbl98:
                                // 2 sources

                                if (var2_2 > 0L) {
                                    if (v8 != null) break block60;
                                    if (v1 > 0) break block61;
                                }
                                ** GOTO lbl115
                            
                                if (var2_2 >= 0L) continue;
                            }
                            v14 = new Object[2];
                            v14[1] = var9_7.getEyePosition();
                            v14[0] = Blower.l.player.getEyePosition();
                            cfr_temp_2 = (double)VectorHelper.a(v14).c(new Object[]{new ClientComponent11((Entity)Blower.l.player)}) - (double)this.K.a(new Object[0]).intValue() * 1.417;
                            v1 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                        }
                        
                        v8 = var6_5;
lbl115:
                        // 2 sources

                        if (v8 != null) break block62;
                        if (v1 > 0) {
                            continue;
                        }
                    
                        v1 = (int)var7_4.add((LivingEntity)var9_7);
                    }
                    if (var2_2 >= 0L) continue;
                }
                
                v0 = this.I.a();
                v17 = var6_5;
                if (var2_2 <= 0L) ** GOTO lbl160
                if (v17 != null) break block63;
                if (v0 != HighestLowestMode.Highest) break block64;
                ** GOTO lbl137
            
                v19 = var7_4.stream().max(Comparator.comparing((Function<LivingEntity, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getTarget$1(net.minecraft.world.entity.LivingEntity ), (Lnet/minecraft/world/entity/LivingEntity;)Ljava/lang/Float;)())).orElse(null);
                return (LivingEntity)v19;
            }
            v0 = this.H.a();
        }
        
        v17 = var6_5;
lbl160:
        // 2 sources

        if (v17 != null) return (LivingEntity)v0;
        if (v0 == DistanceHealthMode.Health) {
            return var7_4.stream().min(Comparator.comparing((Function<LivingEntity, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getTarget$2(net.minecraft.world.entity.LivingEntity ), (Lnet/minecraft/world/entity/LivingEntity;)Ljava/lang/Float;)())).orElse(null);
        }
    
        v0 = var7_4.stream().min(Comparator.comparing((Function<LivingEntity, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getTarget$3(net.minecraft.world.entity.LivingEntity ), (Lnet/minecraft/world/entity/LivingEntity;)Ljava/lang/Float;)())).orElse(null);
        return (LivingEntity)v0;
    }

    private static /* synthetic */ Float lambda$getTarget$3(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.distanceTo((Entity)Blower.l.player));
    }

    private static /* synthetic */ Float lambda$getTarget$2(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.getHealth() + livingEntity.getAbsorptionAmount());
    }

    private static /* synthetic */ Float lambda$getTarget$1(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.distanceTo((Entity)Blower.l.player));
    }

    private static /* synthetic */ Float lambda$getTarget$0(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.getHealth() + livingEntity.getAbsorptionAmount());
    }

    private static /* synthetic */ boolean lambda$onRotate$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x1AFC17C9EA2AL;
        
        bl = itemStack.getItem() == Items.WIND_CHARGE;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$handleHotbar$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x3AD35A30B1E2L;
        
        bl = itemStack.getItem() == Items.WIND_CHARGE;
    
        return bl;
    }

    static {
        S = 75888908773503L;
        V = new HashMap(13);
        x = new Blower();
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

