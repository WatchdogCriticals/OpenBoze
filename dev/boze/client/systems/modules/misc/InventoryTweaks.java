/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen
 *  net.minecraft.client.gui.screens.inventory.ContainerScreen
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.inventory.InventoryMenu
 *  net.minecraft.world.inventory.ShulkerBoxMenu
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.phys.Vec2
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnarchyGhostMode4;
import dev.boze.client.enums.HotBarInvMode;
import dev.boze.client.enums.HotBarInventoryMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.QuickMoveThrowMode;
import dev.boze.client.gui.components.ClientComponent121;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ItemComponent3;
import dev.boze.client.mixin.HandledScreenAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.ItemHelper9;
import dev.boze.client.utils.data.DataRecord6;
import dev.boze.client.utils.data.DataRecord7;
import dev.boze.client.utils.data.DataRecord8;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState3;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class InventoryTweaks
extends Module {
    public static final InventoryTweaks x;
    private final ModeOption y;
    private final RangeSliderOption z;
    private final SliderOption A;
    public final ToggleOption B;
    public final ToggleOption C;
    public final ModeOption D;
    public final ModeOption E;
    public final ModeOption F;
    public final ToggleOption G;
    public final ToggleOption H;
    public final ToggleOption I;
    public final ToggleOption J;
    public final ToggleOption K;
    public final ToggleOption L;
    public final ToggleOption M;
    private final Queue N;
    private final LongState16 O;
    private Vec2 P;
    private long Q;
    private AbstractContainerScreen R;
    private int S;
    private AbstractContainerMenu T;
    private int U;
    public String V;
    public boolean W;
    private static final long X;
    private static final Map ab;

    public InventoryTweaks() {
        long l;
        long l2 = l = X ^ 0x1E9AD6C18824L;
        long l3 = l2 ^ 0x799B10784E39L;
        long l4 = l2 ^ 0x96F1D710006L;
        long l5 = l2 ^ 0x3D18264F37E3L;
        long l6 = l2 ^ 0x4B2A3F42DB16L;
        super("InventoryTweaks", "Various inventory tweaks and improvements", HudGraphMode.Misc, l6);
        this.y = new ModeOption("Mode", AnarchyGhostMode4.Anarchy, "Anarchy: no click delays, Ghost: rate limited clicking", () -> {
            Object object;
            block2: {
                block3: {
                    long l = X ^ 0xB478F06EA4FL;
                    long l2 = l ^ 0x73E02B539EB0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)9187578159171386799L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)9121539435166198679L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new RangeSliderOption("Delay", new double[]{2.0, 5.0}, 0.0, 20.0, 0.01, "Delay between clicks");
        this.A = new SliderOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Random click delay");
        this.B = new ToggleOption("ShiftDrag", false, "Lets you shift+click-drag across items to move them to container", () -> {
            Object object;
            block2: {
                block3: {
                    long l = X ^ 0x4B31C0951E95L;
                    long l2 = l ^ 0x5596313DA724L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8405240973212268171L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8645796658209705093L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.C = new ToggleOption("GuiButtons", true, "Show Steal/Dump buttons in GUIs");
        this.D = new ModeOption("Steal", HotBarInventoryMode.Both, "Where the Steal button puts the container's items\n - HotBar: Only fill your hotbar\n - Inventory: Only fill your main inventory\n - Both: Fill anywhere\n", l3, (OptionBase)this.C);
        this.E = new ModeOption("Dump", HotBarInventoryMode.Both, "Which of your items the Dump button moves into the container\n - HotBar: Only your hotbar\n - Inventory: Only your main inventory\n - Both: Your whole inventory\n", l3, (OptionBase)this.C);
        this.F = new ModeOption("Drop", HotBarInvMode.Off, "Show a Drop button in inventory GUIs to throw items on the ground\n - Off: No drop button\n - HotBar: Only drop items from your hotbar\n - Inv: Only drop items from your inventory\n - Chest: Only drop items from the container\n - All: Drop items from both your inventory and the container\n", l3, (OptionBase)this.C);
        this.G = new ToggleOption("Offhand", false, "Also drop offhand item", l5, () -> {
            boolean bl;
            long l = X ^ 0x3C9226A06A89L;
            
            bl = this.F.a() != HotBarInvMode.Off;
        
            return bl;
        }, this.C);
        this.H = new ToggleOption("Armor", false, "Also drop armor items", l5, () -> {
            boolean bl;
            long l = X ^ 0x2AB4A8DBE4C4L;
            
            bl = this.F.a() != HotBarInvMode.Off;
        
            return bl;
        }, this.C);
        this.I = new ToggleOption("BeaconSelector", false, "Lets you select any beacon effect, regardless of pyramid size\nOnly works on servers running 26.1.2 or older,\nLater ones kick you for a selection the pyramid cannot support\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = X ^ 0x3F60B57B08ABL;
                    long l2 = l ^ 0x21C744D3B11AL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7105306306412421301L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7044331381345180347L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.J = new ToggleOption("ShulkerSidebar", false, "Show previews of all shulkers in your inventory beside inventory screens");
        this.K = new ToggleOption("PickUp", true, l4, "Pick up a shulker by clicking its sidebar preview", (OptionBase)this.J);
        this.L = new ToggleOption("ShowEmpty", false, l4, "Show empty shulkers in the sidebar", (OptionBase)this.J);
        this.M = new ToggleOption("ChestSplit", false, l4, "Show container shulkers on the left and inventory shulkers on the right", (OptionBase)this.J);
        this.N = new ConcurrentLinkedQueue();
        this.O = new LongState16();
        this.P = null;
        this.Q = 0L;
        this.R = null;
        this.S = -1;
        this.T = null;
        this.U = -1;
        this.V = "";
        this.W = false;
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-527173119310685047L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-529798736677631361L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l2 = (l = X ^ l) ^ 0x4477EEC55FB0L;
            CallSite callSite = ZkmStringPool.a("r", (long)-4719523646352458577L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-4641521962091631977L, (long)l);
            if (callSite == null) return (boolean)object;
        
            {
                if (object == false && this.y.a() != AnarchyGhostMode4.Ghost) break block8;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block14: {
            block15: {
                block13: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (var2_2 = InventoryTweaks.X ^ var2_2) ^ 111907941411590L;
                    var6_4 = ZkmStringPool.a("r", (long)5150048209849681239L, (long)var2_2);
                    
                    v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5104474153254416203L, (long)var2_2);
                    if (var6_4 == null) break block13;
                
                    {
                        if (v0 /* !! */  == false) break block14;
                    }
                    v0 /* !! */  = (CallSite)this.B.a();
                }
                
                v3 = var6_4;
                if (var2_2 >= 0L) {
                    if (v3 == null) break block15;
                }
                ** GOTO lbl37
            
                {
                    if (v0 /* !! */  == false) break block14;
                }
                v6 = new Object[1];
                v6[0] = var4_3;
                v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)4909422697001484121L, (long)var2_2);
            }
            
            v3 = var6_4;
lbl37:
            // 2 sources

            if (v3 == null) return (boolean)v0 /* !! */ ;
            if (v0 /* !! */  != false) break block14;
        
            v0 /* !! */  = (CallSite)true;
            return (boolean)v0 /* !! */ ;
        }
        v0 /* !! */  = (CallSite)false;
        return (boolean)v0 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        Object object;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            long l2 = (l = X ^ l) ^ 0x3DE4EDB4DC08L;
            callSite = ZkmStringPool.a("r", (long)-1119428538008161703L, (long)l);
            
            object = this.I.a();
            if (callSite == null) break block7;
        
            {
                if (!object) return false;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-923345890638313385L, (long)l);
        }
        
        if (callSite == null) return object;
        if (object) return false;
        return true;
    
    }

    public void a(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        int n;
        int n2;
        GuiGraphicsExtractor guiGraphicsExtractor;
        AbstractContainerScreen abstractContainerScreen;
        block7: {
            abstractContainerScreen = (AbstractContainerScreen)objectArray[0];
            guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
            n2 = (Integer)objectArray[2];
            n = (Integer)objectArray[3];
            l3 = (Long)objectArray[4];
            long l4 = l3 = X ^ l3;
            long l5 = l4 ^ 0x7302C137970EL;
            l2 = l4 ^ 0x2E52DE1896DEL;
            l = l4 ^ 0x28BBE059C926L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1931621623385118946L, (long)l3);
            
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = abstractContainerScreen;
            objectArray2[0] = l5;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-1739643807858784774L, (long)l3) != false) break block7;
        
            return;
        }
        boolean bl = abstractContainerScreen.getMenu().getCarried().isEmpty();
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = abstractContainerScreen;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-1793527441384058370L, (long)l3);
        Iterator iterator = callSite.iterator();
        while (iterator.hasNext()) {
            Object object;
            DataRecord8 dataRecord8;
            block8: {
                dataRecord8 = (DataRecord8)iterator.next();
                CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)dataRecord8, (double)n2, (double)n, (long)-1814677110813998513L, (long)l3);
                
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = l2;
                objectArray4[2] = (boolean)callSite2;
                objectArray4[1] = dataRecord8;
                objectArray4[0] = guiGraphicsExtractor;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-1982418739296319840L, (long)l3);
                object = callSite2;
                if (l3 < 0L) break block8;
                if (object == false) continue;
            
                object = bl;
            }
            
            if (object == false) continue;
            guiGraphicsExtractor.setTooltipForNextFrame(InventoryTweaks.l.font, dataRecord8.b, n2, n);
        
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] var1_1) {
        block84: {
            block82: {
                block83: {
                    block81: {
                        block80: {
                            block77: {
                                block79: {
                                    block85: {
                                        block78: {
                                            block76: {
                                                block75: {
                                                    var9_2 = (AbstractContainerScreen)var1_1[0];
                                                    var2_3 = (Double)var1_1[1];
                                                    var4_4 = (Double)var1_1[2];
                                                    var6_5 = (Long)var1_1[3];
                                                    var8_6 = (Integer)var1_1[4];
                                                    v0 = var6_5 = InventoryTweaks.X ^ var6_5;
                                                    var10_7 = v0 ^ 83626945795298L;
                                                    var12_8 = v0 ^ 52466148210573L;
                                                    var14_9 = v0 ^ 41993119976530L;
                                                    var16_10 = v0 ^ 26078152985290L;
                                                    var18_11 = v0 ^ 41944165375931L;
                                                    var20_12 = ZkmStringPool.a("r", (long)-6422767134468152078L, (long)var6_5);
                                                    
                                                    v1 = new Object[2];
                                                    v1[1] = var9_2;
                                                    v1[0] = var10_7;
                                                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-6613619476769487338L, (long)var6_5);
                                                    if (var20_12 == null) return (boolean)v2 /* !! */ ;
                                                
                                                    {
                                                        if (v2 /* !! */  == false) break block75;
                                                        if (this.K.a().booleanValue()) break block76;
                                                    }
                                                }
                                                v2 /* !! */  = (CallSite)false;
                                                return (boolean)v2 /* !! */ ;
                                            }
                                            v7 = new Object[2];
                                            v7[1] = var16_10;
                                            v7[0] = var9_2;
                                            var21_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-6561705868118650350L, (long)var6_5);
                                            
                                            if (var21_13.isEmpty()) {
                                                return false;
                                            }
                                        
                                            var22_14 = null;
                                            var23_15 = var21_13.iterator();
                                            while (var23_15.hasNext()) {
                                                var24_16 = (DataRecord8)var23_15.next();
                                                
                                                v9 = var24_16;
                                            
                                                {
                                                    if (ZkmStringPool.a("\u00fd", (Object)v9, (double)var2_3, (double)var4_4, (long)-6540132912464658013L, (long)var6_5) == false) continue;
                                                }
                                                var22_14 = var24_16;
                                                break;
                                            }
                                            
                                            v12 = var22_14;
                                            if (var6_5 < 0L) break block77;
                                        
                                            {
                                                if (v12 != null) break block78;
                                                if (var6_5 <= 0L) break block79;
                                                v17 = this;
                                            }
                                            if (var6_5 > 0L) {
                                                v18 = new Object[4];
                                                v18[3] = var4_4;
                                                v18[2] = var2_3;
                                                v18[1] = var21_13;
                                                v18[0] = var14_9;
                                                if (ZkmStringPool.a("\u00fd", (Object)v17, (Object)v18, (long)-6507305659210933002L, (long)var6_5) == false) {
                                                    return false;
                                                } else {
                                                    ** GOTO lbl96
                                                }
                                            }
                                            break block85;
                                        }
                                        v17 = this;
                                    }
                                    v17.R = var9_2;
                                    this.S = var8_6;
                                }
                                v12 = var22_14;
                            }
                            
                            if (v12 == null) return (boolean)1;
                        
                            {
                                v21 = var8_6;
                                v22 = var20_12;
                                if (var6_5 <= 0L) ** GOTO lbl121
                                if (v22 == null) break block80;
                            }
                            if (v21 == 0) break block81;
                            v21 = var8_6;
                        }
                        
                        v22 = var20_12;
lbl121:
                        // 2 sources

                        if (v22 == null) return (boolean)v21;
                    
                        {
                            if (v21 == 1) break block81;
                        }
                        return (boolean)1;
                    }
                    var23_15 = var9_2.getMenu();
                    var24_17 = var22_14.a;
                    
                    v25 = var24_17;
                
                    {
                        if (v25 < 0) return true;
                        ** if (var24_17 < var23_15.slots.size()) goto lbl150
                    }
lbl149:
                    // 1 sources

                    return true;
lbl150:
                    // 1 sources

                    var25_18 = var23_15.getSlot(var24_17).getItem();
                    
                    v30 = var25_18.isEmpty();
                    v31 = var20_12;
                    if (var6_5 > 0L) {
                        if (v31 == null) break block82;
                    }
                    ** GOTO lbl178
                
                    {
                        if (!v30) break block83;
                        if (var22_14.h) break block84;
                    }
                    if (var6_5 >= 0L) return true;
                }
                v35 = new Object[2];
                v35[1] = var18_11;
                v35[0] = var25_18;
                v30 = ItemHelper9.a(v35);
            }
            
            v31 = var20_12;
