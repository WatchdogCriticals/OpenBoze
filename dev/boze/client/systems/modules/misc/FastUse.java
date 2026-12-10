/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.protocol.game.ServerboundUseItemOnPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.BoatItem
 *  net.minecraft.world.item.EggItem
 *  net.minecraft.world.item.EndCrystalItem
 *  net.minecraft.world.item.ExperienceBottleItem
 *  net.minecraft.world.item.FireworkRocketItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.LingeringPotionItem
 *  net.minecraft.world.item.SnowballItem
 *  net.minecraft.world.item.SplashPotionItem
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnarchyGhostMode11;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.VanillaDynamicMode;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.ItemHelper6;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.state.DoubleState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.LingeringPotionItem;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.SplashPotionItem;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FastUse
extends Module {
    public static final FastUse x;
    public static boolean y;
    private final ModeOption z;
    public final ToggleOption A;
    private final ToggleOption B;
    private final ValueSetting2 C;
    private final ValueSetting2 D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    public final ToggleOption K;
    private final ModeOption L;
    private final Value0Setting M;
    private final ToggleOption N;
    private final ValueSetting9 O;
    private final ToggleOption P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private final ToggleOption S;
    private final ToggleOption T;
    private int U;
    private int V;
    private final DoubleState W;
    private final LongState16 X;
    public static boolean Y;
    private static final long Z;
    private static final Map cb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a() {
        Object object;
        long l = Z ^ 0x60EA95CB6BF0L;
        long l2 = l ^ 0x5EEE9AEB36F7L;
        CallSite callSite = ZkmStringPool.a("r", (long)-2898074439680485912L, (long)l);
        
        if (this.z.a() != AnarchyGhostMode11.Anarchy) return false;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-2967561235371605040L, (long)l);
            if (callSite == null) return object;
        }
        if (object) return false;
        return 1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b() {
        Object object;
        long l = Z ^ 0x488C52F45F05L;
        long l2 = l ^ 0x76885DD40202L;
        CallSite callSite = ZkmStringPool.a("r", (long)-2075366954724777699L, (long)l);
        
        if (this.z.a() == AnarchyGhostMode11.Ghost) return true;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-2151539051762813147L, (long)l);
            if (callSite == null) return object;
        }
        if (!object) return 0;
        return true;
    }

    public FastUse() {
        long l;
        long l2 = l = Z ^ 0x393ED098554L;
        long l3 = l2 ^ 0x392FDA559AA1L;
        long l4 = l2 ^ 0x1080AFFFFF9EL;
        super("FastUse", "Removes item use delay", HudGraphMode.Misc, l4);
        this.z = new ModeOption("Mode", AnarchyGhostMode11.Anarchy, "Mode for FastUse\n - Anarchy: Removes item use delay (Blatant)\n - Ghost: Auto-clicks for items (Legit)\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = Z ^ 0x2A078FD91857L;
                    long l2 = l ^ 0x140380F94550L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6602081015309081009L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-6523938867162730377L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.A = new ToggleOption("NCPStrict", true, "NCP Strict", this::a);
        this.B = new ToggleOption("GhostFix", true, "Ghost Fix", this::a);
        this.C = new ValueSetting2("Delay", 0, 0, 5, 1, "Delay for fast use", this::a);
        this.D = new ValueSetting2("StartDelay", 0, 0, 10, 1, "Delay to start fast use", this::a);
        this.E = new ToggleOption("FastXP", true, "XP faster", this::a);
        this.F = new ToggleOption("FastPlace", false, "Place blocks faster", this::a);
        this.G = new ToggleOption("FastCrystal", false, "Place crystals faster", this::a);
        this.H = new ToggleOption("FastEat", false, "Remove eat delay", this::a);
        this.I = new ToggleOption("FastThrow", false, "Throw snowballs, eggs, potions faster", this::a);
        this.J = new ToggleOption("NoCrystalPlace", false, "Prevent manual crystal placing", this::a);
        this.K = new ToggleOption("PacketEat", false, "Keep eating if you stop right clicking", this::a);
        this.L = new ModeOption("Clicking", VanillaDynamicMode.Normal, "Click mode", this::b);
        this.M = new Value0Setting("CPS", new int[]{10, 14}, 1, 20, 1, "Clicks per second", this::b);
        this.N = new ToggleOption("Limit", false, "Limit clicks, strictly\nMakes high CPS harder to detect\n", this::b);
        this.O = new ValueSetting9("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            FastUse fastUse;
            long l;
            block7: {
                l = Z ^ 0x6B9F5EA9310FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8270592627811365097L, (long)l);
                
                fastUse = this;
                if (callSite == null) break block7;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)fastUse, (long)-8160343916148688128L, (long)l) == false) return false;
                }
                fastUse = this;
            }
            
            if (fastUse.L.a() != VanillaDynamicMode.Vanilla) return false;
            return true;
        
        });
        this.P = new ToggleOption("XP", true, "XP bottles faster", this::b);
        this.Q = new ToggleOption("Blocks", false, "Place blocks faster", this::b);
        this.R = new ToggleOption("Crystals", false, "Place crystals faster", this::b);
        this.S = new ToggleOption("Rockets", false, "Use firework rockets faster", this::b);
        this.T = new ToggleOption("Throwables", false, "Throw eggs, snowballs, and splash potions faster", this::b);
        this.W = new DoubleState(this.L, this.M, this.N, this.O, l3);
        this.X = new LongState16();
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        block32: {
            FastUse fastUse;
            CallSite callSite;
            Minecraft minecraft;
            long l = Z ^ 0x22A5054091D3L;
            long l2 = l ^ 0x20B8BB066BC3L;
            CallSite callSite2 = ZkmStringPool.a("r", (long)3306973537540992971L, (long)l);
            
            minecraft = FastUse.l;
        
            {
                if (minecraft.level == null) return;
            }
            
            if (FastUse.l.player == null) {
                return;
            }
        
            
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (long)3351372319650671799L, (long)l);
        
            {
                if (callSite == false) return;
            }
            int n = ++this.U;
            
            
            if (n <= this.C.a(new Object[0])) return;
        
        
            {
                fastUse = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            
            if (ZkmStringPool.a("\u00fd", (Object)fastUse, (Object)objectArray, (long)3398203125587842769L, (long)l) == false) break block32;
        
            {
                ++this.V;
                this.U = 0;
                if (((MinecraftClientAccessor)FastUse.l).getItemUseCooldown() == 0) return;
            }
            
            if (this.V <= this.D.a(new Object[0])) return;
            ((MinecraftClientAccessor)FastUse.l).setItemUseCooldown(0);
            return;
        
        }
        this.V = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        CallSite callSite;
        CallSite callSite2;
        Minecraft minecraft;
        long l;
        long l2 = l = Z ^ 0x7F94EE26BEEBL;
        long l3 = l2 ^ 0x44F414C44309L;
        long l4 = l2 ^ 0x633E858EEBAL;
        long l5 = l2 ^ 0x324615B76BF7L;
        long l6 = l2 ^ 0x2E0E118595A6L;
        CallSite callSite3 = ZkmStringPool.a("r", (long)206294600566522099L, (long)l);
        
        minecraft = FastUse.l;
    
        {
            if (minecraft.level == null) return;
        }
        
        if (FastUse.l.player == null) {
            return;
        }
    
        
        callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (long)82391328844969188L, (long)l);
    
        {
            if (callSite2 == false) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = SequentialVanillaMode.Vanilla;
        boolean bl = clientComponent8.a(objectArray);
        
        if (bl) {
            return;
        }
    
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)254666573900902633L, (long)l);
    
        
        if (callSite != false) {
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = clientComponent8;
            objectArray3[2] = this.W;
            objectArray3[1] = l6;
            objectArray3[0] = FastUse.l.options.keyUse;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)11346672768999838L, (long)l);
            return;
        }
    
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        this.W.a(objectArray4);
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
        block45: {
            v0 = var2_2 = FastUse.Z ^ 15964279257618L;
            var4_3 = v0 ^ 9169541778373L;
            var6_4 = v0 ^ 36151628254121L;
            var8_5 = v0 ^ 73791608639994L;
            var10_6 = ZkmStringPool.a("r", (long)442925927170458634L, (long)var2_2);
            
            v1 = FastUse.l;
        
            {
                if (v1.player == null) return;
            }
            
            if (FastUse.l.level == null) {
                return;
            }
        
            
            v5 = ZkmStringPool.a("\u00fd", (Object)this, (long)379247397645830006L, (long)var2_2);
        
            {
                if (v5 == false) return;
            }
            
            
            if (!this.B.a().booleanValue()) ** GOTO lbl76
        
        
            {
                v11 = new Object[1];
                v11[0] = var4_3;
                v12 = new Object[2];
                v12[1] = var6_4;
                v12[0] = PacketComponent2.c(v11).getItem();
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)361406195378513047L, (long)var2_2) == false) ** GOTO lbl76
            }
            var12_7 = var1_1.c;
            
            v13 = var12_7;
        
            {
                if (!(v13 instanceof ServerboundUseItemOnPacket)) break block45;
            }
            var11_8 = (ServerboundUseItemOnPacket)var12_7;
            
            v16 = new Object[2];
            v16[1] = ZkmStringPool.a("\u00fd", (Object)var11_8, (long)319915723930671287L, (long)var2_2).getBlockPos();
            v16[0] = var8_5;
            if (ClientComponent94.e(v16)) {
                return;
            }
        
            var1_1.a(new Object[0]);
        }
        
        return;
