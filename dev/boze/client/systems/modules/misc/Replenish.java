/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.ChatScreen
 *  net.minecraft.client.gui.screens.LevelLoadingScreen
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Holder
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket
 *  net.minecraft.network.protocol.game.ServerboundContainerClosePacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket$Action
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.EndCrystalItem
 *  net.minecraft.world.item.ExperienceBottleItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.MapItem
 *  net.minecraft.world.item.SplashPotionItem
 *  net.minecraft.world.item.component.Fireworks
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.phys.Vec2
 */
package dev.boze.client.systems.modules.misc;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnarchyGhostMode13;
import dev.boze.client.enums.AwaitSilentMode5;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent119;
import dev.boze.client.gui.components.ClientComponent120;
import dev.boze.client.gui.components.ClientComponent121;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ItemStackAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.DoubleHand;
import dev.boze.client.systems.modules.combat.Offhand;
import dev.boze.client.utils.ItemHelper6;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState3;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Replenish
extends Module {
    public static final Replenish x;
    public static boolean y;
    private final ModeOption z;
    private final ValueSetting4 A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ToggleOption D;
    private final ValueSetting2 E;
    private final ModeOption F;
    private final ToggleOption G;
    private final RangeSliderOption H;
    private final RangeSliderOption I;
    private final RangeSliderOption J;
    private final SliderOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final ToggleOption P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private final ToggleOption S;
    private final ToggleOption T;
    private final ToggleOption U;
    private final ToggleOption V;
    private final ItemStack[] W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private volatile ClientboundContainerSetContentPacket aa;
    private final HashMap ab;
    private boolean ac;
    private int ad;
    private ItemStack ae;
    private final ItemStack[] af;
    private final LongState16 ag;
    private boolean ah;
    private Vec2 ai;
    private long aj;
    public boolean ak;
    private final LongState16 al;
    private final LongState16 am;
    private final LongState16 an;
    private boolean ao;
    private boolean ap;
    private boolean aq;
    private boolean ar;
    private boolean as;
    private boolean at;
    private boolean au;
    private boolean av;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            long l2 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l2 = bb ^ l2) ^ 0x5DCFD872523AL;
            CallSite callSite = ZkmStringPool.a("r", (long)-5233285578384149136L, (long)l2);
            
            if (!y) return;
        
            {
                localPlayer = Replenish.l.player;
                if (callSite == null) break block6;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = Replenish.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[Replenish @" + localPlayer.tickCount + "] " + string;
        ChatImpl.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        AwaitSilentMode5 awaitSilentMode5;
        Enum enum_;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)1220932625185985246L, (long)l);
            
            enum_ = this.F.a();
            awaitSilentMode5 = AwaitSilentMode5.Auto;
            if (callSite == null) break block7;
        
            {
                if (enum_ == awaitSilentMode5) return true;
            }
            enum_ = this.F.a();
            awaitSilentMode5 = AwaitSilentMode5.Silent;
        }
        
        if (enum_ != awaitSilentMode5) return false;
        return true;
    
    }

    private AnarchyGhostMode13 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x168A0AA5574BL;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-5229432728310865300L, (long)l) != false) {
            return AnarchyGhostMode13.Ghost;
        }
    
        return (AnarchyGhostMode13)this.z.a();
    }

    public Replenish() {
        long l;
        long l2 = l = bb ^ 0x25EBE5E5F64CL;
        long l3 = l2 ^ 0x3F79CC493C70L;
        long l4 = l2 ^ 0x7D3CEE7AE760L;
        super("Replenish", "Automatically refills stacks in your hotbar", HudGraphMode.Misc, l4);
        this.z = new ModeOption("Mode", AnarchyGhostMode13.Anarchy, "Mode for replenish", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0xEA8853166ACL;
                    long l2 = l ^ 0x7B68C378504DL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5657122425189960878L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-5734420151484832406L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.A = new ValueSetting4("Cancel", "What to cancel when swapping\nThis is not necessary on most servers", () -> {
            boolean bl;
            long l = bb ^ 0x2360A818C4DFL;
            long l2 = l ^ 0x6F3ABDD07595L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1200661444094715607L, (long)l) == AnarchyGhostMode13.Anarchy;
        
            return bl;
        });
        this.B = new ToggleOption("Movement", false, l3, "Cancel movement when swapping", (OptionBase)this.A);
        this.C = new ToggleOption("Eating", false, l3, "Cancel eating when swapping", (OptionBase)this.A);
        this.D = new ToggleOption("Attacks", false, l3, "Cancel attacks when swapping", (OptionBase)this.A);
        this.E = new ValueSetting2("Threshold", 16, 1, 63, 1, "Threshold for refilling items", () -> {
            boolean bl;
            long l = bb ^ 0x36537A613E81L;
            long l2 = l ^ 0x7A096FA98FCBL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1515586571611661175L, (long)l) == AnarchyGhostMode13.Anarchy;
        
            return bl;
        });
        this.F = new ModeOption("Inventory", AwaitSilentMode5.Await, "How to handle inventory\n - Await: Wait for inventory to be open\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", () -> {
            boolean bl;
            long l = bb ^ 0x5B6BC3ABB09L;
            long l2 = l ^ 0x49ECA9F20A43L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8034349093422078209L, (long)l) == AnarchyGhostMode13.Ghost;
        
            return bl;
        });
        this.G = new ToggleOption("KeepMovement", false, "Keep movement after swapping\nSlightly increases chances of getting detected\n", () -> {
            Object object;
            block8: {
                Replenish replenish;
                CallSite callSite;
                long l;
                long l2;
                block7: {
                    long l3 = l2 = bb ^ 0x7FDDDA92DB41L;
                    long l4 = l3 ^ 0x3387CF5A6A0BL;
                    l = l3 ^ 0x1C857FC5CC81L;
                    callSite = ZkmStringPool.a("r", (long)905413009864937151L, (long)l2);
                    
                    replenish = this;
                    if (callSite == null) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        if (ZkmStringPool.a("\u00fd", (Object)replenish, (Object)objectArray, (long)1096564411089287497L, (long)l2) != AnarchyGhostMode13.Ghost) break block8;
                    }
                    replenish = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                object = ZkmStringPool.a("\u00fd", (Object)replenish, (Object)objectArray, (long)1069996151512833343L, (long)l2);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.H = new RangeSliderOption("OpenDelay", new double[]{0.1, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before opening inventory", () -> {
            Object object;
            block8: {
                Replenish replenish;
                CallSite callSite;
                long l;
                long l2;
                block7: {
                    long l3 = l2 = bb ^ 0x25D2D29B9024L;
                    long l4 = l3 ^ 0x6988C753216EL;
                    l = l3 ^ 0x468A77CC87E4L;
                    callSite = ZkmStringPool.a("r", (long)5185321415952106970L, (long)l2);
                    
                    replenish = this;
                    if (callSite == null) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        if (ZkmStringPool.a("\u00fd", (Object)replenish, (Object)objectArray, (long)4923170561590735404L, (long)l2) != AnarchyGhostMode13.Ghost) break block8;
                    }
                    replenish = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                object = ZkmStringPool.a("\u00fd", (Object)replenish, (Object)objectArray, (long)5024954899716920922L, (long)l2);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.I = new RangeSliderOption("SwapDelay", new double[]{0.2, 0.4}, 0.0, 1.0, 0.01, "Delay in seconds before swapping item", () -> {
            boolean bl;
            long l = bb ^ 0x4BE424EAE001L;
            long l2 = l ^ 0x7BE3122514BL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3780758402493825545L, (long)l) == AnarchyGhostMode13.Ghost;
        
            return bl;
        });
        this.J = new RangeSliderOption("CloseDelay", new double[]{0.15, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before closing inventory", () -> {
            Object object;
            block8: {
                Replenish replenish;
                CallSite callSite;
                long l;
                long l2;
                block7: {
                    long l3 = l2 = bb ^ 0x5DE849F4DB79L;
                    long l4 = l3 ^ 0x11B25C3C6A33L;
                    l = l3 ^ 0x3EB0ECA3CCB9L;
                    callSite = ZkmStringPool.a("r", (long)912135468842372743L, (long)l2);
                    
                    replenish = this;
                    if (callSite == null) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        if (ZkmStringPool.a("\u00fd", (Object)replenish, (Object)objectArray, (long)1085338580222081393L, (long)l2) != AnarchyGhostMode13.Ghost) break block8;
                    }
                    replenish = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                object = ZkmStringPool.a("\u00fd", (Object)replenish, (Object)objectArray, (long)1072210621897055495L, (long)l2);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.K = new SliderOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Extra random delay, scaled by mouse delta between two slots", () -> {
            boolean bl;
            long l = bb ^ 0x3B9F737F23B9L;
            long l2 = l ^ 0x77C566B792F3L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-590108135211793999L, (long)l) == AnarchyGhostMode13.Ghost;
        
            return bl;
        });
        this.L = new ToggleOption("Mainhand", true, "Replenish mainhand");
        this.M = new ToggleOption("Offhand", false, "Replenish offhand", () -> {
            Object object;
            long l = bb ^ 0x20B6DABF8D8BL;
            long l2 = l ^ 0x6CECCF773CC1L;
            CallSite callSite = ZkmStringPool.a("r", (long)6510783662624675957L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6484507189210951555L, (long)l) != AnarchyGhostMode13.Anarchy) return false;
        
            {
                object = ZkmStringPool.a("\u00fd", (Object)Offhand.x, (Object)new Object[0], (long)6626178803586003561L, (long)l);
                if (callSite == null) return object;
            }
            if (object) return false;
            return 1;
        });
        this.N = new ToggleOption("Other", false, "Replenish other hotbar slots");
        this.O = new ToggleOption("Crystals", true, "Replenish crystal stacks");
        this.P = new ToggleOption("Food", true, "Replenish food stacks");
        this.Q = new ToggleOption("XP", true, "Replenish XP stacks");
        this.R = new ToggleOption("Totems", false, "Replenish totems");
        this.S = new ToggleOption("Splash", false, "Replenish splash potions");
        this.T = new ToggleOption("Stackable", true, "Replenish all other stackable stacks");
        this.U = new ToggleOption("UnStackable", false, "Replenish all other unstackable stacks");
        this.V = new ToggleOption("NotMaps", true, "Don't replenish filled maps");
        this.W = new ItemStack[10];
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.aa = null;
        this.ab = new HashMap();
        this.ac = false;
        this.ad = -1;
        this.ae = ItemStack.EMPTY;
        this.af = new ItemStack[10];
        this.ag = new LongState16();
        this.ah = true;
        this.ai = null;
        this.aj = 0L;
        this.ak = false;
        this.al = new LongState16();
        this.am = new LongState16();
        this.an = new LongState16();
        this.ao = false;
        this.ap = false;
        this.aq = false;
        this.ar = false;
        this.as = false;
        this.at = false;
        this.au = false;
        this.av = false;
        this.p = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void k(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block12: {
            long l2;
            long l3;
            long l4;
            block13: {
                l = (Long)objectArray[0];
                long l5 = l;
                l4 = l5 ^ 0x52C222949E7CL;
                long l6 = l5 ^ 0x6DC56EF633CEL;
                l3 = l5 ^ 0x6019F4CEF97FL;
                l2 = l5 ^ 0x407E34D29F58L;
                callSite = ZkmStringPool.a("r", (long)-511214563244721464L, (long)l);
                
                if (callSite == null) break block12;
            
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l6;
                if (ClientComponent80.a(objectArray2)) break block13;
                return;
            }
            
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = "Module enabled, mode: " + String.valueOf(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-342090226883031746L, (long)l));
            objectArray4[0] = l2;
            ZkmStringPool.a("r", (Object)objectArray4, (long)-356731009137953507L, (long)l);
            this.ak = true;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-484512210363582152L, (long)l);
        
        }
        
        Replenish replenish = this;
        bl = Replenish.l.gui.screen() != null;
    
        replenish.Z = bl;
        this.ag.a(new Object[0]);
        this.ah = true;
        this.ai = null;
        this.aj = 0L;
        this.ao = false;
        this.ap = false;
        this.ac = false;
        this.ad = -1;
        this.ae = ItemStack.EMPTY;
        for (int i = 0; i < this.af.length; ++i) {
            
            this.af[i] = null;
            if (callSite == null) return;
            continue;
        
        }
        this.ak = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block52: {
            block53: {
                block54: {
                    block51: {
                        block50: {
                            block49: {
                                block48: {
                                    block46: {
                                        block47: {
                                            block45: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = var2_2 = Replenish.bb ^ var2_2;
                                                var4_3 = v0 ^ 83442189931537L;
                                                var6_4 = v0 ^ 94266386287992L;
                                                var8_5 = ZkmStringPool.a("r", (long)8335818273011478913L, (long)var2_2);
                                                
                                                v1 = Replenish.l.player;
                                                if (var8_5 == null) break block45;
                                                if (v1 == null) {
                                                    return;
                                                }
                                            
                                                v1 = Replenish.l.player;
                                            }
                                            
                                            v3 = v1.isUsingItem();
                                            if (var8_5 == null) break block46;
                                        
                                            {
                                                if (!v3) break block47;
                                                this.ad = Replenish.l.player.getUsedItemHand() == InteractionHand.OFF_HAND ? 0 : Replenish.l.player.getInventory().getSelectedSlot();
                                            }
                                            this.ae = Replenish.l.player.getUseItem().copy();
                                            this.ac = true;
                                            return;
                                        }
                                        
                                        v3 = this.ac;
                                    
                                    }
                                    if (!v3) {
                                        return;
                                    }
                                    this.ac = false;
                                    var9_6 = this.ae;
                                    var10_7 = this.ad;
                                    
                                    this.ad = -1;
                                    this.ae = ItemStack.EMPTY;
                                    if (var10_7 < 0) return;
                                
                                    {
                                        v11 = var9_6;
                                        if (var2_2 <= 0L || var8_5 == null) break block48;
                                    }
                                    if (v11 == null) return;
                                    v11 = var9_6;
                                }
                                
                                v12 /* !! */  = v11.isEmpty();
                                v13 = var8_5;
                                if (var2_2 > 0L) {
                                    if (v13 == null) break block49;
                                }
                                ** GOTO lbl82
                            
                                {
                                    if (v12 /* !! */  != 0) return;
                                }
                                v12 /* !! */  = var9_6.isStackable();
                            }
                            
                            v13 = var8_5;
lbl82:
                            // 2 sources

                            if (var2_2 >= 0L) {
                                if (v13 == null) break block50;
                                if (v12 /* !! */  != 0) {
                                    return;
                                }
                            }
                            ** GOTO lbl99
                        
                            v17 = new Object[2];
                            v17[1] = var9_6;
                            v17[0] = var6_4;
                            v12 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)8279340158659859033L, (long)var2_2);
                        }
                        
                        if (var2_2 <= 0L) break block51;
                        v13 = var8_5;
lbl99:
                        // 2 sources

                        if (v13 == null) break block51;
                        if (v12 /* !! */  == 0) {
                            return;
                        }
                    
                        v12 /* !! */  = var10_7;
                    }
                    
                    v19 = v12 /* !! */  == 0 ? Replenish.l.player.getOffhandItem() : Replenish.l.player.getInventory().getItem(var10_7);
                
                    var11_8 = v19;
                    
                    v21 = var11_8.isEmpty();
                    v22 = var8_5;
                    if (var2_2 < 0L) break block52;
                    if (v22 == null) break block53;
                
                    {
                        if (v21 != 0) break block54;
                        if (var11_8.getItem() == var9_6.getItem()) return;
                    }
                }
                this.af[var10_7] = var9_6.copy();
                v21 = var10_7;
            }
            v22 = ZkmStringPool.a("\u00fd", (Object)var9_6.getItem().getDefaultInstance().getHoverName(), (long)8087874961426314506L, (long)var2_2);
        }
        v26 = new Object[2];
        v26[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.b>" + v21 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.b>" + (String)v22 + ")";
        v26[0] = var4_3;
        ZkmStringPool.a("r", (Object)v26, (long)8090057660678979156L, (long)var2_2);
    }

    private void c(Object[] objectArray) {
        this.aq = Replenish.l.options.keyUp.isDown();
        this.ar = Replenish.l.options.keyDown.isDown();
        this.as = Replenish.l.options.keyLeft.isDown();
        this.at = Replenish.l.options.keyRight.isDown();
        this.au = Replenish.l.options.keySprint.isDown();
        this.av = Replenish.l.options.keyShift.isDown();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState3 var1_1) {
        block124: {
            block123: {
                block121: {
                    block122: {
                        block119: {
                            block120: {
                                block118: {
                                    block117: {
                                        v0 = var2_2 = Replenish.bb ^ 15768860819997L;
                                        var4_3 = v0 ^ 72625423496023L;
                                        var6_4 = v0 ^ 137482455949029L;
                                        var8_5 = v0 ^ 119914883847645L;
                                        var10_6 = v0 ^ 112141788292326L;
                                        var12_7 = v0 ^ 88723200389747L;
                                        var14_8 = v0 ^ 29738280582384L;
                                        var16_9 = v0 ^ 68821278950552L;
                                        var18_10 = ZkmStringPool.a("r", (long)-3040811696390170653L, (long)var2_2);
                                        
                                        v1 = new Object[1];
                                        v1[0] = var6_4;
                                        if (ClientComponent80.a(v1) == false) return;
                                    
                                        {
                                            v4 = new Object[1];
                                            v4[0] = var4_3;
                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-2996100951418068971L, (long)var2_2) != AnarchyGhostMode13.Anarchy) break block117;
                                            return;
                                        }
                                    }
                                    
                                    if (var1_1.a(new Object[0])) {
                                        return;
                                    }
                                
                                    if (Replenish.l.gui.screen() instanceof LevelLoadingScreen) {
                                        return;
                                    }
                                    
                                    v6 = this;
                                
                                    {
                                        if (v6.ai != null) break block118;
                                    }
                                    this.ai = new Vec2((float)Replenish.l.getWindow().getGuiScaledWidth() / 2.0f, (float)Replenish.l.getWindow().getGuiScaledHeight() / 2.0f);
                                }
                                v9 = new Object[1];
                                v9[0] = var14_8;
                                var19_11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-2949019096245744859L, (long)var2_2);
                                
                                if (var19_11 != null) break block119;
                            
                                if (Replenish.l.gui.screen() instanceof InventoryScreen && this.F.a() == AwaitSilentMode5.Await) {
                                    
                                    v15 = this.ap;
                                
                                    {
                                        if (!v15) break block120;
                                    }
                                    v18 = new Object[2];
                                    v18[1] = "Await mode: all items replenished, transitioning to user inv";
                                    v18[0] = var12_7;
                                    ZkmStringPool.a("r", (Object)v18, (long)-3015243759128274890L, (long)var2_2);
                                    this.ap = false;
                                }
                            }
                            
                            
                            if (Replenish.l.gui.screen() instanceof InventoryScreen) {
                            }
                            ** GOTO lbl153
                        
                            v20 = new Object[1];
                            v20[0] = var8_5;
                            v21 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-2916904988544416669L, (long)var2_2);
                        
                            
                            
                            if (v21 == false) return;
                        
                            v24 = this.ao;
                        
                            
                            
                            if (v24 == false) return;
                        
                            v27 = new Object[2];
                            v27[1] = this.J.d(new Object[0]) * 1000.0;
                            v27[0] = var16_9;
                            v28 = this.an.a(v27);
                        
                            
                            
                            if (v28 == false) return;
                        
                        
                            {
                                Replenish.l.player.closeContainer();
                                this.J.e(new Object[0]);
                                this.an.a(new Object[0]);
                                this.ao = false;
                            }
                            
                            if (this.G.a() == false) return;
                            Replenish.l.options.keyUp.setDown(this.aq);
                            Replenish.l.options.keyDown.setDown(this.ar);
                            Replenish.l.options.keyLeft.setDown(this.as);
                            Replenish.l.options.keyRight.setDown(this.at);
                            Replenish.l.options.keySprint.setDown(this.au);
                            Replenish.l.options.keyShift.setDown(this.av);
                        
                            
                            return;
lbl153:
                            // 1 sources

                            this.al.a(new Object[0]);
                            return;
                        
                        }
                        
                        if (Replenish.l.gui.screen() instanceof InventoryScreen) break block121;
                    
                        {
                            if (this.F.a() != AwaitSilentMode5.Await) break block122;
                        }
                        this.ap = false;
                    }
                    this.am.a(new Object[0]);
                    
                    v38 = new Object[1];
                    v38[0] = var8_5;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-2916904988544416669L, (long)var2_2) == false) return;
                
                    {
                        if (Replenish.l.gui.screen() != null) return;
                        v44 = new Object[2];
                        v44[1] = this.H.d(new Object[0]) * 1000.0;
                        v44[0] = var16_9;
                        if (this.al.a(v44) == false) return;
                    }
                    this.ao = true;
                    this.ap = true;
                    this.H.e(new Object[0]);
                    
                    if (this.G.a().booleanValue()) {
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2981252100755502409L, (long)var2_2);
                    }
                
                    
                    if (this.F.a() == AwaitSilentMode5.Silent) {
                        ClientComponent81.q = true;
                    }
                
                    ((KeyBindingAccessor)Replenish.l.options.keyInventory).setClickCount(1);
                    v47 = new Object[2];
                    v47[1] = "Auto opening inv";
                    v47[0] = var12_7;
                    ZkmStringPool.a("r", (Object)v47, (long)-3015243759128274890L, (long)var2_2);
                    return;
                }
                
                v48 = this;
            
                {
                    if (v48.F.a() != AwaitSilentMode5.Await) break block123;
                }
                
                v51 = this.ap;
            
                {
                    if (v51) break block123;
                }
                this.ap = true;
                v54 = new Object[2];
                v54[1] = "Await mode: inv opened while items need replenishing, marking as replenish inv";
                v54[0] = var12_7;
                ZkmStringPool.a("r", (Object)v54, (long)-3015243759128274890L, (long)var2_2);
            }
            
            v55 = Replenish.l.gui.screen() instanceof InventoryScreen;
        
            if (!v55) {
                return;
            }
            
            v57 = Replenish.l.player;
        
            {
                var20_12 = v57 != null ? Replenish.l.player.inventoryMenu : null;
            }
            
            if (var20_12 == null) break block124;
        
            
            v61 = var20_12.getCarried().isEmpty();
        
            {
                if (v61) break block124;
            }
            v64 = new Object[2];
            v64[1] = "Cursor stack not empty, skipping";
            v64[0] = var12_7;
            ZkmStringPool.a("r", (Object)v64, (long)-3015243759128274890L, (long)var2_2);
            return;
        }
        v65 = new Object[2];
        v65[1] = this.I.d(new Object[0]) * 1000.0;
        v65[0] = var16_9;
        
        
        if (this.am.a(v65) == false) return;
    
        v67 = ((Slot)var19_11.getFirst()).index;
    
        
        v69 = new Object[2];
        v69[1] = "Found next slot pair: from=" + v67 + " to=" + ((Slot)var19_11.getSecond()).index;
        v69[0] = var12_7;
        ZkmStringPool.a("r", (Object)v69, (long)-3015243759128274890L, (long)var2_2);
        v70 = new Object[3];
        v70[2] = (Slot)var19_11.getFirst();
        v70[1] = var10_6;
        v70[0] = null;
        v71 = ClientComponent121.a(v70);
        v72 = v73;
        v74 = v73;
        v75 = this.K.a(new Object[0]) == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-this.K.a(new Object[0]).doubleValue() * 30.0, this.K.a(new Object[0]) * 30.0);
    
        v72(v75, this.K.a(new Object[0]) == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-this.K.a(new Object[0]).doubleValue() * 30.0, this.K.a(new Object[0]) * 30.0));
        var21_13 = v71.add(v74);
        var22_14 = this.ai.distanceToSqr(var21_13);
        this.ai = var21_13;
        v77 = new Object[2];
        v77[1] = "Swapping slots";
        v77[0] = var12_7;
        ZkmStringPool.a("r", (Object)v77, (long)-3015243759128274890L, (long)var2_2);
        Replenish.l.gameMode.handleContainerInput(Replenish.l.player.containerMenu.containerId, ((Slot)var19_11.getFirst()).index, ((Slot)var19_11.getSecond()).index, ContainerInput.SWAP, (Player)Replenish.l.player);
        this.I.e(new Object[0]);
        this.am.a(new Object[0]);
        this.an.a(new Object[0]);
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
    public void a(PlayerHelper3 var1_1) {
        block90: {
            block89: {
                block88: {
                    block87: {
                        block86: {
                            block85: {
                                block91: {
                                    block84: {
                                        v0 = var2_2 = Replenish.bb ^ 98486025597890L;
                                        var4_3 = v0 ^ 23950974943880L;
                                        var6_4 = v0 ^ 42963950429579L;
                                        var8_5 = v0 ^ 103007189106391L;
                                        var10_6 = v0 ^ 81739389042249L;
                                        var12_7 = v0 ^ 51272487949868L;
                                        var14_8 = v0 ^ 8197265720236L;
                                        var16_9 = v0 ^ 78790066145345L;
                                        var18_10 = v0 ^ 109432213030749L;
                                        v1 = ZkmStringPool.a("r", (long)-2012112761713809860L, (long)var2_2);
                                        v2 = new Object[1];
                                        v2[0] = var18_10;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-1826816316230066075L, (long)var2_2);
                                        var20_11 = v1;
                                        
                                        v3 = Replenish.l.gui.screen();
                                    
                                        {
                                            if (v3 == null) break block84;
                                        }
                                        
                                        v6 = Replenish.l.gui.screen() instanceof ChatScreen;
                                    
                                        {
                                            if (v6) break block84;
                                        }
                                        
                                        if (Replenish.l.gui.screen() instanceof ClickGuiScreen) break block84;
                                    
                                        v10 = true;
                                        break block91;
                                    }
                                    v10 = false;
                                }
                                var21_12 = v10;
                                
                                v11 = var21_12;
                            
                                {
                                    if (v11) ** GOTO lbl105
                                    v15 = this.Z;
                                }
                                
                                if (v15) {
                                }
                                ** GOTO lbl105
                            
                                {
                                    v22 = new Object[1];
                                    v22[0] = var4_3;
                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)-1750526093442477622L, (long)var2_2) != AnarchyGhostMode13.Ghost) break block85;
                                }
                                v23 = this;
                                if (!v23.ap) break block85;
                                v24 = new Object[2];
                                v24[1] = "Screen closed after replenish inv, skipping fillItems";
                                v24[0] = var14_8;
                                ZkmStringPool.a("r", (Object)v24, (long)-1731383354647303703L, (long)var2_2);
                                this.ap = false;
                                break block86;
                            }
                            v25 = new Object[2];
                            v25[1] = "Screen closed, filling items";
                            v25[0] = var14_8;
                            ZkmStringPool.a("r", (Object)v25, (long)-1731383354647303703L, (long)var2_2);
                            
                            v26 = new Object[1];
                            v26[0] = var6_4;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)-1895191098972805684L, (long)var2_2);
                            break block86;