lbl178:
            // 2 sources

            if (v31 == null) return v30;
        
            {
                if (v30) break block84;
                return true;
            }
        }
        InventoryTweaks.l.gameMode.handleContainerInput(var23_15.containerId, var24_17, var8_6, ContainerInput.PICKUP, (Player)InventoryTweaks.l.player);
        v38 = new Object[3];
        v38[2] = var24_17;
        v38[1] = var23_15;
        v38[0] = var12_8;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-6409364887816024643L, (long)var6_5);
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
        var7_2 = (Long)var1_1[0];
        var6_3 = (List)var1_1[1];
        var2_4 = (Double)var1_1[2];
        var4_5 = (Double)var1_1[3];
        var7_2 = InventoryTweaks.X ^ var7_2;
        var10_6 = var6_3.iterator();
        var9_7 = ZkmStringPool.a("r", (long)-544448381179676066L, (long)var7_2);
        while (var10_6.hasNext() != false) {
            block32: {
                block31: {
                    block29: {
                        block27: {
                            block30: {
                                block25: {
                                    block24: {
                                        var11_8 = (DataRecord8)var10_6.next();
                                        
                                        cfr_temp_0 = var2_4 - var11_8.c;
                                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                        if (var7_2 <= 0L) return (boolean)v0;
                                        v1 = var9_7;
                                        if (var7_2 >= 0L) {
                                            if (v1 == null) return (boolean)v0;
                                        }
                                        ** GOTO lbl26
                                    
                                        {
                                            v1 = var9_7;
lbl26:
                                            // 2 sources

                                            if (v1 == null) break block24;
                                        }
                                        if (v0 < 0) continue;
                                        
                                        v4 = var2_4;
                                        if (var9_7 == null) break block25;
                                        cfr_temp_1 = v4 - (var11_8.c + var11_8.e);
                                        v5 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                    
                                    }
                                    if (v5 >= 0) continue;
                                    v4 = var11_8.d;
                                }
                                var12_9 = v4;
                                var14_10 = var11_8.d + var11_8.f;
                                for (DataRecord8 var17_12 : var6_3) {
                                    block26: {
                                        block28: {
                                            
                                            v7 = var17_12.c;
                                            if (var7_2 < 0L) break block26;
                                            v8 = var11_8.c;
                                            if (var7_2 <= 0L) break block27;
                                            if (var9_7 == null) break block28;
                                        
                                            {
                                                cfr_temp_2 = v7 - v8;
                                                v11 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                v12 = var9_7;
                                                if (var7_2 < 0L) ** GOTO lbl79
                                                if (v12 == null) break block29;
                                            }
                                            if (v11 != false && var7_2 >= 0L) continue;
                                            var12_9 = Math.min(var12_9, var17_12.d);
                                            v13 = var14_10;
                                            v14 = var17_12.d + var17_12.f;
                                        }
                                        v7 = Math.max(v13, v14);
                                    }
                                    if (var7_2 > 0L) {
                                        var14_10 = v7;
                                        if (var9_7 != null) continue;
                                    }
                                    break block30;
                                }
                                v7 = var4_5;
                            }
                            v8 = var12_9;
                        }
                        v11 = (cfr_temp_3 = v7 - v8) == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                    }
                    
                    v12 = var9_7;
lbl79:
                    // 2 sources

                    if (var7_2 > 0L) {
                        if (v12 == null) break block31;
                    }
                    ** GOTO lbl93
                
                    {
                        if (v11 < 0) break block32;
                    }
                    v11 = var4_5 == var14_10 ? 0 : (var4_5 < var14_10 ? -1 : 1);
                }
                
                v12 = var9_7;
lbl93:
                // 2 sources

                if (v12 == null) return (boolean)v11;
                if (v11 >= 0) break block32;
            
                v11 = (double)true;
                return (boolean)v11;
            }
            if (var9_7 == null) break;
        }
        return (boolean)0;
        return (boolean)0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        block23: {
            block22: {
                block20: {
                    block21: {
                        block19: {
                            var3_2 = (Long)var1_1[0];
                            var5_3 = (AbstractContainerMenu)var1_1[1];
                            var2_4 = (Integer)var1_1[2];
                            var6_5 = (var3_2 = InventoryTweaks.X ^ var3_2) ^ 48266339891912L;
                            var8_6 = ZkmStringPool.a("r", (long)4877031786823025025L, (long)var3_2);
                            
                            v0 = var5_3;
                            if (var8_6 == null) break block19;
                            if (v0 == null) {
                                return;
                            }
                        
                            v0 = var5_3;
                        }
                        
                        v2 = new Object[2];
                        v2[1] = var6_5;
                        v2[0] = v0.getCarried();
                        v3 = ItemHelper9.a(v2);
                        v4 = var8_6;
                        if (var3_2 > 0L) {
                            if (v4 == null) break block20;
                        }
                        ** GOTO lbl42
                    
                        {
                            if (v3 != 0) break block21;
                        }
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)4894490687414448438L, (long)var3_2);
                        return;
                    }
                    v3 = var2_4;
                }
                
                v4 = var8_6;