lbl76:
        // 2 sources

        v18 = this.J.a();
    
        
        
        if (v18 == false) return;
    
        v21 = var1_1.c instanceof ServerboundUseItemOnPacket;
    
        
        
        if (v21 == false) return;
    
        v24 = FastUse.l.player.getItemInHand((InteractionHand)ZkmStringPool.a("\u00fd", (Object)((ServerboundUseItemOnPacket)var1_1.c), (long)564107041949528123L, (long)var2_2)).getItem() instanceof EndCrystalItem;
    
        
        if (v24 == false) return;
    
        
        if (FastUse.Y) {
        }
        ** GOTO lbl114
    
        
        FastUse.Y = false;
        return;
lbl114:
        // 1 sources

        var1_1.b(new Object[]{true});
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        Item item = (Item)objectArray[0];
        long l = (Long)objectArray[1];
        l = Z ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)8541871629787346085L, (long)l);
        
        bl = item instanceof ExperienceBottleItem;
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (!(item instanceof BoatItem)) return false;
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
    private boolean c(Object[] var1_1) {
        block85: {
            block86: {
                block83: {
                    block84: {
                        block81: {
                            block82: {
                                block79: {
                                    block80: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (var2_2 = FastUse.Z ^ var2_2) ^ 44896896598138L;
                                        var7_4 = FastUse.l.player.getMainHandItem().getItem();
                                        var6_5 = ZkmStringPool.a("r", (long)6296178786199934287L, (long)var2_2);
                                        var8_6 = FastUse.l.player.getOffhandItem().getItem();
                                        
                                        v0 = this.P.a();
                                        if (var6_5 == null) break block79;
                                    
                                        {
                                            if (!v0) break block80;
                                            if (var7_4 instanceof ExperienceBottleItem != false) return true;
                                        }
                                        v0 = var8_6 instanceof ExperienceBottleItem;
                                        v6 = var6_5;
                                        if (var2_2 <= 0L) ** GOTO lbl40
                                        if (v6 != null) {
                                            if (v0) {
                                                return true;
                                            } else {
                                                ** GOTO lbl35
                                            }
                                        }
                                        break block79;
                                    }
                                    v0 = this.Q.a();
                                }
                                
                                v6 = var6_5;
lbl40:
                                // 2 sources

                                if (v6 == null) break block81;
                            
                                {
                                    if (!v0) break block82;
                                    v12 = var7_4 instanceof BlockItem;
                                    if (var6_5 == null) return v12;
                                }
                                if (v12 != false) return true;
                                v0 = var8_6 instanceof BlockItem;
                                v13 = var6_5;
                                if (var2_2 <= 0L) ** GOTO lbl72
                                if (v13 != null) {
                                    if (v0) {
                                        return true;
                                    } else {
                                        ** GOTO lbl67
                                    }
                                }
                                break block81;
                            }
                            v0 = this.R.a();
                        }
                        
                        v13 = var6_5;
lbl72:
                        // 2 sources

                        if (v13 == null) break block83;
                    
                        {
                            if (!v0) break block84;
                            v19 = var7_4 instanceof EndCrystalItem;
                            if (var6_5 == null) return v19;
                        }
                        if (v19 != false) return true;
                        v0 = var8_6 instanceof EndCrystalItem;
                        v20 = var6_5;
                        if (var2_2 < 0L) ** GOTO lbl104
                        if (v20 != null) {
                            if (v0) {
                                return true;
                            } else {
                                ** GOTO lbl99
                            }
                        }
                        break block83;
                    }
                    v0 = this.S.a();
                }
                
                v20 = var6_5;
lbl104:
                // 2 sources

                if (v20 == null) break block85;
            
                {
                    if (!v0) break block86;
                    v26 = var7_4 instanceof FireworkRocketItem;
                    if (var6_5 == null) return v26;
                }
                if (v26 != false) return true;
                v0 = var8_6 instanceof FireworkRocketItem;
                v27 = var6_5;
                if (var2_2 < 0L) ** GOTO lbl136
                if (v27 != null) {
                    if (v0) {
                        return true;
                    } else {
                        ** GOTO lbl131
                    }
                }
                break block85;
            }
            v0 = this.T.a();
        }
        
        v27 = var6_5;
