/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.SmithingScreen
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.inventory.SmithingMenu
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnarchyGhostMode9;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent121;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState3;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.SmithingScreen;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.SmithingMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class AutoUpgrade
extends Module {
    public static final AutoUpgrade x;
    private final ModeOption y;
    private final RangeSliderOption z;
    private final LongState16 A;
    private static final long B;
    private static final Map E;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        Object object;
        block8: {
            long l = B ^ 0x7A199F25FDABL;
            long l2 = l ^ 0x35AB6EAE0CB1L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1332621410778894418L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-1398524353830585962L, (long)l);
            if (callSite == null) return (boolean)object;
        
            {
                if (object == false && this.y.a() != AnarchyGhostMode9.Ghost) break block8;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    private AutoUpgrade() {
        long l = B ^ 0x6056F820501AL;
        long l2 = l ^ 0x2F3447D86CDL;
        super("AutoUpgrade", "Automatically upgrades all tools/armor in inventory, when you open smithing table\n", HudGraphMode.Misc, l2);
        this.y = new ModeOption("Mode", AnarchyGhostMode9.Anarchy, "Mode for AutoUpgrade", () -> {
            Object object;
            block2: {
                block3: {
                    long l = B ^ 0x6002D7069C10L;
                    long l2 = l ^ 0x2FB0268D6D0AL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8342203659788825067L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-8274120107289831379L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new RangeSliderOption("Delay", new double[]{5.0, 7.5}, 0.0, 20.0, 0.1, "Delay in ticks between each click", this::a);
        this.A = new LongState16();
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState3 moduleState3) {
        AutoUpgrade autoUpgrade;
        Object object;
        long l;
        block19: {
            CallSite callSite;
            long l2;
            block18: {
                long l3;
                block17: {
                    long l4 = l = B ^ 0x50248C36F171L;
                    l2 = l4 ^ 0x403157174152L;
                    l3 = l4 ^ 0x5A96F14FB00FL;
                    callSite = ZkmStringPool.a("r", (long)-2207966828131343500L, (long)l);
                    
                    object = moduleState3.a(new Object[0]);
                    if (callSite == null) break block17;
                
                    {
                        if (object) return;
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)-2226832113089370566L, (long)l);
                }
                
                if (callSite == null) break block18;
            
                {
                    if (!object) return;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = this.z.d(new Object[0]) * 50.0;
                objectArray[0] = l3;
                object = this.A.a(objectArray);
            }
            
            if (callSite == null) break block19;
            if (!object) {
                return;
            }
        
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2127818579716606647L, (long)l);
        
        }
        
        if (!object) return;
        this.A.a(new Object[0]);
        autoUpgrade = this;
    
        autoUpgrade.z.e(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        Object object;
        CallSite callSite;
        long l;
        long l2;
        block8: {
            long l3 = l2 = B ^ 0x56D78B05038L;
            long l4 = l3 ^ 0x4FBB7CF901C7L;
            l = l3 ^ 0x1578A391E01BL;
            callSite = ZkmStringPool.a("r", (long)4617012704679559741L, (long)l2);
            
            Object[] objectArray = new Object[2];
            objectArray[1] = l4;
            objectArray[0] = SequentialVanillaMode.Sequential;
            object = clientComponent8.a(objectArray);
            if (callSite == null) break block8;
        
            {
                if (object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)this, (long)4634739153255696243L, (long)l2);
        }
        
        if (callSite == null) return;
        if (object) {
            return;
        }
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4841700618811036672L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        int n;
        SmithingScreen smithingScreen;
        long l;
        block32: {
            int n2;
            long l2;
            long l3;
            block31: {
                boolean bl;
                ItemStack itemStack2;
                block29: {
                    Item item;
                    Item item2;
                    block27: {
                        int n3;
                        block28: {
                            int n4;
                            l3 = (Long)objectArray[0];
                            long l4 = l3 = B ^ l3;
                            l = l4 ^ 0x7145467C631FL;
                            l2 = l4 ^ 0x481B07735228L;
                            Screen screen = AutoUpgrade.l.gui.screen();
                            CallSite callSite = ZkmStringPool.a("r", (long)-5254877722629114563L, (long)l3);
                            
                            boolean bl2 = screen instanceof SmithingScreen;
                            if (callSite == null) return bl2;
                            if (!bl2) return false;
                        
                            smithingScreen = (SmithingScreen)screen;
                            
                            if (((SmithingMenu)smithingScreen.getMenu()).getSlot(0).getItem().getItem() == Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE) break block27;
                        
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l2;
                            objectArray2[0] = itemStack -> {
                                boolean bl;
                                long l = B ^ 0x51B9B2641D20L;
                                
                                bl = itemStack.getItem() == Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE;
                            
                                return bl;
                            };
                            n3 = ClientComponent118.d(objectArray2);
                            
                            n4 = n3;
                        
                            {
                                if (n4 != -1) break block28;
                                return false;
                            }
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l;
                        objectArray3[0] = n3;
                        AutoUpgrade.l.gameMode.handleContainerInput(((SmithingMenu)smithingScreen.getMenu()).containerId, ClientComponent121.a(objectArray3), 0, ContainerInput.QUICK_MOVE, (Player)AutoUpgrade.l.player);
                        return true;
                    }
                    
                    itemStack2 = ((SmithingMenu)smithingScreen.getMenu()).getSlot(2).getItem();
                    if (l3 <= 0L) break block29;
                    item2 = itemStack2.getItem();
                    item = Items.NETHERITE_INGOT;
                
                    if (item2 != item) {
                        int n5;
                        block30: {
                            int n6;
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = l2;
                            objectArray4[0] = itemStack -> {
                                boolean bl;
                                long l = B ^ 0x2734648298D4L;
                                
                                bl = itemStack.getItem() == Items.NETHERITE_INGOT;
                            
                                return bl;
                            };
                            n5 = ClientComponent118.d(objectArray4);
                            
                            n6 = n5;
                        
                            {
                                if (n6 != -1) break block30;
                                return false;
                            }
                        }
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l;
                        objectArray5[0] = n5;
                        AutoUpgrade.l.gameMode.handleContainerInput(((SmithingMenu)smithingScreen.getMenu()).containerId, ClientComponent121.a(objectArray5), 0, ContainerInput.QUICK_MOVE, (Player)AutoUpgrade.l.player);
                        return true;
                    }
                    itemStack2 = ((SmithingMenu)smithingScreen.getMenu()).getSlot(3).getItem();
                }
                
                bl = itemStack2.isEmpty();
            
                {
                    if (bl) break block31;
                }
                AutoUpgrade.l.gameMode.handleContainerInput(((SmithingMenu)smithingScreen.getMenu()).containerId, 3, 0, ContainerInput.QUICK_MOVE, (Player)AutoUpgrade.l.player);
                return true;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l2;
            objectArray6[0] = itemStack -> {
                boolean bl;
                CallSite callSite;
                long l;
                block46: {
                    block47: {
                        Item item;
                        Item item2;
                        Item item3;
                        Item item4;
                        Item item5;
                        Item item6;
                        ItemStack itemStack2;
                        block44: {
                            block45: {
                                l = B ^ 0x6230B5DB5507L;
                                callSite = ZkmStringPool.a("r", (long)4984794062345144066L, (long)l);
                                
                                itemStack2 = itemStack;
                                if (callSite == null) break block44;
                            
                                {
                                    if (itemStack2.getItem() != Items.DIAMOND_SWORD) break block45;
                                    return true;
                                }
                            }
                            itemStack2 = itemStack;
                        }
                        
                        bl = itemStack2.is(ItemTags.MINING_ENCHANTABLE);
                        if (callSite == null) break block46;
                        if (!bl) break block47;
                    
                        Item item7 = itemStack.getItem();
                        
                        item6 = item7;
                        item5 = Items.DIAMOND_PICKAXE;
                    
                        {
                            if (item6 == item5) return true;
                        }
                        
                        
                        if (item7 == Items.DIAMOND_AXE) return true;
                    
                        item4 = item7;
                        item3 = Items.DIAMOND_SHOVEL;
                    
                        
                        
                        if (item4 == item3) return true;
                    
                        item2 = item7;
                        item = Items.DIAMOND_HOE;
                    
                        
                        if (item2 != item) return false;
                        return true;
                    
                    }
                    
                    bl = itemStack.is(ItemTags.ARMOR_ENCHANTABLE);
                
                }
                if (bl) {
                    Item item;
                    Item item8;
                    block50: {
                        Item item9;
                        block49: {
                            block48: {
                                item9 = itemStack.getItem();
                                
                                item8 = item9;
                                item = Items.DIAMOND_HELMET;
                                if (callSite == null) break block48;
                            
                                {
                                    if (item8 == item) return true;
                                }
                                item8 = item9;
                                item = Items.DIAMOND_CHESTPLATE;
                            }
                            
                            if (callSite == null) break block49;
                        
                            {
                                if (item8 == item) return true;
                            }
                            item8 = item9;
                            item = Items.DIAMOND_LEGGINGS;
                        }
                        
                        if (callSite == null) break block50;
                    
                        {
                            if (item8 == item) return true;
                        }
                        item8 = item9;
                        item = Items.DIAMOND_BOOTS;
                    }
                    
                    if (item8 != item) return false;
                    return true;
                
                }
                
                if (itemStack.getItem() != Items.DIAMOND_SWORD) return false;
                return true;
            
            };
            n = ClientComponent118.d(objectArray6);
            
            n2 = n;
        
            {
                if (n2 != -1) break block32;
                return false;
            }
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = n;
        AutoUpgrade.l.gameMode.handleContainerInput(((SmithingMenu)smithingScreen.getMenu()).containerId, ClientComponent121.a(objectArray7), 0, ContainerInput.QUICK_MOVE, (Player)AutoUpgrade.l.player);
        return true;
    }

    static {
        B = 23514659034907L;
        E = new HashMap(13);
        x = new AutoUpgrade();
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

