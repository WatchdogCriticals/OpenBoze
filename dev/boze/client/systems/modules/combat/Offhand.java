/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Shorts
 *  com.google.common.primitives.SignedBytes
 *  it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.HashedStack
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket
 *  net.minecraft.network.protocol.game.ClientboundEntityEventPacket
 *  net.minecraft.network.protocol.game.ServerboundContainerClickPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import com.google.common.primitives.Shorts;
import com.google.common.primitives.SignedBytes;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnarchyGhostMode3;
import dev.boze.client.enums.AwaitSilentMode;
import dev.boze.client.enums.EncCrapMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LethalHealthMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.NameCountMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.SemiLastMode;
import dev.boze.client.enums.TickPacketMode;
import dev.boze.client.enums.TotemGAppleMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent122;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent62;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.ClientComponent92;
import dev.boze.client.gui.components.ClientComponent93;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.EntityStatusS2CPacketAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixin.ScreenHandlerAccessor;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.movement.NoSlow;
import dev.boze.client.systems.modules.movement.PacketFly;
import dev.boze.client.utils.EntityHelper3;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState3;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiPredicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.HashedStack;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Offhand
extends Module {
    public static Offhand x;
    public static boolean y;
    private final ToggleOption z;
    private final ModeOption A;
    private final ModeOption B;
    private final ToggleOption C;
    private final RangeSliderOption D;
    private final RangeSliderOption E;
    private final RangeSliderOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    public final ModeOption I;
    private final ValueSetting4 J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ValueSetting9 N;
    private final ModeOption O;
    private final ToggleOption P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private final ModeOption S;
    private final ToggleOption T;
    private final ToggleOption U;
    private final ToggleOption V;
    private final ToggleOption W;
    private final ModeOption X;
    private final ToggleOption Y;
    private final KeybindSetting Z;
    private final KeybindSetting aa;
    private final KeybindSetting ab;
    private final KeybindSetting ac;
    private final KeybindSetting ad;
    private final ToggleOption ae;
    private final ModeOption af;
    private final ModeOption ag;
    private final LongState16 ah;
    public Item ai;
    public int aj;
    private boolean ak;
    private boolean al;
    private Item am;
    private ClientComponent113 an;
    private int ao;
    private final LongState16 ap;
    private final LongState16 aq;
    private final LongState16 ar;
    private boolean as;
    private boolean at;
    private boolean au;
    private boolean av;
    private boolean aw;
    private boolean ax;
    private boolean ay;
    private ClientboundContainerSetSlotPacket az;
    private final LongState16 aA;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    /*
     * Unable to fully structure code
     */
    private static void a(Object[] var0) {
        block7: {
            block6: {
                var2_1 = (Long)var0[0];
                var1_2 = (String)var0[1];
                var4_3 = (var2_1 = Offhand.bb ^ var2_1) ^ 16137352199875L;
                var6_4 = ZkmStringPool.a("r", (long)-2739441068763647061L, (long)var2_1);
                if (Offhand.l.player == null) break block6;
                {
                    catch (Exception v0) {
                        throw ZkmStringPool.a("r", (Object)v0, (long)-2875502119136623193L, (long)var2_1);
                    }
                }
                try {
                    v1 = Offhand.y;
                    if (var6_4 != null) ** GOTO lbl25
                    if (v1 != 0) break block7;
                }
                catch (Exception v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-2875502119136623193L, (long)var2_1);
                }
            }
            return;
        }
        try {
            v1 = Offhand.l.player.tickCount;
lbl25:
            // 2 sources

            v3 = new Object[3];
            v3[2] = var4_3;
            v3[1] = new Object[0];
            v3[0] = "[" + v1 + "] " + var1_2;
            ChatImpl.c(v3);
        }
        catch (Exception var7_5) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a() {
        Object object;
        long l = bb ^ 0x23C03986A6A9L;
        long l2 = l ^ 0x48D9B86E679CL;
        CallSite callSite = ZkmStringPool.a("r", (long)-8867144212850430303L, (long)l);
        
        if (this.A.a() != AnarchyGhostMode3.Anarchy) return false;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-8666600306396523845L, (long)l);
            if (callSite != null) return object;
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
    private boolean b() {
        Object object;
        long l = bb ^ 0x30E9A48D8281L;
        long l2 = l ^ 0x5BF0256543B4L;
        CallSite callSite = ZkmStringPool.a("r", (long)-6856307704509986167L, (long)l);
        
        if (this.A.a() == AnarchyGhostMode3.Ghost) return true;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-6660225878771190125L, (long)l);
            if (callSite != null) return object;
        }
        if (!object) return 0;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        AwaitSilentMode awaitSilentMode;
        Enum enum_;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-6669971603598177985L, (long)l);
            
            enum_ = this.B.a();
            awaitSilentMode = AwaitSilentMode.Auto;
            if (callSite != null) break block7;
        
            {
                if (enum_ == awaitSilentMode) return true;
            }
            enum_ = this.B.a();
            awaitSilentMode = AwaitSilentMode.Silent;
        }
        
        if (enum_ != awaitSilentMode) return false;
        return true;
    
    }

    private Offhand() {
        long l;
        long l2 = l = bb ^ 0x17CA86C5F16DL;
        long l3 = l2 ^ 0x637565C182BAL;
        long l4 = l2 ^ 0x138168C8CC85L;
        long l5 = l2 ^ 0x27F653F6FB60L;
        long l6 = l2 ^ 0x51C44AFB1795L;
        super("Offhand", "Automatically places totems and other items in your offhand\nHaving a totem in your HotBar will make you less likely to fail", HudGraphMode.Combat, l6);
        this.z = new ToggleOption("Notify", true, "Notify you when you pop");
        this.A = new ModeOption("Mode", AnarchyGhostMode3.Anarchy, "Mode for Offhand\n - Anarchy: For anarchy servers\n - Ghost: For legit servers\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x1551B5660CB0L;
                    long l2 = l ^ 0x7E48348ECD85L;
                    CallSite callSite = ZkmStringPool.a("r", (long)3380133764394058936L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)3288536344721176738L, (long)l);
                    if (callSite != null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.B = new ModeOption("Inventory", AwaitSilentMode.Await, "How to handle inventory\n - Await: Wait for inventory to be open\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", this::b);
        this.C = new ToggleOption("KeepMovement", false, "Keep movement after swapping\nSlightly increases chances of getting detected\n", () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x54727352F8AL;
                    long l2 = l ^ 0x4356D438989L;
                    callSite = ZkmStringPool.a("r", (long)996058400784656258L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)926526929774198194L, (long)l);
                    if (callSite != null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)982502227482500081L, (long)l);
                }
                
                if (callSite != null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.D = new RangeSliderOption("OpenDelay", new double[]{0.1, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before opening inventory", () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x397F5402CC04L;
                    long l2 = l ^ 0x380D1E746A07L;
                    callSite = ZkmStringPool.a("r", (long)-1270989335748426740L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)-1200891628740288964L, (long)l);
                    if (callSite != null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1284457547517380481L, (long)l);
                }
                
                if (callSite != null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.E = new RangeSliderOption("SwapDelay", new double[]{0.2, 0.4}, 0.0, 1.0, 0.01, "Delay in seconds before swapping offhand item", () -> {
            long l = bb ^ 0x725803CF32ECL;
            return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (long)1278415682806751444L, (long)l);
        });
        this.F = new RangeSliderOption("CloseDelay", new double[]{0.15, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before closing inventory", () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x6B1C284B0E0CL;
                    long l2 = l ^ 0x6A6E623DA80FL;
                    callSite = ZkmStringPool.a("r", (long)3194419436986435076L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)3268981172083366964L, (long)l);
                    if (callSite != null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3180916589937687159L, (long)l);
                }
                
                if (callSite != null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.G = new ToggleOption("InInventory", true, "Swap while in inventory", this::a);
        this.H = new ToggleOption("Packet", false, "Don't swap client-side, only send a packet\nUse this if your offhand gets de-synced\nBreaks ViaFabricPlus compatibility\n", this::b);
        this.I = new ModeOption("React", TickPacketMode.Tick, "When to react to pops\n - Tick: React to pops on the next tick\n - Packet: Reacts to pops instantly, as soon as they're received from the server", this::a);
        this.J = new ValueSetting4("Cancel", "What to cancel when swapping\nThis is not necessary on most servers", this::a);
        this.K = new ToggleOption("Movement", false, l4, "Cancel movement when swapping", (OptionBase)this.J);
        this.L = new ToggleOption("Eating", false, l4, "Cancel eating when swapping", (OptionBase)this.J);
        this.M = new ToggleOption("Attacks", false, l4, "Cancel attacks when swapping", (OptionBase)this.J);
        this.N = new ValueSetting9("Health", 12.0f, 1.0f, 20.0f, 0.5f, "Health at which to put a totem into your offhand");
        this.O = new ModeOption("Safety", LethalHealthMode.Lethal, "Additional safety check for nearby explosives\n - None: No additional safety check\n - Lethal: Only put a totem in your offhand if you would die\n - Health: Only put a totem in your offhand if you would go below the health specified", l3, (OptionBase)this.N);
        this.P = new ToggleOption("Crystals", true, "Check nearby end crystals", l5, () -> {
            boolean bl;
            long l = bb ^ 0x7596CE97D555L;
            
            bl = this.O.a() != LethalHealthMode.None;
        
            return bl;
        }, this.O);
        this.Q = new ToggleOption("Beds", false, "Check nearby beds (non-overworld only)", l5, () -> {
            boolean bl;
            long l = bb ^ 0x7E4C9041A76EL;
            
            bl = this.O.a() != LethalHealthMode.None;
        
            return bl;
        }, this.O);
        this.R = new ToggleOption("Anchors", false, "Check nearby charged respawn anchors (non-nether only)", l5, () -> {
            boolean bl;
            long l = bb ^ 0x356F93740563L;
            
            bl = this.O.a() != LethalHealthMode.None;
        
            return bl;
        }, this.O);
        this.S = new ModeOption("Item", TotemGAppleMode.Totem, "Offhand Item");
        this.T = new ToggleOption("AutoCrystal", true, "Auto Crystal Integration", () -> {
            boolean bl;
            long l = bb ^ 0x2F886392BE95L;
            
            bl = this.S.a() == TotemGAppleMode.Integration;
        
            return bl;
        });
        this.U = new ToggleOption("AntiWeakness", false, "AntiWeakness Integration", () -> {
            boolean bl;
            long l = bb ^ 0x4766D84F7C89L;
            
            bl = this.S.a() == TotemGAppleMode.Integration;
        
            return bl;
        });
        this.V = new ToggleOption("SwordGap", true, "Put Golden Apple in Offhand while swording", () -> {
            boolean bl;
            long l = bb ^ 0x34978A301EE3L;
            
            bl = this.S.a() == TotemGAppleMode.Integration;
        
            return bl;
        });
        this.W = new ToggleOption("TotemGap", false, "Put Golden Apple in Offhand when you right click while holding Totem\nUseful for dual-totem 2b2t meta\n", () -> {
            boolean bl;
            long l = bb ^ 0x7766F3F38632L;
            
            bl = this.S.a() == TotemGAppleMode.Integration;
        
            return bl;
        });
        this.X = new ModeOption("GAppleMode", EncCrapMode.Enc, "Which type of golden apple to use", () -> {
            boolean bl;
            long l = bb ^ 0x5BE8289FB0D6L;
            CallSite callSite = ZkmStringPool.a("r", (long)-7886106989905135394L, (long)l);
            
            bl = this.V.a();
            if (callSite != null) return bl;
        
            {
                if (bl) return true;
                if (this.W.a() == false) return false;
            }
            return true;
        });
        this.Y = new ToggleOption("AllowInteract", true, "Don't gap when looking at chests/etc", () -> {
            boolean bl;
            long l = bb ^ 0x2164FB1DFA67L;
            CallSite callSite = ZkmStringPool.a("r", (long)-2864410355214781841L, (long)l);
            
            bl = this.V.a();
            if (callSite != null) return bl;
        
            {
                if (bl) return true;
                if (this.W.a() == false) return false;
            }
            return true;
        });
        this.Z = new KeybindSetting("Totem", ClientComponent113.a(new Object[0]), "Bind to put totem into your Offhand", () -> {
            boolean bl;
            long l = bb ^ 0x7371B4C3FC37L;
            
            bl = this.S.a() == TotemGAppleMode.Binds;
        
            return bl;
        });
        this.aa = new KeybindSetting("GApple", ClientComponent113.a(new Object[0]), "Bind to put golden apple into your Offhand", () -> {
            boolean bl;
            long l = bb ^ 0x4228530CD3EEL;
            
            bl = this.S.a() == TotemGAppleMode.Binds;
        
            return bl;
        });
        this.ab = new KeybindSetting("EncGApple", ClientComponent113.a(new Object[0]), "Bind to put enchanted golden apple into your Offhand", () -> {
            boolean bl;
            long l = bb ^ 0x22B42F7FC31CL;
            
            bl = this.S.a() == TotemGAppleMode.Binds;
        
            return bl;
        });
        this.ac = new KeybindSetting("Crystal", ClientComponent113.a(new Object[0]), "Bind to put crystal into your Offhand", () -> {
            boolean bl;
            long l = bb ^ 0x2FEF28DB4B97L;
            
            bl = this.S.a() == TotemGAppleMode.Binds;
        
            return bl;
        });
        this.ad = new KeybindSetting("Potion", ClientComponent113.a(new Object[0]), "Bind to put potion into your Offhand");
        this.ae = new ToggleOption("Force", true, "Always put an item into your Offhand, even when not needed");
        this.af = new ModeOption("IgnoreHotbar", SemiLastMode.Semi, "Don't check hotbar for items\n - Off: Check hotbar for all items\n - Semi: Only check hotbar for totems\n - SemiLast: Only check hotbar for totems when none in inv\n - Full: Don't check hotbar for items at all");
        this.ag = new ModeOption("ListInfo", NameCountMode.Name, "What to show in ArrayList HUD\n - Name: Show desired item name\n - Count: Show desired item count\n - Both: Show both name and count\n - Held: Show current item in offhand\n");
        this.ah = new LongState16();
        this.ai = null;
        this.aj = -1;
        this.ak = false;
        this.al = false;
        this.am = null;
        this.an = null;
        this.ao = -1;
        this.ap = new LongState16();
        this.aq = new LongState16();
        this.ar = new LongState16();
        this.as = false;
        this.at = false;
        this.au = false;
        this.av = false;
        this.aw = false;
        this.ax = false;
        this.ay = false;
        this.az = null;
        this.aA = new LongState16();
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        block4: {
            long l = (Long)objectArray[0];
            this.as = false;
            this.ak = false;
            CallSite callSite = ZkmStringPool.a("r", (long)-379796809992056598L, (long)l);
            
            this.an = null;
            this.ai = null;
            this.aj = -1;
            this.ao = -1;
            Object object = ZkmStringPool.a("r", (long)-366239117869447074L, (long)l);
            if (l >= 0L) {
                if (object != false) break block4;
                object = 2;
            }
            ZkmStringPool.a("r", (Object)new int[object], (long)-430035941359501980L, (long)l);
        
        }
    }

    private void b(Object[] objectArray) {
        this.at = Offhand.l.options.keyUp.isDown();
        this.au = Offhand.l.options.keyDown.isDown();
        this.av = Offhand.l.options.keyLeft.isDown();
        this.aw = Offhand.l.options.keyRight.isDown();
        this.ax = Offhand.l.options.keySprint.isDown();
        this.ay = Offhand.l.options.keyShift.isDown();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        long l;
        block26: {
            Offhand offhand;
            long l2;
            long l3;
            long l4;
            block24: {
                block25: {
                    l4 = (Long)objectArray[0];
                    long l5 = l4;
                    long l6 = l5 ^ 0x369A6B0C70D1L;
                    l = l5 ^ 0L;
                    l3 = l5 ^ 0x65476E673933L;
                    l2 = l5 ^ 0x36B64147D8F2L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l4);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    if (!ClientComponent80.a(objectArray2)) {
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l;
                        return super.b(objectArray3);
                    }
                
                    
                    offhand = this;
                    if (callSite != null) break block24;
                
                    {
                        if (offhand.ag.a() != NameCountMode.Held || Offhand.l.player.getOffhandItem().isEmpty()) break block25;
                    }
                    return ZkmStringPool.a("\u00fd", (Object)Offhand.l.player.getOffhandItem().getItem().getDefaultInstance().getHoverName(), (long)-5157826982340674212L, (long)l4);
                }
                offhand = this;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l3;
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)offhand, (Object)objectArray4, (long)-5000888710804026321L, (long)l4);
            
            if (l4 > 0L && callSite == null) break block26;
        
            switch (((NameCountMode)this.ag.a()).ordinal()) {
                default: {
                    throw new MatchException(null, null);
                }
                case 0: {
                    Object object = ZkmStringPool.a("\u00fd", (Object)callSite.getDefaultInstance().getHoverName(), (long)-5157826982340674212L, (long)l4);
                    return object;
                }
                case 1: {
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l2;
                    objectArray5[0] = callSite;
                    Object object = String.valueOf((int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-4979616670044865182L, (long)l4));
                    return object;
                }
                case 2: {
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l2;
                    objectArray6[0] = callSite;
                    Object object = (String)((Object)ZkmStringPool.a("\u00fd", (Object)callSite.getDefaultInstance().getHoverName(), (long)-5157826982340674212L, (long)l4)) + "," + (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-4979616670044865182L, (long)l4);
                    return object;
                }
                case 3: 
            }
            return "";
        }
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l;
        return super.b(objectArray7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 var1_1) {
        block55: {
            block54: {
                v0 = var2_2 = Offhand.bb ^ 140373996898908L;
                var4_3 = v0 ^ 19996297355632L;
                var6_4 = v0 ^ 125549425022667L;
                var8_5 = v0 ^ 86751810239528L;
                var10_6 = v0 ^ 134251981409968L;
                var12_7 = ZkmStringPool.a("r", (long)-6339714523466988972L, (long)var2_2);
                v1 = ZkmStringPool.a("\u00fd", (Object)this, (long)-6265116515703744412L, (long)var2_2);
                {
                    catch (Exception v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-6203873513915354024L, (long)var2_2);
                    }
                    ** try [egrp 1[TRYBLOCK] [3 : 59->96)] { 
lbl14:
                    // 1 sources

                    if (v1 != false) return;
                    v3 = new Object[1];
                    v3[0] = var4_3;
                    v4 = ClientComponent80.a(v3);
                }
lbl20:
                // 1 sources

                catch (Exception v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)-6203873513915354024L, (long)var2_2);
                }
                try {
                    if (v4 == false) return;
                }
                catch (Exception v6) {
                    throw ZkmStringPool.a("r", (Object)v6, (long)-6203873513915354024L, (long)var2_2);
                }
                if (ClientComponent62.a) {
                    return;
                }
                var15_8 = var1_1.c;
                try {
                    if (!(var15_8 instanceof ClientboundEntityEventPacket)) break block54;
                }
                catch (Exception v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)-6203873513915354024L, (long)var2_2);
                }
                var13_10 = (ClientboundEntityEventPacket)var15_8;
                if (this.I.a() != TickPacketMode.Packet) break block54;
                {
                    catch (Exception v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)-6203873513915354024L, (long)var2_2);
                    }
                    ** try [egrp 5[TRYBLOCK] [11 : 189->221)] { 
lbl42:
                    // 1 sources

                    if (ZkmStringPool.a("\u00fd", (Object)var13_10, (long)-6260387150896899562L, (long)var2_2) != 35) return;
                }