lbl42:
                // 2 sources

                if (var3_2 >= 0L) {
                    if (v4 == null) break block22;
                    if (v3 < 0) return;
                }
                ** GOTO lbl54
            
                v3 = var2_4;
            }
            
            if (var3_2 <= 0L) break block23;
            v4 = var8_6;
lbl54:
            // 2 sources

            if (v4 == null) break block23;
        
            {
                if (v3 >= var5_3.slots.size()) return;
            }
            v3 = (int)var5_3.getSlot(var2_4).getItem().isEmpty();
        }
        
        if (v3 == 0) return;
        this.T = var5_3;
        this.U = var2_4;
        return;
    
    }

    private void c(Object[] objectArray) {
        this.T = null;
        this.U = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] var1_1) {
        block32: {
            block30: {
                block31: {
                    block29: {
                        block28: {
                            var2_2 = (AbstractContainerMenu)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            var5_4 = (var3_3 = InventoryTweaks.X ^ var3_3) ^ 107788408333879L;
                            var7_5 = ZkmStringPool.a("r", (long)6868547432148442494L, (long)var3_3);
                            
                            v0 = this;
                            if (var7_5 == null) break block28;
                        
                            {
                                if (v0.T != var2_2) return -1;
                            }
                            v0 = this;
                        }
                        
                        v3 = v0.U;
                        if (var7_5 == null) return v3;
                    
                        {
                            if (v3 < 0) return -1;
                            v8 = this.U;
                            v9 = var7_5;
                            if (var3_3 <= 0L) ** GOTO lbl49
                            if (v9 == null) break block29;
                        }
                        if (v8 >= var2_2.slots.size()) {
                            return -1;
                        }
                        v10 = new Object[2];
                        v10[1] = var5_4;
                        v10[0] = var2_2.getCarried();
                        v8 = (int)ItemHelper9.a(v10);
                    }
                    
                    v9 = var7_5;
lbl49:
                    // 2 sources

                    if (var3_3 >= 0L) {
                        if (v9 == null) break block30;
                    }
                    ** GOTO lbl65
                
                    {
                        if (v8 != 0) break block31;
                        return -1;
                    }
                }
                v8 = (int)var2_2.getSlot(this.U).getItem().isEmpty();
            }
            
            v9 = var7_5;
lbl65:
            // 2 sources

            if (v9 == null) return v8;
        
            {
                if (v8 != 0) break block32;
                return -1;
            }
        }
        v8 = this.U;
        return v8;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        block11: {
            int n;
            InventoryTweaks inventoryTweaks;
            CallSite callSite;
            int n2;
            long l;
            block10: {
                AbstractContainerScreen abstractContainerScreen = (AbstractContainerScreen)objectArray[0];
                l = (Long)objectArray[1];
                n2 = (Integer)objectArray[2];
                l = X ^ l;
                callSite = ZkmStringPool.a("r", (long)-2000545696696457709L, (long)l);
                
                inventoryTweaks = this;
                if (callSite == null) break block10;
            
                {
                    if (inventoryTweaks.R != abstractContainerScreen) return false;
                }
                inventoryTweaks = this;
            }
            
            n = inventoryTweaks.S;
            if (callSite == null) return n != 0;
        
            {
                if (n == n2) break block11;
                return false;
            }
        }
        this.R = null;
        this.S = -1;
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] var1_1) {
        block60: {
            block59: {
                var4_2 = (AbstractContainerScreen)var1_1[0];
                var2_3 = (Long)var1_1[1];
                v0 = var2_3 = InventoryTweaks.X ^ var2_3;
                var5_4 = v0 ^ 31644831373311L;
                var7_5 = v0 ^ 26254226519840L;
                v1 = v0 ^ 78937319526078L;
                var9_6 = (int)(v1 >>> 32);
                var10_7 = (int)(v1 << 32 >>> 48);
                var11_8 = (int)(v1 << 48 >>> 48);
                var12_9 = v0 ^ 44535506376897L;
                var14_10 = v0 ^ 91922397033286L;
                var16_11 = v0 ^ 21876736837519L;
                var19_12 = var4_2.getMenu();
                var18_13 = ZkmStringPool.a("r", (long)-4690065175199613754L, (long)var2_3);
                v2 = new Object[2];
                v2[1] = var14_10;
                v2[0] = var19_12;
                var20_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-4614793275102317245L, (long)var2_3);
                var21_15 = new ArrayList<DataRecord7>();
                for (var22_16 = 0; var22_16 < var19_12.slots.size(); ++var22_16) {
                    var23_18 = var19_12.getSlot(var22_16);
                    
                    
                    v3 = var22_16;
                
                
                    {
                        var24_19 = v3 == var20_14 ? 1 : 0;
                    }
                    
                    v7 = var24_19 != 0 ? var19_12.getCarried() : var23_18.getItem();
                
                    var25_22 = v7;
                    
                    
                    v9 = new Object[2];
                    v9[1] = var16_11;
                    v9[0] = var25_22;
                    if (!ItemHelper9.a(v9)) continue;
                
                
                    {
                        if (this.L.a().booleanValue()) ** GOTO lbl-1000
                    }
                    v14 = new Object[2];
                    v14[1] = var25_22;
                    v14[0] = var12_9;
                    
                    if (!ItemComponent3.a(v14)) continue;
                
lbl-1000:
                    // 2 sources

                    {
                        v17(var22_16, var25_22, var23_18.container == InventoryTweaks.l.player.getInventory(), (boolean)var24_19);
                        var21_15.add(v17);
                    }
                }
                
                v18 = var21_15.isEmpty();
            
                
                if (v18) {
                    return List.of();
                }
            
                var22_17 = new ArrayList((var21_15.size() + 1) / 2);
                var23_18 = new ArrayList<E>(var21_15.size() / 2);
                
                v21 = this.M.a();
            
                {
                    if (!v21 || !(var4_2 instanceof ContainerScreen)) ** GOTO lbl122
                }
                for (DataRecord7 var25_24 : var21_15) {
                    block58: {
                        block57: {
                            
                            
                            if (!var25_24.c) break block57;
                        
                            v26 = var23_18;
                            break block58;
                        
                        }
                        v26 = var22_17;
                    }
                    v26.add(var25_24);
                }
                
                break block59;
lbl122:
                // 1 sources

                v28 = 0;
            
                for (var24_19 = v5094091; var24_19 < var21_15.size(); ++var24_19) {
                    
                    v30 = var24_19 % 2 == 0 ? var22_17 : var23_18;
                
                    v30.add((DataRecord7)var21_15.get(var24_19));
                }
            }
            var24_21 = (HandledScreenAccessor)var4_2;
            var25_25 = var24_21.getX();
            var26_26 = var25_25 + var24_21.getImageWidth();
            v32 = new Object[4];
            v32[3] = var4_2;
            v32[2] = (int)((short)var11_8);
            v32[1] = (int)((short)var10_7);
            v32[0] = var9_6;
            var27_27 = Math.min(var25_25, (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)-4719083689674449569L, (long)var2_3));
            var28_28 = new ArrayList<DataRecord8>(var21_15.size());
            
            v33 = new Object[7];
            v33[6] = var4_2.height;
            v33[5] = var4_2.width;
            v33[4] = var27_27;
            v33[3] = var7_5;
            v33[2] = true;
            v33[1] = var28_28;
            v33[0] = var22_17;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)-4872682866079389528L, (long)var2_3);
            v34 = new Object[7];
            v34[6] = var4_2.height;
            v34[5] = var4_2.width;
            v34[4] = var26_26;
            v34[3] = var7_5;
            v34[2] = false;
            v34[1] = var28_28;
            v34[0] = var23_18;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v34, (long)-4872682866079389528L, (long)var2_3);
            v35 = var4_2 instanceof InventoryScreen;
        
            {
                if (!v35) break block60;
            }
            v38 = new Object[3];
            v38[2] = var28_28;
            v38[1] = var5_4;
            v38[0] = var4_2;
            
            
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-4690775967496496089L, (long)var2_3) == false) break block60;
        
            var29_29 = var26_26;
            var28_28.removeIf((Predicate<DataRecord8>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$getShulkerPreviews$0(int dev.boze.client.utils.data.DataRecord8 ), (Ldev/boze/client/utils/data/DataRecord8;)Z)((int)var29_29));
        
            v41 = new Object[7];
            v41[6] = var4_2.height;
            v41[5] = var4_2.width - 32 - 4;
            v41[4] = var26_26;
            v41[3] = var7_5;
            v41[2] = false;
            v41[1] = var28_28;
            v41[0] = var23_18;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)-4872682866079389528L, (long)var2_3);
        }
        return var28_28;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] var1_1) {
        block33: {
            block34: {
                block32: {
                    block31: {
                        var2_2 = (Long)var1_1[0];
                        var4_3 = (AbstractContainerScreen)var1_1[1];
                        var5_4 = (var2_2 = InventoryTweaks.X ^ var2_2) ^ 83782797058066L;
                        var7_5 = ZkmStringPool.a("r", (long)-2251288354557156626L, (long)var2_2);
                        
                        v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2202321144940607246L, (long)var2_2);
                        if (var7_5 == null) break block31;
                    
                        {
                            if (v0 /* !! */  == false) return false;
                        }
                        v0 /* !! */  = (CallSite)this.J.a();
                    }
                    
                    if (v0 /* !! */  == false) return false;
                
                    {
                        v6 = InventoryTweaks.l;
                        if (var2_2 <= 0L || var7_5 == null) break block32;
                        if (v6.player == null) return false;
                    }
                    v6 = InventoryTweaks.l;
                }
                
                if (v6.gui.screen() != var4_3) return false;
            
                {
                    v12 /* !! */  = var4_3 instanceof InventoryScreen;
                    if (var7_5 == null || var2_2 < 0L) break block33;
                    if (v12 /* !! */ ) break block34;
                }
                v12 /* !! */  = var4_3 instanceof ContainerScreen;
                v13 = var7_5;
                if (var2_2 <= 0L) ** GOTO lbl69
                if (v13 == null) break block33;
                if (v12 /* !! */  == false) return false;
            }
            v14 = new Object[2];
            v14[1] = var4_3;
            v14[0] = var5_4;
            v12 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-2205138844903861738L, (long)var2_2);
        }
        
        v13 = var7_5;
