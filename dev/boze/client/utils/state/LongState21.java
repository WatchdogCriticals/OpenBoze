/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ObsidianBlastProofMode;
import dev.boze.client.settings.OptionBaseSubclass5;
import java.lang.invoke.CallSite;
import java.util.function.Function;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class LongState21 {
    public static final Function a;
    public static final Function b;
    public static final Function c;
    public static final Function d;
    private static final long e;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Function a(Object[] objectArray) {
        ObsidianBlastProofMode obsidianBlastProofMode;
        ObsidianBlastProofMode obsidianBlastProofMode2;
        OptionBaseSubclass5 optionBaseSubclass5;
        long l;
        block8: {
            ObsidianBlastProofMode obsidianBlastProofMode3;
            block9: {
                obsidianBlastProofMode3 = (ObsidianBlastProofMode)((Object)objectArray[0]);
                l = (Long)objectArray[1];
                optionBaseSubclass5 = (OptionBaseSubclass5)objectArray[2];
                l = e ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3943581380755311170L, (long)l);
                
                obsidianBlastProofMode2 = obsidianBlastProofMode3;
                obsidianBlastProofMode = ObsidianBlastProofMode.Obsidian;
                if (callSite != false) break block8;
            
                if (obsidianBlastProofMode2 != obsidianBlastProofMode) break block9;
                return c;
            }
            obsidianBlastProofMode2 = obsidianBlastProofMode3;
            obsidianBlastProofMode = ObsidianBlastProofMode.BlastProof;
        }
        
        if (obsidianBlastProofMode2 == obsidianBlastProofMode) {
            return d;
        }
    
        OptionBaseSubclass5 optionBaseSubclass52 = optionBaseSubclass5;
        return itemStack -> {
            Item item;
            long l;
            block7: {
                l = e ^ 0x14ABAAB56FB7L;
                Item item2 = itemStack.getItem();
                CallSite callSite = ZkmStringPool.a("r", (long)-1228930643933261302L, (long)l);
                
                item = item2;
                if (callSite != false) break block7;
            
                {
                    if (!(item instanceof BlockItem)) return Float.valueOf(-1.0f);
                }
                item = item2;
            }
            BlockItem blockItem = (BlockItem)item;
            
            if (!optionBaseSubclass52.a(new Object[0]).contains(blockItem.getBlock())) return Float.valueOf(-1.0f);
            return Float.valueOf(2000.0f);
        
        };
    }

    static {
        e = 45702971753516L;
        a = itemStack -> {
            long l = e ^ 0x5CFE4C10E9C5L;
            
            if (itemStack.getItem() == Items.WATER_BUCKET) {
                return Float.valueOf(2000.0f);
            }
        
            return Float.valueOf(-1.0f);
        };
        b = itemStack -> {
            Item item;
            long l;
            block7: {
                l = e ^ 0x2F8B8610A249L;
                Item item2 = itemStack.getItem();
                CallSite callSite = ZkmStringPool.a("r", (long)2526463552192110580L, (long)l);
                
                item = item2;
                if (callSite != false) break block7;
            
                {
                    if (!(item instanceof BlockItem)) return Float.valueOf(-1.0f);
                }
                item = item2;
            }
            BlockItem blockItem = (BlockItem)item;
            
            if (blockItem.getBlock() != Blocks.COBWEB) return Float.valueOf(-1.0f);
            return Float.valueOf(2000.0f);
        
        };
        c = itemStack -> {
            Item item;
            long l;
            block7: {
                l = e ^ 0x2B519F76D139L;
                Item item2 = itemStack.getItem();
                CallSite callSite = ZkmStringPool.a("r", (long)5800576865341516932L, (long)l);
                
                item = item2;
                if (callSite != false) break block7;
            
                {
                    if (!(item instanceof BlockItem)) return Float.valueOf(-1.0f);
                }
                item = item2;
            }
            BlockItem blockItem = (BlockItem)item;
            
            if (blockItem.getBlock() != Blocks.OBSIDIAN) return Float.valueOf(-1.0f);
            return Float.valueOf(2000.0f);
        
        };
        d = itemStack -> {
            Block block;
            BlockItem blockItem;
            block11: {
                Item item;
                CallSite callSite;
                long l;
                block10: {
                    l = e ^ 0x3138F8B8ABF1L;
                    Item item2 = itemStack.getItem();
                    callSite = ZkmStringPool.a("r", (long)3119314954302827354L, (long)l);
                    
                    item = item2;
                    if (callSite == false) break block10;
                
                    {
                        if (!(item instanceof BlockItem)) return Float.valueOf(-1.0f);
                    }
                    item = item2;
                }
                blockItem = (BlockItem)item;
                
                block = blockItem.getBlock();
                if (callSite == false) return Float.valueOf(block.getExplosionResistance());
            
                {
                    if (block != Blocks.OBSIDIAN) break block11;
                    return Float.valueOf(2000.0f);
                }
            }
            block = blockItem.getBlock();
            return Float.valueOf(block.getExplosionResistance());
        };
    }
}