lbl44:
                // 1 sources

                catch (Exception v9) {
                    throw ZkmStringPool.a("r", (Object)v9, (long)-6203873513915354024L, (long)var2_2);
                }
                try {
                    try {
                        v10 = ((EntityStatusS2CPacketAccessor)var13_10).getEntityId();
                        v11 = Offhand.l.player.getId();
                    }
                    catch (Exception v12) {
                        throw ZkmStringPool.a("r", (Object)v12, (long)-6203873513915354024L, (long)var2_2);
                    }
                    if (v10 != v11) return;
                    {
                        catch (Exception v13) {
                            throw ZkmStringPool.a("r", (Object)v13, (long)-6203873513915354024L, (long)var2_2);
                        }
                        ** try [egrp 9[TRYBLOCK] [20 : 266->358)] { 
lbl59:
                        // 1 sources

                        NoSlow.x.aa = true;
                        v14 = new Object[2];
                        v14[1] = "Received totem pop packet";
                        v14[0] = var6_4;
                        ZkmStringPool.a("r", (Object)v14, (long)-6271186733676865653L, (long)var2_2);
                        v15 = new Object[2];
                        v15[1] = var10_6;
                        v15[0] = Items.TOTEM_OF_UNDYING;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-6095945162691554619L, (long)var2_2);
                        v16 = this.al;
                    }
lbl72:
                    // 1 sources

                    catch (Exception v17) {
                        throw ZkmStringPool.a("r", (Object)v17, (long)-6203873513915354024L, (long)var2_2);
                    }
                    try {
                        if (v16) {
                            v18 = new Object[1];
                            v18[0] = var8_5;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-6330138439074177261L, (long)var2_2);
                            this.al = false;
                        }
                    }
                    catch (Exception v19) {
                        throw ZkmStringPool.a("r", (Object)v19, (long)-6203873513915354024L, (long)var2_2);
                    }
                    NoSlow.x.aa = false;
                    return;
                }
                catch (Exception var15_9) {
                    return;
                }
            }
            var15_8 = var1_1.c;
            try {
                v20 = var15_8 instanceof ClientboundContainerSetSlotPacket;
            }
            catch (Exception v21) {
                throw ZkmStringPool.a("r", (Object)v21, (long)-6203873513915354024L, (long)var2_2);
            }
            if (v20 == false) return;
            var14_11 = (ClientboundContainerSetSlotPacket)var15_8;
            try {
                if (ZkmStringPool.a("\u00fd", (Object)var14_11, (long)-6283521576547336198L, (long)var2_2) != 45) return;
            }
            catch (Exception v22) {
                try {
                    throw ZkmStringPool.a("r", (Object)v22, (long)-6203873513915354024L, (long)var2_2);
                }
                catch (Exception v23) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v23, (long)-6203873513915354024L, (long)var2_2);
                    }
                    catch (Exception v24) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v24, (long)-6203873513915354024L, (long)var2_2);
                        }
                        catch (Exception v25) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v25, (long)-6203873513915354024L, (long)var2_2);
                            }
                            catch (Exception v26) {
                                throw ZkmStringPool.a("r", (Object)v26, (long)-6203873513915354024L, (long)var2_2);
                            }
                        }
                    }
                }
            }
            {
                if (this.ai == null) break block55;
            }
            v27 = ZkmStringPool.a("\u00fd", (Object)var14_11, (long)-6055751463791683671L, (long)var2_2).getItem();
            if (v27.equals(this.ai)) {
                v28 = new Object[2];
                v28[1] = "Confirmed item swap for " + (String)ZkmStringPool.a("\u00fd", (Object)this.ai.getDefaultInstance().getHoverName(), (long)-6211990994186425091L, (long)var2_2);
                v28[0] = var6_4;
                ZkmStringPool.a("r", (Object)v28, (long)-6271186733676865653L, (long)var2_2);
                v29 = new Object[1];
                v29[0] = 0L;
                this.ah.b(v29);
                this.ai = null;
                this.aj = -1;
                this.ak = true;
                return;
            }
        }
        var15_8 = ZkmStringPool.a("\u00fd", (Object)var14_11, (long)-6055751463791683671L, (long)var2_2).getItem();
        try {
            v30 = var15_8;
        }
        catch (Exception v31) {
            try {
                throw ZkmStringPool.a("r", (Object)v31, (long)-6203873513915354024L, (long)var2_2);
            }
            catch (Exception v32) {
                throw ZkmStringPool.a("r", (Object)v32, (long)-6203873513915354024L, (long)var2_2);
            }
        }
        {
            if (!(v30 instanceof BlockItem)) ** GOTO lbl-1000
        }
        try {
            v33 = new Object[2];
            v33[1] = "Captured future packet for " + (String)ZkmStringPool.a("\u00fd", (Object)var15_8.getDefaultInstance().getHoverName(), (long)-6211990994186425091L, (long)var2_2);
            v33[0] = var6_4;
            ZkmStringPool.a("r", (Object)v33, (long)-6271186733676865653L, (long)var2_2);
            this.az = var14_11;
            this.aA.a(new Object[0]);
            var1_1.a(new Object[0]);
            ((ScreenHandlerAccessor)Offhand.l.player.inventoryMenu).setRevision((int)ZkmStringPool.a("\u00fd", (Object)var14_11, (long)-6161379181385874746L, (long)var2_2));
            return;
        }
        catch (Exception v34) {
            try {
                throw ZkmStringPool.a("r", (Object)v34, (long)-6203873513915354024L, (long)var2_2);
            }
            catch (Exception v35) {
                try {
                    throw ZkmStringPool.a("r", (Object)v35, (long)-6203873513915354024L, (long)var2_2);
                }
                catch (Exception v36) {
                    throw ZkmStringPool.a("r", (Object)v36, (long)-6203873513915354024L, (long)var2_2);
                }
            }
        }
