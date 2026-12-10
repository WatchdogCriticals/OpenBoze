/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.ShulkerBoxBlock
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.Tooltips;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ItemHelper9 {
    private static final long a = 77788384612809L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        Item item;
        CallSite callSite;
        long l;
        block7: {
            ItemStack itemStack = (ItemStack)objectArray[0];
            l = (Long)objectArray[1];
            l = a ^ l;
            Item item2 = itemStack.getItem();
            callSite = ZkmStringPool.a("r", (long)2982482397092889376L, (long)l);
            
            item = item2;
            if (callSite == null) break block7;
        
            {
                if (!(item instanceof BlockItem)) return false;
            }
            item = item2;
        }
        BlockItem blockItem = (BlockItem)item;
        
        boolean bl = blockItem.getBlock() instanceof ShulkerBoxBlock;
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static IntState5 a(Object[] objectArray) {
        long l;
        block21: {
            DyeColor dyeColor;
            long l2;
            block25: {
                DyeColor dyeColor2;
                block26: {
                    Item item;
                    CallSite callSite;
                    long l3;
                    block24: {
                        Item item2;
                        block22: {
                            block23: {
                                Item item3;
                                block20: {
                                    ItemStack itemStack = (ItemStack)objectArray[0];
                                    l3 = (Long)objectArray[1];
                                    long l4 = l3 = a ^ l3;
                                    l = l4 ^ 0x1F1B71024CDAL;
                                    l2 = l4 ^ 0x3427461B1DCFL;
                                    item2 = itemStack.getItem();
                                    callSite = ZkmStringPool.a("r", (long)-716946023152673713L, (long)l3);
                                    
                                    item3 = item2;
                                    if (callSite == null) break block20;
                                
                                    {
                                        if (!(item3 instanceof BlockItem)) break block21;
                                    }
                                    item3 = item2;
                                }
                                BlockItem blockItem = (BlockItem)item3;
                                item2 = blockItem.getBlock();
                                
                                item = item2;
                                if (callSite == null) break block22;
                            
                                {
                                    if (item != Blocks.ENDER_CHEST) break block23;
                                    return Tooltips.y;
                                }
                            }
                            item = item2;
                        }
                        
                        if (callSite == null) break block24;
                    
                        {
                            if (!(item instanceof ShulkerBoxBlock)) break block21;
                        }
                        item = item2;
                    }
                    ShulkerBoxBlock shulkerBoxBlock = (ShulkerBoxBlock)item;
                    dyeColor2 = shulkerBoxBlock.getColor();
                    
                    dyeColor = dyeColor2;
                    if (callSite == null) break block25;
                
                    {
                        if (dyeColor != null) break block26;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l;
                    return ISO88591CryptoHelper3.a.b.a(objectArray2);
                }
                dyeColor = dyeColor2;
            }
            int n = dyeColor.getTextureDiffuseColor();
            return new IntState5(l2, n);
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        return ISO88591CryptoHelper3.a.b.a(objectArray3);
    }
}

