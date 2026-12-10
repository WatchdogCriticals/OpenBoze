/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.ContainerScreen
 *  net.minecraft.world.inventory.ChestMenu
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.block.StainedGlassPaneBlock
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.utils.access.ClientAccessor28;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.StainedGlassPaneBlock;

public class ClientComponent137
implements ClientAccessor28,
MinecraftAccessor {
    private static final String[] a;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean o(Object[] objectArray) {
        boolean bl;
        block11: {
            CallSite callSite;
            long l;
            block10: {
                l = (Long)objectArray[0];
                long l2 = l ^ 0x25F270842449L;
                int n = (int)(l2 >>> 32);
                int n2 = (int)(l2 << 32 >>> 48);
                int n3 = (int)(l2 << 48 >>> 48);
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = (int)((char)n3);
                objectArray2[2] = n2;
                objectArray2[1] = n;
                objectArray2[0] = itemStack -> {
                    boolean bl;
                    long l = b ^ 0x789DCE7E6181L;
                    
                    bl = itemStack.getItem() == Items.NETHER_STAR;
                
                    return bl;
                };
                boolean bl2 = ClientComponent118.c(objectArray2);
                callSite = ZkmStringPool.a("r", (long)-4071050746860432678L, (long)l);
                
                bl = bl2;
                if (callSite != false) break block10;
            
                {
                    bl = !bl;
                }
            }
            
            if (ZkmStringPool.a("r", (long)-4253273224575443087L, (long)l) == false) break block11;
        
            {
                ZkmStringPool.a("r", (callSite == false ? 1 : 0) != 0, (long)-4266277841707196318L, (long)l);
            }
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean p(Object[] objectArray) {
        boolean bl;
        block11: {
            CallSite callSite;
            long l;
            block10: {
                l = (Long)objectArray[0];
                long l2 = l ^ 0x1F52E2929FF7L;
                int n = (int)(l2 >>> 32);
                int n2 = (int)(l2 << 32 >>> 48);
                int n3 = (int)(l2 << 48 >>> 48);
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = (int)((char)n3);
                objectArray2[2] = n2;
                objectArray2[1] = n;
                objectArray2[0] = itemStack -> {
                    boolean bl;
                    long l = b ^ 0x7EEBBE9CE4D9L;
                    
                    bl = itemStack.getItem() == Items.PAPER;
                
                    return bl;
                };
                boolean bl2 = ClientComponent118.c(objectArray2);
                callSite = ZkmStringPool.a("r", (long)8952736367102470500L, (long)l);
                
                bl = bl2;
                if (callSite != false) break block10;
            
                {
                    bl = !bl;
                }
            }
            
            if (callSite == false) break block11;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)9113257999825407180L, (long)l) == false ? 1 : 0) != 0, (long)9194329059399531801L, (long)l);
            }
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean q(Object[] objectArray) {
        long l;
        long l2;
        block21: {
            Screen screen;
            l2 = (Long)objectArray[0];
            l = l2 ^ 0x610D97E20AEAL;
            CallSite callSite = ZkmStringPool.a("r", (long)-3212192910941583823L, (long)l2);
            
            screen = ClientComponent137.l.gui.screen();
        
            {
                if (screen instanceof ContainerScreen) break block21;
                return false;
            }
        }
        ContainerScreen containerScreen = (ContainerScreen)ClientComponent137.l.gui.screen();
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)containerScreen.getTitle(), (long)-3408238103643695740L, (long)l2);
        for (String string : a) {
            
            
            if (!((String)((Object)callSite)).toLowerCase().contains(string)) continue;
            return true;
        
        
        }
        Iterator iterator = ((ChestMenu)containerScreen.getMenu()).slots.iterator();
        while (iterator.hasNext()) {
            boolean bl;
            Slot slot = (Slot)iterator.next();
            
            
            bl = slot.hasItem();
        
        
            {
                if (!bl) continue;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = slot.getItem().getItem();
            if (ClientComponent137.a(objectArray2)) return true;
        }
        return false;
        catch (MatchException matchException) {
            throw ZkmStringPool.a("r", (Object)matchException, (long)-3453531934689250693L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] objectArray) {
        boolean bl;
        Item item;
        Item item2;
        CallSite callSite;
        long l;
        Item item3;
        block18: {
            item3 = (Item)objectArray[0];
            l = (Long)objectArray[1];
            l = b ^ l;
            callSite = ZkmStringPool.a("r", (long)-508625977898324566L, (long)l);
            
            item2 = item3;
            item = Items.GLASS_PANE;
            if (callSite != false) break block18;
        
            {
                if (item2 == item) return true;
                item2 = item3;
            }
            item = Items.BARRIER;
        }
        
        if (item2 == item) {
            return true;
        }
    
        
        boolean bl2 = item3 instanceof BlockItem;
        if (callSite != false) return bl2;
        if (!bl2) return false;
    
        BlockItem blockItem = (BlockItem)item3;
        
        bl = blockItem.getBlock() instanceof StainedGlassPaneBlock;
    
        {
            if (!bl) return false;
            return true;
        }
    }

    static {
        b = 107488963404145L;
        a = new String[]{"collectibles", "menu", "selector", "shop", "buy"};
    }

    private static String a(byte[] byArray) {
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