lbl136:
        // 2 sources

        if (v27 == null) return v0;
    
        {
            if (v0 == false) return false;
            v33 = new Object[2];
            v33[1] = var7_4;
            v33[0] = var4_3;
            v34 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)6113299989721758967L, (long)var2_2);
            if (var6_5 == null) return (boolean)v34 /* !! */ ;
        }
        if (v34 /* !! */  == false) {
            v35 = new Object[2];
            v35[1] = var8_6;
            v35[0] = var4_3;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v35, (long)6113299989721758967L, (long)var2_2) == false) return false;
        }
        v34 /* !! */  = (CallSite)true;
        return (boolean)v34 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        l = Z ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)3178636705512255027L, (long)l);
        
        bl = item instanceof EggItem;
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (item instanceof SnowballItem) return true;
        }
        if (item instanceof SplashPotionItem) return true;
        if (!(item instanceof LingeringPotionItem)) return false;
        return true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block83: {
            block84: {
                block81: {
                    block82: {
                        block79: {
                            block80: {
                                block77: {
                                    block78: {
                                        var2_2 = (Long)var1_1[0];
                                        v0 = var2_2 = FastUse.Z ^ var2_2;
                                        var4_3 = v0 ^ 91740093180475L;
                                        var6_4 = v0 ^ 44949351959174L;
                                        var9_5 = FastUse.l.player.getMainHandItem().getItem();
                                        var10_6 = FastUse.l.player.getOffhandItem().getItem();
                                        var8_7 = ZkmStringPool.a("r", (long)-206604256907313394L, (long)var2_2);
                                        
                                        v1 = this.E.a();
                                        if (var8_7 == null) break block77;
                                        if (!v1) break block78;
                                        ** GOTO lbl18
                                    
                                    }
                                    v1 = this.F.a();
                                }
                                
                                v6 = var8_7;
lbl49:
                                // 2 sources

                                if (v6 == null) break block79;
                                if (!v1) break block80;
                                ** GOTO lbl55
                            
                            }
                            v1 = this.G.a();
                        }
                        
                        v13 = var8_7;
lbl93:
                        // 2 sources

                        if (v13 == null) break block81;
                        if (!v1) break block82;
                        ** GOTO lbl99
                    
                    }
                    v1 = this.H.a();
                }
                
                v21 = var8_7;
lbl137:
                // 2 sources

                if (v21 == null) break block83;
                if (!v1) break block84;
                ** GOTO lbl143
            
            }
            v1 = this.I.a();
        }
        
        v27 = var8_7;
