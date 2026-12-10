/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 *  net.minecraft.client.gui.screens.LevelLoadingScreen
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Holder
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundContainerClosePacket
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.ShearsItem
 *  net.minecraft.world.item.TridentItem
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.DropExperienceBlock
 *  net.minecraft.world.level.block.RedStoneOreBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec2
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnarchyGhostMode8;
import dev.boze.client.enums.AwaitSilentMode3;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.SilkTouchFortuneMode;
import dev.boze.client.enums.SwordAxeMode4;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent119;
import dev.boze.client.gui.components.ClientComponent120;
import dev.boze.client.gui.components.ClientComponent121;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState3;
import dev.boze.client.utils.state.ModuleState31;
import dev.boze.client.utils.state.ModuleState6;
import dev.boze.client.utils.state.ModuleState7;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.RedStoneOreBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoTool
extends Module {
    public static final AutoTool x;
    private final ModeOption y;
    private final ToggleOption z;
    private final ToggleOption A;
    private final Value0Setting B;
    private final ModeOption C;
    private final ToggleOption D;
    private final ModeOption E;
    private final ModeOption F;
    private final ModeOption G;
    private final ModeOption H;
    private final ToggleOption I;
    private final ModeOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ValueSetting2 N;
    private final ToggleOption O;
    private final ValueSetting2 P;
    private final ModeOption Q;
    private final ToggleOption R;
    private final RangeSliderOption S;
    private final RangeSliderOption T;
    private final RangeSliderOption U;
    private final SliderOption V;
    public int W;
    private int X;
    private int Y;
    private int Z;
    private final LongState16 aa;
    private final LongState16 ab;
    private final LongState16 ac;
    private final LongState16 ad;
    private final LongState16 ae;
    private boolean af;
    private Vec2 ag;
    private double ah;
    private boolean ai;
    private boolean aj;
    private boolean ak;
    private boolean al;
    private boolean am;
    private boolean an;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        Object object;
        block8: {
            long l = bb ^ 0x7BAECBAED86CL;
            long l2 = l ^ 0x3F01E652CE4L;
            CallSite callSite = ZkmStringPool.a("r", (long)-3615082389589815301L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-3692309742979720765L, (long)l);
            if (callSite == null) return (boolean)object;
        
            {
                if (object == false && this.y.a() != AnarchyGhostMode8.Ghost) break block8;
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
                long l = bb ^ 0x4A55BC92E5B8L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1152758488426434001L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (long)-868608658639762146L, (long)l);
                if (callSite == null) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        AwaitSilentMode3 awaitSilentMode3;
        Enum enum_;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)8051236075439795604L, (long)l);
            
            enum_ = this.Q.a();
            awaitSilentMode3 = AwaitSilentMode3.Auto;
            if (callSite == null) break block7;
        
            {
                if (enum_ == awaitSilentMode3) return true;
            }
            enum_ = this.Q.a();
            awaitSilentMode3 = AwaitSilentMode3.Silent;
        }
        
        if (enum_ != awaitSilentMode3) return false;
        return true;
    
    }

    public AutoTool() {
        long l;
        long l2 = l = bb ^ 0x5F67D8B68FBAL;
        long l3 = l2 ^ 0x57FB1220EB1CL;
        long l4 = l2 ^ 0x389F6F91C9D0L;
        long l5 = l2 ^ 0x486B629887EFL;
        long l6 = l2 ^ 0x2C7251F6C153L;
        long l7 = l2 ^ 0x7BEB8B124CBCL;
        long l8 = l2 ^ 0x7741DF75EAB1L;
        int n = (int)(l8 >>> 48);
        int n2 = (int)(l8 << 16 >>> 48);
        int n3 = (int)(l8 << 32 >>> 32);
        long l9 = l2 ^ 0x7C1C59A6B00AL;
        long l10 = l2 ^ 0xA2E40AB5CFFL;
        long l11 = l2 ^ 0x211C98555DF2L;
        int n4 = (int)(l11 >>> 32);
        int n5 = (int)(l11 << 32 >>> 48);
        int n6 = (int)(l11 << 48 >>> 48);
        super("AutoTool", "Automatically swaps to the best tool or weapon when you mine or attack", HudGraphMode.Misc, l10);
        this.y = new ModeOption("Mode", AnarchyGhostMode8.Anarchy, "Mode for AutoTool", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x279586A3FDA1L;
                    long l2 = l ^ 0x5FCB53680929L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1722071041125668298L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-1653071877692195826L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ToggleOption("MultiTask", false, "Place while already using items", this::b);
        this.A = new ToggleOption("SwapBack", false, "Swap back to previous item after breaking block\nOnly applies to block mining, not attacks\n", this::a);
        this.B = new Value0Setting("SwapDelay", new int[]{1, 3}, 0, 20, 1, "Min delay in ticks between swaps", this::a);
        this.C = new ModeOption("Swap", SilentAltMode.Normal, "Mode for swapping items\nHot-bar only modes:\n - Normal: Vanilla swap\n - Silent: Instantaneously swap to tool and back\nWhole inventory modes (you don't need to keep the tool in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n", this::b);
        this.D = new ToggleOption("Tool", true, "Automatically equip the best tool when you mine");
        this.E = new ModeOption("Prefer", SilkTouchFortuneMode.Both, "Preferred tool", l4, (OptionBase)this.D);
        this.F = new ModeOption("PreferOres", SilkTouchFortuneMode.Fortune, "Preferred tool for ores", l4, (OptionBase)this.D);
        this.G = new ModeOption("PreferGlowStone", SilkTouchFortuneMode.SilkTouch, "Preferred tool for glowstone", l4, (OptionBase)this.D);
        this.H = new ModeOption("EChests", SilkTouchFortuneMode.Fortune, "Preferred tool for e-chests", l4, (OptionBase)this.D);
        this.I = new ToggleOption("Weapon", true, "Automatically equip the best weapon when you attack");
        this.J = new ModeOption("WeaponPrefer", SwordAxeMode4.Sword, "Preferred weapon\nFalls back to the best other weapon if none of this type is in your hotbar\n", this.I::a);
        this.K = new ToggleOption("OnlyWhileSneaking", false, "Only swap while sneaking");
        this.L = new ToggleOption("Preserve", false, "Don't equip tools or weapons if they're about to break");
        this.M = new ToggleOption("ToolSaver", false, "Move worn out tools out of your hotbar into your inventory\nPreserve stops you swapping to them, this gets them out of the way\n");
        this.N = new ValueSetting2(n4, (short)n5, "MinDurability", 5, (char)n6, 1, 100, 1, "Durability percentage a hotbar tool must drop below before it is moved out\n", this.M);
        this.O = new ToggleOption("Replace", true, l5, "Pull a fresh tool of the same kind into the slot instead of leaving it empty\n", (OptionBase)this.M);
        this.P = new ValueSetting2("Interval", 2, 0, 20, 1, "Ticks between moves", this::b, this.M, l3);
        this.Q = new ModeOption(l6, "Inventory", AwaitSilentMode3.Await, "How to handle inventory\n - Await: Wait for inventory to be open\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", this::a, this.M);
        this.R = new ToggleOption("KeepMovement", false, "Keep movement while the inventory is open\nSlightly increases chances of getting detected\n", l9, () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x670F99C8E2E2L;
                    long l2 = l ^ 0x271A611C8A68L;
                    callSite = ZkmStringPool.a("r", (long)-622982081196280459L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)-817341361196316092L, (long)l);
                    if (callSite == null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-625227924333469586L, (long)l);
                }
                
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        }, this.M);
        this.S = new RangeSliderOption("OpenDelay", new double[]{0.1, 0.3}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds before opening inventory", (char)n2, () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0xA6F3AD0FD41L;
                    long l2 = l ^ 0x4A7AC20495CBL;
                    callSite = ZkmStringPool.a("r", (long)-1659061368604284202L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)-1510019532076296729L, (long)l);
                    if (callSite == null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1661313814245998643L, (long)l);
                }
                
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        }, this.M, n3);
        this.T = new RangeSliderOption("MoveDelay", new double[]{0.2, 0.4}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds between moves", (char)n2, this::a, this.M, n3);
        this.U = new RangeSliderOption("CloseDelay", new double[]{0.15, 0.3}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds before closing inventory", (char)n2, () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x62BC46D713A9L;
                    long l2 = l ^ 0x22A9BE037B23L;
                    callSite = ZkmStringPool.a("r", (long)437338080714900542L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)424250886990543631L, (long)l);
                    if (callSite == null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)439588254240280869L, (long)l);
                }
                
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        }, this.M, n3);
        this.V = new SliderOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Extra random delay, scaled by mouse delta between the two slots\n", this::a, this.M, l7);
        this.W = -1;
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.aa = new LongState16();
        this.ab = new LongState16();
        this.ac = new LongState16();
        this.ad = new LongState16();
        this.ae = new LongState16();
        this.af = false;
        this.ag = null;
        this.ah = 0.0;
        this.p = true;
        this.q = true;
    }

    @Override
    public void l() {
        this.Y = -1;
        this.W = -1;
        this.X = -1;
        this.Z = -1;
        this.ag = null;
        this.af = false;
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
        block109: {
            block108: {
                block107: {
                    block103: {
                        block106: {
                            block104: {
                                block105: {
                                    block102: {
                                        v0 = var2_2 = AutoTool.bb ^ 104806081162570L;
                                        var4_3 = v0 ^ 107804887460262L;
                                        var6_4 = v0 ^ 95446044897625L;
                                        var8_5 = ZkmStringPool.a("r", (long)-508201676664423715L, (long)var2_2);
                                        
                                        if (ZkmStringPool.a("\u00fd", (Object)this, (long)-524704279113124721L, (long)var2_2) != false) {
                                            return;
                                        }
                                    
                                        
                                        
                                        if (!this.K.a().booleanValue()) break block102;
                                    
                                    
                                        {
                                            ** if (AutoTool.l.player.isShiftKeyDown()) goto lbl25
                                        }
lbl24:
                                        // 1 sources

                                        return;
                                    }
                                    v5 = new Object[2];
                                    v5[1] = (double)(this.B.f(new Object[0]) * 50);
                                    v5[0] = var4_3;
                                    
                                    if (!this.aa.a(v5)) {
                                        return;
                                    }
                                
                                    
                                    
                                    if (!this.D.a().booleanValue()) break block103;
                                
                                
                                    {
                                        v10 = AutoTool.l.gameMode.isDestroying();
                                    }
                                    if (!v10) ** GOTO lbl132
                                    var9_6 = ((ClientPlayerInteractionManagerAccessor)AutoTool.l.gameMode).getDestroyBlockPos();
                                    
                                    
                                    if (var9_6 == null) break block104;
                                
                                    this.ab.a(new Object[0]);
                                
                                    
                                    v13 = this.X;
                                    v14 = -1;
                                
                                    {
                                        if (v13 != v14) break block104;
                                        v18 = this.Z;
                                    }
                                    
                                    if (v18 != -1) break block104;
                                    var11_8 = var9_6;
                                    v19 = new Object[3];
                                    v19[2] = SilentAltMode.Normal;
                                    v19[1] = (Function<ItemStack, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$handleHotbar$0(net.minecraft.core.BlockPos net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Float;)((BlockPos)var11_8);
                                    v19[0] = var6_4;
                                    v20 = ClientComponent118.h(v19);
                                
                                    var10_9 = v20;
                                    
                                    v22 = var10_9;
                                    v23 = AutoTool.l.player.getInventory().getSelectedSlot();
                                
                                    {
                                        if (v22 == v23) break block104;
                                        v27 = var10_9;
                                    }
                                    
                                    if (v27 == -1) break block104;
                                    v28 = this.A.a();
                                
                                    
                                    
                                    if (!v28) break block105;
                                
                                
                                    {
                                        if (this.Y != -1) break block105;
                                    }
                                    this.Y = AutoTool.l.player.getInventory().getSelectedSlot();
                                }
                                ((KeyBindingAccessor)AutoTool.l.options.keyHotbarSlots[var10_9]).setClickCount(1);
                                this.B.g(new Object[0]);
                            }
                            
                            break block103;
lbl132:
                            // 1 sources

                            v34 = this.Y;
                        
                            
                            
                            if (v34 == -1) break block103;
                        
                        
                            {
                                v42 = AutoTool.l.options.keyAttack.isDown();
                                if (!v42) break block106;
                            }
                            v43 = new Object[2];
                            v43[1] = 1000.0;
                            v43[0] = var4_3;
                            v44 = this.ab.a(v43);
                            if (!v44) break block103;
                        }
                        ((KeyBindingAccessor)AutoTool.l.options.keyHotbarSlots[this.Y]).setClickCount(1);
                        this.B.g(new Object[0]);
                        this.Y = -1;
                    }
                    
                    
                    if (this.I.a() == false) return;
                
                    v46 = this.Z;
                
                    
                    v48 = -1;
                
                    {
                        if (v46 == v48) return;
                        v52 = this.W;
                    }
                    
                    if (v52 != -1) break block107;
                
                    {
                        if (this.X == -1) break block108;
                    }
                }
                this.Z = -1;
                return;
            }
            var9_7 = AutoTool.l.player.getInventory().getSelectedSlot();
            
            v56 = this;
        
            {
                if (v56.Z == var9_7) break block109;
            }
            ((KeyBindingAccessor)AutoTool.l.options.keyHotbarSlots[this.Z]).setClickCount(1);
            this.B.g(new Object[0]);
        }
        this.Z = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState31 var1_1) {
        block56: {
            block54: {
                v0 = var2_2 = AutoTool.bb ^ 45210387626465L;
                var4_3 = v0 ^ 103531467933598L;
                var6_4 = v0 ^ 23892636456632L;
                var8_5 = v0 ^ 35745129375218L;
                var10_6 = ZkmStringPool.a("r", (long)3195857027684134518L, (long)var2_2);
                
                if (!this.D.a().booleanValue()) {
                    return;
                }
            
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (long)3434969214110667079L, (long)var2_2) != false) {
                    return;
                }
            
                
                
                if (!this.K.a().booleanValue()) break block54;
            
            
                {
                    ** if (AutoTool.l.player.isShiftKeyDown()) goto lbl32
                }
lbl31:
                // 1 sources

                return;
            }
            v6 = new Object[2];
            v6[1] = var4_3;
            v6[0] = (boolean)this.z.a();
            
            if (ZkmStringPool.a("r", (Object)v6, (long)3188476771744919995L, (long)var2_2) != false) {
                return;
            }
        
            
            
            if (this.X != -1) {
                return;
            }
        
        
            var12_7 = var1_1;
            v10 = new Object[3];
            v10[2] = (SilentAltMode)this.C.a();
            v10[1] = (Function<ItemStack, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$onMinePre$0(dev.boze.client.utils.state.ModuleState31 net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Float;)((ModuleState31)var12_7);
            v10[0] = var8_5;
            var11_8 = ClientComponent118.h(v10);
            
            v11 = var11_8;
            v12 = -1;
        
            {
                if (v11 == v12) break block56;
            }
            this.ab.a(new Object[0]);
        }
        
        
        if (var11_8 == AutoTool.l.player.getInventory().getSelectedSlot()) return;
    
        v16 = var11_8;
        v17 = -1;
    
        
        
        if (v16 == v17) return;
    
    
        {
            v22 = var11_8;
        }
        
        if (v22 != this.W) {
            v23 = new Object[5];
            v23[4] = var11_8;
            v23[3] = var6_4;
            v23[2] = (SilentAltMode)this.C.a();
            v23[1] = 121;
            v23[0] = this;
            PacketComponent2.f(v23);
        }
        ** GOTO lbl-1000
    
        
        v25 = this;
    
        {
            if (v25.C.a() == SilentAltMode.Normal) return;
        }
        
        this.W = var11_8;
        return;
    
lbl-1000:
        // 1 sources

        {
            if (this.C.a() == SilentAltMode.Normal) return;
        }
        v31 = new Object[5];
        v31[4] = var11_8;
        v31[3] = var6_4;
        v31[2] = (SilentAltMode)this.C.a();
        v31[1] = 121;
        v31[0] = this;
        PacketComponent2.f(v31);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ClientComponent8 clientComponent8) {
        AutoTool autoTool;
        int n;
        long l;
        long l2;
        block28: {
            AutoTool autoTool2;
            CallSite callSite;
            long l3;
            block27: {
                block26: {
                    block25: {
                        block24: {
                            long l4 = l2 = bb ^ 0x6715CAC49C84L;
                            long l5 = l4 ^ 0x1A2FEACDC8E9L;
                            l3 = l4 ^ 0x5A4B93FDD868L;
                            l = l4 ^ 0x5FE24C23A533L;
                            callSite = ZkmStringPool.a("r", (long)-8557761767767225581L, (long)l2);
                            
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l5;
                            objectArray[0] = SequentialVanillaMode.Sequential;
                            n = clientComponent8.a(objectArray);
                            if (callSite == null) break block24;
                            if (n != 0) {
                                return;
                            }
                        
                            n = this.D.a().booleanValue();
                        }
                        
                        if (callSite == null) break block25;
                        if (n == 0) {
                            return;
                        }
                    
                        n = ZkmStringPool.a("\u00fd", (Object)this, (long)-8444750375379749854L, (long)l2);
                    }
                    
                    if (callSite == null) break block26;
                    if (n != 0) {
                        return;
                    }
                
                    n = AutoTool.l.gameMode.isDestroying();
                }
                
                if (callSite == null) break block27;
            
                {
                    if (n != 0) return;
                }
                n = this.W;
            }
            
            if (callSite == null) break block28;
        
            {
                if (n == -1) return;
                autoTool2 = this;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = 50.0;
            objectArray[0] = l3;
            n = autoTool2.ab.a(objectArray) ? 1 : 0;
        }
        
        if (n == 0) return;
        this.W = -1;
        autoTool = this;
    
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = autoTool;
        PacketComponent2.i(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState7 var1_1) {
        block78: {
            block77: {
                block75: {
                    block76: {
                        block73: {
                            v0 = var2_2 = AutoTool.bb ^ 75333239127837L;
                            var4_3 = v0 ^ 138444568593783L;
                            var6_4 = v0 ^ 84022326376086L;
                            var8_5 = v0 ^ 132110240632900L;
                            var10_6 = ZkmStringPool.a("r", (long)3073032287502297226L, (long)var2_2);
                            
                            if (!this.I.a().booleanValue()) {
                                return;
                            }
                        
                            
                            
                            if (!this.K.a().booleanValue()) break block73;
                        
                        
                            {
                                ** if (AutoTool.l.player.isShiftKeyDown()) goto lbl26
                            }
lbl25:
                            // 1 sources

                            return;
                        }
                        var12_7 = var1_1.c;
                        
                        v5 = var12_7;
                    
                        {
                            if (v5 instanceof LivingEntity == false) return;
                        }
                        var11_9 = (LivingEntity)var12_7;
                        
                        v8 = new Object[2];
                        v8[1] = var4_3;
                        v8[0] = var1_1.c;
                        if (ZkmStringPool.a("r", (Object)v8, (long)2968406466314493332L, (long)var2_2) != false) {
                            return;
                        }
                    
                        
                        
                        if (this.X != -1) {
                            return;
                        }
                    
                    
                        
                        
                        if (!this.D.a().booleanValue()) break block75;
                    
                    
                        {
                            if (ZkmStringPool.a("\u00fd", (Object)this, (long)2978880261692135355L, (long)var2_2) == false) break block76;
                        }
                        if (AutoTool.l.gameMode.isDestroying() != false) return;
                        
                        
                        if (this.Y != -1) {
                            return;
                        }
                        break block75;
                    
                    
                    }
                    
                    
                    if (this.W != -1) {
                        return;
                    }
                
                
                }
                v22 = new Object[2];
                v22[1] = var6_4;
                v22[0] = var11_9;
                var12_8 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)3090936996692096990L, (long)var2_2);
                
                v23 = var12_8;
            
                {
                    if (v23 != -1) break block77;
                    return;
                }
            }
            
            
            if (ZkmStringPool.a("\u00fd", (Object)this, (long)2978880261692135355L, (long)var2_2) == false) ** GOTO lbl133
        
        
            {
                if (AutoTool.l.player.getInventory().getSelectedSlot() != var12_8) break block78;
                return;
            }
        }
        
        this.Z = (int)var12_8;
        return;
lbl133:
        // 1 sources

        v29 = AutoTool.l.player.getInventory().getSelectedSlot();
    
        
        
        if (v29 == var12_8) {
            return;
        }
    
    
        
        v33 = new Object[5];
        v33[4] = (int)var12_8;
        v33[3] = var8_5;
        v33[2] = (SilentAltMode)this.C.a();
        v33[1] = 122;
        v33[0] = this;
        v34 = PacketComponent2.f(v33);
    
        
        if (v34 == false) return;
        v36 = this;
        v37 = var12_8;
    
        v36.X = (int)v37;
    }

    @EventHandler
    private void a(ModuleState6 moduleState6) {
        int n;
        long l;
        long l2;
        block11: {
            block12: {
                CallSite callSite;
                block9: {
                    block10: {
                        l2 = bb ^ 0x5AEE6D8DA550L;
                        l = l2 ^ 0x6219EB6A9CE7L;
                        callSite = ZkmStringPool.a("r", (long)-5699159123579768121L, (long)l2);
                        
                        n = this.I.a().booleanValue();
                        if (callSite == null) break block9;
                        if (n != false) break block10;
                    
                        return;
                    }
                    n = ZkmStringPool.a("\u00fd", (Object)this, (long)-5541110081180037642L, (long)l2);
                }
                
                if (callSite == null) break block11;
                if (n == false) break block12;
            
                return;
            }
            
            n = this.X;
        
        }
        
        if (n == -1) {
            return;
        }
    
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = this;
        PacketComponent2.i(objectArray);
        this.X = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 playerHelper2) {
        int n;
        long l;
        block39: {
            CallSite callSite;
            long l2;
            block37: {
                int n2;
                int n3;
                long l3;
                block38: {
                    Object object;
                    block35: {
                        long l4;
                        block36: {
                            Object object2;
                            block34: {
                                long l5;
                                block33: {
                                    long l6;
                                    block32: {
                                        long l7;
                                        block31: {
                                            long l8 = l = bb ^ 0x53D777ECB075L;
                                            l7 = l8 ^ 0x2D14BDC46EE4L;
                                            l5 = l8 ^ 0x17441B554F72L;
                                            l4 = l8 ^ 0x1A8005E160AEL;
                                            l2 = l8 ^ 0x297ABA9217F2L;
                                            l3 = l8 ^ 0x2C64189735FAL;
                                            l6 = l8 ^ 0x6E892ED5F499L;
                                            callSite = ZkmStringPool.a("r", (long)-6499382823349590046L, (long)l);
                                            
                                            object2 = this.M.a();
                                            if (callSite == null) break block31;
                                        
                                            {
                                                if (!object2) return;
                                            }
                                            object2 = ZkmStringPool.a("\u00fd", (Object)this, (long)-6467436778142000941L, (long)l);
                                        }
                                        
                                        if (callSite == null) break block32;
                                        if (object2) {
                                            return;
                                        }
                                    
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l7;
                                        object2 = ClientComponent80.a(objectArray);
                                    }
                                    
                                    if (callSite == null) break block33;
                                    if (!object2) {
                                        return;
                                    }
                                
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = (double)((long)this.P.a(new Object[0]).intValue() * mb);
                                    objectArray[0] = l6;
                                    object2 = this.ad.a(objectArray);
                                }
                                
                                if (callSite == null) break block34;
                                if (!object2) {
                                    return;
                                }
                            
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l5;
                                object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6428275890556749081L, (long)l);
                            }
                            n3 = object2;
                            
                            object = n3;
                            if (callSite == null) break block35;
                        
                            {
                                if (object != -1) break block36;
                                return;
                            }
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l4;
                        objectArray[0] = AutoTool.l.player.getInventory().getItem(n3);
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6841965746502550620L, (long)l);
                    }
                    n2 = object;
                    
                    n = n2;
                    if (callSite == null) break block37;
                
                    {
                        if (n != -1) break block38;
                        return;
                    }
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = n3;
                objectArray[1] = l3;
                objectArray[0] = n2;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6626957627822144520L, (long)l);
                this.ad.a(new Object[0]);
                n = AntiCheat.x.M.a().booleanValue() ? 1 : 0;
            }
            
            if (callSite == null) break block39;
        
            {
                if (n == 0) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            n = ClientComponent119.a(objectArray) ? 1 : 0;
        }
        
        if (n != 0) return;
        AutoTool.l.player.connection.send((Packet)new ServerboundContainerClosePacket(0));
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState3 var1_1) {
        block102: {
            block101: {
                block100: {
                    block99: {
                        block103: {
                            block98: {
                                block97: {
                                    v0 = var2_2 = AutoTool.bb ^ 120352805449016L;
                                    var4_3 = v0 ^ 2373683426690L;
                                    var6_4 = v0 ^ 21672809706409L;
                                    var8_5 = v0 ^ 46071016231487L;
                                    var10_6 = v0 ^ 39731135692259L;
                                    var12_7 = v0 ^ 101396326532119L;
                                    var14_8 = v0 ^ 20644788758711L;
                                    var16_9 = v0 ^ 12378961349034L;
                                    var18_10 = v0 ^ 49891059631538L;
                                    var20_11 = v0 ^ 88147946777044L;
                                    var22_12 = ZkmStringPool.a("r", (long)8683137320546941615L, (long)var2_2);
                                    
                                    v1 = this.M.a();
                                
                                    {
                                        if (v1 == false) return;
                                    }
                                    
                                    if (ZkmStringPool.a("\u00fd", (Object)this, (long)8895227354987054494L, (long)var2_2) == false) {
                                        return;
                                    }
                                
                                    v5 = new Object[1];
                                    v5[0] = var6_4;
                                    
                                    
                                    if (ClientComponent80.a(v5) == false) return;
                                
                                    v7 = var1_1.a(new Object[0]);
                                
                                    if (v7) {
                                        return;
                                    }
                                    
                                    v9 = AutoTool.l;
                                
                                    {
                                        if (v9.gameMode != null) break block97;
                                        return;
                                    }
                                }
                                
                                if (AutoTool.l.gui.screen() instanceof LevelLoadingScreen) {
                                    return;
                                }
                            
                                v13 = new Object[1];
                                v13[0] = var8_5;
                                var23_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)8901104630959957930L, (long)var2_2);
                                
                                v14 = var23_13;
                            
                                {
                                    if (v14 != -1) break block98;
                                }
                                v17 /* !! */  = -1;
                                break block103;
                            }
                            v18 = new Object[2];
                            v18[1] = var10_6;
                            v18[0] = AutoTool.l.player.getInventory().getItem((int)var23_13);
                            v17 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)8953519747505907433L, (long)var2_2);
                        }
                        var24_14 = v17 /* !! */ ;
                        
                        v19 = var24_14;
                    
                        {
                            if (v19 != -1) break block99;
                            v24 = AutoTool.l.gui.screen() instanceof InventoryScreen;
                        }
                        if (!v24) ** GOTO lbl158
                        v25 = new Object[1];
                        v25[0] = var18_10;
                        
                        
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)8685390866036912052L, (long)var2_2) == false) return;
                    
                        v27 = this.af;
                    
                        
                        
                        if (v27 == false) return;
                    
                        v30 = AutoTool.l.player.containerMenu.getCarried().isEmpty();
                    
                        
                        
                        if (v30 == false) return;
                    
                    
                        {
                            v35 = this.ae;
                        }
                        v36 = new Object[2];
                        v36[1] = this.U.d(new Object[0]) * 1000.0;
                        v36[0] = var20_11;
                        
                        if (v35.a(v36) == false) return;
                        AutoTool.l.player.closeContainer();
                        this.U.e(new Object[0]);
                        v37 = this.ae;
                    
                        
                        v37.a(new Object[0]);
                        this.af = false;
                        v39 = new Object[1];
                        v39[0] = var4_3;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)8851716690015618582L, (long)var2_2);
                        return;