lbl-1000:
        // 1 sources

        {
            if (this.az == null) return;
        }
        v37 = new Object[2];
        v37[1] = "Confirmed reset for future packet for " + (String)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this.az, (long)-6055751463791683671L, (long)var2_2).getItem().getDefaultInstance().getHoverName(), (long)-6211990994186425091L, (long)var2_2);
        v37[0] = var6_4;
        ZkmStringPool.a("r", (Object)v37, (long)-6271186733676865653L, (long)var2_2);
        this.az = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(EntityHelper3 var1_1) {
        block56: {
            block58: {
                block57: {
                    block55: {
                        v0 = var2_2 = Offhand.bb ^ 120508101515969L;
                        var4_3 = v0 ^ 126242173421L;
                        var6_4 = v0 ^ 40424473984158L;
                        var8_5 = ZkmStringPool.a("r", (long)8690219983758709449L, (long)var2_2);
                        
                        v1 = new Object[1];
                        v1[0] = var4_3;
                        if (!ClientComponent80.a(v1)) {
                            return;
                        }
                    
                        
                        if (this.z.a() == false) return;
                    
                        {
                            if (var1_1.a != Offhand.l.player) return;
                        }
                        if (var1_1.b <= 0) return;
                        var9_6 = "th";
                        
                        
                        if (var1_1.b == 3) break block55;
                    
                    
                        {
                            if (var1_1.b <= 22) ** GOTO lbl53
                        }
                        v11 = Integer.toString(var1_1.b).endsWith("3");
                        if (!v11) ** GOTO lbl53
                    }
                    var9_6 = "rd";
                    
                    break block56;
lbl53:
                    // 2 sources

                    v12 = var1_1.b;
                
                    
                    
                    if (v12 == 2) break block57;
                
                    v15 = var1_1.b;
                    v16 = 21;
                
                    
                    
                    if (v15 <= v16) ** GOTO lbl85
                
                
                    {
                        v21 = Integer.toString(var1_1.b).endsWith("2");
                    }
                    if (!v21) ** GOTO lbl85
                }
                var9_6 = "nd";
                
                break block56;
lbl85:
                // 2 sources

                v22 = var1_1.b;
            
                
                
                if (v22 == 1) break block58;
            
            
                {
                    v27 = var1_1.b;
                }
                
                if (v27 <= 20) break block56;
            
                {
                    v30 = Integer.toString(var1_1.b).endsWith("1");
                }
                if (!v30) break block56;
            }
            var9_6 = "st";
        }
        var10_7 = var9_6;
        var11_8 = var1_1.b;
        v31 = new Object[2];
        v31[1] = var6_4;
        v31[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)8862601785023506590L, (long)var2_2), "Popped " + var11_8 + var10_7 + " totem", GuiIcon.PRIORITY, YellowRedMode.Red);
        ClientComponent145.a(v31);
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
        block134: {
            block132: {
                block133: {
                    block130: {
                        block131: {
                            block135: {
                                block129: {
                                    v0 = var2_2 = Offhand.bb ^ 8936284037075L;
                                    var4_3 = v0 ^ 111756022314239L;
                                    var6_4 = v0 ^ 10251793316304L;
                                    var8_5 = v0 ^ 63947264920662L;
                                    var10_6 = v0 ^ 6202919535428L;
                                    var12_7 = v0 ^ 42029091614338L;
                                    var14_8 = v0 ^ 7289858058832L;
                                    var16_9 = v0 ^ 59894382837021L;
                                    var18_10 = ZkmStringPool.a("r", (long)4434841328717404123L, (long)var2_2);
                                    
                                    v1 = ZkmStringPool.a("\u00fd", (Object)this, (long)4369299376222391665L, (long)var2_2);
                                
                                    {
                                        if (v1 != false) return;
                                    }
                                    
                                    
                                    if (var1_1.a(new Object[0]) != false) return;
                                
                                    v5 = new Object[1];
                                    v5[0] = var4_3;
                                    v6 = ClientComponent80.a(v5);
                                
                                    
                                    if (v6 == false) return;
                                
                                    
                                    if (ClientComponent62.a) {
                                        return;
                                    }
                                
                                    
                                    
                                    if (!Offhand.l.player.isDeadOrDying()) break block129;
                                
                                    this.as = false;
                                    return;
                                
                                }
                                v12 = new Object[1];
                                v12[0] = var14_8;
                                var19_11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)4407572833649012842L, (long)var2_2);
                                
                                v13 = var19_11;
                            
                                {
                                    if (v13 != -1) break block130;
                                    v19 = Offhand.l.gui.screen() instanceof InventoryScreen;
                                }
                                if (!v19) break block135;
                                v20 = new Object[1];
                                v20[0] = var6_4;
                                
                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)4466306347002227624L, (long)var2_2) == false) break block131;
                            
                                {
                                    if (!this.as) break block131;
                                }
                                v29 = new Object[2];
                                v29[1] = this.F.d(new Object[0]) * 1000.0;
                                v29[0] = var12_7;
                                if (this.ar.a(v29)) {
                                    v30 = new Object[2];
                                    v30[1] = "Ghost: closing inventory";
                                    v30[0] = var10_6;
                                    ZkmStringPool.a("r", (Object)v30, (long)4429065313215955460L, (long)var2_2);
                                    Offhand.l.player.closeContainer();
                                    this.F.e(new Object[0]);
                                    this.ar.a(new Object[0]);
                                    this.as = false;
                                    if (this.C.a().booleanValue()) {
                                        Offhand.l.options.keyUp.setDown(this.at);
                                        Offhand.l.options.keyDown.setDown(this.au);
                                        Offhand.l.options.keyLeft.setDown(this.av);
                                        Offhand.l.options.keyRight.setDown(this.aw);
                                        Offhand.l.options.keySprint.setDown(this.ax);
                                        Offhand.l.options.keyShift.setDown(this.ay);
                                    }
                                }
                                break block131;
                            }
                            this.ap.a(new Object[0]);
                        }
                        
                        v31 = new Object[1];
                        v31[0] = var16_9;
                        v32 = String.valueOf(ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)4519103878654674945L, (long)var2_2));
                        v33 = ZkmStringPool.a("\u00fd", (Object)Offhand.l.player.getOffhandItem().getItem().getDefaultInstance().getHoverName(), (long)4343128729399474546L, (long)var2_2);
                        v34 = Offhand.l.gui.screen();
                    
                        {
                            var22_12 = v34 != null ? Offhand.l.gui.screen().getClass().getSimpleName() : "null";
                        }
                        var23_13 = v33;
                        var24_14 = v32;
                        v37 = new Object[2];
                        v37[1] = "Ghost: slot=-1, itemTarget=" + var24_14 + ", offhand=" + (String)var23_13 + ", screen=" + var22_12;
                        v37[0] = var10_6;
                        ZkmStringPool.a("r", (Object)v37, (long)4429065313215955460L, (long)var2_2);
                        return;
                    }
                    
                    v38 = String.valueOf(this.B.a());
                    v39 = Offhand.l.gui.screen();
                
                    {
                        v42 = v39 != null ? Offhand.l.gui.screen().getClass().getSimpleName() : "null";
                    }
                    var25_15 = this.as;
                    var26_16 = v42;
                    var27_17 = v38;
                    var28_18 = var19_11;
                    
                    v43 = new Object[2];
                    v43[1] = "Ghost: slot=" + (int)var28_18 + ", invMode=" + var27_17 + ", screen=" + var26_16 + ", closeFlag=" + var25_15;
                    v43[0] = var10_6;
                    ZkmStringPool.a("r", (Object)v43, (long)4429065313215955460L, (long)var2_2);
                    v44 = Offhand.l.gui.screen() instanceof InventoryScreen;
                
                    {
                        if (v44) break block132;
                        this.aq.a(new Object[0]);
                        v54 = new Object[1];
                        v54[0] = var6_4;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v54, (long)4466306347002227624L, (long)var2_2) == false || Offhand.l.gui.screen() != null) ** GOTO lbl254
                    }
                    v55 = new Object[2];
                    v55[1] = this.D.d(new Object[0]) * 1000.0;
                    v55[0] = var12_7;
                    if (!this.ap.a(v55)) ** GOTO lbl254
                    this.as = true;
                    this.D.e(new Object[0]);
                    if (this.C.a().booleanValue()) {
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)4588144409764796523L, (long)var2_2);
                    }
                    
                    v56 = this.B.a();
                    v57 = AwaitSilentMode.Silent;
                
                    {
                        if (v56 != v57) break block133;
                    }
                    ClientComponent81.q = true;
                }
                
                v60 = this.B.a() == AwaitSilentMode.Silent;
            
                
                v62 = new Object[2];
                v62[1] = "Ghost: opening inventory (silent=" + v60 + ")";
                v62[0] = var10_6;
                ZkmStringPool.a("r", (Object)v62, (long)4429065313215955460L, (long)var2_2);
                ((KeyBindingAccessor)Offhand.l.options.keyInventory).setClickCount(1);
                return;
