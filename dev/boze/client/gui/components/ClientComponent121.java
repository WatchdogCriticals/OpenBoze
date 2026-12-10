/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen
 *  net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen$ItemPickerMenu
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.animal.equine.AbstractChestedHorse
 *  net.minecraft.world.entity.animal.equine.Horse
 *  net.minecraft.world.entity.animal.equine.Llama
 *  net.minecraft.world.entity.animal.equine.SkeletonHorse
 *  net.minecraft.world.entity.animal.equine.ZombieHorse
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.AnvilMenu
 *  net.minecraft.world.inventory.BeaconMenu
 *  net.minecraft.world.inventory.BlastFurnaceMenu
 *  net.minecraft.world.inventory.BrewingStandMenu
 *  net.minecraft.world.inventory.CartographyTableMenu
 *  net.minecraft.world.inventory.ChestMenu
 *  net.minecraft.world.inventory.CraftingMenu
 *  net.minecraft.world.inventory.DispenserMenu
 *  net.minecraft.world.inventory.EnchantmentMenu
 *  net.minecraft.world.inventory.FurnaceMenu
 *  net.minecraft.world.inventory.GrindstoneMenu
 *  net.minecraft.world.inventory.HopperMenu
 *  net.minecraft.world.inventory.HorseInventoryMenu
 *  net.minecraft.world.inventory.InventoryMenu
 *  net.minecraft.world.inventory.LecternMenu
 *  net.minecraft.world.inventory.LoomMenu
 *  net.minecraft.world.inventory.MerchantMenu
 *  net.minecraft.world.inventory.ShulkerBoxMenu
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.inventory.SmithingMenu
 *  net.minecraft.world.inventory.SmokerMenu
 *  net.minecraft.world.inventory.StonecutterMenu
 *  net.minecraft.world.phys.Vec2
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.HandledScreenAccessor;
import dev.boze.client.mixin.MountScreenHandlerAccessor;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.stream.Collectors;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.animal.equine.AbstractChestedHorse;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.equine.SkeletonHorse;
import net.minecraft.world.entity.animal.equine.ZombieHorse;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.BeaconMenu;
import net.minecraft.world.inventory.BlastFurnaceMenu;
import net.minecraft.world.inventory.BrewingStandMenu;
import net.minecraft.world.inventory.CartographyTableMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.inventory.FurnaceMenu;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.inventory.HopperMenu;
import net.minecraft.world.inventory.HorseInventoryMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.LecternMenu;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.SmithingMenu;
import net.minecraft.world.inventory.SmokerMenu;
import net.minecraft.world.inventory.StonecutterMenu;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent121
implements MinecraftAccessor {
    private static final long a = 115018651866798L;
    private static final Map d = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int a(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        long l2;
        int n2;
        block157: {
            AbstractContainerMenu abstractContainerMenu;
            block158: {
                long l3;
                block155: {
                    block156: {
                        block153: {
                            block154: {
                                long l4;
                                block151: {
                                    block152: {
                                        long l5;
                                        block149: {
                                            block150: {
                                                long l6;
                                                block147: {
                                                    block148: {
                                                        long l7;
                                                        block145: {
                                                            block146: {
                                                                long l8;
                                                                block143: {
                                                                    block144: {
                                                                        long l9;
                                                                        block141: {
                                                                            block142: {
                                                                                long l10;
                                                                                block139: {
                                                                                    block140: {
                                                                                        long l11;
                                                                                        block137: {
                                                                                            block138: {
                                                                                                long l12;
                                                                                                block135: {
                                                                                                    block136: {
                                                                                                        long l13;
                                                                                                        block133: {
                                                                                                            block134: {
                                                                                                                long l14;
                                                                                                                block131: {
                                                                                                                    block132: {
                                                                                                                        long l15;
                                                                                                                        block129: {
                                                                                                                            block130: {
                                                                                                                                long l16;
                                                                                                                                block127: {
                                                                                                                                    block128: {
                                                                                                                                        block125: {
                                                                                                                                            block126: {
                                                                                                                                                block123: {
                                                                                                                                                    block124: {
                                                                                                                                                        long l17;
                                                                                                                                                        block121: {
                                                                                                                                                            block122: {
                                                                                                                                                                block119: {
                                                                                                                                                                    block120: {
                                                                                                                                                                        long l18;
                                                                                                                                                                        block117: {
                                                                                                                                                                            block118: {
                                                                                                                                                                                LocalPlayer localPlayer;
                                                                                                                                                                                long l19;
                                                                                                                                                                                block115: {
                                                                                                                                                                                    block116: {
                                                                                                                                                                                        n2 = (Integer)objectArray[0];
                                                                                                                                                                                        l2 = (Long)objectArray[1];
                                                                                                                                                                                        long l20 = l2 = a ^ l2;
                                                                                                                                                                                        l19 = l20 ^ 0xEAD3AB06E4L;
                                                                                                                                                                                        l17 = l20 ^ 0x6DAE3E7952D9L;
                                                                                                                                                                                        l5 = l20 ^ 0x113E701D6262L;
                                                                                                                                                                                        l4 = l20 ^ 0x315DDFFEB103L;
                                                                                                                                                                                        l8 = l20 ^ 0x609DBBDB856FL;
                                                                                                                                                                                        l15 = l20 ^ 0xB679B3B3784L;
                                                                                                                                                                                        l16 = l20 ^ 0x4737A62DF2C7L;
                                                                                                                                                                                        l12 = l20 ^ 0x87FE6A899A7L;
                                                                                                                                                                                        l11 = l20 ^ 0xA5840BD6A60L;
                                                                                                                                                                                        l = l20 ^ 0x2E276D70C90DL;
                                                                                                                                                                                        l6 = l20 ^ 0x23ABDACB7AE3L;
                                                                                                                                                                                        l10 = l20 ^ 0x432F8F54EB7L;
                                                                                                                                                                                        l9 = l20 ^ 0x7C5559C44086L;
                                                                                                                                                                                        l14 = l20 ^ 0x78170BAA2F02L;
                                                                                                                                                                                        l13 = l20 ^ 0x671A09466ABAL;
                                                                                                                                                                                        l7 = l20 ^ 0x70B4BE4C3C5DL;
                                                                                                                                                                                        l3 = l20 ^ 0x3B4674476D3CL;
                                                                                                                                                                                        l18 = l20 ^ 0x45CA0753A5C4L;
                                                                                                                                                                                        callSite = ZkmStringPool.a("r", (long)-4402045572323620088L, (long)l2);
                                                                                                                                                                                        
                                                                                                                                                                                        localPlayer = ClientComponent121.l.player;
                                                                                                                                                                                        if (callSite == null) break block115;
                                                                                                                                                                                    
                                                                                                                                                                                        {
                                                                                                                                                                                            if (localPlayer != null) break block116;
                                                                                                                                                                                            return -1;
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    localPlayer = ClientComponent121.l.player;
                                                                                                                                                                                }
                                                                                                                                                                                abstractContainerMenu = localPlayer.containerMenu;
                                                                                                                                                                                
                                                                                                                                                                                n = abstractContainerMenu instanceof InventoryMenu;
                                                                                                                                                                                if (callSite == null) break block117;
                                                                                                                                                                            
                                                                                                                                                                                {
                                                                                                                                                                                    if (n == 0) break block118;
                                                                                                                                                                                }
                                                                                                                                                                                Object[] objectArray2 = new Object[2];
                                                                                                                                                                                objectArray2[1] = l19;
                                                                                                                                                                                objectArray2[0] = n2;
                                                                                                                                                                                return ClientComponent121.b(objectArray2);
                                                                                                                                                                            }
                                                                                                                                                                            n = abstractContainerMenu instanceof CreativeModeInventoryScreen.ItemPickerMenu;
                                                                                                                                                                        }
                                                                                                                                                                        
                                                                                                                                                                        if (callSite == null) break block119;
                                                                                                                                                                    
                                                                                                                                                                        {
                                                                                                                                                                            if (n == 0) break block120;
                                                                                                                                                                        }
                                                                                                                                                                        Object[] objectArray3 = new Object[2];
                                                                                                                                                                        objectArray3[1] = l18;
                                                                                                                                                                        objectArray3[0] = n2;
                                                                                                                                                                        return ClientComponent121.c(objectArray3);
                                                                                                                                                                    }
                                                                                                                                                                    n = abstractContainerMenu instanceof ChestMenu;
                                                                                                                                                                }
                                                                                                                                                                
                                                                                                                                                                if (callSite == null) break block121;
                                                                                                                                                            
                                                                                                                                                                {
                                                                                                                                                                    if (n == 0) break block122;
                                                                                                                                                                }
                                                                                                                                                                Object[] objectArray4 = new Object[3];
                                                                                                                                                                objectArray4[2] = ((ChestMenu)abstractContainerMenu).getRowCount();
                                                                                                                                                                objectArray4[1] = n2;
                                                                                                                                                                objectArray4[0] = l8;
                                                                                                                                                                return ClientComponent121.d(objectArray4);
                                                                                                                                                            }
                                                                                                                                                            n = abstractContainerMenu instanceof CraftingMenu;
                                                                                                                                                        }
                                                                                                                                                        
                                                                                                                                                        if (callSite == null) break block123;
                                                                                                                                                    
                                                                                                                                                        {
                                                                                                                                                            if (n == 0) break block124;
                                                                                                                                                        }
                                                                                                                                                        Object[] objectArray5 = new Object[2];
                                                                                                                                                        objectArray5[1] = n2;
                                                                                                                                                        objectArray5[0] = l17;
                                                                                                                                                        return ClientComponent121.e(objectArray5);
                                                                                                                                                    }
                                                                                                                                                    n = abstractContainerMenu instanceof FurnaceMenu;
                                                                                                                                                }
                                                                                                                                                
                                                                                                                                                if (callSite == null) break block125;
                                                                                                                                            
                                                                                                                                                {
                                                                                                                                                    if (n == 0) break block126;
                                                                                                                                                }
                                                                                                                                                Object[] objectArray6 = new Object[2];
                                                                                                                                                objectArray6[1] = n2;
                                                                                                                                                objectArray6[0] = l16;
                                                                                                                                                return ClientComponent121.f(objectArray6);
                                                                                                                                            }
                                                                                                                                            n = abstractContainerMenu instanceof BlastFurnaceMenu;
                                                                                                                                        }
                                                                                                                                        
                                                                                                                                        if (callSite == null) break block127;
                                                                                                                                    
                                                                                                                                        {
                                                                                                                                            if (n == 0) break block128;
                                                                                                                                        }
                                                                                                                                        Object[] objectArray7 = new Object[2];
                                                                                                                                        objectArray7[1] = n2;
                                                                                                                                        objectArray7[0] = l16;
                                                                                                                                        return ClientComponent121.f(objectArray7);
                                                                                                                                    }
                                                                                                                                    n = abstractContainerMenu instanceof SmokerMenu;
                                                                                                                                }
                                                                                                                                
                                                                                                                                if (callSite == null) break block129;
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (n == 0) break block130;
                                                                                                                                }
                                                                                                                                Object[] objectArray8 = new Object[2];
                                                                                                                                objectArray8[1] = n2;
                                                                                                                                objectArray8[0] = l16;
                                                                                                                                return ClientComponent121.f(objectArray8);
                                                                                                                            }
                                                                                                                            n = abstractContainerMenu instanceof DispenserMenu;
                                                                                                                        }
                                                                                                                        
                                                                                                                        if (callSite == null) break block131;
                                                                                                                    
                                                                                                                        {
                                                                                                                            if (n == 0) break block132;
                                                                                                                        }
                                                                                                                        Object[] objectArray9 = new Object[2];
                                                                                                                        objectArray9[1] = n2;
                                                                                                                        objectArray9[0] = l15;
                                                                                                                        return ClientComponent121.g(objectArray9);
                                                                                                                    }
                                                                                                                    n = abstractContainerMenu instanceof EnchantmentMenu;
                                                                                                                }
                                                                                                                
                                                                                                                if (callSite == null) break block133;
                                                                                                            
                                                                                                                {
                                                                                                                    if (n == 0) break block134;
                                                                                                                }
                                                                                                                Object[] objectArray10 = new Object[2];
                                                                                                                objectArray10[1] = n2;
                                                                                                                objectArray10[0] = l14;
                                                                                                                return ClientComponent121.h(objectArray10);
                                                                                                            }
                                                                                                            n = abstractContainerMenu instanceof BrewingStandMenu;
                                                                                                        }
                                                                                                        
                                                                                                        if (callSite == null) break block135;
                                                                                                    
                                                                                                        {
                                                                                                            if (n == 0) break block136;
                                                                                                        }
                                                                                                        Object[] objectArray11 = new Object[2];
                                                                                                        objectArray11[1] = n2;
                                                                                                        objectArray11[0] = l13;
                                                                                                        return ClientComponent121.i(objectArray11);
                                                                                                    }
                                                                                                    n = abstractContainerMenu instanceof MerchantMenu;
                                                                                                }
                                                                                                
                                                                                                if (callSite == null) break block137;
                                                                                            
                                                                                                {
                                                                                                    if (n == 0) break block138;
                                                                                                }
                                                                                                Object[] objectArray12 = new Object[2];
                                                                                                objectArray12[1] = n2;
                                                                                                objectArray12[0] = l12;
                                                                                                return ClientComponent121.j(objectArray12);
                                                                                            }
                                                                                            n = abstractContainerMenu instanceof BeaconMenu;
                                                                                        }
                                                                                        
                                                                                        if (callSite == null) break block139;
                                                                                    
                                                                                        {
                                                                                            if (n == 0) break block140;
                                                                                        }
                                                                                        Object[] objectArray13 = new Object[2];
                                                                                        objectArray13[1] = l11;
                                                                                        objectArray13[0] = n2;
                                                                                        return ClientComponent121.k(objectArray13);
                                                                                    }
                                                                                    n = abstractContainerMenu instanceof AnvilMenu;
                                                                                }
                                                                                
                                                                                if (callSite == null) break block141;
                                                                            
                                                                                {
                                                                                    if (n == 0) break block142;
                                                                                }
                                                                                Object[] objectArray14 = new Object[2];
                                                                                objectArray14[1] = l10;
                                                                                objectArray14[0] = n2;
                                                                                return ClientComponent121.l(objectArray14);
                                                                            }
                                                                            n = abstractContainerMenu instanceof HopperMenu;
                                                                        }
                                                                        
                                                                        if (callSite == null) break block143;
                                                                    
                                                                        {
                                                                            if (n == 0) break block144;
                                                                        }
                                                                        Object[] objectArray15 = new Object[2];
                                                                        objectArray15[1] = n2;
                                                                        objectArray15[0] = l9;
                                                                        return ClientComponent121.m(objectArray15);
                                                                    }
                                                                    n = abstractContainerMenu instanceof ShulkerBoxMenu;
                                                                }
                                                                
                                                                if (callSite == null) break block145;
                                                            
                                                                {
                                                                    if (n == 0) break block146;
                                                                }
                                                                Object[] objectArray16 = new Object[3];
                                                                objectArray16[2] = 3;
                                                                objectArray16[1] = n2;
                                                                objectArray16[0] = l8;
                                                                return ClientComponent121.d(objectArray16);
                                                            }
                                                            n = abstractContainerMenu instanceof HorseInventoryMenu;
                                                        }
                                                        
                                                        if (callSite == null) break block147;
                                                    
                                                        {
                                                            if (n == 0) break block148;
                                                        }
                                                        Object[] objectArray17 = new Object[3];
                                                        objectArray17[2] = l7;
                                                        objectArray17[1] = n2;
                                                        objectArray17[0] = abstractContainerMenu;
                                                        return ClientComponent121.n(objectArray17);
                                                    }
                                                    n = abstractContainerMenu instanceof CartographyTableMenu;
                                                }
                                                
                                                if (callSite == null) break block149;
                                            
                                                {
                                                    if (n == 0) break block150;
                                                }
                                                Object[] objectArray18 = new Object[2];
                                                objectArray18[1] = n2;
                                                objectArray18[0] = l6;
                                                return ClientComponent121.o(objectArray18);
                                            }
                                            n = abstractContainerMenu instanceof GrindstoneMenu;
                                        }
                                        
                                        if (callSite == null) break block151;
                                    
                                        {
                                            if (n == 0) break block152;
                                        }
                                        Object[] objectArray19 = new Object[2];
                                        objectArray19[1] = n2;
                                        objectArray19[0] = l5;
                                        return ClientComponent121.p(objectArray19);
                                    }
                                    n = abstractContainerMenu instanceof SmithingMenu;
                                }
                                
                                if (callSite == null) break block153;
                            
                                {
                                    if (n == 0) break block154;
                                }
                                Object[] objectArray20 = new Object[2];
                                objectArray20[1] = l4;
                                objectArray20[0] = n2;
                                return ClientComponent121.q(objectArray20);
                            }
                            n = abstractContainerMenu instanceof LecternMenu;
                        }
                        
                        if (callSite == null) break block155;
                    
                        {
                            if (n == 0) break block156;
                            return ClientComponent121.r(new Object[0]);
                        }
                    }
                    n = abstractContainerMenu instanceof LoomMenu;
                }
                
                if (callSite == null) break block157;
            
                {
                    if (n == 0) break block158;
                }
                Object[] objectArray21 = new Object[2];
                objectArray21[1] = n2;
                objectArray21[0] = l3;
                return ClientComponent121.s(objectArray21);
            }
            n = abstractContainerMenu instanceof StonecutterMenu;
        }
        
        if (callSite == null) return n;
    
        {
            if (n == 0) return -1;
        }
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = l;
        objectArray22[0] = n2;
        return ClientComponent121.t(objectArray22);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int b(Object[] objectArray) {
        int n;
        int n2;
        block12: {
            CallSite callSite;
            long l;
            block10: {
                long l2;
                block11: {
                    n2 = (Integer)objectArray[0];
                    l = (Long)objectArray[1];
                    long l3 = l = a ^ l;
                    long l4 = l3 ^ 0x7F5FF17C5999L;
                    l2 = l3 ^ 0x7FDA6756ECF6L;
                    callSite = ZkmStringPool.a("r", (long)-3268871635614442686L, (long)l);
                    
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = n2;
                    objectArray2[0] = l4;
                    n = ClientComponent121.a(objectArray2);
                    if (callSite == null) break block10;
                
                    if (n == 0) break block11;
                    return 36 + n2;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = n2;
                objectArray3[0] = l2;
                n = ClientComponent121.c(objectArray3) ? 1 : 0;
            }
            
            if (callSite == null) return n;
        
            if (n == 0) break block12;
            return 5 + (n2 - 36);
        }
        n = n2;
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int c(Object[] objectArray) {
        int n;
        long l;
        int n2;
        block5: {
            n2 = (Integer)objectArray[0];
            long l2 = (Long)objectArray[1];
            l = (l2 = a ^ l2) ^ 0x2DBB091BB58EL;
            CallSite callSite = ZkmStringPool.a("r", (long)8179354624313096290L, (long)l2);
            
            n = ClientComponent121.l.gui.screen() instanceof CreativeModeInventoryScreen;
            if (callSite == null) return n;
        
            if (n != 0) break block5;
            return -1;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = n2;
        n = ClientComponent121.b(objectArray2);
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int d(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        int n3;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n3 = (Integer)objectArray[1];
                n2 = (Integer)objectArray[2];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x1F28990CDA12L;
                l2 = l3 ^ 0x76DBA75022ADL;
                callSite = ZkmStringPool.a("r", (long)5848419885937940681L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n3;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return (n2 + 3) * 9 + n3;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n3;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return n2 * 9 + (n3 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int e(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x121B1CAE0DA4L;
                l2 = l3 ^ 0x7BE822F2F51BL;
                callSite = ZkmStringPool.a("r", (long)-8746043433786044545L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 37 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return n2 + 1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int f(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x388284FAADBAL;
                l2 = l3 ^ 0x5171BAA65505L;
                callSite = ZkmStringPool.a("r", (long)2774750962087047009L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 30 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 3 + (n2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int g(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x74D2B9EC68F9L;
                l2 = l3 ^ 0x1D2187B09046L;
                callSite = ZkmStringPool.a("r", (long)-2034878142714615262L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 36 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return n2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int h(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x7A2297D707FL;
                l2 = l3 ^ 0x6E51172188C0L;
                callSite = ZkmStringPool.a("r", (long)-340907510777449820L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 29 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 2 + (n2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int i(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x18AF2B9135C7L;
                l2 = l3 ^ 0x715C15CDCD78L;
                callSite = ZkmStringPool.a("r", (long)-4684652488409434340L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 32 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 5 + (n2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int j(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x77CAC47FC6DAL;
                l2 = l3 ^ 0x1E39FA233E65L;
                callSite = ZkmStringPool.a("r", (long)5611953545841099777L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 30 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 3 + (n2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int k(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        int n2;
        block10: {
            long l2;
            block11: {
                n2 = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x75ED626A351DL;
                l2 = l3 ^ 0x1C1E5C36CDA2L;
                callSite = ZkmStringPool.a("r", (long)-4744920286463281210L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 28 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 1 + (n2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int l(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        int n2;
        block10: {
            long l2;
            block11: {
                n2 = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x7B87DA2211CAL;
                l2 = l3 ^ 0x1274E47EE975L;
                callSite = ZkmStringPool.a("r", (long)-7281856289388915951L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 30 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 3 + (n2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int m(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x3E07B131FFBL;
                l2 = l3 ^ 0x6A13454FE744L;
                callSite = ZkmStringPool.a("r", (long)-7727932669191348960L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 32 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 5 + (n2 - 9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int n(Object[] var0) {
        block65: {
            block66: {
                block63: {
                    block62: {
                        block61: {
                            var1_1 = (AbstractContainerMenu)var0[0];
                            var4_2 = (Integer)var0[1];
                            var2_3 = (Long)var0[2];
                            v0 = var2_3 = ClientComponent121.a ^ var2_3;
                            var5_4 = v0 ^ 16499596813088L;
                            var7_5 = v0 ^ 113192299109279L;
                            var10_6 = ((MountScreenHandlerAccessor)var1_1).getMount();
                            var9_7 = ZkmStringPool.a("r", (long)-1721550644373954053L, (long)var2_3);
                            
                            if (var10_6 instanceof Llama) {
                            }
                            ** GOTO lbl48
                        
                            var11_8 = ((Llama)var10_6).getStrength();
                            
                            v2 = new Object[2];
                            v2[1] = var4_2;
                            v2[0] = var5_4;
                            v3 = ClientComponent121.a(v2);
                        
                            {
                                if (!v3) break block61;
                                return 2 + 3 * var11_8 + 28 + var4_2;
                            }
                        }
                        v6 = new Object[2];
                        v6[1] = var4_2;
                        v6[0] = var7_5;
                        
                        
                        if (!ClientComponent121.b(v6)) break block62;
                        return 2 + 3 * var11_8 + 1 + (var4_2 - 9);
                    
                    
                    }
                    
                    return -1;
lbl48:
                    // 1 sources

                    v9 = var10_6 instanceof Horse;
                
                    
                    
                    if (v9) break block63;
                
                
                    {
                        if (var10_6 instanceof SkeletonHorse) break block63;
                    }
                    v17 = var10_6 instanceof ZombieHorse;
                    if (!v17) break block66;
                }
                v18 = new Object[2];
                v18[1] = var4_2;
                v18[0] = var5_4;
                v19 = ClientComponent121.a(v18);
                
                
                if (v19) {
                    return 29 + var4_2;
                }
            
            
                v22 = new Object[2];
                v22[1] = var4_2;
                v22[0] = var7_5;
                
                
                if (ClientComponent121.b(v22) == false) return -1;
                return 2 + (var4_2 - 9);
            
            
            }
            
            if (var10_6 instanceof AbstractChestedHorse == false) return -1;
        
            var11_9 = ((AbstractChestedHorse)var10_6).hasChest();
            
            v26 = new Object[2];
            v26[1] = var4_2;
            v26[0] = var5_4;
            v27 = ClientComponent121.a(v26);
        
            {
                if (!v27) break block65;
                v31 = var11_9;
            }
            if (v31) {
                v32 = 44;
                return v32 + var4_2;
            }
            v32 = 29;
            return v32 + var4_2;
        }
        v33 = new Object[2];
        v33[1] = var4_2;
        v33[0] = var7_5;
        
        
        if (ClientComponent121.b(v33) == false) return -1;
    
    
        {
            v37 = var11_9;
        }
        if (v37) {
            v38 = 17;
            return v38 + (var4_2 - 9);
        }
        v38 = 2;
        return v38 + (var4_2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int o(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x5C1EF81C259EL;
                l2 = l3 ^ 0x35EDC640DD21L;
                callSite = ZkmStringPool.a("r", (long)-5862136609470044347L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 30 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 3 + (n2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int p(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x6E8B52CA3D1FL;
                l2 = l3 ^ 0x7786C96C5A0L;
                callSite = ZkmStringPool.a("r", (long)-5321931747801186364L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 30 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 3 + (n2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int q(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        int n2;
        block10: {
            long l2;
            block11: {
                n2 = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x4EE8FD29EE7EL;
                l2 = l3 ^ 0x271BC37516C1L;
                callSite = ZkmStringPool.a("r", (long)7297400562684554405L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 31 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 4 + (n2 - 9);
    }

    private static int r(Object[] objectArray) {
        return -1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int s(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n2;
        long l;
        block10: {
            long l2;
            block11: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x44F356903241L;
                l2 = l3 ^ 0x2D0068CCCAFEL;
                callSite = ZkmStringPool.a("r", (long)-5081580739423260518L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 31 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 4 + (n2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int t(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        int n2;
        block10: {
            long l2;
            block11: {
                n2 = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                long l3 = l = a ^ l;
                long l4 = l3 ^ 0x51924FA79670L;
                l2 = l3 ^ 0x386171FB6ECFL;
                callSite = ZkmStringPool.a("r", (long)2110935180071015595L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                n = ClientComponent121.a(objectArray2);
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return 29 + n2;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            n = ClientComponent121.b(objectArray3) ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n == 0) return -1;
        return 2 + (n2 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            int n2 = (Integer)objectArray[1];
            l = a ^ l;
            callSite = ZkmStringPool.a("r", (long)-7091562660973079435L, (long)l);
            
            n = n2;
            if (callSite == null) break block7;
            if (n < 0) return 0 != 0;
        
            n = n2;
        }
        
        if (callSite == null) return n != 0;
    
        if (n > 8) return 0 != 0;
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        int n;
        int n2;
        block8: {
            long l = (Long)objectArray[0];
            int n3 = (Integer)objectArray[1];
            l = a ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7289881552846744778L, (long)l);
            
            n2 = n3;
            n = 9;
            if (callSite == null) break block8;
        
            {
                if (n2 < n) return false;
                n2 = n3;
            }
            n = 35;
        }
        if (n2 > n) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        int n;
        int n2;
        block8: {
            long l = (Long)objectArray[0];
            int n3 = (Integer)objectArray[1];
            l = a ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)2952872413679591706L, (long)l);
            
            n2 = n3;
            n = 36;
            if (callSite == null) break block8;
        
            {
                if (n2 < n) return false;
                n2 = n3;
            }
            n = 39;
        }
        if (n2 > n) return false;
        return true;
    }

    public static Vec2 a(Object[] objectArray) {
        HandledScreenAccessor handledScreenAccessor = (HandledScreenAccessor)objectArray[0];
        long l = (Long)objectArray[1];
        Slot slot = (Slot)objectArray[2];
        l = a ^ l;
        float f = 8.0f;
        
        if (handledScreenAccessor != null) {
            return new Vec2((float)(handledScreenAccessor.getX() + slot.x) + f, (float)(handledScreenAccessor.getY() + slot.y) + f);
        }
    
        return new Vec2((float)slot.x + f, (float)slot.y + f);
    }

    public static List a(Object[] objectArray) {
        AbstractContainerMenu abstractContainerMenu = (AbstractContainerMenu)objectArray[0];
        return abstractContainerMenu.slots.stream().filter(Objects::nonNull).filter(Slot::isActive).collect(Collectors.toList());
    }

    public static Slot a(Object[] objectArray) {
        List list;
        AbstractContainerMenu abstractContainerMenu = (AbstractContainerMenu)objectArray[0];
        HandledScreenAccessor handledScreenAccessor = (HandledScreenAccessor)objectArray[1];
        Vec2 vec2 = (Vec2)objectArray[2];
        BiPredicate biPredicate = (BiPredicate)objectArray[3];
        List list2 = list = ClientComponent121.a(new Object[]{abstractContainerMenu});
        BiPredicate biPredicate2 = biPredicate;
        HandledScreenAccessor handledScreenAccessor2 = handledScreenAccessor;
        Vec2 vec22 = vec2;
        return list.stream().filter(slot -> biPredicate2.test(slot, list2)).min(Comparator.comparingDouble(slot -> {
            long l = a ^ 0x12F8676BCFF6L;
            long l2 = l ^ 0x3EDA9181AF43L;
            Object[] objectArray = new Object[3];
            objectArray[2] = slot;
            objectArray[1] = l2;
            objectArray[0] = handledScreenAccessor2;
            return vec22.distanceToSqr(ClientComponent121.a(objectArray));
        })).orElse(null);
    }
}