lbl105:
                            // 2 sources

                            v27 = this;
                        
                            
                            if (v27.aa == null) break block86;
                        
                            v30 = new Object[2];
                            v30[1] = "Inventory packet received, filling items from packet";
                            v30[0] = var14_8;
                            ZkmStringPool.a("r", (Object)v30, (long)-1731383354647303703L, (long)var2_2);
                            var22_13 = this.aa;
                            this.aa = null;
                            v31 = new Object[2];
                            v31[1] = var22_13;
                            v31[0] = var10_6;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)-2248927616370398537L, (long)var2_2);
                        }
                        this.Z = var21_12;
                        
                        v32 = new Object[1];
                        v32[0] = var4_3;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)-1750526093442477622L, (long)var2_2) == AnarchyGhostMode13.Ghost) {
                            return;
                        }
                    
                        
                        v34 = Replenish.l.player.containerMenu.getItems().size();
                    
                        {
                            if (v34 != 46) return;
                        }
                        v37 = var21_12;
                        
                        if (v37) {
                            return;
                        }
                    
                        this.X = false;
                        this.Y = false;
                        
                        if (!this.L.a().booleanValue()) break block87;
                    
                        var22_13 = Replenish.l.player.getMainHandItem();
                        v40 = new Object[2];
                        v40[1] = "Checking mainhand slot " + Replenish.l.player.getInventory().getSelectedSlot();
                        v40[0] = var14_8;
                        ZkmStringPool.a("r", (Object)v40, (long)-1731383354647303703L, (long)var2_2);
                        v41 = new Object[3];
                        v41[2] = var8_5;
                        v41[1] = var22_13;
                        v41[0] = Replenish.l.player.getInventory().getSelectedSlot();
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)-1822396464311838395L, (long)var2_2);
                    }
                    
                    
                    if (!this.M.a().booleanValue()) break block88;
                
                
                    {
                        ** if (ZkmStringPool.a("\u00fd", (Object)Offhand.x, (Object)new Object[0], (long)-1892193920677655520L, (long)var2_2) != false) goto lbl198
                    }
