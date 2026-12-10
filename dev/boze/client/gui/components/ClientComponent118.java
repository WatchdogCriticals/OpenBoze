/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Block
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.systems.modules.misc.XCarry;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public class ClientComponent118
implements MinecraftAccessor {
    private static int[] b;
    private static final long a;
    private static final Map e;

    public static int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Predicate predicate = (Predicate)objectArray[1];
        SilentAltMode2 silentAltMode2 = (SilentAltMode2)((Object)objectArray[2]);
        long l2 = (l = a ^ l) ^ 0x781E8B9EE65EL;
        
        if (silentAltMode2 == SilentAltMode2.Off) {
            return -1;
        }
    
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = silentAltMode2.swapMode;
        objectArray2[0] = predicate;
        return ClientComponent118.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int b(Object[] var0) {
        block9: {
            block8: {
                var4_1 = (Predicate)var0[0];
                var3_2 = (SilentAltMode)var0[1];
                var1_3 = (Long)var0[2];
                v0 = var1_3 = ClientComponent118.a ^ var1_3;
                v1 = v0 ^ 23248705586974L;
                var5_4 = (int)(v1 >>> 32);
                var6_5 = (int)(v1 << 32 >>> 48);
                var7_6 = (int)(v1 << 48 >>> 48);
                var8_7 = v0 ^ 126833688347046L;
                var10_8 = ZkmStringPool.a("r", (long)7266532157429738807L, (long)var1_3);
                
                v2 = var3_2;
                v3 = SilentAltMode.Normal;
                if (var10_8 == null) break block8;
            
                {
                    if (v2 == v3) ** GOTO lbl30
                }
                v2 = var3_2;
                v3 = SilentAltMode.Silent;
            }
            
            if (v2 != v3) break block9;
lbl30:
            // 2 sources

            v6 = new Object[4];
            v6[3] = (int)((char)var7_6);
            v6[2] = var6_5;
            v6[1] = var5_4;
            v6[0] = var4_1;
            return ClientComponent118.c(v6);
        
        }
        v8 = new Object[2];
        v8[1] = var8_7;
        v8[0] = var4_1;
        return ClientComponent118.d(v8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int c(Object[] objectArray) {
        int n;
        long l;
        Predicate predicate;
        block12: {
            CallSite callSite;
            long l2;
            block10: {
                block11: {
                    predicate = (Predicate)objectArray[0];
                    int n2 = (Integer)objectArray[1];
                    int n3 = (Integer)objectArray[2];
                    int n4 = (Integer)objectArray[3];
                    long l3 = l2 = ((long)n2 << 32 | (long)n3 << 48 >>> 32 | (long)n4 << 48 >>> 48) ^ a;
                    long l4 = l3 ^ 0x115826C266CAL;
                    l = l3 ^ 0x7CC59D0BD60CL;
                    callSite = ZkmStringPool.a("r", (long)-5933336110403705784L, (long)l2);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    n = ClientComponent80.a(objectArray2);
                    if (callSite == null) break block10;
                
                    if (n != 0) break block11;
                    return -1;
                }
                n = predicate.test(ClientComponent118.l.player.getMainHandItem()) ? 1 : 0;
            }
            
            if (callSite == null) return n;
        
            if (n == 0) break block12;
            return ClientComponent118.l.player.getInventory().getSelectedSlot();
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = 8;
        objectArray3[2] = 0;
        objectArray3[1] = l;
        objectArray3[0] = predicate;
        n = ClientComponent118.e(objectArray3);
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int d(Object[] objectArray) {
        int n;
        long l;
        Predicate predicate;
        block5: {
            predicate = (Predicate)objectArray[0];
            long l2 = (Long)objectArray[1];
            long l3 = l2 = a ^ l2;
            long l4 = l3 ^ 0x7727E0E46072L;
            l = l3 ^ 0x1ABA5B2DD0B4L;
            CallSite callSite = ZkmStringPool.a("r", (long)-6120136525037067536L, (long)l2);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            n = ClientComponent80.a(objectArray2);
            if (callSite == null) return n;
        
            if (n != 0) break block5;
            return -1;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = ClientComponent118.l.player.getInventory().getContainerSize();
        objectArray3[2] = 0;
        objectArray3[1] = l;
        objectArray3[0] = predicate;
        n = ClientComponent118.e(objectArray3);
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int e(Object[] objectArray) {
        int n;
        long l;
        Predicate predicate;
        block13: {
            boolean bl;
            predicate = (Predicate)objectArray[0];
            l = (Long)objectArray[1];
            int n2 = (Integer)objectArray[2];
            n = (Integer)objectArray[3];
            long l2 = (l = a ^ l) ^ 0x1EF987F1FEA7L;
            CallSite callSite = ZkmStringPool.a("r", (long)3874645577665887269L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = ClientComponent80.a(objectArray2);
        
            if (bl) break block13;
            return -1;
        }
        for (int i = n2; i <= n; ++i) {
            boolean bl;
            ItemStack itemStack = ClientComponent118.l.player.getInventory().getItem(i);
            
            
            bl = predicate.test(itemStack);
        
        
            if (!bl) continue;
            return i;
        }
        return -1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int f(Object[] objectArray) {
        int n;
        BiPredicate biPredicate;
        long l;
        block13: {
            boolean bl;
            l = (Long)objectArray[0];
            biPredicate = (BiPredicate)objectArray[1];
            int n2 = (Integer)objectArray[2];
            n = (Integer)objectArray[3];
            long l2 = (l = a ^ l) ^ 0x63782ABBD277L;
            CallSite callSite = ZkmStringPool.a("r", (long)1807628033018433781L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = ClientComponent80.a(objectArray2);
        
            if (bl) break block13;
            return -1;
        }
        for (int i = n2; i <= n; ++i) {
            boolean bl;
            ItemStack itemStack = ClientComponent118.l.player.getInventory().getItem(i);
            
            
            bl = biPredicate.test(itemStack, i);
        
        
            if (!bl) continue;
            return i;
        }
        return -1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int g(Object[] objectArray) {
        BiPredicate biPredicate;
        long l;
        block15: {
            boolean bl;
            l = (Long)objectArray[0];
            biPredicate = (BiPredicate)objectArray[1];
            long l2 = (l = a ^ l) ^ 0x11B7758981DL;
            CallSite callSite = ZkmStringPool.a("r", (long)6016701887837461151L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = ClientComponent80.a(objectArray2);
        
            if (bl) break block15;
            return -1;
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)XCarry.x, (Object)new Object[0], (long)5952272662552804103L, (long)l) == false) return -1;
    
        for (int i = 1; i <= 4; ++i) {
            boolean bl;
            Slot slot = ClientComponent118.l.player.inventoryMenu.getSlot(i);
            int n = 420 + slot.index;
            
            
            bl = biPredicate.test(slot.getItem(), n);
        
        
            if (!bl) continue;
            return 420 + slot.index;
        }
        return -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int h(Object[] var0) {
        block9: {
            block8: {
                var2_1 = (Long)var0[0];
                var4_2 = (Function)var0[1];
                var1_3 = (SilentAltMode)var0[2];
                v0 = var2_1 = ClientComponent118.a ^ var2_1;
                var5_4 = v0 ^ 82717243314261L;
                var7_5 = v0 ^ 34359294175893L;
                var9_6 = ZkmStringPool.a("r", (long)5152570274101874273L, (long)var2_1);
                
                v1 = var1_3;
                v2 = SilentAltMode.Normal;
                if (var9_6 == null) break block8;
            
                {
                    if (v1 == v2) ** GOTO lbl26
                }
                v1 = var1_3;
                v2 = SilentAltMode.Silent;
            }
            
            if (v1 != v2) break block9;
lbl26:
            // 2 sources

            v5 = new Object[2];
            v5[1] = var5_4;
            v5[0] = var4_2;
            return ClientComponent118.i(v5);
        
        }
        v7 = new Object[2];
        v7[1] = var7_5;
        v7[0] = var4_2;
        return ClientComponent118.j(v7);
    }

    public static int i(Object[] objectArray) {
        Function function = (Function)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x6DBB0B3F49EDL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = 8;
        objectArray2[2] = l2;
        objectArray2[1] = 0;
        objectArray2[0] = function;
        return ClientComponent118.k(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int j(Object[] objectArray) {
        int n;
        long l;
        Function function;
        block5: {
            function = (Function)objectArray[0];
            long l2 = (Long)objectArray[1];
            long l3 = l2 = a ^ l2;
            l = l3 ^ 0x39BFF55EF32DL;
            long l4 = l3 ^ 0x6860FD0BE817L;
            CallSite callSite = ZkmStringPool.a("r", (long)2555219971926534805L, (long)l2);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            n = ClientComponent80.a(objectArray2);
            if (callSite == null) return n;
        
            if (n != 0) break block5;
            return -1;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = ClientComponent118.l.player.getInventory().getContainerSize();
        objectArray3[2] = l;
        objectArray3[1] = 0;
        objectArray3[0] = function;
        n = ClientComponent118.k(objectArray3);
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int k(Object[] objectArray) {
        int n;
        long l;
        Function function;
        block10: {
            boolean bl;
            function = (Function)objectArray[0];
            int n2 = (Integer)objectArray[1];
            l = (Long)objectArray[2];
            n = (Integer)objectArray[3];
            long l2 = (l = a ^ l) ^ 0x22BB346D555BL;
            CallSite callSite = ZkmStringPool.a("r", (long)-7045391383199442983L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = ClientComponent80.a(objectArray2);
        
            if (bl) break block10;
            return -1;
        }
        int n3 = -1;
        float f = -1.0f;
        for (int i = n2; i <= n; ++i) {
            ItemStack itemStack = ClientComponent118.l.player.getInventory().getItem(i);
            float f2 = ((Float)function.apply(itemStack)).floatValue();
            
            float f3;
            
            f3 = f2 == f ? 0 : (f2 > f ? 1 : -1);
        
            if (f3 <= 0) continue;
        
            f = f2;
            n3 = i;
        }
        return n3;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$findBlockHotbar$0(Block[] blockArray, ItemStack itemStack) {
        long l = a ^ 0x48C2E5AFF17AL;
        Block[] blockArray2 = blockArray;
        CallSite callSite = ZkmStringPool.a("r", (long)-5160570410936782463L, (long)l);
        int n = blockArray2.length;
        int n2 = 0;
        do {
            boolean bl;
            if (n2 >= n) return false;
            Block block = blockArray2[n2];
            
            if (callSite == null) continue;
        
            {
                bl = itemStack.getItem() instanceof BlockItem;
            }
            if (bl && ((BlockItem)itemStack.getItem()).getBlock() == block) {
                return true;
            }
            ++n2;
        } while (callSite != null);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$findBlock$0(Block[] blockArray, ItemStack itemStack) {
        long l = a ^ 0x3B2310F81CFBL;
        Block[] blockArray2 = blockArray;
        int n = blockArray2.length;
        int n2 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)6188099185807416320L, (long)l);
        do {
            boolean bl;
            if (n2 >= n) return false;
            Block block = blockArray2[n2];
            
            if (callSite == null) continue;
        
            {
                bl = itemStack.getItem() instanceof BlockItem;
            }
            if (bl && ((BlockItem)itemStack.getItem()).getBlock() == block) {
                return true;
            }
            ++n2;
        } while (callSite != null);
        return false;
    }

    public static void b(int[] nArray) {
        b = nArray;
    }

    public static int[] b() {
        return b;
    }

    static {
        a = 126874344246881L;
        long l = a ^ 0x1111A3DD6045L;
        e = new HashMap(13);
        ZkmStringPool.a("r", (Object)new int[5], (long)2907149946854431223L, (long)l);
    }
}