lbl254:
                // 2 sources

                v63 = new Object[2];
                v63[1] = this.D.d(new Object[0]) * 1000.0;
                v63[0] = var12_7;
                v64 = this.ap.a(v63);
            
                v66 = new Object[1];
                v66[0] = var6_4;
                v67 = new Object[2];
                v67[1] = "Ghost: waiting for openDelay, passed=" + v64 + ", autoInv=" + (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)v66, (long)4466306347002227624L, (long)var2_2);
                v67[0] = var10_6;
                ZkmStringPool.a("r", (Object)v67, (long)4429065313215955460L, (long)var2_2);
                return;
            }
            
            v68 = Offhand.l.gui.screen() instanceof InventoryScreen;
        
            
            if (!v68) {
                v70 = new Object[2];
                v70[1] = "Ghost: blocked by inventory check (redundant)";
                v70[0] = var10_6;
                ZkmStringPool.a("r", (Object)v70, (long)4429065313215955460L, (long)var2_2);
                return;
            }
        
            
            v72 = Offhand.l.player;
        
            {
                var20_19 = v72 != null ? Offhand.l.player.inventoryMenu : null;
            }
            
            if (var20_19 == null) break block134;
        
            
            v76 = var20_19.getCarried().isEmpty();
        
            {
                if (v76) break block134;
            }
            v79 = new Object[2];
            v79[1] = "Ghost: cursor stack not empty, waiting";
            v79[0] = var10_6;
            ZkmStringPool.a("r", (Object)v79, (long)4429065313215955460L, (long)var2_2);
            return;
        }
        v80 = new Object[2];
        v80[1] = this.E.d(new Object[0]) * 1000.0;
        v80[0] = var12_7;
        
        if (this.aq.a(v80)) {
        }
        ** GOTO lbl363
    
        
        v82 = 9;
    
        {
            var21_20 = var19_11 < v82 ? var19_11 + 36 : var19_11;
        }
        
        v85 = new Object[2];
        v85[1] = "Ghost: swapping slot=" + (int)var19_11 + " (screenSlot=" + (int)var21_20 + ") to offhand";
        v85[0] = var10_6;
        ZkmStringPool.a("r", (Object)v85, (long)4429065313215955460L, (long)var2_2);
        v86 = new Object[5];
        v86[4] = ContainerInput.SWAP;
        v86[3] = var8_5;
        v86[2] = 40;
        v86[1] = (int)var21_20;
        v86[0] = var20_19.containerId;
        ClientComponent93.c(v86);
        this.E.e(new Object[0]);
        this.aq.a(new Object[0]);
        this.ar.a(new Object[0]);
        var1_1.a(new Object[0]);
        return;