lbl-1000:
                    // 1 sources

                    {
                        var22_13 = Replenish.l.player.getOffhandItem();
                        v45 = new Object[2];
                        v45[1] = "Checking offhand slot";
                        v45[0] = var14_8;
                        ZkmStringPool.a("r", (Object)v45, (long)-1731383354647303703L, (long)var2_2);
                        v46 = new Object[3];
                        v46[2] = var8_5;
                        v46[1] = var22_13;
                        v46[0] = 45;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)-1822396464311838395L, (long)var2_2);
                    }
                }
                
                if (!this.N.a().booleanValue()) break block89;
            
                for (var22_14 = 0; var22_14 < 9; ++var22_14) {
                    
                    v48 = var22_14;
                
                    {
                        if (v48 == Replenish.l.player.getInventory().getSelectedSlot()) continue;
                    }
                    var23_15 = Replenish.l.player.getInventory().getItem(var22_14);
                    v51 = new Object[3];
                    v51[2] = var8_5;
                    v51[1] = var23_15;
                    v51[0] = var22_14;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v51, (long)-1822396464311838395L, (long)var2_2);
                }
            }
            
            
            if (!this.Y) break block90;
        
            v53 = new Object[1];
            v53[0] = var16_9;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v53, (long)-1815959198025966727L, (long)var2_2);
            this.Y = false;
        
        }
        
        
        if (this.X == false) return;
    
        v56 = AntiCheat.x.M.a();
    
        
        
        if (v56 == false) return;
    
        v59 = new Object[1];
        v59[0] = var12_7;
        v60 = ClientComponent119.a(v59);
    
        
        if (v60 != false) return;
        v62 = new Object[2];
        v62[1] = "Closing inventory screen";
        v62[0] = var14_8;
        ZkmStringPool.a("r", (Object)v62, (long)-1731383354647303703L, (long)var2_2);
        Replenish.l.player.connection.send((Packet)new ServerboundContainerClosePacket(0));
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        Packet packet;
        long l;
        block7: {
            l = bb ^ 0x180B77DAD57DL;
            Packet packet2 = moduleState10.c;
            CallSite callSite = ZkmStringPool.a("r", (long)192752649472065667L, (long)l);
            
            packet = packet2;
            if (callSite == null) break block7;
        
            {
                if (!(packet instanceof ClientboundContainerSetContentPacket)) return;
            }
            packet = packet2;
        }
        ClientboundContainerSetContentPacket clientboundContainerSetContentPacket = (ClientboundContainerSetContentPacket)packet;
        
        if (ZkmStringPool.a("\u00fd", (Object)clientboundContainerSetContentPacket, (long)461330808599215479L, (long)l) != false) return;
        this.aa = clientboundContainerSetContentPacket;
        return;
    
    }

    /*
     * Exception decompiling
     */
    private Pair a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        block115: {
            block114: {
                block113: {
                    block112: {
                        block111: {
                            block109: {
                                block116: {
                                    block117: {
                                        block110: {
                                            block108: {
                                                block107: {
                                                    block106: {
                                                        block105: {
                                                            block104: {
                                                                block103: {
                                                                    var3_2 = (Integer)var1_1[0];
                                                                    var2_3 = (ItemStack)var1_1[1];
                                                                    var4_4 = (Long)var1_1[2];
                                                                    v0 = var4_4 = Replenish.bb ^ var4_4;
                                                                    var6_5 = v0 ^ 72257855262973L;
                                                                    var8_6 = v0 ^ 53471177918154L;
                                                                    var10_7 = v0 ^ 129518779116955L;
                                                                    var12_8 = v0 ^ 138001904329430L;
                                                                    var14_9 = v0 ^ 44501197562539L;
                                                                    var16_10 = v0 ^ 118283613058290L;
                                                                    var18_11 = v0 ^ 77669411644854L;
                                                                    var20_12 = v0 ^ 64370669844266L;
                                                                    var22_13 = ZkmStringPool.a("r", (long)5342668449645201419L, (long)var4_4);
                                                                    
                                                                    v1 = var3_2;
                                                                
                                                                    {
                                                                        if (v1 != -1) break block103;
                                                                    }
                                                                    v4 = new Object[2];
                                                                    v4[1] = "Slot is -1, skipping";
                                                                    v4[0] = var10_7;
                                                                    ZkmStringPool.a("r", (Object)v4, (long)5318635420286158814L, (long)var4_4);
                                                                    return;
                                                                }
                                                                v5 = new Object[2];
                                                                v5[1] = var12_8;
                                                                v5[0] = var3_2;
                                                                
                                                                
                                                                if (!PacketComponent2.m(v5)) break block104;
                                                            
                                                                v7 = new Object[2];
                                                                v7[1] = "Slot " + var3_2 + " is locked, skipping";
                                                                v7[0] = var10_7;
                                                                ZkmStringPool.a("r", (Object)v7, (long)5318635420286158814L, (long)var4_4);
                                                                return;
                                                            
                                                            }
                                                            
                                                            v9 = 45;
                                                        
                                                            {
                                                                var23_14 = var3_2 == v9 ? 45 : 36 + var3_2;
                                                            }
                                                            
                                                            v12 = new Object[2];
                                                            v12[1] = var6_5;
                                                            v12[0] = var23_14;
                                                            v13 = PacketComponent2.b(v12);
                                                        
                                                            {
                                                                if (!v13) break block105;
                                                            }
                                                            v16 = new Object[2];
                                                            v16[1] = "Slot " + var3_2 + " is expected (alt swap), skipping";
                                                            v16[0] = var10_7;
                                                            ZkmStringPool.a("r", (Object)v16, (long)5318635420286158814L, (long)var4_4);
                                                            return;
                                                        }
                                                        
                                                        
                                                        if (System.currentTimeMillis() - this.ab.getOrDefault(var3_2, 0L) >= Replenish.mb) break block106;
                                                    
                                                        v18 = new Object[2];
                                                        v18[1] = "Slot " + var3_2 + " was replenished recently, skipping";
                                                        v18[0] = var10_7;
                                                        ZkmStringPool.a("r", (Object)v18, (long)5318635420286158814L, (long)var4_4);
                                                        return;
                                                    
                                                    }
                                                    
                                                    
                                                    if (var3_2 != 45) break block107;
                                                
                                                    v21 = 9;
                                                    break block108;
                                                
                                                }
                                                v21 = var3_2;
                                            }
                                            var24_15 = v21;
                                            var25_16 = this.af[var24_15];
                                            
                                            v23 = var25_16;
                                        
                                            {
                                                if (v23 == null) break block109;
                                                if (var2_3.isEmpty() || var2_3.getItem() != var25_16.getItem()) ** GOTO lbl-1000
                                            }
                                            this.af[var24_15] = null;
                                            break block109;
lbl-1000:
                                            // 1 sources

                                            {
                                                v31 = this;
                                            }
                                            v32 = new Object[2];
                                            v32[1] = var25_16;
                                            v32[0] = var16_10;
                                            if (ZkmStringPool.a("\u00fd", (Object)v31, (Object)v32, (long)5434752017095011283L, (long)var4_4) == false) break block116;
                                            v33 = new Object[5];
                                            v33[4] = true;
                                            v33[3] = 1;
                                            v33[2] = var3_2;
                                            v33[1] = var25_16;
                                            v33[0] = var14_9;
                                            var26_17 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)5234700907835999890L, (long)var4_4);
                                            
                                            v34 = var26_17;
                                        
                                            {
                                                if (v34 == -1) break block110;
                                            }
                                            v38 = new Object[2];
                                            v38[1] = "Restoring consumed unstackable " + (String)ZkmStringPool.a("\u00fd", (Object)var25_16.getItem().getDefaultInstance().getHoverName(), (long)5311953176307584128L, (long)var4_4) + " in slot " + var3_2;
                                            v38[0] = var10_7;
                                            ZkmStringPool.a("r", (Object)v38, (long)5318635420286158814L, (long)var4_4);
                                            v39 = new Object[4];
                                            v39[3] = var18_11;
                                            v39[2] = true;
                                            v39[1] = (int)var26_17;
                                            v39[0] = var3_2;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)5408600489125480496L, (long)var4_4);
                                            break block117;
                                        }
                                        v40 = new Object[2];
                                        v40[1] = "No replacement for consumed unstackable in slot " + var3_2 + ", clearing";
                                        v40[0] = var10_7;
                                        ZkmStringPool.a("r", (Object)v40, (long)5318635420286158814L, (long)var4_4);
                                    }
                                    this.af[var24_15] = null;
                                    return;
                                }
                                this.af[var24_15] = null;
                            }
                            v41 = new Object[2];
                            v41[1] = var3_2;
                            v41[0] = var8_6;
                            var26_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)5309536932376087324L, (long)var4_4);
                            
                            v42 = new Object[2];
                            v42[1] = var26_18;
                            v42[0] = var16_10;
                            v43 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v42, (long)5434752017095011283L, (long)var4_4);
                        
                            {
                                if (v43 != false) break block111;
                            }
                            v46 = new Object[2];
                            v46[1] = "Slot " + var3_2 + " should not be replenished (item: " + (String)ZkmStringPool.a("\u00fd", (Object)var26_18.getItem().getDefaultInstance().getHoverName(), (long)5311953176307584128L, (long)var4_4) + ")";
                            v46[0] = var10_7;
                            ZkmStringPool.a("r", (Object)v46, (long)5318635420286158814L, (long)var4_4);
                            return;
                        }
                        
                        
                        if (!var2_3.isStackable()) ** GOTO lbl290
                    
                    
                        {
                            if (var2_3.isEmpty()) ** GOTO lbl290
                        }
                        if (!var26_18.isEmpty()) {
                            
                            if (var2_3.getItem() != var26_18.getItem()) break block112;
                            v53 = true;
                            break block113;
                        
                        }
                    }
                    v53 = false;
                }
                var27_19 = v53;
                
                v55 = var27_19;
            
                {
                    if (!v55) break block114;
                    v59 = var2_3.getCount();
                }
                
                if (v59 > Math.min(var2_3.getItem().getDefaultMaxStackSize() - 1, this.E.a(new Object[0]))) break block114;
                v60 = var2_3.getItem().getDefaultInstance();
            
                v62 = new Object[2];
                v62[1] = "Replenishing stackable item " + (String)ZkmStringPool.a("\u00fd", (Object)v60.getHoverName(), (long)5311953176307584128L, (long)var4_4) + " in slot " + var3_2;
                v62[0] = var10_7;
                ZkmStringPool.a("r", (Object)v62, (long)5318635420286158814L, (long)var4_4);
                v63 = new Object[4];
                v63[3] = var20_12;
                v63[2] = Math.min(var2_3.getItem().getDefaultMaxStackSize() - 1, this.E.a(new Object[0])) - var2_3.getCount() + 1;
                v63[1] = var3_2;
                v63[0] = var2_3;
                v64 = new Object[4];
                v64[3] = var18_11;
                v64[2] = false;
                v64[1] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v63, (long)5247565848229023773L, (long)var4_4);
                v64[0] = var3_2;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v64, (long)5408600489125480496L, (long)var4_4);
            }
            
            return;
