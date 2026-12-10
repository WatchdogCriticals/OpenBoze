/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.recipebook.RecipeCollection
 *  net.minecraft.client.multiplayer.MultiPlayerGameMode
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.player.StackedItemContents
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.inventory.CraftingMenu
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.item.crafting.display.RecipeDisplayEntry
 *  net.minecraft.world.item.crafting.display.SlotDisplayContext
 *  net.minecraft.world.level.Level
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ClickRecipeMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SingleListMode;
import dev.boze.client.enums.StoreDropMode;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent121;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent84;
import dev.boze.client.settings.ItemListOption2;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBaseSubclass6;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.data.ClientData32;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.StackedItemContents;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;
import net.minecraft.world.level.Level;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoCraft
extends Module {
    public static final AutoCraft x;
    private final ModeOption y;
    private final ModeOption z;
    public final ItemListOption2 A;
    public final ValueSetting2 B;
    public final OptionBaseSubclass6 C;
    private final ToggleOption D;
    private final ModeOption E;
    private final ValueSetting2 F;
    private final ValueSetting2 G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private Queue K;
    private int L;
    private int M;
    private int N;
    private boolean O;
    private boolean P;
    private static final long Q;
    private static final Map T;

    private AutoCraft() {
        long l = Q ^ 0x26CB82CC3102L;
        long l2 = l ^ 0x4460214850C5L;
        super("AutoCraft", "Automatically crafts items\n - Set item: .autocraft item <item> [count]\n - Add to list: .autocraft add <item> [count]\n - Remove from list: .autocraft remove <item>\n - List entries: .autocraft list\n - Clear: .autocraft clear\n", HudGraphMode.Misc, l2);
        this.y = new ModeOption("Mode", SingleListMode.Single, "What AutoCraft crafts\n - Single: Craft one item set via .autocraft item <item> [count]\n - List: Craft a list of items set via .autocraft add <item> [count]\n");
        this.z = new ModeOption("Method", ClickRecipeMode.Click, "How items are crafted\n - Click: Places ingredients into the grid by hand (works with any recipe)\n - Recipe: Uses the recipe book (fewer packets, but only works with unlocked recipes)\n");
        this.A = new ItemListOption2("Item", "Item to craft (Single mode)");
        this.B = new ValueSetting2("Count", 0, 0, 6400, 1, "Stop once your inventory holds this many of the item\n0 = craft as much as possible\nSet via .autocraft item <item> <count>\n", () -> {
            boolean bl;
            long l = Q ^ 0x6FCB47B4AEA9L;
            
            bl = this.y.a() == SingleListMode.Single;
        
            return bl;
        });
        this.C = new OptionBaseSubclass6("CraftList", "Items to craft in List mode, each with a per-entry target count\nManaged via .autocraft add/remove/list/clear\n");
        this.D = new ToggleOption("FD3", false, "Only craft fireworks with flight duration 3", () -> {
            AutoCraft autoCraft;
            long l;
            long l2;
            block7: {
                l2 = Q ^ 0x20BC3ED50C7BL;
                l = l2 ^ 0xC9F26408A05L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6106378306241107602L, (long)l2);
                
                autoCraft = this;
                if (callSite == null) break block7;
            
                {
                    if (autoCraft.y.a() != SingleListMode.Single) return false;
                }
                autoCraft = this;
            }
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            if (autoCraft.A.b(objectArray) != Items.FIREWORK_ROCKET) return false;
            return true;
        
        });
        this.E = new ModeOption("Output", StoreDropMode.Store, "Where crafted items go\n - Store: Store crafted items in inventory\n - Drop: Drop crafted items on the ground\n");
        this.F = new ValueSetting2("ClickDelay", 1, 0, 10, 1, "Tick delay between clicks");
        this.G = new ValueSetting2("CraftDelay", 1, 0, 10, 1, "Tick delay between crafting items");
        this.H = new ToggleOption("ShiftCraft", false, "Craft items with shift click\nWill craft as many items as possible with the items in the inventory\n");
        this.I = new ToggleOption("Strict", false, "Strict mode\nIf your inventory is getting de-synced, try enabling this\n");
        this.J = new ToggleOption("AutoClose", false, "Automatically close the crafting table after crafting");
        this.K = new LinkedList();
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = false;
        this.P = false;
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.y.a("<UNRESOLVED_ZKM_STRING:dev/boze/client/mi.a>");
    }

    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.y.a("<UNRESOLVED_ZKM_STRING:dev/boze/client/mi.b>");
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x759809E599AFL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ClientComponent84.a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        boolean bl;
        CallSite callSite;
        long l;
        block99: {
            AutoCraft autoCraft;
            Enum enum_;
            long l2;
            block96: {
                long l3;
                block95: {
                    CallSite callSite2;
                    boolean bl2;
                    long l4;
                    long l5;
                    block94: {
                        block92: {
                            block93: {
                                block91: {
                                    boolean bl3;
                                    long l6 = l = Q ^ 0x584428340998L;
                                    l2 = l6 ^ 0x6AEA28CDC0B7L;
                                    l5 = l6 ^ 0x2623CCFB81E5L;
                                    l4 = l6 ^ 0x36BEC6DB0D25L;
                                    l3 = l6 ^ 0x152605594B98L;
                                    CallSite callSite3 = ZkmStringPool.a("r", (long)-5862928393150272371L, (long)l);
                                    
                                    if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                                        return;
                                    }
                                
                                    
                                    bl3 = AutoCraft.l.player.containerMenu instanceof CraftingMenu;
                                
                                    {
                                        if (bl3) break block91;
                                    }
                                    this.O = false;
                                    this.P = false;
                                    this.N = 0;
                                    return;
                                }
                                
                                
                                if (this.K.isEmpty()) break block92;
                            
                            
                                {
                                    if (this.L <= 0) break block93;
                                }
                                --this.L;
                                return;
                            }
                            ((Runnable)this.K.poll()).run();
                            this.L = this.F.a(new Object[0]);
                            return;
                        }
                        
                        
                        if (this.M <= 0) break block94;
                    
                        --this.M;
                        return;
                    
                    }
                    
                    bl2 = this.I.a();
                
                    
                    if (bl2) {
                        AutoCraft.l.player.getInventory().tick();
                    }
                
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6011426952250809309L, (long)l);
                    
                    callSite2 = callSite;
                
                    {
                        if (callSite2 != null) break block95;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5768402836120623860L, (long)l) == false) return;
                    }
                    
                    if (this.J.a() == false) return;
                    AutoCraft.l.player.closeContainer();
                    return;
                
                }
                
                if (callSite != Items.FIREWORK_ROCKET) break block96;
            
                if (this.D.a().booleanValue() && this.y.a() == SingleListMode.Single) {
                    int n;
                    int n2;
                    block98: {
                        boolean bl4;
                        block97: {
                            int n3;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l3;
                            objectArray[0] = itemStack -> {
                                boolean bl;
                                long l = Q ^ 0x6FF8D1CD1CAEL;
                                
                                bl = itemStack.getItem() == Items.GUNPOWDER;
                            
                                return bl;
                            };
                            n2 = ClientComponent118.d(objectArray);
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l3;
                            objectArray3[0] = itemStack -> {
                                boolean bl;
                                long l = Q ^ 0x6C85276103C0L;
                                
                                bl = itemStack.getItem() == Items.PAPER;
                            
                                return bl;
                            };
                            n = ClientComponent118.d(objectArray3);
                            
                            n3 = n2;
                        
                            {
                                if (n3 == -1) break block97;
                                if (n != -1) break block98;
                            }
                        }
                        
                        
                        if (!this.O) return;
                    
                        bl4 = this.J.a();
                    
                        
                        if (!bl4) return;
                        AutoCraft.l.player.closeContainer();
                        return;
                    
                    }
                    int n4 = n2;
                    this.K.add(() -> {
                        block10: {
                            boolean bl;
                            long l;
                            block9: {
                                long l2 = Q ^ 0x5CFA4D58F776L;
                                l = l2 ^ 0x28C6213A8441L;
                                CallSite callSite = ZkmStringPool.a("r", (long)5786198696820806243L, (long)l2);
                                boolean bl2 = AutoCraft.l.player.containerMenu.getCarried().isEmpty();
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l;
                                objectArray[0] = n4;
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, ClientComponent121.a(objectArray), 0, ContainerInput.PICKUP, (Player)AutoCraft.l.player);
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, -999, AbstractContainerMenu.getQuickcraftMask((int)0, (int)0), ContainerInput.QUICK_CRAFT, (Player)AutoCraft.l.player);
                                CallSite callSite2 = callSite;
                                
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, 1, AbstractContainerMenu.getQuickcraftMask((int)1, (int)0), ContainerInput.QUICK_CRAFT, (Player)AutoCraft.l.player);
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, 2, AbstractContainerMenu.getQuickcraftMask((int)1, (int)0), ContainerInput.QUICK_CRAFT, (Player)AutoCraft.l.player);
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, 3, AbstractContainerMenu.getQuickcraftMask((int)1, (int)0), ContainerInput.QUICK_CRAFT, (Player)AutoCraft.l.player);
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, -999, AbstractContainerMenu.getQuickcraftMask((int)2, (int)0), ContainerInput.QUICK_CRAFT, (Player)AutoCraft.l.player);
                                bl = bl2;
                                if (callSite2 == null) break block9;
                            
                                {
                                    if (!bl) break block10;
                                    bl = AutoCraft.l.player.containerMenu.getCarried().isEmpty();
                                }
                            }
                            if (!bl) {
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l;
                                objectArray[0] = n4;
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, ClientComponent121.a(objectArray), 0, ContainerInput.PICKUP, (Player)AutoCraft.l.player);
                            }
                        }
                    });
                    int n5 = n;
                    this.K.add(() -> {
                        block10: {
                            boolean bl;
                            long l;
                            block9: {
                                long l2 = Q ^ 0x74E24C7CBA3EL;
                                l = l2 ^ 0xDE201EC909L;
                                boolean bl2 = AutoCraft.l.player.containerMenu.getCarried().isEmpty();
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l;
                                objectArray[0] = n5;
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, ClientComponent121.a(objectArray), 0, ContainerInput.PICKUP, (Player)AutoCraft.l.player);
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, -999, AbstractContainerMenu.getQuickcraftMask((int)0, (int)0), ContainerInput.QUICK_CRAFT, (Player)AutoCraft.l.player);
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, 6, AbstractContainerMenu.getQuickcraftMask((int)1, (int)0), ContainerInput.QUICK_CRAFT, (Player)AutoCraft.l.player);
                                CallSite callSite = ZkmStringPool.a("r", (long)2090968848629063467L, (long)l2);
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, -999, AbstractContainerMenu.getQuickcraftMask((int)2, (int)0), ContainerInput.QUICK_CRAFT, (Player)AutoCraft.l.player);
                                CallSite callSite2 = callSite;
                                
                                bl = bl2;
                                if (callSite2 == null) break block9;
                            
                                {
                                    if (!bl) break block10;
                                    bl = AutoCraft.l.player.containerMenu.getCarried().isEmpty();
                                }
                            }
                            if (!bl) {
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l;
                                objectArray[0] = n5;
                                AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, ClientComponent121.a(objectArray), 0, ContainerInput.PICKUP, (Player)AutoCraft.l.player);
                            }
                        }
                    });
                    this.K.add(() -> AutoCraft.l.gameMode.handleContainerInput(AutoCraft.l.player.containerMenu.containerId, 0, 0, ContainerInput.QUICK_MOVE, (Player)AutoCraft.l.player));
                    this.O = true;
                    this.M = this.G.a(new Object[0]);
                    return;
                }
            }
            
            enum_ = this.z.a();
        
            
            if (enum_ != ClickRecipeMode.Click) break block99;
            autoCraft = this;
        
            Object[] objectArray = new Object[2];
            objectArray[1] = callSite;
            objectArray[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)autoCraft, (Object)objectArray, (long)-6032548581634014537L, (long)l);
            return;
        }
        CraftingMenu craftingMenu = (CraftingMenu)AutoCraft.l.player.containerMenu;
        StackedItemContents stackedItemContents = new StackedItemContents();
        AutoCraft.l.player.getInventory().fillStackedContents(stackedItemContents);
        List list = AutoCraft.l.player.getRecipeBook().getCollections();
        for (RecipeCollection recipeCollection : list) {
            for (RecipeDisplayEntry recipeDisplayEntry : recipeCollection.getRecipes()) {
                boolean bl5;
                
                bl5 = recipeDisplayEntry.canCraft(stackedItemContents);
            
                if (!bl5) continue;
                for (ItemStack itemStack2 : recipeDisplayEntry.display().result().resolveForStacks(SlotDisplayContext.fromLevel((Level)AutoCraft.l.level))) {
                    ContainerInput containerInput;
                    int n;
                    int n6;
                    int n7;
                    MultiPlayerGameMode multiPlayerGameMode;
                    boolean bl6;
                    
                    bl6 = itemStack2.getItem().equals(callSite);
                
                    
                    if (!bl6) continue;
                    AutoCraft.l.gameMode.handlePlaceRecipe(craftingMenu.containerId, recipeDisplayEntry.id(), this.H.a().booleanValue());
                
                    
                    multiPlayerGameMode = AutoCraft.l.gameMode;
                    n7 = craftingMenu.containerId;
                    n6 = 0;
                    n = 1;
                    containerInput = this.E.a() == StoreDropMode.Drop ? ContainerInput.THROW : ContainerInput.QUICK_MOVE;
                
                    multiPlayerGameMode.handleContainerInput(n7, n6, n, containerInput, (Player)AutoCraft.l.player);
                    this.O = true;
                    this.M = this.G.a(new Object[0]);
                    return;
                }
            }
        }
        
        bl = this.O;
    
        {
            if (!bl) return;
        }
        
        if (this.J.a() == false) return;
        AutoCraft.l.player.closeContainer();
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Item a(Object[] objectArray) {
        AutoCraft autoCraft;
        long l;
        long l2;
        long l3;
        block18: {
            block19: {
                Object object;
                Item item;
                block20: {
                    l3 = (Long)objectArray[0];
                    long l4 = l3 = Q ^ l3;
                    l2 = l4 ^ 0x5712979207F7L;
                    l = l4 ^ 0x62C98705E1DFL;
                    long l5 = l4 ^ 0x57B5074522C8L;
                    CallSite callSite = ZkmStringPool.a("r", (long)255740231433404835L, (long)l3);
                    
                    autoCraft = this;
                    if (callSite == null) break block18;
                    if (autoCraft.y.a() != SingleListMode.Single) break block19;
                
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    item = this.A.b(objectArray2);
                    
                    if (l3 > 0L && item == null) {
                        return null;
                    }
                
                    
                    object = this.B.a(new Object[0]);
                    if (l3 < 0L) break block20;
                
                    {
                        if (object <= 0) return item;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l2;
                    objectArray3[0] = item;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)173528303001371913L, (long)l3);
                }
                
                if (object < this.B.a(new Object[0])) return item;
                return null;
            
            }
            autoCraft = this;
        }
        Iterator iterator = autoCraft.C.a(new Object[0]).iterator();
        while (iterator.hasNext()) {
            ClientData32 clientData32 = (ClientData32)iterator.next();
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l;
            objectArray4[0] = clientData32.bB();
            Item item = ItemListOption2.a(objectArray4);
            
            if (l3 >= 0L && item == null) {
                continue;
            }
        
            
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l2;
            objectArray5[0] = item;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)173528303001371913L, (long)l3) < clientData32.bC()) return item;
        
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        AutoCraft autoCraft;
        CallSite callSite;
        long l;
        block10: {
            block11: {
                l = (Long)objectArray[0];
                long l2 = (l = Q ^ l) ^ 0x47280D65AE08L;
                callSite = ZkmStringPool.a("r", (long)-8120971993181991581L, (long)l);
                
                autoCraft = this;
                if (callSite == null) break block10;
            
                {
                    if (autoCraft.y.a() != SingleListMode.Single) break block11;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    if (this.A.b(objectArray2) == null) return false;
                }
                return true;
            }
            autoCraft = this;
        }
        
        boolean bl = autoCraft.C.a(new Object[0]).isEmpty();
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    
    }

    private int a(Object[] objectArray) {
        Item item = (Item)objectArray[0];
        long l = (Long)objectArray[1];
        l = Q ^ l;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-6597544631797225889L, (long)l);
        int n2 = 0;
        while (n2 < AutoCraft.l.player.getInventory().getContainerSize()) {
            CallSite callSite2;
            block3: {
                block4: {
                    block5: {
                        ItemStack itemStack = AutoCraft.l.player.getInventory().getItem(n2);
                        
                        callSite2 = callSite;
                        if (l < 0L) break block3;
                        if (callSite2 == null) break block4;
                        if (itemStack.getItem() != item) break block5;
                    
                        n += itemStack.getCount();
                    }
                    ++n2;
                }
                callSite2 = callSite;
            }
            if (callSite2 != null) continue;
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
    private void c(Object[] var1_1) {
        block54: {
            block53: {
                block47: {
                    block48: {
                        block50: {
                            block49: {
                                block44: {
                                    block45: {
                                        block46: {
                                            var2_2 = (Long)var1_1[0];
                                            var4_3 = (Item)var1_1[1];
                                            v0 = var2_2 = AutoCraft.Q ^ var2_2;
                                            var5_4 = v0 ^ 107866645843847L;
                                            var7_5 = v0 ^ 106784272799471L;
                                            var10_6 = AutoCraft.l.player.containerMenu;
                                            var9_7 = ZkmStringPool.a("r", (long)-3594208719672734671L, (long)var2_2);
                                            var11_8 = var10_6.containerId;
                                            var12_9 = var10_6.getSlot(0).getItem();
                                            
                                            v1 /* !! */  = var12_9.isEmpty();
                                            if (var9_7 == null) break block44;
                                        
                                            {
                                                if (v1 /* !! */ ) break block45;
                                                if (var2_2 < 0L) return;
                                                if (var12_9.getItem() == var4_3) break block46;
                                                return;
                                            }
                                        }
                                        this.N = 0;
                                        var16_10 = var11_8;
                                        var15_11 = this;
                                        this.K.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$clickModeTick$0(int ), ()V)((AutoCraft)var15_11, (int)var16_10));
                                        this.O = true;
                                        this.M = this.G.a(new Object[0]);
                                        return;
                                    }
                                    v5 = new Object[2];
                                    v5[1] = var10_6;
                                    v5[0] = var5_4;
                                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-3686506354594123923L, (long)var2_2);
                                }
                                
                                v6 = var9_7;
                                if (var2_2 > 0L) {
                                    if (v6 == null) break block47;
                                }
                                ** GOTO lbl114
                            
                                {
                                    if (!v1 /* !! */ ) break block48;
                                    v10 = this.P;
                                    v11 = var9_7;
                                    if (var2_2 < 0L) ** GOTO lbl69
                                    if (v11 == null) break block49;
                                }
                                if (v10 == 0) {
                                    return;
                                }
                                v10 = this.N = this.N + 1;
                            }
                            
                            v11 = var9_7;
lbl69:
                            // 2 sources

                            if (v11 == null) break block50;
                        
                            {
                                if (v10 <= 0) return;
                            }
                            this.N = 0;
                            this.P = false;
                            v10 = 1;
                        }
                        var13_12 = v10;
                        do {
                            block55: {
                                block51: {
                                    block52: {
                                        if (var13_12 > 0) return;
                                        
                                        v14 = var10_6.getSlot(var13_12).getItem().isEmpty();
                                        if (var9_7 == null) break block51;
                                        if (v14 == 0) break block52;
                                    
                                        if (var2_2 >= 0L) break block55;
                                    }
                                    v14 = var13_12;
                                }
                                var18_15 = var14_13 = v14;
                                var17_14 = var11_8;
                                this.K.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$clickModeTick$1(int int ), ()V)((int)var17_14, (int)var18_15));
                            }
                            ++var13_12;
                        } while (var9_7 != null);
                        return;
                    }
                    this.N = 0;
                    this.P = false;
                    v16 = new Object[2];
                    v16[1] = var7_5;
                    v16[0] = var4_3;
                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-3592432734913037629L, (long)var2_2);
                }
                
                v6 = var9_7;