lbl158:
                        // 1 sources

                        this.ac.a(new Object[0]);
                        return;
                    
                    }
                    
                    
                    if (AutoTool.l.gui.screen() instanceof InventoryScreen) break block100;
                
                
                    {
                        this.ad.a(new Object[0]);
                        this.ag = null;
                        this.ah = this.T.d(new Object[0]) * 1000.0;
                        v48 = new Object[1];
                        v48[0] = var18_10;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v48, (long)8685390866036912052L, (long)var2_2) == false) return;
                        if (AutoTool.l.gui.screen() != null) return;
                    }
                    v49 = new Object[2];
                    v49[1] = this.S.d(new Object[0]) * 1000.0;
                    v49[0] = var20_11;
                    if (this.ac.a(v49) == false) return;
                    this.af = true;
                    this.S.e(new Object[0]);
                    
                    if (this.R.a().booleanValue()) {
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8922776566459380124L, (long)var2_2);
                    }
                
                    
                    if (this.Q.a() == AwaitSilentMode3.Silent) {
                        ClientComponent81.q = true;
                    }
                
                    ((KeyBindingAccessor)AutoTool.l.options.keyInventory).setClickCount(1);
                    return;
                }
                if (!AutoTool.l.player.containerMenu.getCarried().isEmpty()) {
                    return;
                }
                v52 = new Object[2];
                v52[1] = var24_14;
                v52[0] = var12_7;
                var25_15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)8870679722684646947L, (long)var2_2);
                
                if (var25_15 == null) {
                    return;
                }
            
                
                v54 = this;
            
                {
                    if (v54.ag != null) break block101;
                }
                this.ag = new Vec2((float)AutoTool.l.getWindow().getGuiScaledWidth() / 2.0f, (float)AutoTool.l.getWindow().getGuiScaledHeight() / 2.0f);
            }
            var26_16 = this.V.a(new Object[0]);
            
            v57 = new Object[3];
            v57[2] = var25_15;
            v57[1] = var16_9;
            v57[0] = null;
            v58 = ClientComponent121.a(v57);
            v59 = v60;
            v61 = v60;
            v62 = var26_16 == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-var26_16 * 30.0, var26_16 * 30.0);
        
            v59(v62, var26_16 == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-var26_16 * 30.0, var26_16 * 30.0));
            var28_17 = v58.add(v61);
            var29_18 = this.ag.distanceToSqr(var28_17);
            
            v64 = this.ad;
        
            {
                v67 = new Object[2];
                v67[1] = this.ah + Math.sqrt(var29_18) * var26_16 * 10.0;
                v67[0] = var20_11;
                if (v64.a(v67)) break block102;
                return;
            }
        }
        this.ag = var28_17;
        v68 = new Object[3];
        v68[2] = (int)var23_13;
        v68[1] = var14_8;
        v68[0] = var24_14;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v68, (long)8738513267556834997L, (long)var2_2);
        this.T.e(new Object[0]);
        this.ah = this.T.d(new Object[0]) * 1000.0;
        this.ad.a(new Object[0]);
        this.ae.a(new Object[0]);
        var1_1.b(new Object[]{true});
    }

    private void a(Object[] objectArray) {
        this.ai = AutoTool.l.options.keyUp.isDown();
        this.aj = AutoTool.l.options.keyDown.isDown();
        this.ak = AutoTool.l.options.keyLeft.isDown();
        this.al = AutoTool.l.options.keyRight.isDown();
        this.am = AutoTool.l.options.keySprint.isDown();
        this.an = AutoTool.l.options.keyShift.isDown();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void b(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-2338613106515927644L, (long)l);
            
            if (callSite == null) return;
        
            if (this.R.a().booleanValue()) break block5;
            return;
        }
        AutoTool.l.options.keyUp.setDown(this.ai);
        AutoTool.l.options.keyDown.setDown(this.aj);
        AutoTool.l.options.keyLeft.setDown(this.ak);
        AutoTool.l.options.keyRight.setDown(this.al);
        AutoTool.l.options.keySprint.setDown(this.am);
        AutoTool.l.options.keyShift.setDown(this.an);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x5E4FFF5B5D76L;
        long l4 = l2 ^ 0x3D2DD4BDD0C4L;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-561058745320490471L, (long)l);
        while (n < 9) {
            block28: {
                block30: {
                    int n2;
                    int n3;
                    block29: {
                        int n4;
                        block27: {
                            
                            boolean bl;
                            
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l4;
                            objectArray2[0] = n;
                            bl = PacketComponent2.m(objectArray2);
                        
                            if (!bl) break block27;
                            break block28;
                        
                        }
                        
                        n4 = n;
                    
                        {
                            if (this.W == n4) break block28;
                        }
                        
                        if (this.X != n) break block29;
                        break block28;
                    
                    }
                    
                    n3 = n;
                    n2 = AutoTool.l.player.getInventory().getSelectedSlot();
                
                    
                    if (n3 != n2) break block30;
                
                    {
                        if (AutoTool.l.gameMode.isDestroying()) break block28;
                    }
                    boolean bl = AutoTool.l.player.isUsingItem();
                    
                    if (!bl) break block30;
                    break block28;
                
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l3;
                objectArray3[0] = AutoTool.l.player.getInventory().getItem(n);
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-217469844847437953L, (long)l) != false) {
                    return n;
                }
            
            }
            ++n;
        }
        return -1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private Slot a(Object[] objectArray) {
        int n;
        int n2;
        long l;
        block4: {
            l = (Long)objectArray[0];
            int n3 = (Integer)objectArray[1];
            long l2 = (l = bb ^ l) ^ 0x501D636CFA13L;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = n3;
            n2 = ClientComponent121.a(objectArray2);
            CallSite callSite = ZkmStringPool.a("r", (long)3323319892467477553L, (long)l);
            
            n = n2;
            if (callSite == null) break block4;
            if (n < 0) return null;
        
            n = n2;
        }
        
        if (n < AutoTool.l.player.containerMenu.slots.size()) return (Slot)AutoTool.l.player.containerMenu.slots.get(n2);
        return null;
    
    }

    private void c(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = (Integer)objectArray[2];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0xA4BE82FC5B9L;
        long l4 = l2 ^ 0xB36AB6B4A97L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = n - 9;
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = n2;
        objectArray3[0] = l3;
        ClientComponent120.a(new Object[0]).c(objectArray2).d(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block16: {
            var4_2 = (ItemStack)var1_1[0];
            var2_3 = (Long)var1_1[1];
            var2_3 = AutoTool.bb ^ var2_3;
            var5_4 = ZkmStringPool.a("r", (long)-5203411522470611482L, (long)var2_3);
            
            v0 = var4_2.isEmpty();
            if (var5_4 == null) return v0;
        
            {
                if (v0 != false) return false;
                ** if (var4_2.isDamageableItem()) goto lbl21
            }
lbl20:
            // 1 sources

            return false;
lbl21:
            // 1 sources

            var6_5 = var4_2.getMaxDamage();
            
            v4 = var6_5;
        
            {
                if (v4 > 0) break block16;
                return false;
            }
        }
        var7_6 = (float)(var6_5 - var4_2.getDamageValue()) / (float)var6_5;
        
        if (!(var7_6 < (float)this.N.a(new Object[0]).intValue() / 100.0f)) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int b(Object[] var1_1) {
        block44: {
            block36: {
                var2_2 = (ItemStack)var1_1[0];
                var3_3 = (Long)var1_1[1];
                v0 = var3_3 = AutoTool.bb ^ var3_3;
                var5_4 = v0 ^ 91860256125610L;
                var7_5 = v0 ^ 108046635992394L;
                var10_6 = -1;
                var9_7 = ZkmStringPool.a("r", (long)-2888296309574363707L, (long)var3_3);
                var11_8 = -1;
                var12_9 /* !! */  = -1;
                var13_10 = 0;
                while (var13_10 <= 0) {
                    block42: {
                        block43: {
                            block39: {
                                block40: {
                                    block41: {
                                        block38: {
                                            block37: {
                                                block45: {
                                                    var14_11 = AutoTool.l.player.getInventory().getItem(var13_10);
                                                    
                                                    v1 = (int)var14_11.isEmpty();
                                                    v2 = var9_7;
                                                    if (var3_3 > 0L) {
                                                        if (v2 == null) break block36;
                                                    }
                                                    ** GOTO lbl98
                                                
                                                    {
                                                        if (var9_7 == null || var3_3 <= 0L) break block37;
                                                        if (v1 == 0) ** GOTO lbl-1000
                                                    }
                                                    if (var3_3 < 0L) break block45;
                                                    if (var10_6 != -1) break block39;
                                                    var10_6 = var13_10;
                                                }
                                                
                                                break block39;
lbl-1000:
                                                // 1 sources

                                                {
                                                    v9 = this.O.a();
                                                }
                                            }
                                            if (!v9) break block39;
                                            
                                            if (var3_3 <= 0L || var14_11.getItem() == var2_2.getItem()) break block38;
                                            break block39;
                                        
                                        }
                                        
                                        v11 = new Object[2];
                                        v11[1] = var5_4;
                                        v11[0] = var14_11;
                                        v12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-3231498140113274717L, (long)var3_3);
                                        if (var9_7 == null) break block40;
                                        if (v12 == false) break block41;
                                    
                                        if (var3_3 > 0L) break block39;
                                    }
                                    v14 = new Object[3];
                                    v14[2] = var14_11;
                                    v14[1] = var7_5;
                                    v14[0] = var2_2;
                                    v12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-2889982374220580559L, (long)var3_3);
                                }
                                var15_12 = v12;
                                
                                v15 = var9_7;
                                if (var3_3 <= 0L) break block42;
                                if (v15 == null) break block43;
                                if (var15_12 <= var12_9 /* !! */ ) break block39;
                            
                                var12_9 /* !! */  = (int)var15_12;
                                var11_8 = var13_10;
                            }
                            ++var13_10;
                        }
                        v15 = var9_7;
                    }
                    if (v15 != null) continue;
                }
                if (var3_3 <= 0L) break block44;
                v1 = var11_8;
            }
            
            v2 = var9_7;
lbl98:
            // 2 sources

            if (v2 == null) return v1;
        
            {
                if (v1 == -1) break block44;
            }
            v1 = var11_8;
            return v1;
        }
        v1 = var10_6;
        return v1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int c(Object[] objectArray) {
        int n;
        block6: {
            ItemStack itemStack = (ItemStack)objectArray[0];
            long l = (Long)objectArray[1];
            ItemStack itemStack2 = (ItemStack)objectArray[2];
            long l2 = (l = bb ^ l) ^ 0x1C87FD4B9BDL;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = itemStack;
            objectArray2[0] = l2;
            Object2IntMap object2IntMap = ItemHelper7.a(objectArray2);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = itemStack2;
            objectArray3[0] = l2;
            Object2IntMap object2IntMap2 = ItemHelper7.a(objectArray3);
            int n2 = 0;
            ObjectIterator objectIterator = object2IntMap.keySet().iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)4623495896280203782L, (long)l);
            while (objectIterator.hasNext()) {
                Holder holder = (Holder)objectIterator.next();
                
                n = object2IntMap2.getInt((Object)holder);
                if (callSite == null) break block6;
            
                {
                    if (n != object2IntMap.getInt((Object)holder)) continue;
                }
                ++n2;
            }
            n = n2;
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int d(Object[] var1_1) {
        block30: {
            var2_2 = (LivingEntity)var1_1[0];
            var3_3 = (Long)var1_1[1];
            v0 = var3_3 = AutoTool.bb ^ var3_3;
            var5_4 = v0 ^ 16704728031844L;
            var7_5 = v0 ^ 72480541012435L;
            var10_6 = (SwordAxeMode4)this.J.a();
            var11_7 = -1;
            var12_8 = -1;
            var13_9 = 0.0;
            var9_10 = ZkmStringPool.a("r", (long)-8161942607318102891L, (long)var3_3);
            var15_11 = 0.0;
            var17_12 = 0;
            while (var17_12 < 0) {
                block26: {
                    block29: {
                        block28: {
                            block27: {
                                block25: {
                                    var18_13 = AutoTool.l.player.getInventory().getItem(var17_12);
                                    v1 = new Object[2];
                                    v1[1] = var18_13;
                                    v1[0] = var5_4;
                                    var19_14 = ZkmStringPool.a("r", (Object)v1, (long)-8173881938532449908L, (long)var3_3);
                                    
                                    
                                    if (var19_14 != null) break block25;
                                    break block26;
                                
                                
                                }
                                
                                v4 = this.L.a().booleanValue();
                                if (var3_3 < 0L) break block27;
                            
                                {
                                    if (v4 == 0) break block28;
                                }
                                v4 = var18_13.getMaxDamage() - var18_13.getDamageValue();
                            }
                            
                            if (v4 > 0) break block28;
                            break block26;
                        
                        }
                        v8 = new Object[4];
                        v8[3] = var7_5;
                        v8[2] = var18_13;
                        v8[1] = var2_2;
                        v8[0] = AutoTool.l.player;
                        var20_15 = ClientComponent91.i(v8);
                        
                        if (!(var20_15 > var15_11)) break block29;
                    
                        var15_11 = var20_15;
                        var12_8 = var17_12;
                    }
                    
                    if (var3_3 <= 0L) continue;
                    if (var19_14 != var10_6) break block26;
                
                    {
                        ** if ((var20_15 == var13_9 ? 0 : (var20_15 > var13_9 ? 1 : -1)) <= 0) goto lbl76
                    }
lbl-1000:
                    // 1 sources

                    {
                        var13_9 = var20_15;
                        var11_7 = var17_12;
                    }
                }
                ++var17_12;
            }
            
            v12 = var11_7;
            if (var3_3 < 0L) return v12;
        
            {
                if (v12 == -1) break block30;
            }
            v12 = var11_7;
            return v12;
        }
        v12 = var12_8;
        return v12;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static SwordAxeMode4 a(Object[] var0) {
        block21: {
            block22: {
                block19: {
                    block20: {
                        block17: {
                            block18: {
                                var1_1 = (Long)var0[0];
                                var3_2 = (ItemStack)var0[1];
                                var1_1 = AutoTool.bb ^ var1_1;
                                var4_3 = ZkmStringPool.a("r", (long)-119387382818882440L, (long)var1_1);
                                
                                v0 = var3_2;
                                if (var4_3 == null) break block17;
                            
                                if (!v0.is(ItemTags.SWORDS)) break block18;
                                return SwordAxeMode4.Sword;
                            }
                            v0 = var3_2;
                        }
                        var5_4 = v0.getItem();
                        
                        v3 = var5_4 instanceof AxeItem;
                        v4 = var4_3;
                        if (var1_1 < 0L) ** GOTO lbl40
                        if (v4 == null) break block19;
                    
                        if (!v3) break block20;
                        return SwordAxeMode4.Axe;
                    }
                    v3 = var5_4 instanceof MaceItem;
                }
                
                if (var1_1 < 0L) break block21;
                v4 = var4_3;
lbl40:
                // 2 sources

                if (v4 == null) break block21;
            
                if (!v3) break block22;
                return SwordAxeMode4.Mace;
            }
            v3 = var5_4 instanceof TridentItem;
        }
        
        if (!v3) return null;
        return SwordAxeMode4.Trident;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float a(Object[] var0) {
        block40: {
            block41: {
                block38: {
                    block39: {
                        block37: {
                            block36: {
                                block34: {
                                    block35: {
                                        var3_1 = (Long)var0[0];
                                        var1_2 = (ItemStack)var0[1];
                                        var2_3 = (BlockState)var0[2];
                                        v0 = var3_1 = AutoTool.bb ^ var3_1;
                                        var5_4 = v0 ^ 42195429809548L;
                                        var7_5 = v0 ^ 53485725529961L;
                                        var9_6 = ZkmStringPool.a("r", (long)-2673246416020727607L, (long)var3_1);
                                        
                                        v1 = var1_2.is(ItemTags.MINING_ENCHANTABLE);
                                        if (var9_6 == null) break block34;
                                    
                                        {
                                            if (v1 != 0) break block35;
                                            ** if (var1_2.is((TagKey)ItemTags.WEAPON_ENCHANTABLE)) goto lbl35
                                        }
lbl-1000:
                                        // 1 sources

                                        {
                                            if (!(var1_2.getItem() instanceof ShearsItem)) {
                                                return -1.0f;
                                            }
                                        }
                                    }
                                    v1 = AutoTool.x.L.a().booleanValue();
                                }
                                
                                if (var9_6 == null) break block36;
                            
                                {
                                    if (v1 == 0) break block37;
                                }
                                v1 = var1_2.getMaxDamage() - var1_2.getDamageValue();
                            }
                            
                            if (v1 <= 15) {
                                return -1.0f;
                            }
                        
                        }
                        var10_7 = 0.0f;
                        var10_7 += var1_2.getDestroySpeed(var2_3);
                        
                        v11 = var10_7;
                        v12 = AutoTool.l.player.getMainHandItem().getDestroySpeed(var2_3);
                        if (var9_6 == null) break block38;
                    
                        {
                            if (!(v11 <= v12)) break block39;
                            return -1.0f;
                        }
                    }
                    var10_7 *= 1000.0f;
                    v15 = new Object[3];
                    v15[2] = var5_4;
                    v15[1] = Enchantments.UNBREAKING;
                    v15[0] = var1_2;
                    var10_7 += (float)ItemHelper7.a(v15);
                    v16 = new Object[3];
                    v16[2] = var5_4;
                    v16[1] = Enchantments.EFFICIENCY;
                    v16[0] = var1_2;
                    v11 = var10_7 += (float)ItemHelper7.a(v16);
                    v17 = new Object[3];
                    v17[2] = var5_4;
                    v17[1] = Enchantments.MENDING;
                    v17[0] = var1_2;
                    v12 = ItemHelper7.a(v17);
                }
                var10_7 = v11 + v12;
                v18 = new Object[2];
                v18[1] = var2_3.getBlock();
                v18[0] = var7_5;
                var11_8 = ZkmStringPool.a("r", (Object)v18, (long)-2682596752979420465L, (long)var3_1);
                
                v19 = var11_8;
                v20 = SilkTouchFortuneMode.Fortune;
                if (var9_6 == null) break block40;
                if (v19 != v20) break block41;
            
                v22 = new Object[3];
                v22[2] = var5_4;
                v22[1] = Enchantments.FORTUNE;
                v22[0] = var1_2;
                var10_7 += (float)ItemHelper7.a(v22);
            }
            v19 = var11_8;
            v20 = SilkTouchFortuneMode.SilkTouch;
        }
        if (v19 != v20) return var10_7;
        v23 = new Object[3];
        v23[2] = var5_4;
        v23[1] = Enchantments.SILK_TOUCH;
        v23[0] = var1_2;
        var10_7 += (float)ItemHelper7.a(v23);
        return var10_7;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static SilkTouchFortuneMode a(Object[] var0) {
        block25: {
            block26: {
                block23: {
                    block24: {
                        block22: {
                            block21: {
                                var1_1 = (Long)var0[0];
                                var3_2 = (Block)var0[1];
                                var1_1 = AutoTool.bb ^ var1_1;
                                var4_3 = ZkmStringPool.a("r", (long)9153190929479384361L, (long)var1_1);
                                
                                v0 = var3_2 instanceof DropExperienceBlock;
                                if (var4_3 == null) break block21;
                            
                                {
                                    if (v0 != false) return (SilkTouchFortuneMode)AutoTool.x.F.a();
                                    v4 = var3_2;
                                    if (var1_1 < 0L) break block22;
                                }
                                v0 = v4 instanceof RedStoneOreBlock;
                            }
                            if (v0 != false) return (SilkTouchFortuneMode)AutoTool.x.F.a();
                            v4 = var3_2;
                        }
                        
                        v5 = Blocks.NETHER_QUARTZ_ORE;
                        v6 = var4_3;
                        if (var1_1 >= 0L) {
                            if (v6 == null) break block23;
                        }
                        ** GOTO lbl47
                    
                        {
                            if (v4 != v5) break block24;
                            return (SilkTouchFortuneMode)AutoTool.x.F.a();
                        }
                    }
                    v4 = var3_2;
                    v5 = Blocks.GLOWSTONE;
                }
                
                if (var1_1 <= 0L) break block25;
                v6 = var4_3;
lbl47:
                // 2 sources

                if (v6 == null) break block25;
            
                {
                    if (v4 != v5) break block26;
                    return (SilkTouchFortuneMode)AutoTool.x.G.a();
                }
            }
            v4 = var3_2;
            v5 = Blocks.ENDER_CHEST;
        }
        
        if (v4 != v5) return (SilkTouchFortuneMode)AutoTool.x.E.a();
        return (SilkTouchFortuneMode)AutoTool.x.H.a();
    
    }

    private static /* synthetic */ Float lambda$onMinePre$0(ModuleState31 moduleState31, ItemStack itemStack) {
        long l = bb ^ 0x6D77DCBDF527L;
        long l2 = l ^ 0x2963CCF028F0L;
        Object[] objectArray = new Object[3];
        objectArray[2] = AutoTool.l.level.getBlockState(moduleState31.a(new Object[0]));
        objectArray[1] = itemStack;
        objectArray[0] = l2;
        return Float.valueOf((float)ZkmStringPool.a("r", (Object)objectArray, (long)-2119614578542811605L, (long)l));
    }

    private static /* synthetic */ Float lambda$handleHotbar$0(BlockPos blockPos, ItemStack itemStack) {
        long l = bb ^ 0x3D7C0BED3A73L;
        long l2 = l ^ 0x79681BA0E7A4L;
        Object[] objectArray = new Object[3];
        objectArray[2] = AutoTool.l.level.getBlockState(blockPos);
        objectArray[1] = itemStack;
        objectArray[0] = l2;
        return Float.valueOf((float)ZkmStringPool.a("r", (Object)objectArray, (long)3297142689919117695L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 37996680581769L;
        fb = new HashMap(13);
        long l = bb ^ 0x70D0EC38646L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 60226003975284343L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new AutoTool();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