lbl363:
        // 1 sources

        v87 = new Object[2];
        v87[1] = "Ghost: waiting for swapDelay";
        v87[0] = var10_6;
        ZkmStringPool.a("r", (Object)v87, (long)4429065313215955460L, (long)var2_2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        int n;
        block41: {
            int n2;
            block40: {
                CallSite callSite;
                int n3;
                CallSite callSite2;
                CallSite callSite3;
                long l;
                long l2;
                block39: {
                    block38: {
                        block36: {
                            SemiLastMode semiLastMode;
                            Enum enum_;
                            block37: {
                                block35: {
                                    CallSite callSite4;
                                    block33: {
                                        block34: {
                                            l2 = (Long)objectArray[0];
                                            long l3 = l2 = bb ^ l2;
                                            long l4 = l3 ^ 0x32CCE9338E20L;
                                            l = l3 ^ 0x3F515228095DL;
                                            long l5 = l3 ^ 0x111EC8AF079L;
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l5;
                                            callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8346052330657809765L, (long)l2);
                                            callSite2 = ZkmStringPool.a("r", (long)8137881217116625599L, (long)l2);
                                            
                                            callSite4 = callSite3;
                                            if (callSite2 != null) break block33;
                                            if (callSite4 != null) break block34;
                                        
                                            Float f = this.N.a(new Object[0]);
                                            float f2 = Offhand.l.player.getHealth() + Offhand.l.player.getAbsorptionAmount();
                                            Boolean bl = this.ae.a();
                                            CallSite callSite5 = ZkmStringPool.a("\u00fd", (Object)this, (long)8207411585729773711L, (long)l2);
                                            String string = String.valueOf(this.S.a());
                                            Object[] objectArray3 = new Object[2];
                                            objectArray3[1] = "Ghost getSlot: itemTarget is null (action=" + string + ", ghost=" + (boolean)callSite5 + ", force=" + bl + ", hp=" + f2 + "/" + f + ")";
                                            objectArray3[0] = l4;
                                            ZkmStringPool.a("r", (Object)objectArray3, (long)8075802986978119520L, (long)l2);
                                            return -1;
                                        }
                                        callSite4 = callSite3;
                                    }
                                    
                                    if (callSite4 == Offhand.l.player.getOffhandItem().getItem()) {
                                        return -1;
                                    }
                                
                                    n3 = 0;
                                    
                                    enum_ = this.af.a();
                                    semiLastMode = SemiLastMode.Full;
                                    if (callSite2 != null) break block35;
                                
                                    {
                                        if (enum_ == semiLastMode) break block36;
                                    }
                                    enum_ = this.af.a();
                                    semiLastMode = SemiLastMode.SemiLast;
                                }
                                
                                if (callSite2 != null) break block37;
                            
                                {
                                    if (enum_ == semiLastMode) break block36;
                                }
                                enum_ = this.af.a();
                                semiLastMode = SemiLastMode.Semi;
                            }
                            
                            if (enum_ != semiLastMode) break block38;
                        
                            {
                                callSite = callSite3;
                                if (callSite2 != null) break block39;
                            }
                            if (callSite == Items.TOTEM_OF_UNDYING) break block38;
                        }
                        n3 = 9;
                    }
                    callSite = callSite3;
                }
                CallSite callSite6 = callSite;
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = Offhand.l.player.getInventory().getContainerSize();
                objectArray4[2] = n3;
                objectArray4[1] = l;
                objectArray4[0] = arg_0 -> Offhand.lambda$getSlot$0((Item)callSite6, arg_0);
                n2 = ClientComponent118.e(objectArray4);
                
                if (callSite3 != Items.TOTEM_OF_UNDYING) break block40;
            
                {
                    n = n2;
                    if (callSite2 != null) break block41;
                }
                if (n == -1 && this.af.a() == SemiLastMode.SemiLast) {
                    n3 = 0;
                    CallSite callSite7 = callSite3;
                    Object[] objectArray5 = new Object[4];
                    objectArray5[3] = Offhand.l.player.getInventory().getContainerSize();
                    objectArray5[2] = n3;
                    objectArray5[1] = l;
                    objectArray5[0] = arg_0 -> Offhand.lambda$getSlot$1((Item)callSite7, arg_0);
                    n2 = ClientComponent118.e(objectArray5);
                }
            }
            n = n2;
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState moduleState) {
        block13: {
            ClientComponent113 clientComponent113;
            long l;
            long l2;
            block14: {
                l2 = bb ^ 0x311C9ACDFECL;
                l = l2 ^ 0x74E7C5848E84L;
                CallSite callSite = ZkmStringPool.a("r", (long)-165309921875077148L, (long)l2);
                
                if (moduleState.f != PressRepeatMode.Release) break block13;
            
                {
                    clientComponent113 = this.an;
                    if (callSite != null) break block14;
                    if (clientComponent113 == null) break block13;
                }
                clientComponent113 = this.an;
            }
            
            Object[] objectArray = new Object[3];
            objectArray[2] = moduleState.d;
            objectArray[1] = false;
            objectArray[0] = l;
            if (!clientComponent113.b(objectArray)) break block13;
            Offhand offhand = this;
        
            offhand.an = null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(KeyRepeatState keyRepeatState) {
        block13: {
            ClientComponent113 clientComponent113;
            long l;
            long l2;
            block14: {
                l2 = bb ^ 0x32380D315D38L;
                l = l2 ^ 0x45CE01190C50L;
                CallSite callSite = ZkmStringPool.a("r", (long)9178479706034689328L, (long)l2);
                
                if (keyRepeatState.g != PressRepeatMode.Release) break block13;
            
                {
                    clientComponent113 = this.an;
                    if (callSite != null) break block14;
                    if (clientComponent113 == null) break block13;
                }
                clientComponent113 = this.an;
            }
            
            Object[] objectArray = new Object[3];
            objectArray[2] = keyRepeatState.d;
            objectArray[1] = true;
            objectArray[0] = l;
            if (!clientComponent113.b(objectArray)) break block13;
            Offhand offhand = this;
        
            offhand.an = null;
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
    public void a(ClientComponent5 var1_1) {
        block55: {
            block54: {
                block53: {
                    block52: {
                        block56: {
                            block51: {
                                block50: {
                                    v0 = var2_2 = Offhand.bb ^ 11420070362166L;
                                    var4_3 = v0 ^ 114239406036762L;
                                    var6_4 = v0 ^ 8686301175969L;
                                    var8_5 = v0 ^ 65076636748354L;
                                    var10_6 = v0 ^ 40114929978727L;
                                    var12_7 = v0 ^ 17387481839834L;
                                    var14_8 = v0 ^ 57429792136952L;
                                    var16_9 = ZkmStringPool.a("r", (long)-7030476414292216770L, (long)var2_2);
                                    
                                    if (var1_1.a(new Object[0]) == NCPGrimMode4.Grim) {
                                        return;
                                    }
                                
                                    
                                    v2 = this;
                                
                                    {
                                        if (v2.az == null) break block50;
                                    }
                                    
                                    v5 = new Object[2];
                                    v5[1] = 500.0;
                                    v5[0] = var10_6;
                                    v6 = this.aA.a(v5);
                                
                                    {
                                        if (!v6) break block50;
                                    }
                                    ZkmStringPool.a("\u00fd", (Object)this.az, (Object)Offhand.l.getConnection(), (long)-6937791732730399070L, (long)var2_2);
                                    this.az = null;
                                    v9 = new Object[2];
                                    v9[1] = "Applied future packet after timeout";
                                    v9[0] = var6_4;
                                    ZkmStringPool.a("r", (Object)v9, (long)-7020494795545484831L, (long)var2_2);
                                }
                                v10 = new Object[1];
                                v10[0] = var4_3;
                                
                                
                                if (!ClientComponent80.a(v10)) break block51;
                            
                                v12 = ZkmStringPool.a("\u00fd", (Object)this, (long)-6960418293059441138L, (long)var2_2);
                            
                                
                                if (v12 != false) break block51;
                            
                                if (!ClientComponent62.a) break block56;
                            }
                            return;
                        }
                        
                        v15 = this;
                    
                        {
                            if (v15.ai == null) break block52;
                            v20 = this;
                        }
                        v21 = new Object[2];
                        v21[1] = 1000.0;
                        v21[0] = var10_6;
                        if (!v20.ah.a(v21)) ** GOTO lbl93
                        
                        block57: {
                            break block57;
lbl93:
                            // 1 sources

                            return;
                        }
                        this.ai = null;
                    
                    }
                    
                    
                    if (!this.ak) break block53;
                
                    this.ak = false;
                    return;
                
                }
                v25 = new Object[1];
                v25[0] = var14_8;
                var17_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)-7110595252461179932L, (long)var2_2);
                
                if (var17_10 == null) break block54;
            
                
                if (var17_10.equals(Offhand.l.player.getOffhandItem().getItem())) {
                    return;
                }
            
                v28 = new Object[2];
                v28[1] = var12_7;
                v28[0] = var17_10;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-7130130708856150865L, (long)var2_2);
            }
            
            v29 = this;
        
            {
                if (!v29.al) break block55;
            }
            v32 = new Object[1];
            v32[0] = var8_5;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)-7040074643516675719L, (long)var2_2);
            this.al = false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] var1_1) {
        block69: {
            block68: {
                block67: {
                    block66: {
                        block65: {
                            block70: {
                                block64: {
                                    var4_2 = (Item)var1_1[0];
                                    var2_3 = (Long)var1_1[1];
                                    v0 = var2_3 = Offhand.bb ^ var2_3;
                                    var5_4 = v0 ^ 81242286216418L;
                                    var7_5 = v0 ^ 47832723562120L;
                                    var9_6 = v0 ^ 113939452901724L;
                                    var11_7 = ZkmStringPool.a("r", (long)108232533970332624L, (long)var2_3);
                                    
                                    v1 = Offhand.l;
                                
                                    {
                                        if (v1.player.inventoryMenu != Offhand.l.player.containerMenu) break block64;
                                    }
                                    
                                    v4 = Offhand.l.gui.screen() instanceof InventoryScreen;
                                
                                    {
                                        if (v4) break block64;
                                        v9 = Offhand.l.player.isCreative();
                                    }
                                    if (!v9) break block70;
                                }
                                
                                
                                if (this.G.a() == false) return;
                            
                                v11 = Offhand.l.gui.screen() instanceof InventoryScreen;
                            
                                
                                if (!v11) {
                                    return;
                                }
                            
                            }
                            var12_8 = 0;
                            
                            v14 = this.af.a();
                            v15 = SemiLastMode.Full;
                        
                            {
                                if (v14 == v15) break block65;
                            }
                            
                            
                            if (this.af.a() == SemiLastMode.SemiLast) break block65;
                        
                            v19 = this.af.a();
                            v20 = SemiLastMode.Semi;
                        
                            
                            if (v19 != v20 || var4_2 == Items.TOTEM_OF_UNDYING) break block66;
                        
                        }
                        var12_8 = 9;
                    }
                    var13_9 = -1;
                    
                    v23 = this.ao;
                
                    {
                        if (v23 == -1 || !Offhand.l.player.getInventory().getItem(this.ao).getItem().equals(var4_2)) ** GOTO lbl100
                    }
                    var13_9 = this.ao;
                    
                    break block67;
lbl100:
                    // 1 sources

                    var15_10 = var4_2;
                    var14_11 = this;
                    v27 = new Object[4];
                    v27[3] = Offhand.l.player.getInventory().getContainerSize();
                    v27[2] = var12_8;
                    v27[1] = (BiPredicate<ItemStack, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Z, lambda$doOffhand$0(net.minecraft.world.item.Item net.minecraft.world.item.ItemStack java.lang.Integer ), (Lnet/minecraft/world/item/ItemStack;Ljava/lang/Integer;)Z)((Offhand)var14_11, (Item)var15_10);
                    v27[0] = var5_4;
                    v28 = ClientComponent118.f(v27);
                
                    var13_9 = v28;
                }
                
                v30 = var13_9;
            
                {
                    if (v30 != -1) break block68;
                }
                var17_12 = var4_2;
                var16_13 = this;
                v33 = new Object[2];
                v33[1] = (BiPredicate<ItemStack, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Z, lambda$doOffhand$1(net.minecraft.world.item.Item net.minecraft.world.item.ItemStack java.lang.Integer ), (Lnet/minecraft/world/item/ItemStack;Ljava/lang/Integer;)Z)((Offhand)var16_13, (Item)var17_12);
                v33[0] = var7_5;
                var13_9 = ClientComponent118.g(v33);
            }
            
            if (var4_2 != Items.TOTEM_OF_UNDYING) break block69;
        
            if (var13_9 == -1 && this.af.a() == SemiLastMode.SemiLast) {
                var12_8 = 0;
                var19_14 = var4_2;
                var18_15 = this;
                v38 = new Object[4];
                v38[3] = Offhand.l.player.getInventory().getContainerSize();
                v38[2] = var12_8;
                v38[1] = (BiPredicate<ItemStack, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Z, lambda$doOffhand$2(net.minecraft.world.item.Item net.minecraft.world.item.ItemStack java.lang.Integer ), (Lnet/minecraft/world/item/ItemStack;Ljava/lang/Integer;)Z)((Offhand)var18_15, (Item)var19_14);
                v38[0] = var5_4;
                var13_9 = ClientComponent118.f(v38);
            }
        }
        
        if (var13_9 < 0) return;
        v39 = new Object[3];
        v39[2] = var9_6;
        v39[1] = var4_2;
        v39[0] = var13_9;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)41152286667587618L, (long)var2_3);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        block37: {
            block41: {
                block40: {
                    block39: {
                        block38: {
                            block36: {
                                block35: {
                                    block34: {
                                        var4_2 = (Integer)var1_1[0];
                                        var5_3 = (Item)var1_1[1];
                                        var2_4 = (Long)var1_1[2];
                                        v0 = var2_4 = Offhand.bb ^ var2_4;
                                        var6_5 = v0 ^ 100737010443061L;
                                        var8_6 = v0 ^ 89002366826704L;
                                        var10_7 = v0 ^ 88074629885493L;
                                        var12_8 = v0 ^ 122692750893351L;
                                        var14_9 = ZkmStringPool.a("r", (long)-6924052964677405256L, (long)var2_4);
                                        
                                        if (var4_2 < 0) {
                                            return;
                                        }
                                    
                                        this.ao = -1;
                                        NoSlow.x.aa = true;
                                        this.ah.a(new Object[0]);
                                        this.ai = var5_3;
                                        this.aj = var4_2;
                                        
                                        if (var4_2 < 9) {
                                        }
                                        ** GOTO lbl79
                                    
                                        var15_10 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6948740306872923401L, (long)var2_4).d.a;
                                        
                                        v3 = var15_10;
                                    
                                        {
                                            if (v3 == var4_2) break block34;
                                        }
                                        Offhand.l.player.connection.send((Packet)new ServerboundSetCarriedItemPacket(var4_2));
                                    }
                                    Offhand.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
                                    
                                    
                                    if (!ClientComponent122.d) break block35;
                                
                                    v7 = new Object[3];
                                    v7[2] = var8_6;
                                    v7[1] = new Object[0];
                                    v7[0] = "[Inv @" + Offhand.l.player.tickCount + "] Swapped with Offhand, slot: " + ZkmStringPool.a("r", (Object)new Object[0], (long)-6948740306872923401L, (long)var2_4).d.a;
                                    ChatImpl.c(v7);
                                
                                }
                                this.ao = var4_2;
                                
                                
                                if (var15_10 == var4_2) break block36;
                            
                                Offhand.l.player.connection.send((Packet)new ServerboundSetCarriedItemPacket(var15_10));
                            
                            }
                            
                            v11 = new Object[2];
                            v11[1] = "Swapped to slot " + var4_2 + " in hotbar" + (String)ZkmStringPool.a("\u00fd", (Object)Offhand.l.player.getInventory().getItem(var4_2).getHoverName(), (long)-7050791335558407407L, (long)var2_4);
                            v11[0] = var12_8;
                            ZkmStringPool.a("r", (Object)v11, (long)-6983858865335410585L, (long)var2_4);
                            break block37;
lbl79:
                            // 1 sources

                            v12 = this.al;
                        
                            
                            
                            if (v12) break block38;
                        
                            v15 = new Object[1];
                            v15[0] = var6_5;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-6979618351145779664L, (long)var2_4);
                        
                        }
                        
                        if (var4_2 < 420) break block39;
                        var4_2 -= 420;
                        break block40;
                    
                    }
                    this.ao = var4_2;
                }
                var15_11 = Offhand.l.player.containerMenu;
                
                if (this.H.a().booleanValue()) {
                }
                ** GOTO lbl123
            
                var16_12 = new Int2ObjectArrayMap();
                var16_12.put(var4_2, (Object)ZkmStringPool.a("r", (Object)var15_11.getSlot(var4_2).getItem(), (Object)Offhand.l.player.connection.decoratedHashOpsGenenerator(), (long)-6983295916664056629L, (long)var2_4));
                var17_13 = ZkmStringPool.a("r", (Object)Offhand.l.player.inventoryMenu.getCarried(), (Object)Offhand.l.player.connection.decoratedHashOpsGenenerator(), (long)-6983295916664056629L, (long)var2_4);
                
                Offhand.l.player.connection.send((Packet)new ServerboundContainerClickPacket(var15_11.containerId, var15_11.getStateId(), Shorts.checkedCast((long)var4_2), SignedBytes.checkedCast((long)Offhand.mb), ContainerInput.SWAP, (Int2ObjectMap)var16_12, (HashedStack)var17_13));
                break block41;
