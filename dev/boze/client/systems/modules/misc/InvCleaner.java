/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.screens.LevelLoadingScreen
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundContainerClosePacket
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.inventory.InventoryMenu
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.phys.Vec2
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnarchyGhostMode12;
import dev.boze.client.enums.AwaitSilentMode4;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent119;
import dev.boze.client.gui.components.ClientComponent120;
import dev.boze.client.gui.components.ClientComponent121;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.mixin.HandledScreenAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ItemListOption;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.SlotListOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.data.ClientData36;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState3;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiPredicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class InvCleaner
extends Module {
    public static final InvCleaner x;
    private final ModeOption y;
    private final ToggleOption z;
    private final ToggleOption A;
    private final ToggleOption B;
    public final ItemListOption C;
    private final ToggleOption D;
    private final KeybindSetting E;
    private final ToggleOption F;
    public final SlotListOption G;
    private final ValueSetting2 H;
    private final ModeOption I;
    private final ToggleOption J;
    private final RangeSliderOption K;
    private final RangeSliderOption L;
    private final RangeSliderOption M;
    private final SliderOption N;
    private int O;
    private final LongState16 P;
    private Vec2 Q;
    private double R;
    private boolean S;
    private int T;
    private int U;
    private final LongState16 V;
    private final LongState16 W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private boolean aa;
    private boolean ab;
    private boolean ac;
    private boolean ad;
    private static final long bb;
    private static final Map fb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        AwaitSilentMode4 awaitSilentMode4;
        Enum enum_;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-1203721997871960732L, (long)l);
            
            enum_ = this.I.a();
            awaitSilentMode4 = AwaitSilentMode4.Auto;
            if (callSite == null) break block7;
        
            {
                if (enum_ == awaitSilentMode4) return true;
            }
            enum_ = this.I.a();
            awaitSilentMode4 = AwaitSilentMode4.Silent;
        }
        
        if (enum_ != awaitSilentMode4) return false;
        return true;
    
    }

    private AnarchyGhostMode12 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x368B17C936FEL;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-2965494310464207911L, (long)l) != false) {
            return AnarchyGhostMode12.Ghost;
        }
    
        return (AnarchyGhostMode12)this.y.a();
    }

    private InvCleaner() {
        long l;
        long l2 = l = bb ^ 0x125389EF0930L;
        long l3 = l2 ^ 0x2D1753AC3EB5L;
        long l4 = l2 ^ 0x68362C162B4DL;
        long l5 = l2 ^ 0x2A730E25F05DL;
        super("InvCleaner", "Cleans up your inventory\nThrows out worse duplicates and trash-listed items, keeps saved slots stocked\n", HudGraphMode.Misc, l5);
        this.y = new ModeOption("Mode", AnarchyGhostMode12.Anarchy, "How inventory actions are performed\n - Anarchy: Instant clicks, no inventory screen needed\n - Ghost: Humanized clicks, needs the inventory screen\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x13E2CC8592A6L;
                    long l2 = l ^ 0x6D506994C06L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5965404059056279783L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-6043757046073476831L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ToggleOption("AutoLoot", true, "Automatically throws out worse items, keeps best");
        this.A = new ToggleOption("Durability", false, l4, "Prioritize items with higher durability", (OptionBase)this.z);
        this.B = new ToggleOption("Trash", false, "Throw out every item on the trash list\nOnly your hotbar and inventory, never worn armor or the offhand\nTo control which items are thrown:\n - Add item: .invcleaner add <item>\n - Remove item: .invcleaner del <item>\n - List items: .invcleaner list\n - Clear items: .invcleaner clear");
        this.C = new ItemListOption("Items", "Items to throw out");
        this.D = new ToggleOption("SavedSlots", false, "Rearranges your inventory so saved slots hold the item they were saved with\nHover a slot and press the Save bind to save the item in it\nPress the bind again on a saved slot to unsave it\n");
        this.E = new KeybindSetting(l3, "Save", ClientComponent113.a(new Object[0]), "Save/unsave the item type of the hovered inventory slot", (OptionBase)this.D);
        this.F = new ToggleOption("Render", true, l4, "Render the saved item in the bottom right of its slot", (OptionBase)this.D);
        this.G = new SlotListOption("Slots", "Saved slots, managed with the Save bind");
        this.H = new ValueSetting2("Interval", 1, 0, 10, 1, "Ticks between clicks", () -> {
            boolean bl;
            long l = bb ^ 0x5BFD908D24ADL;
            long l2 = l ^ 0x37A69829F452L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1796740646225529172L, (long)l) == AnarchyGhostMode12.Anarchy;
        
            return bl;
        });
        this.I = new ModeOption("Inventory", AwaitSilentMode4.Await, "How to handle inventory\n - Await: Wait for inventory to be open\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", () -> {
            boolean bl;
            long l = bb ^ 0x2B9DF80911A0L;
            long l2 = l ^ 0x47C6F0ADC15FL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3306273767118044249L, (long)l) == AnarchyGhostMode12.Ghost;
        
            return bl;
        });
        this.J = new ToggleOption("KeepMovement", false, "Keep movement after throwing\nSlightly increases chances of getting detected\n", () -> {
            Object object;
            block8: {
                InvCleaner invCleaner;
                CallSite callSite;
                long l;
                long l2;
                block7: {
                    long l3 = l2 = bb ^ 0x39EFC173B0F0L;
                    l = l3 ^ 0x404FEA45588AL;
                    long l4 = l3 ^ 0x55B4C9D7600FL;
                    callSite = ZkmStringPool.a("r", (long)-8115334176171831985L, (long)l2);
                    
                    invCleaner = this;
                    if (callSite == null) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        if (ZkmStringPool.a("\u00fd", (Object)invCleaner, (Object)objectArray, (long)-8308529934872486647L, (long)l2) != AnarchyGhostMode12.Ghost) break block8;
                    }
                    invCleaner = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                object = ZkmStringPool.a("\u00fd", (Object)invCleaner, (Object)objectArray, (long)-8126509659945738289L, (long)l2);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.K = new RangeSliderOption("OpenDelay", new double[]{0.1, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before opening inventory", () -> {
            Object object;
            block8: {
                InvCleaner invCleaner;
                CallSite callSite;
                long l;
                long l2;
                block7: {
                    long l3 = l2 = bb ^ 0x71EE5AFF038AL;
                    l = l3 ^ 0x84E71C9EBF0L;
                    long l4 = l3 ^ 0x1DB5525BD375L;
                    callSite = ZkmStringPool.a("r", (long)4330987923189825077L, (long)l2);
                    
                    invCleaner = this;
                    if (callSite == null) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        if (ZkmStringPool.a("\u00fd", (Object)invCleaner, (Object)objectArray, (long)4596033417765023347L, (long)l2) != AnarchyGhostMode12.Ghost) break block8;
                    }
                    invCleaner = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                object = ZkmStringPool.a("\u00fd", (Object)invCleaner, (Object)objectArray, (long)4342207283408399541L, (long)l2);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.L = new RangeSliderOption("SwapDelay", new double[]{0.2, 0.4}, 0.0, 1.0, 0.01, "Delay in seconds between clicks", () -> {
            boolean bl;
            long l = bb ^ 0xA069036F8B6L;
            long l2 = l ^ 0x665D98922849L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4254740691839838897L, (long)l) == AnarchyGhostMode12.Ghost;
        
            return bl;
        });
        this.M = new RangeSliderOption("CloseDelay", new double[]{0.15, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before closing inventory", () -> {
            Object object;
            block8: {
                InvCleaner invCleaner;
                CallSite callSite;
                long l;
                long l2;
                block7: {
                    long l3 = l2 = bb ^ 0x5F0E166E0F90L;
                    l = l3 ^ 0x26AE3D58E7EAL;
                    long l4 = l3 ^ 0x33551ECADF6FL;
                    callSite = ZkmStringPool.a("r", (long)3459024486524613167L, (long)l2);
                    
                    invCleaner = this;
                    if (callSite == null) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        if (ZkmStringPool.a("\u00fd", (Object)invCleaner, (Object)objectArray, (long)3734129412696990313L, (long)l2) != AnarchyGhostMode12.Ghost) break block8;
                    }
                    invCleaner = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                object = ZkmStringPool.a("\u00fd", (Object)invCleaner, (Object)objectArray, (long)3483728259076251823L, (long)l2);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.N = new SliderOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Random delay", () -> {
            boolean bl;
            long l = bb ^ 0x3AD1D6029B49L;
            long l2 = l ^ 0x568ADEA64BB6L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6409977738252716368L, (long)l) == AnarchyGhostMode12.Ghost;
        
            return bl;
        });
        this.O = 0;
        this.P = new LongState16();
        this.Q = null;
        this.R = 0.0;
        this.S = false;
        this.T = -1;
        this.U = -1;
        this.V = new LongState16();
        this.W = new LongState16();
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.aa = false;
        this.ab = false;
        this.ac = false;
        this.ad = false;
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        this.Q = null;
        this.R = 0.0;
        this.X = false;
        this.O = 0;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-378700341803279633L, (long)l);
        this.P.a(new Object[0]);
        this.V.a(new Object[0]);
        this.W.a(new Object[0]);
    }

    private void a(Object[] objectArray) {
        this.S = false;
        this.T = -1;
        this.U = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        AbstractContainerMenu abstractContainerMenu = (AbstractContainerMenu)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x647CD902500EL;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-8934022683814934996L, (long)l);
        while (n <= 35) {
            block16: {
                block15: {
                    
                    boolean bl;
                    
                    bl = InvCleaner.l.player.getInventory().getItem(n).isEmpty();
                
                    if (bl) break block15;
                    break block16;
                
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = n;
                int n2 = ClientComponent121.a(objectArray2);
                
                
                if (n2 == -1) break block16;
            
            
                {
                    if (n2 >= abstractContainerMenu.slots.size()) break block16;
                }
                return n2;
            }
            ++n;
        }
        return -1;
    }

    private void b(Object[] objectArray) {
        this.Y = InvCleaner.l.options.keyUp.isDown();
        this.Z = InvCleaner.l.options.keyDown.isDown();
        this.aa = InvCleaner.l.options.keyLeft.isDown();
        this.ab = InvCleaner.l.options.keyRight.isDown();
        this.ac = InvCleaner.l.options.keySprint.isDown();
        this.ad = InvCleaner.l.options.keyShift.isDown();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(KeyRepeatState keyRepeatState) {
        Object object;
        long l;
        block14: {
            CallSite callSite;
            long l2;
            block13: {
                long l3 = l = bb ^ 0x194F41F4847BL;
                long l4 = l3 ^ 0x10970628CA86L;
                l2 = l3 ^ 0x6CBC7C776B2BL;
                callSite = ZkmStringPool.a("r", (long)-4905640242545428028L, (long)l);
                
                if (keyRepeatState.g != PressRepeatMode.Press) return;
            
                {
                    object = this.D.a();
                    if (callSite == null) break block13;
                }
                if (!object) {
                    return;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = keyRepeatState.d;
                objectArray[1] = true;
                objectArray[0] = l4;
                object = this.E.a(new Object[0]).b(objectArray);
            }
            
            if (callSite == null) break block14;
        
            {
                if (!object) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5034323755921192953L, (long)l);
        }
        
        if (!object) return;
        keyRepeatState.b(new Object[]{true});
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState moduleState) {
        Object object;
        long l;
        block14: {
            CallSite callSite;
            long l2;
            block13: {
                long l3 = l = bb ^ 0x72FDB56EB858L;
                long l4 = l3 ^ 0x7B25F2B2F6A5L;
                l2 = l3 ^ 0x70E88ED5708L;
                callSite = ZkmStringPool.a("r", (long)-8662461118088886809L, (long)l);
                
                if (moduleState.f != PressRepeatMode.Press) return;
            
                {
                    object = this.D.a();
                    if (callSite == null) break block13;
                }
                if (!object) {
                    return;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = moduleState.d;
                objectArray[1] = false;
                objectArray[0] = l4;
                object = this.E.a(new Object[0]).b(objectArray);
            }
            
            if (callSite == null) break block14;
        
            {
                if (!object) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8790720235140549596L, (long)l);
        }
        
        if (!object) return;
        moduleState.b(new Object[]{true});
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block44: {
            block43: {
                block41: {
                    block42: {
                        block40: {
                            block38: {
                                block39: {
                                    var2_2 = (Long)var1_1[0];
                                    v0 = var2_2 = InvCleaner.bb ^ var2_2;
                                    var4_3 = v0 ^ 45897044796232L;
                                    var6_4 = v0 ^ 136281799335823L;
                                    var8_5 = v0 ^ 14737508855355L;
                                    var10_6 = ZkmStringPool.a("r", (long)-1701928089867408818L, (long)var2_2);
                                    
                                    v1 = new Object[1];
                                    v1[0] = var4_3;
                                    v2 = ClientComponent80.a(v1);
                                    if (var10_6 == null) break block38;
                                
                                    {
                                        if (v2) break block39;
                                        return false;
                                    }
                                }
                                
                                v2 = InvCleaner.l.gui.screen() instanceof AbstractContainerScreen;
                            
                            }
                            
                            if (!v2) {
                                return false;
                            }
                        
                            var11_7 = ((HandledScreenAccessor)InvCleaner.l.gui.screen()).getHovered();
                            
                            v7 = var11_7;
                            if (var10_6 == null) break block40;
                            if (v7 == null) return false;
                        
                            v7 = var11_7;
                        }
                        
                        if (var10_6 == null) break block41;
                    
                        {
                            if (v7.container == InvCleaner.l.player.getInventory()) break block42;
                            return false;
                        }
                    }
                    v7 = var11_7;
                }
                var12_8 = v7.getContainerSlot();
                
                v11 = var12_8;
                if (var10_6 == null) return (boolean)v11;
            
                {
                    if (v11 < 0) return (boolean)0;
                    ** if (var12_8 <= 35) goto lbl78
                }
lbl77:
                // 1 sources

                return (boolean)0;
lbl78:
                // 1 sources

                
                
                if (!this.G.h(new Object[]{var12_8})) break block43;
            
                v17 = new Object[2];
                v17[1] = var6_4;
                v17[0] = var12_8;
                this.G.i(v17);
                v18 = new Object[2];
                v18[1] = var8_5;
                v18[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)-1703661392818456005L, (long)var2_2), "Unsaved slot", GuiIcon.DELETE, YellowRedMode.Normal);
                ClientComponent145.a(v18);
                return true;
            
            }
            var13_9 = var11_7.getItem();
            
            v20 = var13_9.isEmpty();
        
            {
                if (!v20) break block44;
                return false;
            }
        }
        v23 = new Object[2];
        v23[1] = var13_9.getItem();
        v23[0] = var12_8;
        this.G.h(v23);
        v24 = new Object[2];
        v24[1] = var8_5;
        v24[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)-1703661392818456005L, (long)var2_2), "Saved " + (String)ZkmStringPool.a("\u00fd", (Object)var13_9.getHoverName(), (long)-1444907213085086011L, (long)var2_2), GuiIcon.ADD, YellowRedMode.Normal);
        ClientComponent145.a(v24);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        Item item;
        Slot slot;
        GuiGraphicsExtractor guiGraphicsExtractor;
        block24: {
            CallSite callSite;
            long l;
            block23: {
                Object object;
                block22: {
                    block21: {
                        guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                        slot = (Slot)objectArray[1];
                        l = (Long)objectArray[2];
                        l = bb ^ l;
                        callSite = ZkmStringPool.a("r", (long)5090967623892796553L, (long)l);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5118580299080101525L, (long)l);
                        if (callSite == null) break block21;
                    
                        {
                            if (object == false) return;
                        }
                        object = this.D.a();
                    }
                    
                    if (callSite == null) break block22;
                
                    {
                        if (object == false) return;
                    }
                    object = this.F.a();
                }
                if (object == false) {
                    return;
                }
                
                if (InvCleaner.l.player == null) return;
            
                {
                    if (slot.container == InvCleaner.l.player.getInventory()) break block23;
                    return;
                }
            }
            item = this.G.a(new Object[]{slot.getContainerSlot()});
            
            if (callSite == null) return;
        
            {
                if (item != null) break block24;
                return;
            }
        }
        guiGraphicsExtractor.pose().pushMatrix();
        guiGraphicsExtractor.pose().translate((float)slot.x + 8.0f, (float)slot.y + 8.0f);
        guiGraphicsExtractor.pose().scale(0.5f, 0.5f);
        guiGraphicsExtractor.fakeItem(this.G.a(new Object[]{item}), 0, 0);
        guiGraphicsExtractor.pose().popMatrix();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        Object object;
        CallSite callSite;
        long l;
        block7: {
            Slot slot = (Slot)objectArray[0];
            List list = (List)objectArray[1];
            l = (Long)objectArray[2];
            long l2 = (l = bb ^ l) ^ 0x17E6323B06C5L;
            callSite = ZkmStringPool.a("r", (long)3122048214783519100L, (long)l);
            
            object = slot.hasItem();
            if (callSite == null) break block7;
        
            {
                if (!object) return false;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l2;
            objectArray2[2] = (boolean)this.A.a();
            objectArray2[1] = list;
            objectArray2[0] = slot;
            object = ZkmStringPool.a("r", (Object)objectArray2, (long)2909261079640876623L, (long)l);
        }
        
        if (callSite == null) return object;
        if (!object) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        int n;
        long l;
        Slot slot;
        block28: {
            boolean bl;
            boolean bl2;
            slot = (Slot)objectArray[0];
            l = (Long)objectArray[1];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-4037047596314032682L, (long)l);
            
            bl2 = this.B.a();
            if (callSite == null) return bl2;
        
            {
                if (!bl2) return false;
                bl = this.C.a(new Object[0]).isEmpty();
            }
            if (bl) {
                return false;
            }
            
            if (InvCleaner.l.player == null) return false;
        
            {
                if (slot.container == InvCleaner.l.player.getInventory()) break block28;
                return false;
            }
        }
        int n2 = slot.getContainerSlot();
        
        n = n2;
    
        {
            if (n < 0) return false;
            if (n2 <= 0) return this.C.a(new Object[0]).contains(slot.getItem().getItem());
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Slot slot, List list) {
        Object object;
        CallSite callSite;
        long l;
        block21: {
            long l2;
            block19: {
                block20: {
                    block17: {
                        long l3;
                        block18: {
                            long l4 = l = bb ^ 0x8B3914EDC05L;
                            l3 = l4 ^ 0x72B27EA71CCDL;
                            l2 = l4 ^ 0x4A64932CF067L;
                            callSite = ZkmStringPool.a("r", (long)-2047523970260033094L, (long)l);
                            
                            object = slot.hasItem();
                            if (callSite == null) break block17;
                        
                            {
                                if (object) break block18;
                                return false;
                            }
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l3;
                        objectArray[0] = slot;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2142709374114221882L, (long)l);
                    }
                    
                    if (callSite == null) break block19;
                
                    {
                        if (!object) break block20;
                        return true;
                    }
                }
                object = this.z.a();
            }
            
            if (callSite == null) break block21;
        
            {
                if (!object) return false;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = list;
            objectArray[0] = slot;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2116242529720542208L, (long)l);
        }
        
        if (callSite == null) return object;
        if (!object) return false;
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
        block13: {
            var2_2 = (Long)var1_1[0];
            var2_2 = InvCleaner.bb ^ var2_2;
            var4_3 = ZkmStringPool.a("r", (long)658932154546146059L, (long)var2_2);
            
            v0 = this.z.a();
            if (var4_3 == null) return v0;
        
            {
                if (v0 != false) return true;
                v0 = this.B.a();
                v5 = var4_3;
                if (var2_2 <= 0L) ** GOTO lbl30
                if (v5 == null) break block13;
            }
            if (v0 == false) return false;
            v0 = this.C.a(new Object[0]).isEmpty();
        }
        
        v5 = var4_3;
lbl30:
        // 2 sources

        if (v5 == null) return v0;
        if (v0 != false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientData36 a(Object[] objectArray) {
        int n;
        int n2;
        CallSite callSite;
        CallSite callSite2;
        long l;
        block63: {
            long l2;
            block64: {
                int n3;
                CallSite callSite3;
                block61: {
                    block62: {
                        int n4;
                        block60: {
                            Map map;
                            Map map2;
                            long l3;
                            long l4;
                            block50: {
                                block51: {
                                    l = (Long)objectArray[0];
                                    long l5 = l = bb ^ l;
                                    l4 = l5 ^ 0x56808B5969B4L;
                                    l2 = l5 ^ 0x273369F82F45L;
                                    l3 = l5 ^ 0x58864B2F7038L;
                                    map2 = this.G.a(new Object[0]);
                                    callSite3 = ZkmStringPool.a("r", (long)-6614163536614463974L, (long)l);
                                    
                                    map = map2;
                                    if (callSite3 == null) break block50;
                                
                                    {
                                        if (!map.isEmpty()) break block51;
                                        return null;
                                    }
                                }
                                map = map2;
                            }
                            Iterator iterator = map.entrySet().iterator();
                            while (iterator.hasNext()) {
                                int n5;
                                Object object;
                                block59: {
                                    Object object2;
                                    block58: {
                                        Object object3;
                                        Item item;
                                        Map map3;
                                        InvCleaner invCleaner;
                                        ItemStack itemStack;
                                        Item item2;
                                        block57: {
                                            int n6;
                                            block56: {
                                                int n7;
                                                block55: {
                                                    block54: {
                                                        block53: {
                                                            int n8;
                                                            Map.Entry entry;
                                                            block52: {
                                                                entry = iterator.next();
                                                                n3 = (Integer)entry.getKey();
                                                                
                                                                n8 = n3;
                                                                if (callSite3 == null) break block52;
                                                                if (n8 < 0) continue;
                                                            
                                                                n8 = n3;
                                                            }
                                                            
                                                            if (n8 > 35) {
                                                                continue;
                                                            }
                                                        
                                                            item2 = (Item)entry.getValue();
                                                            itemStack = InvCleaner.l.player.getInventory().getItem(n3);
                                                            
                                                            n7 = itemStack.isEmpty();
                                                            if (callSite3 == null) break block53;
                                                        
                                                            {
                                                                if (n7 != 0) break block54;
                                                            }
                                                            n7 = itemStack.is((Object)item2);
                                                        }
                                                        
                                                        if (callSite3 == null) break block55;
                                                        if (n7 == 0) break block54;
                                                    
                                                        n7 = 1;
                                                        break block55;
                                                    }
                                                    n7 = 0;
                                                }
                                                n4 = n7;
                                                
                                                n6 = n4;
                                                if (callSite3 == null) break block56;
                                            
                                                {
                                                    if (n6 == 0) break block57;
                                                }
                                                n6 = itemStack.getCount();
                                            }
                                            
                                            if (n6 >= itemStack.getMaxStackSize()) {
                                                continue;
                                            }
                                        
                                        }
                                        
                                        invCleaner = this;
                                        map3 = map2;
                                        item = item2;
                                        object3 = n4 != 0 ? itemStack : null;
                                    
                                        Object[] objectArray2 = new Object[5];
                                        objectArray2[4] = l4;
                                        objectArray2[3] = n3;
                                        objectArray2[2] = object3;
                                        objectArray2[1] = item;
                                        objectArray2[0] = map3;
                                        callSite2 = ZkmStringPool.a("\u00fd", (Object)invCleaner, (Object)objectArray2, (long)-6491127203007468935L, (long)l);
                                        
                                        object2 = callSite2;
                                        if (callSite3 == null) break block58;
                                    
                                        {
                                            if (object2 == -1) continue;
                                        }
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = l3;
                                        objectArray3[0] = (int)callSite2;
                                        object2 = ClientComponent121.a(objectArray3);
                                    }
                                    callSite = object2;
                                    Object[] objectArray4 = new Object[2];
                                    objectArray4[1] = l3;
                                    objectArray4[0] = n3;
                                    n2 = ClientComponent121.a(objectArray4);
                                    
                                    object = callSite;
                                    n5 = -1;
                                    if (callSite3 == null) break block59;
                                    if (object == n5) continue;
                                
                                    
                                    object = n2;
                                    n5 = -1;
                                
                                }
                                if (object == n5) {
                                    continue;
                                }
                                break block60;
                            }
                            return null;
                        }
                        n = n4;
                        
                        if (callSite3 == null) break block61;
                    
                        {
                            if (n == 0) break block62;
                            return new ClientData36((int)callSite, n2, -1, -1);
                        }
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = n3;
                    objectArray5[0] = l2;
                    n = ClientComponent121.a(objectArray5) ? 1 : 0;
                }
                
                if (callSite3 == null) break block63;
            
                {
                    if (n == 0) break block64;
                    return new ClientData36((int)callSite, n2, (int)callSite, n3);
                }
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = (int)callSite2;
            objectArray6[0] = l2;
            n = ClientComponent121.a(objectArray6) ? 1 : 0;
        }
        
        if (n == 0) return new ClientData36((int)callSite, n2, -1, -1);
        return new ClientData36((int)callSite, n2, n2, (int)callSite2);
    
    }

    /*
     * Exception decompiling
     */
    private int b(Object[] var1_1) {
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
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        long l;
        long l2;
        block53: {
            block55: {
                Object object;
                long l3;
                block54: {
                    long l4;
                    long l5;
                    block52: {
                        int n;
                        boolean bl4;
                        long l6;
                        long l7;
                        block50: {
                            long l8 = l2 = bb ^ 0x42FADF0F1BEEL;
                            long l9 = l8 ^ 0x51500AF0EF57L;
                            l5 = l8 ^ 0x7B2C097DB8EAL;
                            l = l8 ^ 0x553E0DA69641L;
                            l3 = l8 ^ 0x67610F09B903L;
                            l7 = l8 ^ 0x412F2A7315FBL;
                            l6 = l8 ^ 0x1225BD20CD49L;
                            l4 = l8 ^ 0x297400F02302L;
                            long l10 = l8 ^ 0x2EA1D7ABCB11L;
                            CallSite callSite = ZkmStringPool.a("r", (long)2629804787403351633L, (long)l2);
                            
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l10;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2858755651650549271L, (long)l2) != AnarchyGhostMode12.Anarchy) return;
                        
                            {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l9;
                                if (ClientComponent80.a(objectArray)) break block50;
                            }
                            return;
                        }
                        
                        bl4 = InvCleaner.l.player.isSpectator();
                    
                        if (bl4) {
                            return;
                        }
                        
                        
                        if (InvCleaner.l.player.containerMenu != InvCleaner.l.player.inventoryMenu) {
                            return;
                        }
                    
                    
                        
                        if (!InvCleaner.l.player.inventoryMenu.getCarried().isEmpty()) {
                            return;
                        }
                    
                        
                        n = this.O--;
                    
                        if (n > 0) {
                            return;
                        }
                        InventoryMenu inventoryMenu = InvCleaner.l.player.inventoryMenu;
                        bl3 = false;
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l7;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2683903748688645926L, (long)l2) == false) break block52;
                    
                        object = ClientComponent121.a(new Object[]{inventoryMenu});
                        Iterator iterator = object.iterator();
                        while (iterator.hasNext()) {
                            Slot slot = (Slot)iterator.next();
                            
                            CallSite callSite;
                            
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)slot, (Object)object, (long)2603004519224005846L, (long)l2);
                        
                            if (callSite == false) {
                                continue;
                            }
                        
                            Object[] objectArray = new Object[2];
                            objectArray[1] = slot.index;
                            objectArray[0] = l6;
                            ClientComponent120.e(new Object[0]).f(objectArray);
                            bl3 = true;
                            break;
                        }
                    }
                    
                    
                    if (bl3) break block53;
                
                
                    {
                        if (!this.D.a().booleanValue()) break block53;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2623434207989986370L, (long)l2);
                    
                    if (object == null) break block53;
                
                    
                    if (ZkmStringPool.a("\u00fd", (Object)object, (long)2867457428124957954L, (long)l2) < 0) break block54;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = (int)ZkmStringPool.a("\u00fd", (Object)object, (long)2867457428124957954L, (long)l2);
                    objectArray2[0] = l4;
                    ClientComponent120.b(new Object[0]).a(new Object[]{(int)ZkmStringPool.a("\u00fd", (Object)object, (long)2838829896073560151L, (long)l2)}).c(objectArray2);
                    break block55;
                
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = (int)ZkmStringPool.a("\u00fd", (Object)object, (long)2615162305013339761L, (long)l2);
                ClientComponent120.a(new Object[0]).a(new Object[]{(int)ZkmStringPool.a("\u00fd", (Object)object, (long)2679151825205943124L, (long)l2)}).a(objectArray);
            }
            bl3 = true;
        }
        
        
        if (!bl3) return;
    
        this.O = this.H.a(new Object[0]);
        bl2 = AntiCheat.x.M.a();
    
        
        
        if (!bl2) return;
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        bl = ClientComponent119.a(objectArray);
    
        
        if (bl) return;
        InvCleaner.l.player.connection.send((Packet)new ServerboundContainerClosePacket(0));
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
    public void a(ModuleState3 var1_1) {
        block174: {
            block175: {
                block173: {
                    block172: {
                        block176: {
                            block171: {
                                block170: {
                                    block169: {
                                        block166: {
                                            block168: {
                                                block167: {
                                                    block165: {
                                                        block164: {
                                                            v0 = var2_2 = InvCleaner.bb ^ 61784511737004L;
                                                            var4_3 = v0 ^ 72093054600406L;
                                                            var6_4 = v0 ^ 47946970175509L;
                                                            var8_5 = v0 ^ 2093891801000L;
                                                            var10_6 = v0 ^ 91486014901911L;
                                                            var12_7 = v0 ^ 65853234340537L;
                                                            var14_8 = v0 ^ 114375334658664L;
                                                            var16_9 = v0 ^ 92815778069587L;
                                                            var18_10 = v0 ^ 67195157639070L;
                                                            var20_11 = ZkmStringPool.a("r", (long)-3225550062337879789L, (long)var2_2);
                                                            
                                                            if (var1_1.a(new Object[0])) {
                                                                return;
                                                            }
                                                        
                                                            v2 = new Object[1];
                                                            v2[0] = var6_4;
                                                            
                                                            
                                                            if (ClientComponent80.a(v2) == false) return;
                                                        
                                                            v4 = InvCleaner.l.gui.screen() instanceof LevelLoadingScreen;
                                                        
                                                            if (v4) {
                                                                return;
                                                            }
                                                            
                                                            v6 = new Object[1];
                                                            v6[0] = var16_9;
                                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-3391723072744226475L, (long)var2_2) != AnarchyGhostMode12.Ghost) {
                                                                return;
                                                            }
                                                        
                                                            
                                                            v8 = InvCleaner.l;
                                                        
                                                            {
                                                                if (v8.gui.screen() instanceof InventoryScreen) break block164;
                                                                v15 = this;
                                                            }
                                                            v16 = new Object[1];
                                                            v16[0] = var4_3;
                                                            if (ZkmStringPool.a("\u00fd", (Object)v15, (Object)v16, (long)-3214207445416344685L, (long)var2_2) == false || InvCleaner.l.gui.screen() != null) {
                                                                this.P.a(new Object[0]);
                                                                this.Q = null;
                                                                this.R = this.L.d(new Object[0]) * 1000.0;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3358048882525654732L, (long)var2_2);
                                                                return;
                                                            }
                                                        }
                                                        var21_12 = InvCleaner.l.player.inventoryMenu;
                                                        
                                                        v17 = var21_12;
                                                    
                                                        {
                                                            if (v17 == null) return;
                                                        }
                                                        
                                                        if (InvCleaner.l.player.containerMenu != var21_12) {
                                                            return;
                                                        }
                                                    
                                                        
                                                        v21 = this;
                                                    
                                                        {
                                                            if (v21.Q != null) break block165;
                                                        }
                                                        this.Q = new Vec2((float)InvCleaner.l.getWindow().getGuiScaledWidth() / 2.0f, (float)InvCleaner.l.getWindow().getGuiScaledHeight() / 2.0f);
                                                    }
                                                    
                                                    v24 = InvCleaner.l.gui.screen();
                                                
                                                    {
                                                        var22_13 = v24 instanceof AbstractContainerScreen != false ? (HandledScreenAccessor)InvCleaner.l.gui.screen() : null;
                                                    }
                                                    
                                                    v27 = this.S;
                                                
                                                    {
                                                        if (!v27) break block166;
                                                        ** if (InvCleaner.l.gui.screen() instanceof InventoryScreen) goto lbl128
                                                    }
lbl-1000:
                                                    // 1 sources

                                                    {
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3358048882525654732L, (long)var2_2);
                                                        return;
                                                    }
lbl128:
                                                    // 1 sources

                                                    
                                                    
                                                    if (!var21_12.getCarried().isEmpty()) break block167;
                                                
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3358048882525654732L, (long)var2_2);
                                                    return;
                                                
                                                }
                                                v34 = new Object[2];
                                                v34[1] = this.R;
                                                v34[0] = var14_8;
                                                
                                                if (!this.P.a(v34)) {
                                                    return;
                                                }
                                            
                                                
                                                if (this.U != -1) {
                                                }
                                                ** GOTO lbl-1000
                                            
                                                var23_14 /* !! */  = this.U;
                                                
                                                this.U = -1;
                                            
lbl-1000:
                                                // 1 sources

                                                {
                                                    if (this.T == -1) ** GOTO lbl170
                                                }
                                                var23_14 /* !! */  = this.T;
                                                
                                                this.T = -1;
                                                break block168;
lbl170:
                                                // 1 sources

                                                v39 = new Object[2];
                                                v39[1] = var21_12;
                                                v39[0] = var18_10;
                                                v40 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)-3335971804725990184L, (long)var2_2);
                                            
                                                var23_14 /* !! */  = (int)v40;
                                                
                                                
                                                if (var23_14 /* !! */  != -1) break block168;
                                            
                                                this.S = false;
                                                return;
                                            
                                            }
                                            v44 = new Object[6];
                                            v44[5] = 0;
                                            v44[4] = ContainerInput.PICKUP;
                                            v44[3] = var23_14 /* !! */ ;
                                            v44[2] = var10_6;
                                            v44[1] = var21_12;
                                            v44[0] = var22_13;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)-3395353933258559581L, (long)var2_2);
                                            this.W.a(new Object[0]);
                                            var1_1.b(new Object[]{true});
                                            return;
                                        }
                                        v45 = new Object[1];
                                        v45[0] = var12_7;
                                        
                                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v45, (long)-3279360539725268892L, (long)var2_2) == false) break block169;
                                        v46 = new Object[4];
                                        v46[3] = (BiPredicate<Slot, List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Z, d(net.minecraft.world.inventory.Slot java.util.List ), (Lnet/minecraft/world/inventory/Slot;Ljava/util/List;)Z)((InvCleaner)this);
                                        v46[2] = this.Q;
                                        v46[1] = var22_13;
                                        v46[0] = var21_12;
                                        v47 = ClientComponent121.a(v46);
                                        break block170;
                                    
                                    }
                                    v47 = null;
                                }
                                var23_15 = v47;
                                
                                if (var23_15 != null) break block171;
                            
                                {
                                    if (!this.D.a().booleanValue()) break block171;
                                }
                                v52 = new Object[1];
                                v52[0] = var8_5;
                                v53 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)-3230711196276948224L, (long)var2_2);
                                break block176;
                            }
                            v53 = null;
                        }
                        var24_16 = v53;
                        
                        if (var23_15 != null) break block172;
                    
                        {
                            if (var24_16 != null) break block172;
                            v58 = InvCleaner.l.gui.screen() instanceof InventoryScreen;
                        }
                        if (!v58) ** GOTO lbl326
                        v59 = new Object[1];
                        v59[0] = var4_3;
                        
                        
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v59, (long)-3214207445416344685L, (long)var2_2) == false) return;
                    
                        v61 = this.X;
                    
                        
                        
                        if (v61 == false) return;
                    
                        v64 = var21_12.getCarried().isEmpty();
                    
                        
                        
                        if (v64 == false) return;
                    
                        v67 = new Object[2];
                        v67[1] = this.M.d(new Object[0]) * 1000.0;
                        v67[0] = var14_8;
                        v68 = this.W.a(v67);
                    
                        
                        
                        if (v68 == false) return;
                    
                    
                        {
                            InvCleaner.l.player.closeContainer();
                            this.M.e(new Object[0]);
                            this.W.a(new Object[0]);
                            this.X = false;
                        }
                        
                        if (this.J.a() == false) return;
                        InvCleaner.l.options.keyUp.setDown(this.Y);
                        InvCleaner.l.options.keyDown.setDown(this.Z);
                        InvCleaner.l.options.keyLeft.setDown(this.aa);
                        InvCleaner.l.options.keyRight.setDown(this.ab);
                        InvCleaner.l.options.keySprint.setDown(this.ac);
                        InvCleaner.l.options.keyShift.setDown(this.ad);
                    
                        
                        return;