lbl290:
            // 2 sources

            v65 = var2_3.isEmpty();
        
            
            
            if (v65 == false) return;
        
            v68 = var26_18.isEmpty();
        
            
            
            if (v68 != false) return;
        
            v71 = var26_18.isStackable();
        
            
            
            if (!v71) break block115;
        
            v74 = new Object[2];
            v74[1] = "Replenishing empty slot " + var3_2 + " with stackable item " + (String)ZkmStringPool.a("\u00fd", (Object)var26_18.getItem().getDefaultInstance().getHoverName(), (long)5311953176307584128L, (long)var4_4);
            v74[0] = var10_7;
            ZkmStringPool.a("r", (Object)v74, (long)5318635420286158814L, (long)var4_4);
            v75 = new Object[5];
            v75[4] = true;
            v75[3] = Math.min(var2_3.getItem().getDefaultMaxStackSize() - 1, this.E.a(new Object[0])) - var2_3.getCount() + 1;
            v75[2] = var3_2;
            v75[1] = var26_18;
            v75[0] = var14_9;
            v76 = new Object[4];
            v76[3] = var18_11;
            v76[2] = true;
            v76[1] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v75, (long)5234700907835999890L, (long)var4_4);
            v76[0] = var3_2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v76, (long)5408600489125480496L, (long)var4_4);
            return;
        
        }
        v79 = new Object[2];
        v79[1] = "Replenishing empty slot " + var3_2 + " with unstackable item " + (String)ZkmStringPool.a("\u00fd", (Object)var26_18.getItem().getDefaultInstance().getHoverName(), (long)5311953176307584128L, (long)var4_4);
        v79[0] = var10_7;
        ZkmStringPool.a("r", (Object)v79, (long)5318635420286158814L, (long)var4_4);
        v80 = new Object[5];
        v80[4] = true;
        v80[3] = 1;
        v80[2] = var3_2;
        v80[1] = var26_18;
        v80[0] = var14_9;
        v81 = new Object[4];
        v81[3] = var18_11;
        v81[2] = true;
        v81[1] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v80, (long)5234700907835999890L, (long)var4_4);
        v81[0] = var3_2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v81, (long)5408600489125480496L, (long)var4_4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        block35: {
            block36: {
                CallSite callSite;
                block33: {
                    ItemStack itemStack;
                    block34: {
                        Item item;
                        block31: {
                            Item item2;
                            block32: {
                                boolean bl2;
                                block29: {
                                    block30: {
                                        block27: {
                                            block28: {
                                                block25: {
                                                    long l3;
                                                    block26: {
                                                        boolean bl3;
                                                        l2 = (Long)objectArray[0];
                                                        itemStack = (ItemStack)objectArray[1];
                                                        long l4 = l2 = bb ^ l2;
                                                        l = l4 ^ 0x314FA54BC989L;
                                                        l3 = l4 ^ 0x6A45D78F5991L;
                                                        item2 = itemStack.getItem();
                                                        callSite = ZkmStringPool.a("r", (long)-5893316209757918183L, (long)l2);
                                                        
                                                        bl2 = item2 instanceof MapItem;
                                                        if (callSite == null) break block25;
                                                    
                                                        {
                                                            if (!bl2) break block26;
                                                            bl3 = this.V.a();
                                                        }
                                                        if (bl3) {
                                                            Object[] objectArray2 = new Object[2];
                                                            objectArray2[1] = "Checking shouldReplenish for map (NotMaps): false";
                                                            objectArray2[0] = l;
                                                            ZkmStringPool.a("r", (Object)objectArray2, (long)-5918343196958628916L, (long)l2);
                                                            return false;
                                                        }
                                                    }
                                                    Object[] objectArray3 = new Object[2];
                                                    objectArray3[1] = itemStack;
                                                    objectArray3[0] = l3;
                                                    bl2 = ItemHelper6.a(objectArray3);
                                                }
                                                
                                                if (callSite == null) break block27;
                                                if (!bl2) break block28;
                                            
                                                boolean bl4 = this.P.a();
                                                Object[] objectArray4 = new Object[2];
                                                objectArray4[1] = "Checking shouldReplenish for food: " + bl4;
                                                objectArray4[0] = l;
                                                ZkmStringPool.a("r", (Object)objectArray4, (long)-5918343196958628916L, (long)l2);
                                                return bl4;
                                            }
                                            bl2 = item2 instanceof EndCrystalItem;
                                        }
                                        
                                        if (callSite == null) break block29;
                                        if (!bl2) break block30;
                                    
                                        boolean bl5 = this.O.a();
                                        Object[] objectArray5 = new Object[2];
                                        objectArray5[1] = "Checking shouldReplenish for crystal: " + bl5;
                                        objectArray5[0] = l;
                                        ZkmStringPool.a("r", (Object)objectArray5, (long)-5918343196958628916L, (long)l2);
                                        return bl5;
                                    }
                                    
                                    bl2 = item2 instanceof ExperienceBottleItem;
                                
                                }
                                if (bl2) {
                                    boolean bl6 = this.Q.a();
                                    Object[] objectArray6 = new Object[2];
                                    objectArray6[1] = "Checking shouldReplenish for XP: " + bl6;
                                    objectArray6[0] = l;
                                    ZkmStringPool.a("r", (Object)objectArray6, (long)-5918343196958628916L, (long)l2);
                                    return bl6;
                                }
                                item = item2;
                                
                                if (callSite == null) break block31;
                                if (item != Items.TOTEM_OF_UNDYING) break block32;
                            
                                boolean bl7 = this.R.a();
                                Object[] objectArray7 = new Object[2];
                                objectArray7[1] = "Checking shouldReplenish for totem: " + bl7;
                                objectArray7[0] = l;
                                ZkmStringPool.a("r", (Object)objectArray7, (long)-5918343196958628916L, (long)l2);
                                return bl7;
                            }
                            item = item2;
                        }
                        
                        bl = item instanceof SplashPotionItem;
                        if (callSite == null) break block33;
                        if (!bl) break block34;
                    
                        boolean bl8 = this.S.a();
                        Object[] objectArray8 = new Object[2];
                        objectArray8[1] = "Checking shouldReplenish for splash potion: " + bl8;
                        objectArray8[0] = l;
                        ZkmStringPool.a("r", (Object)objectArray8, (long)-5918343196958628916L, (long)l2);
                        return bl8;
                    }
                    bl = itemStack.isStackable();
                }
                
                if (callSite == null) break block35;
                if (!bl) break block36;
            
                boolean bl9 = this.T.a();
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = "Checking shouldReplenish for stackable: " + bl9;
                objectArray9[0] = l;
                ZkmStringPool.a("r", (Object)objectArray9, (long)-5918343196958628916L, (long)l2);
                return bl9;
            }
            bl = this.U.a();
        }
        boolean bl10 = bl;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = "Checking shouldReplenish for unstackable: " + bl10;
        objectArray10[0] = l;
        ZkmStringPool.a("r", (Object)objectArray10, (long)-5918343196958628916L, (long)l2);
        return bl10;
    }

    private int a(Object[] objectArray) {
        ItemStack itemStack = (ItemStack)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        long l2 = (l = bb ^ l) ^ 0x3DE211DE8561L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = false;
        objectArray2[3] = n2;
        objectArray2[2] = n;
        objectArray2[1] = itemStack;
        objectArray2[0] = l2;
        return (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8029761071251644760L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int b(Object[] var1_1) {
        block93: {
            block94: {
                block88: {
                    block87: {
                        var6_2 = (Long)var1_1[0];
                        var2_3 = (ItemStack)var1_1[1];
                        var3_4 = (Integer)var1_1[2];
                        var5_5 = (Integer)var1_1[3];
                        var4_6 = (Boolean)var1_1[4];
                        v0 = var6_2 = Replenish.bb ^ var6_2;
                        var8_7 = v0 ^ 118415931568437L;
                        var10_8 = v0 ^ 126042658594768L;
                        var12_9 = v0 ^ 135147408724125L;
                        v1 = ZkmStringPool.a("r", (long)4066750242643278400L, (long)var6_2);
                        var23_10 = var4_6;
                        var24_11 = var5_5;
                        var25_12 = var3_4;
                        var26_13 = ZkmStringPool.a("\u00fd", (Object)var2_3.getItem().getDefaultInstance().getHoverName(), (long)4322574025049259723L, (long)var6_2);
                        v2 = new Object[2];
                        v2[1] = "Finding item: " + (String)var26_13 + ", excludedSlot=" + var25_12 + ", goodEnoughCount=" + var24_11 + ", allowDifferentName=" + var23_10;
                        v2[0] = var10_8;
                        ZkmStringPool.a("r", (Object)v2, (long)4288713089794307477L, (long)var6_2);
                        var15_14 = -1;
                        var14_15 = v1;
                        var16_16 = 0;
                        var17_17 = -1;
                        var18_18 = 0;
                        
                        v3 = var2_3.getItem();
                    
                        {
                            if (v3 == Items.TOTEM_OF_UNDYING) break block87;
                        }
                        
                        if (!(var2_3.getItem() instanceof SplashPotionItem)) break block88;
                    
                    }
                    v7 = true;
                    break block94;
                }
                v7 = false;
            }
            var19_19 = v7;
            for (var20_20 = 35; var20_20 >= 9; --var20_20) {
                block92: {
                    block89: {
                        block95: {
                            block91: {
                                block90: {
                                    
                                    v8 = new Object[2];
                                    v8[1] = var12_9;
                                    v8[0] = var20_20;
                                    v9 = PacketComponent2.m(v8);
                                
                                    {
                                        if (v9) continue;
                                    }
                                    var21_21 = Replenish.l.player.getInventory().getItem(var20_20);
                                    
                                    
                                    if (var20_20 == var3_4) continue;
                                
                                
                                    {
                                        if (var21_21.getItem() != var2_3.getItem()) continue;
                                        v20 = var4_6;
                                    }
                                    if (!v20) ** GOTO lbl130
                                    var22_22 = var19_19 != false || ZkmStringPool.a("\u00fd", (Object)var2_3.getHoverName(), (long)4322574025049259723L, (long)var6_2).equals(ZkmStringPool.a("\u00fd", (Object)var21_21.getHoverName(), (long)4322574025049259723L, (long)var6_2)) != false;
                                    
                                    v21 = var22_22;
                                
                                    {
                                        if (!v21) break block89;
                                        if (var2_3.getItem() != Items.FIREWORK_ROCKET) break block89;
                                    }
                                    
                                    v26 = new Object[2];
                                    v26[1] = var2_3;
                                    v26[0] = var8_7;
                                    v27 = ZkmStringPool.a("r", (Object)v26, (long)4161297417822391365L, (long)var6_2);
                                
                                    {
                                        v30 = new Object[2];
                                        v30[1] = var21_21;
                                        v30[0] = var8_7;
                                        var22_22 = v27 == ZkmStringPool.a("r", (Object)v30, (long)4161297417822391365L, (long)var6_2);
                                    }
                                    
                                    break block89;
lbl130:
                                    // 1 sources

                                    v31 = var19_19;
                                
                                    
                                    
                                    if (v31) break block90;
                                
                                
                                    {
                                        if (!ItemStack.isSameItemSameComponents((ItemStack)var2_3, (ItemStack)var21_21)) break block91;
                                    }
                                }
                                v36 = true;
                                break block95;
                            }
                            v36 = false;
                        }
                        var22_22 = v36;
                    }
                    
                    
                    if (!var22_22) break block92;
                
                
                    {
                        if (var21_21.getCount() <= var16_16) continue;
                    }
                    var15_14 = var20_20;
                    var16_16 = var21_21.getCount();
                    
                    v40 = new Object[2];
                    v40[1] = "Found candidate slot " + var20_20 + " with count " + var16_16;
                    v40[0] = var10_8;
                    ZkmStringPool.a("r", (Object)v40, (long)4288713089794307477L, (long)var6_2);
                    v41 = var16_16;
                    v42 = var5_5;
                
                    if (v41 < v42) continue;
                    break;
                }
                
                
                if (!var4_6) continue;
            
                v45 = var21_21.getCount();
            
                
                if (v45 <= var18_18) continue;
            
                var17_17 = var20_20;
                var18_18 = var21_21.getCount();
                v48 = new Object[2];
                v48[1] = "Found fallback candidate slot " + var20_20 + " with count " + var18_18;
                v48[0] = var10_8;
                ZkmStringPool.a("r", (Object)v48, (long)4288713089794307477L, (long)var6_2);
            }
            
            v49 = -1;
        
            {
                if (var15_14 != v49) break block93;
                v54 = var4_6;
            }
            if (v54) {
                v55 = new Object[2];
                v55[1] = "No name-matching item found, using fallback: slot=" + var17_17 + ", count=" + var18_18;
                v55[0] = var10_8;
                ZkmStringPool.a("r", (Object)v55, (long)4288713089794307477L, (long)var6_2);
                return var17_17;
            }
        }
        v56 = new Object[2];
        v56[1] = "Final result: slot=" + var15_14 + ", count=" + var16_16;
        v56[0] = var10_8;
        ZkmStringPool.a("r", (Object)v56, (long)4288713089794307477L, (long)var6_2);
        return var15_14;
    }

    private static int c(Object[] objectArray) {
        int n;
        block4: {
            block3: {
                Fireworks fireworks;
                block2: {
                    long l = (Long)objectArray[0];
                    ItemStack itemStack = (ItemStack)objectArray[1];
                    l = bb ^ l;
                    Fireworks fireworks2 = (Fireworks)itemStack.get(DataComponents.FIREWORKS);
                    CallSite callSite = ZkmStringPool.a("r", (long)-7369371758843798635L, (long)l);
                    
                    fireworks = fireworks2;
                    if (callSite == null) break block2;
                    if (fireworks == null) break block3;
                
                    fireworks = fireworks2;
                }
                n = fireworks.flightDuration();
                break block4;
            }
            n = 0;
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
    private void e(Object[] var1_1) {
        block32: {
            block33: {
                block34: {
                    block31: {
                        block29: {
                            block30: {
                                block27: {
                                    block28: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (var2_2 = Replenish.bb ^ var2_2) ^ 89638027204585L;
                                        this.Y = true;
                                        var6_4 = ZkmStringPool.a("r", (long)8094900271380771449L, (long)var2_2);
                                        
                                        v0 = ((ClientPlayerEntityAccessor)Replenish.l.player).getLastSprinting();
                                        if (var6_4 == null) break block27;
                                    
                                        {
                                            if (v0 == 0) break block28;
                                        }
                                        Replenish.l.player.connection.send((Packet)new ServerboundPlayerCommandPacket((Entity)Replenish.l.player, ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                                        ((ClientPlayerEntityAccessor)Replenish.l.player).setLastSprinting(false);
                                        v3 = new Object[2];
                                        v3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.e>";
                                        v3[0] = var4_3;
                                        ZkmStringPool.a("r", (Object)v3, (long)8340018836503838124L, (long)var2_2);
                                    }
                                    v0 = this.C.a().booleanValue();
                                }
                                
                                if (var6_4 == null) break block29;
                            
                                {
                                    if (v0 == 0) break block30;
                                    v0 = Replenish.l.player.isUsingItem();
                                    v8 = var6_4;
                                    if (var2_2 <= 0L) ** GOTO lbl60
                                    if (v8 == null) break block29;
                                }
                                if (v0 != 0) {
                                    Replenish.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM, BlockPos.ZERO, Direction.DOWN));
                                    Replenish.l.player.releaseUsingItem();
                                    v9 = new Object[2];
                                    v9[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.e>";
                                    v9[0] = var4_3;
                                    ZkmStringPool.a("r", (Object)v9, (long)8340018836503838124L, (long)var2_2);
                                }
                            }
                            v0 = this.B.a().booleanValue();
                        }
                        
                        if (var2_2 < 0L) break block31;
                        v8 = var6_4;
lbl60:
                        // 2 sources

                        if (v8 == null) break block31;
                    
                        {
                            if (v0 == 0) break block32;
                            if (var2_2 < 0L) break block33;
                            v13 = Replenish.l.player;
                            if (var6_4 == null) break block34;
                        }
                        cfr_temp_0 = v13.getDeltaMovement().length() - 0.0;
                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    }
                    
                    if (v0 <= 0) break block32;
                    v13 = Replenish.l.player;
                
                }
                v13.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(Replenish.l.player.getX(), Replenish.l.player.getY(), Replenish.l.player.getZ(), Replenish.l.player.onGround(), Replenish.l.player.horizontalCollision));
            }
            v15 = new Object[2];
            v15[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.e>";
            v15[0] = var4_3;
            ZkmStringPool.a("r", (Object)v15, (long)8340018836503838124L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] objectArray) {
        block6: {
            long l;
            long l2;
            block5: {
                l2 = (Long)objectArray[0];
                l = (l2 = bb ^ l2) ^ 0x6FCC77DFDB0DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4849564661386314083L, (long)l2);
                
                if (callSite == null) break block5;
            
                {
                    if (!this.D.a().booleanValue()) break block6;
                }
                Replenish.l.player.resetAttackStrengthTicker();
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mR.f>";
            objectArray2[0] = l;
            ZkmStringPool.a("r", (Object)objectArray2, (long)-4658537601446547128L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] var1_1) {
        block37: {
            block36: {
                block35: {
                    block34: {
                        var3_2 = (Integer)var1_1[0];
                        var6_3 = (Integer)var1_1[1];
                        var2_4 = (Boolean)var1_1[2];
                        var4_5 = (Long)var1_1[3];
                        v0 = var4_5 = Replenish.bb ^ var4_5;
                        var7_6 = v0 ^ 108775879466948L;
                        var9_7 = v0 ^ 45984521868300L;
                        var11_8 = v0 ^ 29802368180090L;
                        var13_9 = v0 ^ 31303739513037L;
                        var15_10 = v0 ^ 125371534783064L;
                        var17_11 = ZkmStringPool.a("r", (long)9183562115940498781L, (long)var4_5);
                        
                        v1 = var3_2;
                        v2 = -1;
                    
                        {
                            if (v1 == v2) break block34;
                            if (var6_3 != -1) break block35;
                        }
                    }
                    v7 = new Object[2];
                    v7[1] = "Invalid slot pair: to=" + var3_2 + ", from=" + var6_3;
                    v7[0] = var13_9;
                    ZkmStringPool.a("r", (Object)v7, (long)8978487775441695368L, (long)var4_5);
                    return;
                }
                
                if (Replenish.l.gameMode == null) {
                    v8 = new Object[2];
                    v8[1] = "InteractionManager is null";
                    v8[0] = var13_9;
                    ZkmStringPool.a("r", (Object)v8, (long)8978487775441695368L, (long)var4_5);
                    return;
                }
            
                
                v10 = this.Y;
            
                {
                    if (v10) break block36;
                }
                v13 = new Object[1];
                v13[0] = var7_6;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)8946470788205896806L, (long)var4_5);
            }
            v14 = new Object[1];
            v14[0] = var11_8;
            ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)v14, (long)8948758967132032047L, (long)var4_5);
            
            
            if (!var2_4) ** GOTO lbl96
        
        
            {
                var19_13 = var18_12 = var3_2 == 45 ? 40 : var3_2;
            }
            var20_14 = var3_2;
            var21_15 = var6_3;
            
            v19 = new Object[2];
            v19[1] = "Swapping slot " + var21_15 + " to " + var20_14 + " (button " + var19_13 + ")";
            v19[0] = var13_9;
            ZkmStringPool.a("r", (Object)v19, (long)8978487775441695368L, (long)var4_5);
            Replenish.l.gameMode.handleContainerInput(Replenish.l.player.containerMenu.containerId, var6_3, var18_12, ContainerInput.SWAP, (Player)Replenish.l.player);
            break block37;
lbl96:
            // 1 sources

            v20 = var6_3;
        
            v22 = new Object[2];
            v22[1] = "Moving items from slot " + v20 + " to " + var3_2;
            v22[0] = var13_9;
            ZkmStringPool.a("r", (Object)v22, (long)8978487775441695368L, (long)var4_5);
            v23 = new Object[2];
            v23[1] = var6_3;
            v23[0] = var15_10;
            v24 = new Object[2];
            v24[1] = var3_2;
            v24[0] = var9_7;
            ClientComponent120.a(new Object[0]).b(v23).b(v24);
        }
        this.ab.put(var3_2, System.currentTimeMillis());
        this.X = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] var1_1) {
        block8: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = Replenish.bb ^ var2_2;
            var4_3 = v0 ^ 120405293271335L;
            var6_4 = v0 ^ 17006346155719L;
            var8_5 = v0 ^ 7969237825930L;
            v1 = ZkmStringPool.a("r", (long)-3352786876072160425L, (long)var2_2);
            v2 = new Object[2];
            v2[1] = "Filling items array";
            v2[0] = var6_4;
            ZkmStringPool.a("r", (Object)v2, (long)-3273013018717512574L, (long)var2_2);
            var10_6 = v1;
            for (var11_7 = 0; var11_7 < 9; ++var11_7) {
                
                if (var10_6 == null) break block8;
            
                {
                    v5 = new Object[2];
                    v5[1] = var8_5;
                    v5[0] = var11_7;
                    v6 = PacketComponent2.m(v5);
                }
                if (!v6) ** GOTO lbl38
                
                v7 = new Object[2];
                v7[1] = "Slot " + var11_7 + " is locked, skipping fillItems";
                v7[0] = var6_4;
                ZkmStringPool.a("r", (Object)v7, (long)-3273013018717512574L, (long)var2_2);
                continue;
lbl38:
                // 1 sources

                v8 = new Object[3];
                v8[2] = var4_3;
                v8[1] = Replenish.l.player.getInventory().getItem(var11_7);
                v8[0] = var11_7;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-3215977704931266345L, (long)var2_2);
                continue;
            
            }
            v10 = new Object[3];
            v10[2] = var4_3;
            v10[1] = Replenish.l.player.getOffhandItem();
            v10[0] = 45;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-3215977704931266345L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (ClientboundContainerSetContentPacket)var1_1[1];
        v0 = var2_2 = Replenish.bb ^ var2_2;
        var5_4 = v0 ^ 94899485446243L;
        var7_5 = v0 ^ 851318117093L;
        var9_6 = v0 ^ 107973951565061L;
        var11_7 = v0 ^ 117077715804744L;
        v1 = ZkmStringPool.a("r", (long)5384879489872234645L, (long)var2_2);
        v2 = new Object[2];
        v2[1] = "Filling items from packet (expected-slot filtering)";
        v2[0] = var9_6;
        ZkmStringPool.a("r", (Object)v2, (long)5283145967311423296L, (long)var2_2);
        var14_8 = ZkmStringPool.a("\u00fd", (Object)var4_3, (long)5384559287634047409L, (long)var2_2);
        var13_10 = v1;
        for (var15_9 = 0; var15_9 < 9; ++var15_9) {
            block23: {
                var16_11 = 36 + var15_9;
                
                
                v3 = new Object[2];
                v3[1] = var5_4;
                v3[0] = var16_11;
                v4 = PacketComponent2.b(v3);
            
            
                {
                    if (v4) break block23;
                    v9 = new Object[2];
                    v9[1] = var11_7;
                    v9[0] = var15_9;
                    v10 = PacketComponent2.m(v9);
                }
                if (!v10) ** GOTO lbl54
            }
            
            v11 = new Object[2];
            v11[1] = "Slot " + var15_9 + " is expected/locked (alt swap), skipping packet fill";
            v11[0] = var9_6;
            ZkmStringPool.a("r", (Object)v11, (long)5283145967311423296L, (long)var2_2);
            continue;
lbl54:
            // 1 sources

            v12 = var16_11;
        
            
            if (v12 < var14_8.size()) {
                v14 = new Object[3];
                v14[2] = var7_5;
                v14[1] = (ItemStack)var14_8.get(var16_11);
                v14[0] = var15_9;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)5232303246952983317L, (long)var2_2);
                continue;
            }
        
            v17 = new Object[3];
            v17[2] = var7_5;
            v17[1] = Replenish.l.player.getInventory().getItem(var15_9);
            v17[0] = var15_9;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)5232303246952983317L, (long)var2_2);
        }
        
        if (45 < var14_8.size()) {
            v18 = new Object[3];
            v18[2] = var7_5;
            v18[1] = (ItemStack)var14_8.get(45);
            v18[0] = 45;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)5232303246952983317L, (long)var2_2);
            return;
        }
    
        v21 = new Object[3];
        v21[2] = var7_5;
        v21[1] = Replenish.l.player.getOffhandItem();
        v21[0] = 45;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)5232303246952983317L, (long)var2_2);
    }

    private void z(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)5187455876893574610L, (long)l);
        if (this.W[0] == null) {
            for (int i = 0; i < this.W.length; ++i) {
                this.W[i] = new ItemStack((ItemLike)Items.AIR);
                if (callSite != null) continue;
            }
        }
    }

    private ItemStack a(Object[] objectArray) {
        Replenish replenish;
        int n;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                n = (Integer)objectArray[1];
                long l2 = (l = bb ^ l) ^ 0x43A6F11BCB13L;
                CallSite callSite = ZkmStringPool.a("r", (long)6633493374626045473L, (long)l);
                
                replenish = this;
                if (callSite == null) break block2;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)replenish, (Object)objectArray2, (long)6745505512878163464L, (long)l);
                if (n != 0) break block3;
            
                n = 0;
            }
            replenish = this;
        }
        return replenish.W[n];
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void A(Object[] objectArray) {
        Holder holder;
        ItemStackAccessor itemStackAccessor;
        block31: {
            ItemStack itemStack;
            block32: {
                Replenish replenish;
                CallSite callSite;
                long l;
                ItemStack itemStack2;
                int n;
                block29: {
                    block30: {
                        ItemStack itemStack3;
                        int n2;
                        int n3;
                        long l2;
                        block27: {
                            block28: {
                                n = (Integer)objectArray[0];
                                itemStack2 = (ItemStack)objectArray[1];
                                l = (Long)objectArray[2];
                                long l3 = l = bb ^ l;
                                l2 = l3 ^ 0x5F59DCE66E24L;
                                long l4 = l3 ^ 0x643928DD9FA2L;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)630434179573107344L, (long)l);
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l4;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)661464105974796985L, (long)l);
                                callSite = callSite2;
                                
                                n3 = n;
                                n2 = 0;
                                if (callSite == null) break block27;
                                if (n3 != n2) break block28;
                            
                                n = 0;
                            }
                            n3 = n;
                            n2 = 0;
                        }
                        if (n3 > n2) {
                            return;
                        }
                        
                        replenish = this;
                        if (callSite == null) break block29;
                    
                        {
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l2;
                            if (ZkmStringPool.a("\u00fd", (Object)replenish, (Object)objectArray3, (long)799577344274857318L, (long)l) != AnarchyGhostMode13.Ghost) break block30;
                            itemStack3 = itemStack2;
                        }
                        if (itemStack3.isEmpty()) {
                            if (!this.ak) {
                                return;
                            }
                        }
                    }
                    replenish = this;
                }
                ItemStack itemStack4 = replenish.W[n];
                
                itemStackAccessor = (ItemStackAccessor)itemStack4;
                holder = itemStack2.typeHolder();
                if (l < 0L) break block31;
                itemStackAccessor.setItem(holder);
                itemStack4.setCount(itemStack2.getCount());
                itemStack4.applyComponents(itemStack2.getComponents());
                itemStack = itemStack2;
                if (callSite == null) break block32;
            
                {
                    if (!itemStack.isEmpty()) return;
                }
                itemStack = itemStack4;
            }
            itemStackAccessor = (ItemStackAccessor)itemStack;
            holder = BuiltInRegistries.ITEM.wrapAsHolder((Object)Items.AIR);
        }
        itemStackAccessor.setItem(holder);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 51747261567200L;
        fb = new HashMap(13);
        long l = bb ^ 0x775C85B3EF9EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -5960546607074960938L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new Replenish();
                y = false;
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