lbl123:
                // 1 sources

                v20 = var15_11.containerId;
            
                v22 = new Object[5];
                v22[4] = ContainerInput.SWAP;
                v22[3] = var10_7;
                v22[2] = 40;
                v22[1] = var4_2;
                v22[0] = v20;
                ClientComponent93.c(v22);
            }
            v23 = new Object[2];
            v23[1] = "Swapped to slot " + var4_2 + " in inventory with item " + (String)ZkmStringPool.a("\u00fd", (Object)var15_11.getSlot(var4_2).getItem().getItem().getDefaultInstance().getHoverName(), (long)-7050791335558407407L, (long)var2_4);
            v23[0] = var12_8;
            ZkmStringPool.a("r", (Object)v23, (long)-6983858865335410585L, (long)var2_4);
        }
        NoSlow.x.aa = false;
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
                                        var4_3 = (var2_2 = Offhand.bb ^ var2_2) ^ 6329018705190L;
                                        this.al = true;
                                        var6_4 = ZkmStringPool.a("r", (long)-7212030104408051271L, (long)var2_2);
                                        
                                        v0 = ((ClientPlayerEntityAccessor)Offhand.l.player).getLastSprinting();
                                        if (var6_4 != null) break block27;
                                    
                                        {
                                            if (v0 == 0) break block28;
                                        }
                                        Offhand.l.player.connection.send((Packet)new ServerboundPlayerCommandPacket((Entity)Offhand.l.player, ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                                        ((ClientPlayerEntityAccessor)Offhand.l.player).setLastSprinting(false);
                                        v3 = new Object[2];
                                        v3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lB.e>";
                                        v3[0] = var4_3;
                                        ZkmStringPool.a("r", (Object)v3, (long)-7271849905192934298L, (long)var2_2);
                                    }
                                    v0 = this.L.a().booleanValue();
                                }
                                
                                if (var6_4 != null) break block29;
                            
                                {
                                    if (v0 == 0) break block30;
                                    v0 = Offhand.l.player.isUsingItem();
                                    v8 = var6_4;
                                    if (var2_2 <= 0L) ** GOTO lbl60
                                    if (v8 != null) break block29;
                                }
                                if (v0 != 0) {
                                    Offhand.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM, BlockPos.ZERO, Direction.DOWN));
                                    Offhand.l.player.releaseUsingItem();
                                    v9 = new Object[2];
                                    v9[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lB.e>";
                                    v9[0] = var4_3;
                                    ZkmStringPool.a("r", (Object)v9, (long)-7271849905192934298L, (long)var2_2);
                                }
                            }
                            v0 = this.K.a().booleanValue();
                        }
                        
                        if (var2_2 <= 0L) break block31;
                        v8 = var6_4;