lbl172:
        // 2 sources

        if (v27 == null) return v1;
        if (v1 == false) return false;
        ** GOTO lbl178
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block24: {
            block25: {
                block23: {
                    block22: {
                        var4_2 = (KeyMapping)var1_1[0];
                        var2_3 = (Long)var1_1[1];
                        var5_4 = (DoubleState)var1_1[2];
                        var6_5 = (ClientComponent8)var1_1[3];
                        v0 = var2_3 = FastUse.Z ^ var2_3;
                        var7_6 = v0 ^ 23068542769968L;
                        var9_7 = v0 ^ 132611754116439L;
                        var11_8 = ZkmStringPool.a("r", (long)3205627261567987283L, (long)var2_3);
                        
                        v1 = var4_2.isDown();
                    
                        {
                            if (v1) break block22;
                        }
                        this.X.a(new Object[0]);
                    }
                    
                    
                    if (var4_2.isDown()) {
                    }
                    ** GOTO lbl66
                
                    v5 = new Object[1];
                    v5[0] = var7_6;
                    v6 = var5_4.a(v5);
                
                    var12_9 = v6;
                    
                    v8 = var12_9;
                    if (var2_3 < 0L) break block23;
                
                    {
                        if (v8 <= 0) break block24;
                        if (var2_3 <= 0L) break block25;
                        v8 = ((KeyBindingAccessor)var4_2).getClickCount();
                    }
                }
                
                if (v8 != 0) break block24;
                v12 = (KeyBindingAccessor)var4_2;
            
                v12.setClickCount(var12_9);
            }
            var6_5.a(new Object[0]);
        }
        
        if (var2_3 <= 0L) return;
        return;
lbl66:
        // 1 sources

        v14 = new Object[1];
        v14[0] = var9_7;
        var5_4.a(v14);
        return;
    
    }

    static {
        Z = 110861969373958L;
        cb = new HashMap(13);
        x = new FastUse();
        y = false;
        Y = false;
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