lbl69:
        // 2 sources

        if (v13 == null) return v12 /* !! */ ;
        if (v12 /* !! */  != false) return false;
        return true;
    
    }

    private int b(Object[] objectArray) {
        AbstractRecipeBookScreen abstractRecipeBookScreen;
        block6: {
            int n;
            block4: {
                block5: {
                    int n2 = (Integer)objectArray[0];
                    int n3 = (Integer)objectArray[1];
                    int n4 = (Integer)objectArray[2];
                    AbstractContainerScreen abstractContainerScreen = (AbstractContainerScreen)objectArray[3];
                    long l = ((long)n2 << 32 | (long)n3 << 48 >>> 32 | (long)n4 << 48 >>> 48) ^ X;
                    CallSite callSite = ZkmStringPool.a("r", (long)-2113895565886447482L, (long)l);
                    
                    n = abstractContainerScreen instanceof AbstractRecipeBookScreen;
                    if (callSite == null) break block4;
                    if (n == 0) break block5;
                
                    abstractRecipeBookScreen = (AbstractRecipeBookScreen)abstractContainerScreen;
                    
                    if (abstractRecipeBookScreen.recipeBookComponent.isVisible()) break block6;
                
                }
                n = 0;
            }
            return n;
        }
        return abstractRecipeBookScreen.recipeBookComponent.getXOrigin() - 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] var1_1) {
        block14: {
            block13: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (AbstractContainerScreen)var1_1[1];
                var2_2 = InventoryTweaks.X ^ var2_2;
                var5_4 = ZkmStringPool.a("r", (long)1309913553641558018L, (long)var2_2);
                
                v0 = var4_3;
                if (var5_4 == null) break block13;
            
                {
                    if (v0 instanceof AbstractRecipeBookScreen == false) return false;
                }
                v0 = var4_3;
            }
            var6_5 = (AbstractRecipeBookScreen)v0;
            
            v3 = var6_5.recipeBookComponent.isVisible();
            v4 = var5_4;
            if (var2_2 >= 0L) {
                if (v4 == null) break block14;
            }
            ** GOTO lbl36
        
            {
                if (v3 == false) return false;
            }
            v3 = var6_5.widthTooNarrow;
        }
        
        v4 = var5_4;