lbl60:
                        // 2 sources

                        if (v8 != null) break block31;
                    
                        {
                            if (v0 == 0) break block32;
                            if (var2_2 <= 0L) break block33;
                            v13 = Offhand.l.player;
                            if (var6_4 != null) break block34;
                        }
                        cfr_temp_0 = v13.getDeltaMovement().length() - 0.0;
                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    }
                    
                    if (v0 <= 0) break block32;
                    v13 = Offhand.l.player;
                
                }
                v13.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(Offhand.l.player.getX(), Offhand.l.player.getY(), Offhand.l.player.getZ(), Offhand.l.player.onGround(), Offhand.l.player.horizontalCollision));
            }
            v15 = new Object[2];
            v15[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lB.e>";
            v15[0] = var4_3;
            ZkmStringPool.a("r", (Object)v15, (long)-7271849905192934298L, (long)var2_2);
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
                l = (l2 = bb ^ l2) ^ 0xD0024B14DD7L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5541485736986044088L, (long)l2);
                
                if (callSite != null) break block5;
            
                {
                    if (!this.M.a().booleanValue()) break block6;
                }
                Offhand.l.player.resetAttackStrengthTicker();
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lB.f>";
            objectArray2[0] = l;
            ZkmStringPool.a("r", (Object)objectArray2, (long)-5484192700089742185L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Item a(Object[] var1_1) {
        block261: {
            block266: {
                block264: {
                    block263: {
                        block262: {
                            block255: {
                                block260: {
                                    block259: {
                                        block258: {
                                            block256: {
                                                block254: {
                                                    block253: {
                                                        block250: {
                                                            block252: {
                                                                block251: {
                                                                    var2_2 = (Long)var1_1[0];
                                                                    v0 = var2_2 = Offhand.bb ^ var2_2;
                                                                    var4_3 = v0 ^ 35363118700751L;
                                                                    var6_4 = v0 ^ 102718425763966L;
                                                                    var8_5 = v0 ^ 94959090175697L;
                                                                    var10_6 = v0 ^ 78196074228399L;
                                                                    var12_7 = v0 ^ 21564066222711L;
                                                                    v1 = v0 ^ 125596692536948L;
                                                                    var14_8 = (int)(v1 >>> 32);
                                                                    var15_9 = (int)(v1 << 32 >>> 40);
                                                                    var16_10 = (int)(v1 << 56 >>> 56);
                                                                    var17_11 = v0 ^ 76964240836665L;
                                                                    var19_12 = v0 ^ 106228710972220L;
                                                                    var21_13 = v0 ^ 140010226670507L;
                                                                    var23_14 = v0 ^ 76791007819055L;
                                                                    var25_15 = v0 ^ 138126175061917L;
                                                                    var27_16 = ZkmStringPool.a("r", (long)-6367316909171372558L, (long)var2_2);
                                                                    
                                                                    if (Offhand.l.player.getHealth() + Offhand.l.player.getAbsorptionAmount() <= this.N.a(new Object[0]).floatValue()) {
                                                                        return Items.TOTEM_OF_UNDYING;
                                                                    }
                                                                
                                                                    
                                                                    v3 = this;
                                                                
                                                                    {
                                                                        if (v3.O.a() == LethalHealthMode.None) break block250;
                                                                        v9 = Offhand.l.player;
                                                                    }
                                                                    if (v9.fallDistance > 8.0 && ZkmStringPool.a("\u00fd", (Object)PacketFly.x, (Object)new Object[0], (long)-6606257849179009588L, (long)var2_2) == false) {
                                                                        return Items.TOTEM_OF_UNDYING;
                                                                    }
                                                                    var28_17 = Offhand.l.player.getHealth() + Offhand.l.player.getAbsorptionAmount();
                                                                    
                                                                    v10 = this;
                                                                
                                                                    {
                                                                        var29_19 = v10.O.a() == LethalHealthMode.Lethal ? 1.0f : this.N.a(new Object[0]).floatValue();
                                                                    }
                                                                    
                                                                    if (!this.P.a().booleanValue()) break block251;
                                                                
                                                                    for (Entity var31_22 : Offhand.l.level.entitiesForRendering()) {
                                                                        
                                                                        
                                                                        v14 = var31_22 instanceof EndCrystal;
                                                                    
                                                                    
                                                                        {
                                                                            if (!v14) continue;
                                                                        }
                                                                        
                                                                        
                                                                        if (!(var31_22.distanceTo((Entity)Offhand.l.player) < 6.0f)) continue;
                                                                    
                                                                        v19 = new Object[3];
                                                                        v19[2] = var31_22.position();
                                                                        v19[1] = var6_4;
                                                                        v19[0] = Offhand.l.player;
                                                                        cfr_temp_0 = var28_17 - ClientComponent91.c(v19) - var29_19;
                                                                        v20 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                    
                                                                        
                                                                        if (v20 > 0) continue;
                                                                        return Items.TOTEM_OF_UNDYING;
                                                                    
                                                                    }
                                                                }
                                                                
                                                                
                                                                if (!this.Q.a().booleanValue()) break block252;
                                                            
                                                            
                                                                {
                                                                    v26 = new Object[1];
                                                                    v26[0] = var23_14;
                                                                    if (!ClientComponent92.a(v26)) break block252;
                                                                }
                                                                v27 = new Object[3];
                                                                v27[2] = var10_6;
                                                                v27[1] = 6;
                                                                v27[0] = Offhand.l.player.blockPosition();
                                                                for (Entity var31_22 : ClientComponent92.a(v27)) {
                                                                    
                                                                    v28 = new Object[3];
                                                                    v28[2] = var25_15;
                                                                    v28[1] = Vec3.atCenterOf((Vec3i)var31_22);
                                                                    v28[0] = Offhand.l.player;
                                                                    cfr_temp_1 = var28_17 - ClientComponent91.d(v28) - var29_19;
                                                                    v29 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                                                                
                                                                    {
                                                                        if (v29 > 0) continue;
                                                                        return Items.TOTEM_OF_UNDYING;
                                                                    }
                                                                }
                                                            }
                                                            
                                                            
                                                            if (!this.R.a().booleanValue()) break block250;
                                                        
                                                        
                                                            {
                                                                v35 = new Object[1];
                                                                v35[0] = var8_5;
                                                                if (!ClientComponent92.b(v35)) break block250;
                                                            }
                                                            v36 = new Object[5];
                                                            v36[4] = (int)((byte)var16_10);
                                                            v36[3] = var15_9;
                                                            v36[2] = var14_8;
                                                            v36[1] = 6;
                                                            v36[0] = Offhand.l.player.blockPosition();
                                                            for (Entity var31_22 : ClientComponent92.b(v36)) {
                                                                
                                                                v37 = new Object[3];
                                                                v37[2] = Vec3.atCenterOf((Vec3i)var31_22);
                                                                v37[1] = var19_12;
                                                                v37[0] = Offhand.l.player;
                                                                cfr_temp_2 = var28_17 - ClientComponent91.e(v37) - var29_19;
                                                                v38 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                                            
                                                                {
                                                                    if (v38 > 0) continue;
                                                                    return Items.TOTEM_OF_UNDYING;
                                                                }
                                                            }
                                                        }
                                                        v41 = new Object[1];
                                                        v41[0] = var12_7;
                                                        
                                                        if (this.ad.a(new Object[0]).d(v41)) {
                                                            return Items.POTION;
                                                        }
                                                    
                                                        
                                                        v43 = Offhand.l.player.getOffhandItem().getItem();
                                                    
                                                        {
                                                            if (v43 != Items.POTION) break block253;
                                                            return Items.POTION;
                                                        }
                                                    }
                                                    var28_18 = Offhand.l.player.getOffhandItem().getItem();
                                                    
                                                    if (this.S.a() != TotemGAppleMode.Totem) break block254;
                                                    break block255;
                                                
                                                }
                                                
                                                
                                                if (this.S.a() != TotemGAppleMode.GApple) break block256;
                                            
                                                v48 = new Object[1];
                                                v48[0] = var21_13;
                                                return ZkmStringPool.a("\u00fd", (Object)this, (Object)v48, (long)-6431338100688714549L, (long)var2_2);
                                            
                                            }
                                            
                                            
                                            if (this.S.a() == TotemGAppleMode.Crystal) {
                                                return Items.END_CRYSTAL;
                                            }
                                        
                                        
                                            
                                            v52 = this.S.a();
                                            v53 = TotemGAppleMode.Binds;
                                        
                                            if (v52 != v53) break block255;
                                            
                                            if (this.an != null) break block255;
                                        
                                            {
                                                if (Offhand.l.gui.screen() != null) break block255;
                                                v61 = new Object[1];
                                                v61[0] = var12_7;
                                                v62 = this.Z.a(new Object[0]).d(v61);
                                            }
                                            if (v62 && var28_18 != Items.TOTEM_OF_UNDYING) {
                                                this.am = Items.TOTEM_OF_UNDYING;
                                                this.an = this.Z.a(new Object[0]);
                                                return Items.TOTEM_OF_UNDYING;
                                            }
                                            v63 = new Object[1];
                                            v63[0] = var12_7;
                                            
                                            
                                            if (!this.aa.a(new Object[0]).d(v63)) break block258;
                                        
                                        
                                            {
                                                if (var28_18 == Items.GOLDEN_APPLE) break block258;
                                            }
                                            this.am = Items.GOLDEN_APPLE;
                                            this.an = this.aa.a(new Object[0]);
                                            return Items.GOLDEN_APPLE;
                                        }
                                        v68 = new Object[1];
                                        v68[0] = var12_7;
                                        
                                        
                                        if (!this.ab.a(new Object[0]).d(v68)) break block259;
                                    
                                    
                                        {
                                            if (var28_18 == Items.ENCHANTED_GOLDEN_APPLE) break block259;
                                        }
                                        this.am = Items.ENCHANTED_GOLDEN_APPLE;
                                        this.an = this.ab.a(new Object[0]);
                                        return Items.ENCHANTED_GOLDEN_APPLE;
                                    }
                                    
                                    v73 = new Object[1];
                                    v73[0] = var12_7;
                                    v74 = this.ac.a(new Object[0]).d(v73);
                                
                                    
                                    if (!v74) break block260;
                                
                                    {
                                        if (var28_18 == Items.END_CRYSTAL) break block260;
                                    }
                                    this.am = Items.END_CRYSTAL;
                                    this.an = this.ac.a(new Object[0]);
                                    return Items.END_CRYSTAL;
                                }
                                
                                
                                if (this.am == null) break block255;
                                return this.am;
                            
                            
                            }
                            var29_20 = null;
                            
                            if (this.S.a() != TotemGAppleMode.Integration) break block261;
                        
                            {
                                if (!Offhand.l.player.isFallFlying()) break block262;
                                return Items.TOTEM_OF_UNDYING;
                            }
                        }
                        
                        v84 = Offhand.l.player.getMainHandItem().is(ItemTags.SWORDS);
                    
                        
                        if (!v84) break block263;
                    
                        if (ZkmStringPool.a("\u00fd", (Object)this, (long)-6436869263308974142L, (long)var2_2) == false && !Offhand.l.options.keyUse.isDown()) break block263;
                        
                        
                        if (!this.V.a().booleanValue()) break block263;
                    
                    
                        {
                            v94 = this.Y.a();
                        }
                        
                        if (v94) {
                        }
                        ** GOTO lbl423
                    
                        {
                            if (Offhand.l.hitResult == null) ** GOTO lbl423
                        }
                        
                        if (Offhand.l.hitResult.getType() == HitResult.Type.BLOCK) {
                            v99 = Offhand.l;
                        }
                        ** GOTO lbl423
                    
                        
                        
                        v101 = new Object[2];
                        v101[1] = v99.level.getBlockState(((BlockHitResult)Offhand.l.hitResult).getBlockPos()).getBlock();
                        v101[0] = var17_11;
                        if (ClientComponent94.f(v101)) break block263;
                    
lbl423:
                        // 4 sources

                        v103 = this;
                    
                        v105 = new Object[1];
                        v105[0] = var21_13;
                        return ZkmStringPool.a("\u00fd", (Object)v103, (Object)v105, (long)-6431338100688714549L, (long)var2_2);
                    }
                    
                    v106 = Offhand.l.player.getMainHandItem();
                
                    
                    if (v106.getItem() != Items.TOTEM_OF_UNDYING) break block264;
                    v108 = Offhand.l;
                
                    
                    v110 = v108.options.keyUse.isDown();
                
                    {
                        if (!v110) break block264;
                        v120 = this.W.a();
                    }
                    if (v120) {
                        block265: {
                            if (this.Y.a().booleanValue() && Offhand.l.hitResult != null) {
                                
                                if (Offhand.l.hitResult.getType() != HitResult.Type.BLOCK) break block265;
                                v121 = Offhand.l;
                            
                                
                                v123 = new Object[2];
                                v123[1] = v121.level.getBlockState(((BlockHitResult)Offhand.l.hitResult).getBlockPos()).getBlock();
                                v123[0] = var17_11;
                                if (ClientComponent94.f(v123)) break block264;
                            
                            }
                        }
                        v125 = new Object[1];
                        v125[0] = var21_13;
                        return ZkmStringPool.a("\u00fd", (Object)this, (Object)v125, (long)-6431338100688714549L, (long)var2_2);
                    }
                }
                
                
                if (ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)new Object[0], (long)-6606257849179009588L, (long)var2_2) == false) break block266;
            
                v127 = this.U.a();
            
                
                
                if (!v127) break block266;
            
                v130 = Offhand.l.player.hasEffect(MobEffects.WEAKNESS);
            
                if (v130) {
                    v132 = new Object[1];
                    v132[0] = var4_3;
                    var29_20 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v132, (long)-6429481839349336637L, (long)var2_2);
                    
                    if (var29_20 != null) {
                        return var29_20;
                    }
                
                }
            }
            
            v134 = ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)new Object[0], (long)-6606257849179009588L, (long)var2_2);
        
            {
                if (v134 == false) break block261;
                v139 = this.T.a();
            }
            if (v139) {
                return Items.END_CRYSTAL;
            }
        }
        
        if (this.ae.a() == false) return null;
        return Items.TOTEM_OF_UNDYING;
    
    }

    /*
     * Exception decompiling
     */
    private Item b(Object[] var1_1) {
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        Item item;
        Item item2;
        long l;
        block13: {
            Item item3;
            block14: {
                item3 = (Item)objectArray[0];
                l = (Long)objectArray[1];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5350429568027746320L, (long)l);
                
                item2 = item3;
                item = Items.GOLDEN_APPLE;
                if (callSite != null) break block13;
            
                {
                    if (item2 != item) break block14;
                    if (this.X.a() == EncCrapMode.Enc) return false;
                }
                return true;
            }
            item2 = item3;
            item = Items.ENCHANTED_GOLDEN_APPLE;
        }
        
        if (item2 != item) return false;
    
        {
            if (this.X.a() == EncCrapMode.Crap) return false;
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
    private Item c(Object[] var1_1) {
        block36: {
            block37: {
                block35: {
                    block33: {
                        block34: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (var2_2 = Offhand.bb ^ var2_2) ^ 82528825882185L;
                            var6_4 = ZkmStringPool.a("r", (long)-2648695342671400595L, (long)var2_2);
                            
                            v0 = this.X.a();
                            v1 = EncCrapMode.Enc;
                            if (var6_4 != null) break block33;
                        
                            {
                                if (v0 != v1) break block34;
                                return Items.ENCHANTED_GOLDEN_APPLE;
                            }
                        }
                        
                        v4 = this;
                        v5 = var6_4;
                        if (var2_2 > 0L) {
                            if (v5 != null) break block35;
                            v0 = v4.X.a();
                            v1 = EncCrapMode.Crap;
                        }
                        ** GOTO lbl42
                    
                    }
                    
                    if (v0 == v1) {
                        return Items.GOLDEN_APPLE;
                    }
                
                    v4 = this;
                }
                
                if (var2_2 < 0L) break block36;
                v5 = var6_4;
lbl42:
                // 2 sources

                if (v5 != null) break block36;
            
                {
                    v10 = new Object[2];
                    v10[1] = var4_3;
                    v10[0] = Offhand.l.player.getOffhandItem().getItem();
                    if (ZkmStringPool.a("\u00fd", (Object)v4, (Object)v10, (long)-2830546784143600039L, (long)var2_2) == false) break block37;
                    return Offhand.l.player.getOffhandItem().getItem();
                }
            }
            v4 = this;
        }
        
        v11 = var7_5 = v4.af.a() != SemiLastMode.Off ? 0 : 0;
    
        block28: while (var7_5 >= 0) {
            block38: {
                block40: {
                    block39: {
                        
                        v13 = Offhand.l.player.getInventory();
                        v14 = var7_5;
                        if (var2_2 < 0L) break block38;
                        v15 = 0;
                        if (var6_4 != null) break block39;
                    
                        {
                            if (v14 < v15) break block40;
                        }
                        v18 = var7_5;
                        v15 = 0;
                    }
                    v14 = v18 - v15;
                    break block38;
                }
                v14 = var7_5;
            }
            v19 = v13.getItem(v14).getItem();
            do {
                block41: {
                    block42: {
                        var8_6 = v19;
                        
                        v20 = var8_6;
                        v21 = Items.GOLDEN_APPLE;
                        if (var6_4 != null) break block41;
                    
                        {
                            if (v20 != v21) break block42;
                            return Items.GOLDEN_APPLE;
                        }
                    }
                    
                    v20 = var8_6;
                    v21 = Items.ENCHANTED_GOLDEN_APPLE;
                
                }
                if (v20 == v21) {
                    return Items.ENCHANTED_GOLDEN_APPLE;
                }
                --var7_5;
                if (var6_4 == null) continue block28;
                v19 = Items.ENCHANTED_GOLDEN_APPLE;
            } while (var2_2 < 0L);
        }
        return v19;
    }

    private int b(Object[] objectArray) {
        int n;
        Item item = (Item)objectArray[0];
        long l = (Long)objectArray[1];
        l = bb ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)5072158123563707443L, (long)l);
        
        if (Offhand.l.player == null) {
            return 0;
        }
    
        int n2 = 0;
        block2: for (int i = 0; i < 0; ++i) {
            if (Offhand.l.player.getInventory().getItem(i).getItem() != item) continue;
            n = n2 + Offhand.l.player.getInventory().getItem(i).getCount();
            do {
                n2 = n;
                if (callSite == null) continue block2;
                n = n2;
            } while (l < 0L);
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$doOffhand$2(Item item, ItemStack itemStack, Integer n) {
        boolean bl;
        int n2;
        int n3;
        CallSite callSite;
        long l;
        long l2;
        block15: {
            l2 = bb ^ 0x10987CB6B8E8L;
            l = l2 ^ 0x58EF5A37B01FL;
            callSite = ZkmStringPool.a("r", (long)-7300159032066330400L, (long)l2);
            
            if (itemStack.getItem() != item) return false;
        
            {
                n3 = n;
                n2 = this.aj;
                if (callSite != null) break block15;
                if (n3 == n2) return false;
            }
            n3 = n;
            n2 = 40;
        }
        
        if (n3 == n2) return false;
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = (int)n;
        bl = PacketComponent2.m(objectArray);
    
        
        if (callSite != null) return bl;
        if (bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$doOffhand$1(Item item, ItemStack itemStack, Integer n) {
        int n2;
        int n3;
        block11: {
            long l = bb ^ 0x8343DCEC093L;
            CallSite callSite = ZkmStringPool.a("r", (long)-2104385379763500901L, (long)l);
            
            if (itemStack.getItem() != item) return false;
        
            {
                n3 = n;
                n2 = this.aj;
                if (callSite != null) break block11;
                if (n3 == n2) return false;
            }
            n3 = n;
            n2 = 40;
        }
        if (n3 == n2) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$doOffhand$0(Item item, ItemStack itemStack, Integer n) {
        boolean bl;
        int n2;
        int n3;
        CallSite callSite;
        long l;
        long l2;
        block15: {
            l2 = bb ^ 0x5F657F15A3AEL;
            l = l2 ^ 0x17125994AB59L;
            callSite = ZkmStringPool.a("r", (long)-9081807763898586202L, (long)l2);
            
            if (itemStack.getItem() != item) return false;
        
            {
                n3 = n;
                n2 = this.aj;
                if (callSite != null) break block15;
                if (n3 == n2) return false;
            }
            n3 = n;
            n2 = 40;
        }
        
        if (n3 == n2) return false;
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = (int)n;
        bl = PacketComponent2.m(objectArray);
    
        
        if (callSite != null) return bl;
        if (bl) return false;
        return true;
    
    }

    private static /* synthetic */ boolean lambda$getSlot$1(Item item, ItemStack itemStack) {
        boolean bl;
        long l = bb ^ 0x6EE0E8E3222EL;
        
        bl = itemStack.getItem() == item;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$getSlot$0(Item item, ItemStack itemStack) {
        boolean bl;
        long l = bb ^ 0x167FBA8E40B4L;
        
        bl = itemStack.getItem() == item;
    
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 54742017713972L;
        fb = new HashMap(13);
        long l = bb ^ 0x75619FC2612L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6201106850219544488L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new Offhand();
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

