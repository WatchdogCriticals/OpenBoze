/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntArrayMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.ObjectIntBiConsumer
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.Holder
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.contents.TranslatableContents
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.inventory.ChestMenu
 *  net.minecraft.world.inventory.InventoryMenu
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.HoeItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.ShovelItem
 *  net.minecraft.world.item.TridentItem
 *  net.minecraft.world.item.equipment.Equippable
 *  net.minecraft.world.phys.Vec2
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.WhitelistBlacklistMode2;
import dev.boze.client.gui.components.ClientComponent121;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.StringListOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState3;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.ObjectIntBiConsumer;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ChestStealer
extends Module {
    public static final ChestStealer x;
    private final ToggleOption y;
    private final ToggleOption z;
    private final SliderOption A;
    private final RangeSliderOption B;
    private final SliderOption C;
    private final SliderOption D;
    private final SliderOption E;
    private final ToggleOption F;
    private final ModeOption G;
    public final StringListOption H;
    private final LongState16 I;
    private boolean J;
    private Vec2 K;
    private long L;
    private static final long M;
    private static final Map P;
    private static final long Q;

    public ChestStealer() {
        long l;
        long l2 = l = M ^ 0x110AD11ABB58L;
        long l3 = l2 ^ 0x7FFC262D6C3L;
        long l4 = l2 ^ 0x2FA4EED57AB9L;
        long l5 = l2 ^ 0x6DE1CCE6A1A9L;
        super("ChestStealer", "Steals items from chests", HudGraphMode.Legit, l5);
        this.y = new ToggleOption("Smart", false, "Steal only items that are better than yours");
        this.z = new ToggleOption("Durability", false, l4, "Prioritize items with higher durability", (OptionBase)this.y);
        this.A = new SliderOption("SuccessRate", 1.0, 0.0, 1.0, 0.01, "Chance of stealing an item");
        this.B = new RangeSliderOption("Delay", new double[]{2.0, 5.0}, 0.0, 20.0, 0.01, "Delay between stealing items");
        this.C = new SliderOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Random stealing delay");
        this.D = new SliderOption("InitialDelay", 2.0, 0.0, 20.0, 0.01, "Initial delay before stealing items");
        this.E = new SliderOption("FinalDelay", 2.0, 0.0, 20.0, 0.01, "Delay after stealing before closing the chest");
        this.F = new ToggleOption("IgnoreNamed", false, "Don't steal from containers with custom names");
        this.G = new ModeOption("Filter", WhitelistBlacklistMode2.Off, "Chest name filter\n'.cheststealer add <name>' - Add a chest name to the filter\n'.cheststealer del <name>' - Remove a chest name from the filter\n'.cheststealer clear' - Clear the chest name filter\n'.cheststealer list' - List all chest names in the filter\n");
        this.H = new StringListOption("List", l3, "Chest name filter list", this.G);
        this.I = new LongState16();
        this.J = true;
        this.K = null;
        this.L = 0L;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.J = true;
        this.K = null;
        this.L = 0L;
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(ModuleState3 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean a(Object[] objectArray) {
        Component component;
        CallSite callSite;
        long l;
        block9: {
            Component component2;
            block10: {
                l = (Long)objectArray[0];
                component2 = (Component)objectArray[1];
                l = M ^ l;
                callSite = ZkmStringPool.a("r", (long)-5024482919057831851L, (long)l);
                
                component = component2;
                if (callSite == false) break block9;
            
                if (ZkmStringPool.a("\u00fd", (Object)component, (long)-5156518137715392804L, (long)l).isEmpty()) break block10;
                return true;
            }
            component = component2;
        }
        CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)component, (long)-4929598599965181973L, (long)l);
        
        boolean bl = callSite2 instanceof TranslatableContents;
        if (callSite == false) return bl;
        if (!bl) return true;
    
        TranslatableContents translatableContents = (TranslatableContents)callSite2;
        
        if (((String)((Object)ZkmStringPool.a("\u00fd", (Object)translatableContents, (long)-4935406219505888089L, (long)l))).startsWith("<UNRESOLVED_ZKM_STRING:dev/boze/client/lX.a>")) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] var0) {
        block13: {
            block14: {
                block12: {
                    block11: {
                        var5_1 = (Slot)var0[0];
                        var2_2 = (List)var0[1];
                        var1_3 = (Boolean)var0[2];
                        var3_4 = (Long)var0[3];
                        var6_5 = (var3_4 = ChestStealer.M ^ var3_4) ^ 20891831339638L;
                        var9_6 = new ArrayList<Slot>(var2_2);
                        var9_6.remove(var5_1);
                        v0 = ZkmStringPool.a("r", (long)-806045252742084928L, (long)var3_4);
                        var13_7 = var5_1;
                        var9_6.removeIf((Predicate<Slot>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$hasBetterEquivalent$0(net.minecraft.world.inventory.Slot net.minecraft.world.inventory.Slot ), (Lnet/minecraft/world/inventory/Slot;)Z)((Slot)var13_7));
                        var8_8 = v0;
                        var14_9 = var5_1;
                        var10_10 = var9_6.stream().map((Function<Slot, ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, getItem(), (Lnet/minecraft/world/inventory/Slot;)Lnet/minecraft/world/item/ItemStack;)()).distinct().filter((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$hasBetterEquivalent$1(net.minecraft.world.inventory.Slot net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)((Slot)var14_9)).toList();
                        
                        v1 = ChestStealer.l.player;
                        if (var8_8 == false) break block11;
                    
                        {
                            if (v1 == null) break block12;
                        }
                        v1 = ChestStealer.l.player;
                    }
                    v4 = v1.inventoryMenu;
                    break block14;
                }
                v4 = null;
            }
            var11_11 = ClientComponent121.a(new Object[]{v4}).stream().filter((Predicate<Slot>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, hasItem(), (Lnet/minecraft/world/inventory/Slot;)Z)()).toList();
            var12_12 = new ArrayList<ItemStack>();
            
            var12_12.addAll(var10_10);
            var12_12.addAll(var11_11.stream().map((Function<Slot, ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, getItem(), (Lnet/minecraft/world/inventory/Slot;)Lnet/minecraft/world/item/ItemStack;)()).toList());
            v5 = new Object[4];
            v5[3] = var1_3;
            v5[2] = var12_12;
            v5[1] = var5_1.getItem();
            v5[0] = var6_5;
            v6 = ZkmStringPool.a("r", (Object)v5, (long)-636905385167770167L, (long)var3_4);
            v7 = var8_8;
            if (var3_4 >= 0L) {
                if (v7 != false) break block13;
            }
            ** GOTO lbl61
        
            {
                v7 = ZkmStringPool.a("r", (long)-749546871706472943L, (long)var3_4);
lbl61:
                // 2 sources

                ZkmStringPool.a("r", (boolean)(v7 == false), (long)-772738222182107193L, (long)var3_4);
            }
        }
        return (boolean)v6;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean c(Object[] objectArray) {
        InventoryMenu inventoryMenu;
        Slot slot;
        block12: {
            InventoryMenu inventoryMenu2;
            block13: {
                InventoryMenu inventoryMenu3;
                CallSite callSite;
                long l;
                block14: {
                    block11: {
                        LocalPlayer localPlayer;
                        block10: {
                            l = (Long)objectArray[0];
                            slot = (Slot)objectArray[1];
                            l = M ^ l;
                            callSite = ZkmStringPool.a("r", (long)-7441273603895629141L, (long)l);
                            
                            localPlayer = ChestStealer.l.player;
                            if (callSite == false) break block10;
                        
                            {
                                if (localPlayer == null) break block11;
                            }
                            localPlayer = ChestStealer.l.player;
                        }
                        inventoryMenu3 = localPlayer.inventoryMenu;
                        break block14;
                    }
                    inventoryMenu3 = null;
                }
                inventoryMenu2 = inventoryMenu3;
                
                inventoryMenu = inventoryMenu2;
                if (callSite == false) break block12;
            
                {
                    if (inventoryMenu != null) break block13;
                    return false;
                }
            }
            inventoryMenu = inventoryMenu2;
        }
        Slot slot3 = slot;
        return inventoryMenu.slots.stream().filter(Slot::isActive).anyMatch(slot2 -> {
            boolean bl;
            long l = M ^ 0x1B53CA1B901FL;
            CallSite callSite = ZkmStringPool.a("r", (long)5552770420876293285L, (long)l);
            
            bl = slot2.hasItem();
            if (callSite != false) return bl;
        
            {
                if (!bl) return true;
                if (!ItemStack.isSameItemSameComponents((ItemStack)slot2.getItem(), (ItemStack)slot3.getItem())) return false;
            }
            
            
            if (slot2.getItem().getCount() >= slot2.getItem().getMaxStackSize()) return false;
            return true;
        
        
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float a(Object[] var0) {
        block29: {
            block28: {
                block26: {
                    block27: {
                        block24: {
                            block25: {
                                var1_1 = (ItemStack)var0[0];
                                var2_2 = (Long)var0[1];
                                v0 = var2_2 = ChestStealer.M ^ var2_2;
                                v1 = v0 ^ 47576601977345L;
                                var4_3 = (int)(v1 >>> 48);
                                var5_4 = (int)(v1 << 16 >>> 32);
                                var6_5 = (int)(v1 << 48 >>> 48);
                                var7_6 = v0 ^ 20318279226151L;
                                var9_7 = ZkmStringPool.a("r", (long)3265721336405021944L, (long)var2_2);
                                
                                v2 = var1_1.is(ItemTags.MINING_ENCHANTABLE);
                                if (var9_7 != false) break block24;
                            
                                {
                                    if (!v2) break block25;
                                    return var1_1.getMaxDamage();
                                }
                            }
                            v2 = var1_1.is(ItemTags.ARMOR_ENCHANTABLE);
                        }
                        
                        v5 = var9_7;
                        if (var2_2 > 0L) {
                            if (v5 != false) break block26;
                        }
                        ** GOTO lbl51
                    
                        {
                            if (!v2) break block27;
                        }
                        v8 = new Object[5];
                        v8[4] = (int)((char)var6_5);
                        v8[3] = false;
                        v8[2] = var5_4;
                        v8[1] = var1_1;
                        v8[0] = (int)((short)var4_3);
                        return (float)ZkmStringPool.a("r", (Object)v8, (long)3387947570515966320L, (long)var2_2);
                    }
                    v2 = var1_1.is(ItemTags.SWORDS);
                }
                
                v5 = var9_7;
lbl51:
                // 2 sources

                if (var2_2 >= 0L) {
                    if (v5 != false) break block28;
                }
                ** GOTO lbl66
            
                {
                    if (v2) ** GOTO lbl78
                }
                v2 = var1_1.getItem() instanceof MaceItem;
            }
            
            if (var2_2 <= 0L) break block29;
            v5 = var9_7;
lbl66:
            // 2 sources

            if (v5 != false) break block29;
        
            {
                if (v2) ** GOTO lbl78
            }
            v2 = var1_1.getItem() instanceof TridentItem;
        }
        
        if (v2 == false) return 0.0f;
lbl78:
        // 3 sources

        v13 = new Object[4];
        v13[3] = var7_6;
        v13[2] = var1_1;
        v13[1] = ChestStealer.l.player;
        v13[0] = ChestStealer.l.player;
        return ClientComponent91.i(v13);
    
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean d(Object[] var0) {
        block88: {
            block89: {
                block86: {
                    block87: {
                        block84: {
                            block85: {
                                block82: {
                                    block83: {
                                        block80: {
                                            block81: {
                                                block78: {
                                                    block79: {
                                                        var1_1 = (Long)var0[0];
                                                        var4_2 = (ItemStack)var0[1];
                                                        var3_3 = (ItemStack)var0[2];
                                                        var1_1 = ChestStealer.M ^ var1_1;
                                                        var5_4 = ZkmStringPool.a("r", (long)7869012703567453988L, (long)var1_1);
                                                        
                                                        v0 = var4_2.is(ItemTags.SWORDS);
                                                        if (var5_4 == false) break block78;
                                                        if (!v0) break block79;
                                                        ** GOTO lbl15
                                                    
                                                    }
                                                    v0 = var4_2.getItem() instanceof AxeItem;
                                                }
                                                
                                                v2 = var5_4;
lbl38:
                                                // 2 sources

                                                if (v2 == false) break block80;
                                                if (!v0) break block81;
                                                ** GOTO lbl44
                                            
                                            }
                                            v0 = var4_2.is(ItemTags.PICKAXES);
                                        }
                                        
                                        v7 = var5_4;
lbl67:
                                        // 2 sources

                                        if (v7 == false) break block82;
                                        if (!v0) break block83;
                                        ** GOTO lbl73
                                    
                                    }
                                    v0 = var4_2.getItem() instanceof HoeItem;
                                }
                                
                                v12 = var5_4;
lbl96:
                                // 2 sources

                                if (v12 == false) break block84;
                                if (!v0) break block85;
                                ** GOTO lbl102
                            
                            }
                            v0 = var4_2.getItem() instanceof ShovelItem;
                        }
                        
                        v17 = var5_4;
lbl125:
                        // 2 sources

                        if (v17 == false) break block86;
                        if (!v0) break block87;
                        ** GOTO lbl131
                    
                    }
                    
                    v25 = var4_2;
                    if (var5_4 == false) break block88;
                    v0 = v25.is(ItemTags.ARMOR_ENCHANTABLE);
                
                }
                
                if (!v0) break block89;
                v25 = var3_3;
                if (var1_1 < 0L || var5_4 == false) break block88;
                ** GOTO lbl164
            
            }
            v25 = var4_2;
        }
        
        if (v25.getItem() != var3_3.getItem()) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean e(Object[] var0) {
        var4_1 = (Long)var0[0];
        var3_2 = (ItemStack)var0[1];
        var2_3 = (List)var0[2];
        var1_4 = ((Boolean)var0[3]).booleanValue();
        v0 = var4_1 = ChestStealer.M ^ var4_1;
        var6_5 = v0 ^ 17867305653138L;
        var8_6 = v0 ^ 86192013074036L;
        var10_7 = v0 ^ 24623585972371L;
        var12_8 = v0 ^ 122476462507920L;
        v1 = new Object[2];
        v1[1] = var10_7;
        v1[0] = var3_2;
        var15_9 = ZkmStringPool.a("r", (Object)v1, (long)-6354790415054216396L, (long)var4_1);
        v2 = ZkmStringPool.a("r", (long)-6414197851059232938L, (long)var4_1);
        var16_10 = new Object2IntArrayMap();
        v3 = new Object[3];
        v3[2] = var16_10;
        v3[1] = var12_8;
        v3[0] = var3_2;
        ItemHelper7.a(v3);
        var14_11 = v2;
        var17_12 = var2_3.iterator();
        block44: while (true) {
            v4 = var17_12.hasNext();
            while (v4 != 0) {
                block70: {
                    block71: {
                        block68: {
                            block67: {
                                block66: {
                                    block65: {
                                        block64: {
                                            block63: {
                                                block61: {
                                                    block62: {
                                                        block60: {
                                                            block59: {
                                                                block58: {
                                                                    block56: {
                                                                        block57: {
                                                                            var18_13 = (ItemStack)var17_12.next();
                                                                            
                                                                            v5 = new Object[3];
                                                                            v5[2] = var18_13;
                                                                            v5[1] = var3_2;
                                                                            v5[0] = var6_5;
                                                                            v6 /* !! */  = ZkmStringPool.a("r", (Object)v5, (long)-6557522351478668082L, (long)var4_1);
                                                                            v7 /* !! */  = var14_11;
                                                                            if (var4_1 > 0L) {
                                                                                if (v7 /* !! */  != false) return v6 /* !! */ ;
                                                                            }
                                                                            ** GOTO lbl52
                                                                        
                                                                            {
                                                                                v7 /* !! */  = var14_11;
lbl52:
                                                                                // 2 sources

                                                                                if (var4_1 < 0L) ** GOTO lbl63
                                                                                if (v7 /* !! */  != false) break block56;
                                                                                if (v6 /* !! */ ) break block57;
                                                                            }
                                                                            v4 = var14_11;
                                                                            if (var4_1 < 0L) continue;
                                                                            if (v4 == 0) continue block44;
                                                                        }
                                                                        v4 = var1_4;
                                                                    }
                                                                    
                                                                    v7 /* !! */  = var14_11;
lbl63:
                                                                    // 2 sources

                                                                    if (var4_1 > 0L) {
                                                                        if (v7 /* !! */  != false) break block58;
                                                                    }
                                                                    ** GOTO lbl83
                                                                
                                                                    {
                                                                        if (v4 == 0) break block59;
                                                                        v14 = var18_13;
                                                                        if (var14_11 != false) break block60;
                                                                    }
                                                                    v4 = v14.getDamageValue();
                                                                }
                                                                
                                                                block69: {
                                                                    if (var4_1 < 0L) break block69;
                                                                    v7 /* !! */  = (CallSite)var3_2.getDamageValue();
lbl83:
                                                                    // 2 sources

                                                                    if (v4 <= v7 /* !! */ ) break block59;
                                                                    v4 = var14_11;
                                                                }
                                                                if (var4_1 < 0L) continue;
                                                                if (v4 == 0) continue block44;
                                                            
                                                            }
                                                            v14 = var18_13;
                                                        }
                                                        v16 = new Object[2];
                                                        v16[1] = var10_7;
                                                        v16[0] = v14;
                                                        var19_14 = ZkmStringPool.a("r", (Object)v16, (long)-6354790415054216396L, (long)var4_1);
                                                        
                                                        v17 /* !! */  = var19_14 == var15_9 ? 0 : (var19_14 > var15_9 ? 1 : -1);
                                                        if (var14_11 != false) break block61;
                                                        if (v17 /* !! */  <= 0) break block62;
                                                    
                                                        v17 /* !! */  = (reference)true;
                                                        break block61;
                                                    }
                                                    v17 /* !! */  = (reference)false;
                                                }
                                                var20_15 /* !! */  = v17 /* !! */ ;
                                                v19 = var20_15 /* !! */ ;
                                                if (var4_1 < 0L) break block70;
                                                if (v19 == false) break block71;
                                                v20 = new Object[2];
                                                v20[1] = var18_13;
                                                v20[0] = var8_6;
                                                var21_16 = ItemHelper7.a(v20);
                                                
                                                v21 = var16_10.isEmpty();
                                                v22 = var14_11;
                                                if (var4_1 > 0L) {
                                                    if (v22 != false) break block63;
                                                }
                                                ** GOTO lbl137
                                            
                                                {
                                                    if (!v21) break block64;
                                                }
                                                v21 = var21_16.isEmpty();
                                            }
                                            
                                            v22 = var14_11;
lbl137:
                                            // 2 sources

                                            if (v22 != false) break block65;
                                            if (v21) break block64;
                                        
                                            v21 = true;
                                            break block65;
                                        }
                                        v21 = false;
                                    }
                                    var22_17 = v21;
                                    
                                    v26 = var16_10.isEmpty();
                                    v27 = var14_11;
                                    if (var4_1 >= 0L) {
                                        if (v27 != false) break block66;
                                    }
                                    ** GOTO lbl165
                                
                                    {
                                        if (!v26) break block67;
                                    }
                                    v26 = var21_16.isEmpty();
                                }
                                
                                v27 = var14_11;
lbl165:
                                // 2 sources

                                if (v27 != false) break block68;
                                if (!v26) break block67;
                            
                                v26 = true;
                                break block68;
                            }
                            v26 = false;
                        }
                        var23_18 = v26;
                        
                        v31 = var22_17;
                        if (var14_11 != false) return v31;
                    
                        {
                            if (v31 != false) return true;
                            v35 = var23_18;
                        }
                        if (v35) {
                            return true;
                        }
                        var24_19 = new AtomicBoolean(false);
                        
                        var26_21 = var24_19;
                        var25_20 = var21_16;
                        var16_10.forEach((ObjectIntBiConsumer)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;I)V, lambda$hasBetterEquivalent$2(it.unimi.dsi.fastutil.objects.Object2IntMap java.util.concurrent.atomic.AtomicBoolean net.minecraft.core.Holder int ), (Lnet/minecraft/core/Holder;I)V)((Object2IntMap)var25_20, (AtomicBoolean)var26_21));
                        if (var24_19.get()) {
                            return true;
                        }
                    
                    }
                    v19 = var14_11;
                }
                if (v19 == false) continue block44;
            }
            if (var4_1 > 0L) break;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ void lambda$hasBetterEquivalent$2(Object2IntMap object2IntMap, AtomicBoolean atomicBoolean, Holder holder, int n) {
        int n2;
        long l;
        block7: {
            l = M ^ 0x49C09AA7147AL;
            CallSite callSite = ZkmStringPool.a("r", (long)-3933272137907031872L, (long)l);
            
            n2 = object2IntMap.containsKey((Object)holder);
            if (callSite != false) break block7;
        
            {
                if (n2 == 0) return;
            }
            n2 = object2IntMap.getInt((Object)holder);
        }
        
        if (n2 >= n) return;
        atomicBoolean.set(true);
        return;
    
    }

    private static /* synthetic */ boolean lambda$hasBetterEquivalent$1(Slot slot, ItemStack itemStack) {
        boolean bl;
        long l = M ^ 0x62D0171079B2L;
        
        bl = itemStack != slot.getItem();
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$hasBetterEquivalent$0(Slot slot, Slot slot2) {
        return ItemStack.isSameItemSameComponents((ItemStack)slot.getItem(), (ItemStack)slot2.getItem());
    }

    private static /* synthetic */ boolean lambda$onScreenInput$1(Slot slot, List list) {
        boolean bl;
        block2: {
            block3: {
                long l = M ^ 0x3E4ACD0EF22EL;
                CallSite callSite = ZkmStringPool.a("r", (long)3195639729051459145L, (long)l);
                
                bl = slot.hasItem();
                if (callSite == false) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$onScreenInput$0(ChestMenu chestMenu, Slot slot, List list) {
        Object object;
        CallSite callSite;
        long l;
        block25: {
            long l2;
            block26: {
                long l3;
                block24: {
                    block23: {
                        long l4 = l = M ^ 0x2C7B2B3042C9L;
                        l2 = l4 ^ 0x616F9A0ADF38L;
                        l3 = l4 ^ 0x7266542EB353L;
                        callSite = ZkmStringPool.a("r", (long)-6928418110730181005L, (long)l);
                        
                        object = slot.hasItem();
                        if (callSite != false) break block23;
                    
                        {
                            if (object == 0) return 0 != 0;
                        }
                        object = slot.index;
                    }
                    
                    if (callSite != false) break block24;
                
                    {
                        if (object >= chestMenu.getContainer().getContainerSize()) return 0 != 0;
                    }
                    object = this.y.a();
                }
                
                if (callSite != false) break block25;
            
                {
                    if (object == 0) break block26;
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l3;
                    objectArray[2] = (boolean)this.z.a();
                    objectArray[1] = list;
                    objectArray[0] = slot;
                    if (ZkmStringPool.a("r", (Object)objectArray, (long)-7076949375216741415L, (long)l) != false) return 0 != 0;
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = slot;
            objectArray[0] = l2;
            object = ZkmStringPool.a("r", (Object)objectArray, (long)-7128048631904245508L, (long)l);
        }
        
        if (callSite != false) return (boolean)object;
        if (object == 0) return 0 != 0;
        return 1 != 0;
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        M = 12284936575805L;
        P = new HashMap(13);
        long l = M ^ 0x5A6C70BDD919L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -1557712036859794873L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                Q = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new ChestStealer();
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