lbl36:
        // 2 sources

        if (v4 == null) return v3;
        if (v3 == false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int c(Object[] var1_1) {
        block26: {
            block27: {
                block24: {
                    block23: {
                        block22: {
                            var2_2 = (AbstractContainerScreen)var1_1[0];
                            var5_3 = (Integer)var1_1[1];
                            var3_4 = (Long)var1_1[2];
                            v0 = var3_4 = InventoryTweaks.X ^ var3_4;
                            var6_5 = v0 ^ 94127433120850L;
                            var8_6 = v0 ^ 53406719731579L;
                            var10_7 = v0 ^ 15542972359290L;
                            var12_8 = ZkmStringPool.a("r", (long)-8183701573685490622L, (long)var3_4);
                            
                            v1 = var2_2 instanceof InventoryScreen;
                            if (var12_8 == null) return v1;
                        
                            {
                                if (v1 == 0) break block22;
                                v5 = new Object[2];
                                v5[1] = var2_2;
                                v5[0] = var6_5;
                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-8320490791531188570L, (long)var3_4) != false) break block23;
                            }
                        }
                        v1 = var5_3;
                        return v1;
                    }
                    var13_9 = (HandledScreenAccessor)var2_2;
                    var14_10 = var13_9.getX() + var13_9.getImageWidth();
                    var16_11 = 0;
                    v6 = new Object[2];
                    v6[1] = var10_7;
                    v6[0] = var2_2;
                    var17_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-8340601834521347422L, (long)var3_4);
                    
                    v7 = new Object[3];
                    v7[2] = var17_12;
                    v7[1] = var8_6;
                    v7[0] = var2_2;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-8186655403194536797L, (long)var3_4) == false) {
                        return var5_3;
                    }
                
                    var18_13 = var17_12.iterator();
                    while (var18_13.hasNext()) {
                        block25: {
                            var19_15 = (DataRecord8)var18_13.next();
                            
                            
                            cfr_temp_0 = var19_15.c - var14_10;
                            v9 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                            v10 = var12_8;
                            if (var3_4 > 0L && var3_4 >= 0L) {
                                if (v10 == null) break block24;
                            }
                            ** GOTO lbl79
                        
                            if (v9 >= 0) break block25;
                        
                            if (var3_4 >= 0L) continue;
                        }
                        var14_10 = Math.max(var14_10, var19_15.c + var19_15.e);
                        var16_11 = 1;
                    }
                    v9 = var16_11;
                }
                
                v10 = var12_8;