lbl326:
                        // 1 sources

                        this.V.a(new Object[0]);
                        return;
                    
                    }
                    
                    v75 = InvCleaner.l.gui.screen() instanceof InventoryScreen;
                
                    {
                        if (v75) break block173;
                        this.P.a(new Object[0]);
                        this.Q = null;
                        this.R = this.L.d(new Object[0]) * 1000.0;
                        v83 = new Object[1];
                        v83[0] = var4_3;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v83, (long)-3214207445416344685L, (long)var2_2) == false) return;
                    }
                    if (InvCleaner.l.gui.screen() != null) return;
                    v84 = new Object[2];
                    v84[1] = this.K.d(new Object[0]) * 1000.0;
                    v84[0] = var14_8;
                    if (this.V.a(v84) == false) return;
                    this.X = true;
                    this.K.e(new Object[0]);
                    
                    if (this.J.a().booleanValue()) {
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3221615027160238195L, (long)var2_2);
                    }
                
                    
                    if (this.I.a() == AwaitSilentMode4.Silent) {
                        ClientComponent81.q = true;
                    }
                
                    ((KeyBindingAccessor)InvCleaner.l.options.keyInventory).setClickCount(1);
                    return;
                }
                
                if (!var21_12.getCarried().isEmpty()) {
                    return;
                }
            
                v88 = new Object[2];
                v88[1] = this.R;
                v88[0] = var14_8;
                if (!this.P.a(v88)) {
                    return;
                }
                
                if (var23_15 != null) {
                    v89 = new Object[6];
                    v89[5] = 1;
                    v89[4] = ContainerInput.THROW;
                    v89[3] = var23_15.index;
                    v89[2] = var10_6;
                    v89[1] = var21_12;
                    v89[0] = var22_13;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v89, (long)-3395353933258559581L, (long)var2_2);
                    break block174;
                }
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)var24_16, (long)-3420136895724549568L, (long)var2_2) < 0) break block175;
                }
                v94 = new Object[6];
                v94[5] = (int)ZkmStringPool.a("\u00fd", (Object)var24_16, (long)-3420136895724549568L, (long)var2_2);
                v94[4] = ContainerInput.SWAP;
                v94[3] = (int)ZkmStringPool.a("\u00fd", (Object)var24_16, (long)-3447516010009479403L, (long)var2_2);
                v94[2] = var10_6;
                v94[1] = var21_12;
                v94[0] = var22_13;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v94, (long)-3395353933258559581L, (long)var2_2);
                break block174;
            }
            this.S = true;
            this.T = (int)ZkmStringPool.a("\u00fd", (Object)var24_16, (long)-3284187732369363946L, (long)var2_2);
            this.U = (int)ZkmStringPool.a("\u00fd", (Object)var24_16, (long)-3240174415922650829L, (long)var2_2);
            v95 = new Object[6];
            v95[5] = 0;
            v95[4] = ContainerInput.PICKUP;
            v95[3] = (int)ZkmStringPool.a("\u00fd", (Object)var24_16, (long)-3284187732369363946L, (long)var2_2);
            v95[2] = var10_6;
            v95[1] = var21_12;
            v95[0] = var22_13;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v95, (long)-3395353933258559581L, (long)var2_2);
        }
        this.W.a(new Object[0]);
        var1_1.b(new Object[]{true});
    }

    private void d(Object[] objectArray) {
        float f;
        Vec2 vec2;
        Vec2 vec22;
        Vec2 vec23;
        HandledScreenAccessor handledScreenAccessor = (HandledScreenAccessor)objectArray[0];
        AbstractContainerMenu abstractContainerMenu = (AbstractContainerMenu)objectArray[1];
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[3];
        ContainerInput containerInput = (ContainerInput)objectArray[4];
        int n2 = (Integer)objectArray[5];
        long l2 = (l = bb ^ l) ^ 0x2FBCC7BD1420L;
        Slot slot = abstractContainerMenu.getSlot(n);
        
        Vec2 vec24;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = slot;
        objectArray2[1] = l2;
        objectArray2[0] = handledScreenAccessor;
        vec23 = ClientComponent121.a(objectArray2);
        vec22 = vec24;
        vec2 = vec24;
        f = this.N.a(new Object[0]) == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-this.N.a(new Object[0]).doubleValue() * 30.0, this.N.a(new Object[0]) * 30.0);
    
        vec22(f, this.N.a(new Object[0]) == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-this.N.a(new Object[0]).doubleValue() * 30.0, this.N.a(new Object[0]) * 30.0));
        Vec2 vec25 = vec23.add(vec2);
        float f2 = this.Q.distanceToSqr(vec25);
        this.Q = vec25;
        float f3 = (float)Math.sqrt(f2) / new Vec2(176.0f, 166.0f).length();
        this.R = this.L.e(new Object[0]) * (double)(1.0f + f3) * 1000.0;
        InvCleaner.l.gameMode.handleContainerInput(abstractContainerMenu.containerId, n, n2, containerInput, (Player)InvCleaner.l.player);
        this.P.a(new Object[0]);
    }

    static {
        bb = 87857137006753L;
        fb = new HashMap(13);
        x = new InvCleaner();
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

