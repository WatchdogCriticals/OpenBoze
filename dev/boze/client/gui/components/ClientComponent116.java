/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.inventory.ContainerScreen
 *  net.minecraft.core.NonNullList
 *  net.minecraft.world.Container
 *  net.minecraft.world.inventory.ChestMenu
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.EnderChestBlock
 *  net.minecraft.world.level.block.state.BlockState
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.SingletonHolder6;
import dev.boze.client.utils.state.ModuleState12;
import java.lang.invoke.CallSite;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.world.level.block.state.BlockState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent116
implements MinecraftAccessor {
    public static final NonNullList a;
    private static int b;
    private static final long c;

    public static void a(Object[] objectArray) {
        block5: {
            int n;
            block6: {
                CallSite callSite;
                long l;
                block4: {
                    BlockState blockState = (BlockState)objectArray[0];
                    l = (Long)objectArray[1];
                    l = c ^ l;
                    callSite = ZkmStringPool.a("r", (long)-7317328531977301101L, (long)l);
                    
                    n = blockState.getBlock() instanceof EnderChestBlock;
                    if (callSite == null) break block4;
                    if (n == 0) break block5;
                
                    n = b;
                }
                
                if (callSite == null) break block6;
                if (n != 0) break block5;
            
                n = 1;
            }
            b = n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private static void a(ModuleState12 moduleState12) {
        boolean bl;
        long l;
        block25: {
            boolean bl2;
            int n;
            l = c ^ 0x43286813E75DL;
            CallSite callSite = ZkmStringPool.a("r", (long)-4439249106451969148L, (long)l);
            
            n = b;
        
            {
                if (n != 1) break block25;
                bl2 = moduleState12.d instanceof ContainerScreen;
            }
            if (bl2) {
                b = 2;
                return;
            }
        }
        
        if (b == 0) {
            return;
        }
    
        
        bl = ClientComponent116.l.gui.screen() instanceof ContainerScreen;
    
        if (!bl) {
            return;
        }
        ChestMenu chestMenu = (ChestMenu)((ContainerScreen)ClientComponent116.l.gui.screen()).getMenu();
        
        if (chestMenu == null) {
            return;
        }
    
        Container container = chestMenu.getContainer();
        int n = 0;
        while (true) {
            if (n >= 27) {
                b = 0;
                return;
            }
            
            a.set(n, (Object)container.getItem(n));
            ++n;
        
        }
    }

    @EventHandler
    private static void a(SingletonHolder6 singletonHolder6) {
        block4: {
            long l = c ^ 0x1F22276FACB4L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8534951866016366483L, (long)l);
            for (int i = 0; i < 27; ++i) {
                
                a.set(i, (Object)ItemStack.EMPTY);
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            b = 0;
        }
    }

    public static boolean a(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6666194996080366948L, (long)l);
                
                bl = b;
                if (callSite == null) break block2;
                if (bl <= false) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    static {
        c = 33492629529155L;
        a = NonNullList.withSize((int)27, (Object)ItemStack.EMPTY);
    }
}