lbl79:
                // 2 sources

                if (v10 == null) break block26;
            
                {
                    if (v9 != 0) break block27;
                    return var5_3;
                }
            }
            v9 = var13_9.getX() + var13_9.getImageWidth();
        }
        var18_14 = v9;
        return (int)Math.ceil(var14_10 + 4.0 - (double)var18_14);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] var1_1) {
        block27: {
            block28: {
                block26: {
                    var5_2 = (AbstractContainerScreen)var1_1[0];
                    var3_3 = (Long)var1_1[1];
                    var2_4 = (List)var1_1[2];
                    var3_3 = InventoryTweaks.X ^ var3_3;
                    var7_5 = InventoryTweaks.l.player.getActiveEffects().size();
                    var6_6 = ZkmStringPool.a("r", (long)-294787716881729081L, (long)var3_3);
                    
                    v0 = var7_5;
                    if (var6_6 == null) return (boolean)v0;
                    if (v0 != 0) break block26;
                    return (boolean)0;
                
                }
                var8_7 = (HandledScreenAccessor)var5_2;
                var9_8 = var8_7.getX() + var8_7.getImageWidth();
                var10_9 = var8_7.getY();
                
                v2 = var7_5;
                if (var3_3 <= 0L) break block27;
                v3 = 5;
            
                {
                    if (v2 <= v3) break block28;
                }
                v2 = 0 / (var7_5 - 1);
                break block27;
            }
            v2 = 0;
        }
        var11_10 = v2;
        var12_11 = var10_9 + (var7_5 - 1) * var11_10 + 0;
        var13_12 = var2_4.iterator();
        while (var13_12.hasNext() != false) {
            block30: {
                block29: {
                    var14_13 = (DataRecord8)var13_12.next();
                    
                    cfr_temp_0 = var14_13.c - (double)var9_8;
                    v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    v7 = var6_6;
                    if (var3_3 >= 0L) {
                        if (v7 == null) return (boolean)v6;
                    }
                    ** GOTO lbl57
                
                    {
                        v7 = var6_6;
lbl57:
                        // 2 sources

                        if (var3_3 < 0L) ** GOTO lbl65
                        if (v7 == null) break block29;
                        if (v6 < 0) continue;
                    }
                    cfr_temp_1 = var14_13.d - (double)var12_11;
                    v6 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                }
                
                v7 = var6_6;
lbl65:
                // 2 sources

                if (var3_3 > 0L) {
                    if (v7 == null) break block30;
                }
                ** GOTO lbl80
            
                {
                    if (v6 >= 0) continue;
                }
                cfr_temp_2 = var14_13.d + var14_13.f - (double)var10_9;
                v6 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
            }
            v7 = var6_6;
lbl80:
            // 2 sources

            if (v7 == null) return (boolean)v6;
            if (v6 > 0) return (boolean)1;
        }
        return (boolean)0;
        catch (MatchException v13) {
            throw ZkmStringPool.a("r", (Object)v13, (long)-567166045627280361L, (long)var3_3);
        }
    }

    /*
     * Exception decompiling
     */
    private void d(Object[] var1_1) {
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
    private void e(Object[] objectArray) {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        GuiGraphicsExtractor guiGraphicsExtractor;
        long l;
        long l2;
        long l3;
        DataRecord8 dataRecord8;
        GuiGraphicsExtractor guiGraphicsExtractor2;
        block17: {
            IntState5 intState5;
            long l4;
            block16: {
                int n6;
                IntState5 intState52;
                int n7;
                int n8;
                int n9;
                int n10;
                GuiGraphicsExtractor guiGraphicsExtractor3;
                guiGraphicsExtractor2 = (GuiGraphicsExtractor)objectArray[0];
                dataRecord8 = (DataRecord8)objectArray[1];
                boolean bl = (Boolean)objectArray[2];
                l3 = (Long)objectArray[3];
                long l5 = l3 = X ^ l3;
                long l6 = l5 ^ 0x179F68294718L;
                l2 = l5 ^ 0x1A925926CF61L;
                l4 = l5 ^ 0x17A6E40D1DEAL;
                l = l5 ^ 0x3C715FC96543L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2228845879512882370L, (long)l3);
                guiGraphicsExtractor2.pose().pushMatrix();
                guiGraphicsExtractor2.pose().translate((float)dataRecord8.c, (float)dataRecord8.d);
                CallSite callSite2 = callSite;
                guiGraphicsExtractor2.pose().scale(dataRecord8.g, dataRecord8.g);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l6;
                objectArray2[0] = dataRecord8.b;
                intState5 = ItemHelper9.a(objectArray2);
                
                guiGraphicsExtractor2.fill(0, 0, 168, 70, -13619152);
                guiGraphicsExtractor3 = guiGraphicsExtractor2;
                n10 = 1;
                n9 = 1;
                n8 = 167;
                n7 = 13;
                intState52 = intState5;
                n6 = 220;
            
                {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l4;
                    objectArray3[0] = n6;
                    guiGraphicsExtractor3.fill(n10, n9, n8, n7, intState52.g(objectArray3));
                    guiGraphicsExtractor = guiGraphicsExtractor2;
                    n5 = 0;
                    n4 = 0;
                    n3 = 168;
                    n2 = 70;
                    if (!bl) break block16;
                }
                n = -1;
                break block17;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l4;
            objectArray4[0] = 255;
            n = intState5.g(objectArray4);
        }
        guiGraphicsExtractor.outline(n5, n4, n3, n2, n);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = l2;
        objectArray5[1] = 160;
        objectArray5[0] = ZkmStringPool.a("\u00fd", (Object)dataRecord8.b.getHoverName(), (long)-2124945190114105419L, (long)l3);
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-2138222297177356112L, (long)l3);
        guiGraphicsExtractor2.text(InventoryTweaks.l.font, (String)((Object)callSite), 4, 3, -1, true);
        ItemStack[] itemStackArray = new ItemStack[27];
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = itemStackArray;
        objectArray6[1] = dataRecord8.b;
        objectArray6[0] = l;
        ItemComponent3.a(objectArray6);
        for (int i = 0; i < itemStackArray.length; ++i) {
            boolean bl;
            int n11 = 3 + i % 9 * 18;
            int n12 = 14 + i / 9 * 18;
            ItemStack itemStack = itemStackArray[i];
            
            
            bl = itemStack.isEmpty();
        
        
            {
                if (bl) continue;
            }
            guiGraphicsExtractor2.item(itemStack, n11, n12);
            guiGraphicsExtractor2.itemDecorations(InventoryTweaks.l.font, itemStack, n11, n12);
        }
        
        if (dataRecord8.h) {
            guiGraphicsExtractor2.fill(0, 0, 168, 70, -1609560048);
        }
    
        guiGraphicsExtractor2.pose().popMatrix();
    }

    private String a(Object[] objectArray) {
        int n;
        String string = (String)objectArray[0];
        int n2 = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        l = X ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-4859748354393571679L, (long)l);
        
        if (InventoryTweaks.l.font.width(string) <= n2) {
            return string;
        }
    
        String string2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mA.a>";
        for (n = string.length(); n > 0; --n) {
            
            if (InventoryTweaks.l.font.width(string.substring(0, n) + string2) <= n2) break;
            if (callSite != null) continue;
            if (l < 0L) break;
            break;
        
        }
        return string.substring(0, n) + string2;
    }

    private void f(Object[] objectArray) {
        this.N.clear();
        this.O.a(new Object[0]);
        this.P = null;
        this.Q = 0L;
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(ModuleState3 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [30[CATCHBLOCK]], but top level block is 9[TRYBLOCK]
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] var1_1) {
        block23: {
            block24: {
                var2_2 = (AbstractContainerMenu)var1_1[0];
                var3_3 = (Long)var1_1[1];
                v0 = var3_3 = InventoryTweaks.X ^ var3_3;
                var5_4 = v0 ^ 115497763818749L;
                var7_5 = v0 ^ 57084438354732L;
                var9_6 = v0 ^ 73899489610955L;
                var11_7 = v0 ^ 33770373526712L;
                v1 = new Object[2];
                v1[1] = var9_6;
                v1[0] = 9;
                var14_8 = ClientComponent121.a(v1);
                var13_9 = ZkmStringPool.a("r", (long)1785359488329210601L, (long)var3_3);
                
                v2 = this;
            
                {
                    if (v2.D.a() != HotBarInventoryMode.Both) break block23;
                }
                
                
                v5 = new Object[1];
                v5[0] = var11_7;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)1990519154138226919L, (long)var3_3) == false) break block24;
            
                v7 = new Object[5];
                v7[4] = var5_4;
                v7[3] = false;
                v7[2] = var14_8;
                v7[1] = 0;
                v7[0] = var2_2;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)1912617118058215405L, (long)var3_3);
                return;
            
            }
            var23_10 = var14_8;
            var22_11 = var2_2;
            var21_12 = this;
            BozeTaskHelper.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$steal$0(net.minecraft.world.inventory.AbstractContainerMenu int ), ()V)((InventoryTweaks)var21_12, (AbstractContainerMenu)var22_11, (int)var23_10)});
            return;
        }
        var15_13 = var14_8;
        if (this.D.a() == HotBarInventoryMode.HotBar) {
            var16_14 = var15_13 + 27;
            var17_15 = var15_13 + 36;
        } else {
            var16_14 = var15_13;
            var17_15 = var15_13 + 27;
        }
        v10 = new Object[6];
        v10[5] = var17_15;
        v10[4] = var16_14;
        v10[3] = var7_5;
        v10[2] = var14_8;
        v10[1] = 0;
        v10[0] = var2_2;
        var18_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)1828482699068238719L, (long)var3_3);
        
        if (var18_16.isEmpty()) {
            return;
        }
    
        
        v12 = new Object[1];
        v12[0] = var11_7;
        v13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)1990519154138226919L, (long)var3_3);
    
        if (v13 == false) ** GOTO lbl97
        var19_17 = var18_16.iterator();
        while (var19_17.hasNext()) {
            var20_18 = (Integer)var19_17.next();
            
            this.N.add(new DataRecord6(var20_18, QuickMoveThrowMode.Pickup));
        
        }
        
        return;