lbl114:
                // 2 sources

                if (var2_2 > 0L) {
                    if (v6 == null) break block53;
                }
                ** GOTO lbl130
            
                {
                    if (v1 /* !! */  != false) return;
                }
                this.M = this.G.a(new Object[0]);
                v1 /* !! */  = this.O;
            }
            
            if (var2_2 < 0L) break block54;
            v6 = var9_7;
lbl130:
            // 2 sources

            if (v6 == null) break block54;
        
            {
                if (v1 /* !! */  == false) return;
            }
            v1 /* !! */  = this.J.a();
        }
        
        if (v1 /* !! */  == false) return;
        AutoCraft.l.player.closeContainer();
        return;
    
    }

    /*
     * Exception decompiling
     */
    private boolean b(Object[] var1_1) {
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
     * Exception decompiling
     */
    private boolean c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [16[CATCHBLOCK], 17[CATCHBLOCK]], but top level block is 6[TRYBLOCK]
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

    private void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int[] nArray = (int[])objectArray[2];
        long l2 = (l = Q ^ l) ^ 0x66454C6C54F8L;
        LinkedHashMap<Integer, List> linkedHashMap = new LinkedHashMap<Integer, List>();
        CallSite callSite = ZkmStringPool.a("r", (long)-9154134082160704806L, (long)l);
        for (int i = 0; i < 9; ++i) {
            int n3;
            
            n3 = nArray[i];
            if (callSite == null) continue;
        
            if (n3 == -1) {
                continue;
            }
            n3 = linkedHashMap.computeIfAbsent(nArray[i], n -> new ArrayList()).add(1 + i) ? 1 : 0;
            if (callSite != null) continue;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            block12: {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = (int)((Integer)entry.getKey());
                int n4 = ClientComponent121.a(objectArray2);
                List list = (List)entry.getValue();
                int n5 = n4;
                int n6 = n2;
                this.K.add(() -> AutoCraft.l.gameMode.handleContainerInput(n6, n5, 0, ContainerInput.PICKUP, (Player)AutoCraft.l.player));
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    int n7 = (Integer)iterator.next();
                    
                    int n8 = n7;
                    int n9 = n2;
                    this.K.add(() -> AutoCraft.l.gameMode.handleContainerInput(n9, n8, 1, ContainerInput.PICKUP, (Player)AutoCraft.l.player));
                    if (callSite != null) {
                        continue;
                    }
                    break block12;
                
                }
                int n10 = n4;
                int n11 = n2;
                this.K.add(() -> {
                    block6: {
                        Minecraft minecraft;
                        block5: {
                            long l = Q ^ 0x686BCB3DBBEL;
                            CallSite callSite = ZkmStringPool.a("r", (long)8972559630840250027L, (long)l);
                            
                            minecraft = AutoCraft.l;
                            if (callSite == null) break block5;
                        
                            {
                                if (minecraft.player.containerMenu.getCarried().isEmpty()) break block6;
                            }
                            minecraft = AutoCraft.l;
                        }
                        minecraft.gameMode.handleContainerInput(n11, n10, 0, ContainerInput.PICKUP, (Player)AutoCraft.l.player);
                    }
                });
            }
            if (callSite != null) continue;
        }
    }

    /*
     * Exception decompiling
     */
    private Ingredient[] a(Object[] var1_1) {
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

    private static /* synthetic */ void lambda$clickModeTick$1(int n, int n2) {
        AutoCraft.l.gameMode.handleContainerInput(n, n2, 0, ContainerInput.QUICK_MOVE, (Player)AutoCraft.l.player);
    }

    private /* synthetic */ void lambda$clickModeTick$0(int n) {
        ContainerInput containerInput;
        int n2;
        int n3;
        int n4;
        MultiPlayerGameMode multiPlayerGameMode;
        long l = Q ^ 0x4A6998F364F8L;
        
        multiPlayerGameMode = AutoCraft.l.gameMode;
        n4 = n;
        n3 = 0;
        n2 = 1;
        containerInput = this.E.a() == StoreDropMode.Drop ? ContainerInput.THROW : ContainerInput.QUICK_MOVE;
    
        multiPlayerGameMode.handleContainerInput(n4, n3, n2, containerInput, (Player)AutoCraft.l.player);
    }

    static {
        Q = 23557648130059L;
        T = new HashMap(13);
        x = new AutoCraft();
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