lbl97:
        // 1 sources

        v16 = this;
    
        var26_19 = var18_16;
        var25_20 = var2_2;
        var24_21 = v16;
        BozeTaskHelper.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$steal$1(net.minecraft.world.inventory.AbstractContainerMenu java.util.List ), ()V)((InventoryTweaks)var24_21, (AbstractContainerMenu)var25_20, (List)var26_19)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void x(Object[] var1_1) {
        block15: {
            block14: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (AbstractContainerMenu)var1_1[1];
                v0 = var2_2 = InventoryTweaks.X ^ var2_2;
                var5_4 = v0 ^ 60233889122132L;
                var7_5 = v0 ^ 31839404951394L;
                var9_6 = v0 ^ 71974653132561L;
                v1 = new Object[2];
                v1[1] = var7_5;
                v1[0] = 9;
                var12_7 = ClientComponent121.a(v1);
                var11_8 = ZkmStringPool.a("r", (long)-3211205906230177472L, (long)var2_2);
                
                if (this.E.a() == HotBarInventoryMode.HotBar) {
                }
                ** GOTO lbl25
            
                var13_9 = var12_7 + 27;
                var14_10 = var12_7 + 36;
                
                break block14;
lbl25:
                // 1 sources

                v3 = this.E.a();
                v4 = HotBarInventoryMode.Inventory;
            
                if (v3 == v4) {
                    var13_9 = var12_7;
                    var14_10 = var12_7 + 27;
                } else {
                    var13_9 = var12_7;
                    var14_10 = var12_7 + 36;
                }
            }
            var15_11 = var4_3 instanceof ShulkerBoxMenu;
            
            v6 = this;
        
            {
                v10 = new Object[1];
                v10[0] = var9_6;
                if (ZkmStringPool.a("\u00fd", (Object)v6, (Object)v10, (long)-3443317075568039090L, (long)var2_2) == false) break block15;
            }
            v11 = new Object[5];
            v11[4] = var5_4;
            v11[3] = var15_11;
            v11[2] = var14_10;
            v11[1] = var13_9;
            v11[0] = var4_3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-3376674007015277500L, (long)var2_2);
            return;
        }
        var20_12 = var15_11;
        var19_13 = var14_10;
        var18_14 = var13_9;
        var17_15 = var4_3;
        var16_16 = this;
        BozeTaskHelper.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$dump$0(net.minecraft.world.inventory.AbstractContainerMenu int int boolean ), ()V)((InventoryTweaks)var16_16, (AbstractContainerMenu)var17_15, (int)var18_14, (int)var19_13, (boolean)var20_12)});
    }

    /*
     * Exception decompiling
     */
    public void y(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [38[CATCHBLOCK], 39[CATCHBLOCK]], but top level block is 5[TRYBLOCK]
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

    public void z(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        long l2 = l = X ^ l;
        long l3 = l2 ^ 0x4EF697831333L;
        long l4 = l2 ^ 0x73EB0A500C17L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        if (!ClientComponent80.a(objectArray2)) {
            return;
        }
    
        InventoryMenu inventoryMenu = InventoryTweaks.l.player.inventoryMenu;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = 9;
        int n2 = ClientComponent121.a(objectArray3);
        int n3 = n = n2 + 36;
        int n4 = n2;
        InventoryMenu inventoryMenu2 = inventoryMenu;
        InventoryTweaks inventoryTweaks = this;
        BozeTaskHelper.b(new Object[]{() -> inventoryTweaks.lambda$dropInventory$0((AbstractContainerMenu)inventoryMenu2, n4, n3)});
    }

    /*
     * Exception decompiling
     */
    private void A(Object[] var1_1) {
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
    private void B(Object[] var1_1) {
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
    private void C(Object[] var1_1) {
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
    private List d(Object[] var1_1) {
        block73: {
            block71: {
                block72: {
                    var6_2 = (AbstractContainerMenu)var1_1[0];
                    var4_3 = (Integer)var1_1[1];
                    var5_4 = (Integer)var1_1[2];
                    var7_5 = (Long)var1_1[3];
                    var3_6 = (Integer)var1_1[4];
                    var2_7 = (Integer)var1_1[5];
                    var7_5 = InventoryTweaks.X ^ var7_5;
                    var10_8 = new ArrayList<Integer>();
                    var9_9 = ZkmStringPool.a("r", (long)1230836619749053243L, (long)var7_5);
                    var11_10 = Math.max(0, Math.min(var2_7, var6_2.slots.size()) - var3_6);
                    
                    v0 = var11_10;
                    if (var9_9 == null) break block71;
                
                    {
                        if (v0 != 0) break block72;
                        return var10_8;
                    }
                }
                v0 = var11_10;
            }
            var12_11 = new ItemStack[v0];
            for (var13_12 = 0; var13_12 < var11_10; ++var13_12) {
                
                var12_11[var13_12] = var6_2.getSlot(var3_6 + var13_12).getItem().copy();
                if (var7_5 >= 0L && var9_9 != null) {
                    continue;
                }
                break block73;
            
            }
            var13_12 = var4_3;
        }
        while (true) {
            block74: {
                block84: {
                    block85: {
                        block76: {
                            block82: {
                                block83: {
                                    block81: {
                                        block77: {
                                            block75: {
                                                
                                                v4 = var13_12;
                                                v5 = var5_4;
                                                if (var7_5 > 0L) {
                                                    if (v4 >= v5) break block74;
                                                    v4 = var13_12;
                                                    v5 = var6_2.slots.size();
                                                }
                                                if (v4 >= v5) break block74;
                                            
                                                var14_13 = var6_2.getSlot(var13_12);
                                                
                                                v7 = var14_13;
                                                if (var9_9 == null) break block75;
                                            
                                                {
                                                    if (!v7.hasItem()) break block76;
                                                }
                                                v7 = var14_13;
                                            }
                                            var15_14 = v7.getItem();
                                            var16_15 = var15_14.getCount();
                                            var17_16 = var15_14.getMaxStackSize();
                                            var18_17 = new ArrayList<Integer>();
                                            for (var19_18 = 0; var19_18 < var11_10; ++var19_18) {
                                                block79: {
                                                    block80: {
                                                        block78: {
                                                            
                                                            v10 = var16_15;
                                                            v11 = var9_9;
                                                            if (var7_5 >= 0L) {
                                                                if (v11 == null) break block77;
                                                            }
                                                            ** GOTO lbl86
                                                        
                                                            {
                                                                v11 = var9_9;
lbl86:
                                                                // 2 sources

                                                                if (v11 == null) break block77;
                                                                if (v10 <= 0) break;
                                                            }
                                                            v16 = var12_11[var19_18].isEmpty();
                                                            v17 = var9_9;
                                                            if (var7_5 < 0L) ** GOTO lbl97
                                                            if (v17 != null) {
                                                                if (v16 != 0 && var7_5 > 0L) continue;
                                                                v16 = ItemStack.isSameItemSameComponents((ItemStack)var12_11[var19_18], (ItemStack)var15_14);
                                                            }
                                                            
                                                            if (var7_5 < 0L) break block78;
                                                            v17 = var9_9;
lbl97:
                                                            // 2 sources

                                                            if (v17 == null) break block78;
                                                        
                                                            {
                                                                if (v16 == 0) continue;
                                                            }
                                                            v16 = var12_11[var19_18].getCount();
                                                        }
                                                        
                                                        if (var7_5 < 0L) break block79;
                                                        v20 = var17_16;
                                                        if (var9_9 == null) break block80;
                                                    
                                                        {
                                                            if (v16 >= v20) continue;
                                                        }
                                                        v23 = var17_16 - var12_11[var19_18].getCount();
                                                        v20 = var16_15;
                                                    }
                                                    v16 = Math.min(v23, v20);
                                                }
                                                var20_19 = v16;
                                                var12_11[var19_18].grow(var20_19);
                                                var16_15 -= var20_19;
                                                var18_17.add(var3_6 + var19_18);
                                                if (var9_9 != null) continue;
                                            }
                                            if (var7_5 >= 0L) {
                                                v10 = var19_18 = 0;
                                            }
                                        }
                                        while (var19_18 < var11_10) {
                                            block87: {
                                                block86: {
                                                    
                                                    v24 = var16_15;
                                                    v25 = var9_9;
                                                    if (var7_5 > 0L) {
                                                        if (v25 == null) break block81;
                                                    }
                                                    ** GOTO lbl152
                                                
                                                    {
                                                        v25 = var9_9;
lbl152:
                                                        // 2 sources

                                                        if (var7_5 < 0L) ** GOTO lbl177
                                                        if (v25 == null) break block81;
                                                        if (v24 <= 0) break;
                                                    }
                                                    v30 = var12_11[var19_18].isEmpty();
                                                    if (var9_9 == null) break block86;
                                                    if (v30 == 0 && var7_5 > 0L) break block87;
                                                    v30 = Math.min(var17_16, var16_15);
                                                }
                                                var20_19 = v30;
                                                var21_20 = var15_14.copy();
                                                var21_20.setCount(var20_19);
                                                var12_11[var19_18] = var21_20;
                                                var16_15 -= var20_19;
                                                var18_17.add(var3_6 + var19_18);
                                            }
                                            ++var19_18;
                                            if (var9_9 != null) continue;
                                        }
                                        v31 = var18_17;
                                        if (var7_5 < 0L) return v31;
                                        v24 = (int)v31.isEmpty();
                                    }
                                    
                                    if (var7_5 <= 0L) break block82;
                                    v25 = var9_9;
lbl177:
                                    // 2 sources

                                    if (v25 == null) break block82;
                                    if (v24 == 0) break block83;
                                
                                    if (var7_5 >= 0L) break block76;
                                }
                                
                                var10_8.add(var13_12);
                                var10_8.addAll(var18_17);
                                v33 = var9_9;
                                if (var7_5 <= 0L) break block84;
                                if (v33 == null) break block85;
                                v24 = var16_15;
                            
                            }
                            
                            if (var7_5 > 0L && v24 > 0) {
                                v24 = (int)var10_8.add(var13_12);
                            }
                        
                        }
                        ++var13_12;
                    }
                    v33 = var9_9;
                }
                if (v33 != null) continue;
            }
            if (var7_5 >= 0L) break;
        }
        v31 = var10_8;
        return v31;
    }

    /*
     * Unable to fully structure code
     */
    private void D(Object[] var1_1) {
        var4_2 = (AbstractContainerMenu)var1_1[0];
        var2_3 = (Long)var1_1[1];
        var5_4 = (List)var1_1[2];
        var6_5 = (var2_3 = InventoryTweaks.X ^ var2_3) ^ 71289206505664L;
        var9_6 = var5_4.iterator();
        var8_7 = ZkmStringPool.a("r", (long)5470149526191344070L, (long)var2_3);
        while (var9_6.hasNext()) {
            block12: {
                var10_8 = (Integer)var9_6.next();
                var11_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5265314344836996924L, (long)var2_3);
                try {
                    if (var2_3 <= 0L) break block12;
                    v0 = var11_9;
                    if (var8_7 != null) {
                        if (v0 <= 0) break block12;
                    }
                    ** GOTO lbl23
                }
                catch (InterruptedException v1) {
                    throw ZkmStringPool.a("r", (Object)v1, (long)5197243432984945686L, (long)var2_3);
                }
                try {
                    v0 = var11_9;
lbl23:
                    // 2 sources

                    Thread.sleep((long)v0);
                }
                catch (InterruptedException var12_10) {
                    // empty catch block
                }
            }
            try {
                if (InventoryTweaks.l.gui.screen() == null) break;
            }
            catch (InterruptedException v2) {
                try {
                    throw ZkmStringPool.a("r", (Object)v2, (long)5197243432984945686L, (long)var2_3);
                }
                catch (InterruptedException v3) {
                    throw ZkmStringPool.a("r", (Object)v3, (long)5197243432984945686L, (long)var2_3);
                }
            }
            v4 = new Object[1];
            v4[0] = var6_5;
            if (!ClientComponent80.a(v4)) {
                break;
            }
            InventoryTweaks.l.gameMode.handleContainerInput(var4_2.containerId, var10_8, 0, ContainerInput.PICKUP, (Player)InventoryTweaks.l.player);
            if (var8_7 != null) continue;
        }
    }

    /*
     * Exception decompiling
     */
    private void E(Object[] var1_1) {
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
    private void F(Object[] var1_1) {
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

    private int d(Object[] objectArray) {
        return (int)(this.z.e(new Object[0]) * 50.0);
    }

    private /* synthetic */ void lambda$dropInventory$0(AbstractContainerMenu abstractContainerMenu, int n, int n2) {
        long l = X ^ 0x6832DC811AEAL;
        long l2 = l ^ 0x6524C1F9E75L;
        Object[] objectArray = new Object[5];
        objectArray[4] = false;
        objectArray[3] = n2;
        objectArray[2] = n;
        objectArray[1] = l2;
        objectArray[0] = abstractContainerMenu;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8220966798696888693L, (long)l);
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = true;
        objectArray2[3] = 9;
        objectArray2[2] = 5;
        objectArray2[1] = l2;
        objectArray2[0] = abstractContainerMenu;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8220966798696888693L, (long)l);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = false;
        objectArray3[3] = 46;
        objectArray3[2] = 45;
        objectArray3[1] = l2;
        objectArray3[0] = abstractContainerMenu;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8220966798696888693L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$drop$0(AbstractContainerMenu abstractContainerMenu, int n, int n2, boolean bl, boolean bl2) {
        boolean bl3;
        long l;
        long l2;
        block7: {
            block8: {
                l2 = X ^ 0x5668F3F2137AL;
                l = l2 ^ 0x6630D24A5491L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8739929388046826342L, (long)l2);
                Object[] objectArray = new Object[4];
                objectArray[3] = l;
                objectArray[2] = n2;
                objectArray[1] = n;
                objectArray[0] = abstractContainerMenu;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8885991025164920587L, (long)l2);
                CallSite callSite2 = callSite;
                
                bl3 = bl;
                if (callSite2 == null) break block7;
            
                {
                    if (!bl3) break block8;
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l;
                objectArray2[2] = 9;
                objectArray2[1] = 5;
                objectArray2[0] = abstractContainerMenu;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8885991025164920587L, (long)l2);
            }
            bl3 = bl2;
        }
        
        if (!bl3) return;
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = 46;
        objectArray[1] = 45;
        objectArray[0] = abstractContainerMenu;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8885991025164920587L, (long)l2);
        return;
    
    }

    private /* synthetic */ void lambda$dump$0(AbstractContainerMenu abstractContainerMenu, int n, int n2, boolean bl) {
        long l = X ^ 0x312CE6BE9C19L;
        long l2 = l ^ 0x6B26ADEA5454L;
        Object[] objectArray = new Object[5];
        objectArray[4] = bl;
        objectArray[3] = l2;
        objectArray[2] = n2;
        objectArray[1] = n;
        objectArray[0] = abstractContainerMenu;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)727684312344879566L, (long)l);
    }

    private /* synthetic */ void lambda$steal$1(AbstractContainerMenu abstractContainerMenu, List list) {
        long l = X ^ 0x4AB62AA505C0L;
        long l2 = l ^ 0x562D65FF4918L;
        Object[] objectArray = new Object[3];
        objectArray[2] = list;
        objectArray[1] = l2;
        objectArray[0] = abstractContainerMenu;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7953496319098049091L, (long)l);
    }

    private /* synthetic */ void lambda$steal$0(AbstractContainerMenu abstractContainerMenu, int n) {
        long l = X ^ 0xD6129D34ACBL;
        long l2 = l ^ 0x576B62878286L;
        Object[] objectArray = new Object[5];
        objectArray[4] = false;
        objectArray[3] = l2;
        objectArray[2] = n;
        objectArray[1] = 0;
        objectArray[0] = abstractContainerMenu;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2536796203503503588L, (long)l);
    }

    private static /* synthetic */ boolean lambda$getShulkerPreviews$0(int n, DataRecord8 dataRecord8) {
        double d;
        block2: {
            block3: {
                long l = X ^ 0x7C65DEB1CF5AL;
                CallSite callSite = ZkmStringPool.a("r", (long)6527301949509540026L, (long)l);
                
                double d2 = dataRecord8.c - (double)n;
                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite == null) break block2;
                if (d < 0) break block3;
            
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    static {
        X = 37897637499646L;
        ab = new HashMap(13);
        x = new InventoryTweaks();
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

