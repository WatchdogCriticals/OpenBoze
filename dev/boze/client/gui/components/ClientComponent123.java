/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.level.block.state.BlockState
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;

public class ClientComponent123
implements MinecraftAccessor {
    private static String b;
    private static final long a;

    public static int a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        SilentAltMode2 silentAltMode2 = (SilentAltMode2)((Object)objectArray[1]);
        long l = (Long)objectArray[2];
        long l2 = (l = a ^ l) ^ 0x5751898E191DL;
        
        if (silentAltMode2 == SilentAltMode2.Off) {
            return ClientComponent123.l.player.getInventory().getSelectedSlot();
        }
    
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = silentAltMode2.swapMode;
        objectArray2[1] = blockPos;
        objectArray2[0] = l2;
        return ClientComponent123.c(objectArray2);
    }

    public static int b(Object[] objectArray) {
        BlockState blockState = (BlockState)objectArray[0];
        long l = (Long)objectArray[1];
        SilentAltMode2 silentAltMode2 = (SilentAltMode2)((Object)objectArray[2]);
        long l2 = (l = a ^ l) ^ 0x9FF491E47EFL;
        
        if (silentAltMode2 == SilentAltMode2.Off) {
            return ClientComponent123.l.player.getInventory().getSelectedSlot();
        }
    
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = silentAltMode2.swapMode;
        objectArray2[0] = blockState;
        return ClientComponent123.d(objectArray2);
    }

    public static int c(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        SilentAltMode silentAltMode = (SilentAltMode)((Object)objectArray[2]);
        long l2 = (l = a ^ l) ^ 0x19A4D8CBF835L;
        BlockState blockState = ClientComponent123.l.level.getBlockState(blockPos);
        CallSite callSite = ZkmStringPool.a("r", (long)6681587816248495217L, (long)l);
        
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = silentAltMode;
        objectArray2[0] = blockState;
        n = ClientComponent123.d(objectArray2);
        if (ZkmStringPool.a("r", (long)6720937632547844081L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)"tN1g", (long)6661299704398450084L, (long)l);
        }
    
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int d(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block10: {
            int n2;
            block11: {
                BlockState blockState = (BlockState)objectArray[0];
                SilentAltMode silentAltMode = (SilentAltMode)((Object)objectArray[1]);
                l = (Long)objectArray[2];
                long l2 = (l = a ^ l) ^ 0x3B6C8BB6F72CL;
                BlockState blockState2 = blockState;
                Function<ItemStack, Float> function = arg_0 -> ClientComponent123.lambda$findBestTool$0(blockState2, arg_0);
                callSite = ZkmStringPool.a("r", (long)-182766193159475778L, (long)l);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = silentAltMode;
                objectArray2[1] = function;
                objectArray2[0] = l2;
                n2 = ClientComponent118.h(objectArray2);
                
                n = n2;
                if (callSite == null) break block10;
            
                {
                    if (n != -1) break block11;
                    return ClientComponent123.l.player.getInventory().getSelectedSlot();
                }
            }
            n = n2;
        }
        
        if (callSite != null) return n;
    
        {
            ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-165123056287275459L, (long)l) == false ? 1 : 0) != 0, (long)-186089260441600021L, (long)l);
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
    private static /* synthetic */ Float lambda$findBestTool$0(BlockState var0, ItemStack var1_1) {
        block31: {
            block33: {
                block32: {
                    block29: {
                        block30: {
                            block27: {
                                block28: {
                                    block26: {
                                        var2_2 = ClientComponent123.a ^ 122663019050457L;
                                        var4_3 = var2_2 ^ 140691961752696L;
                                        var6_4 = ZkmStringPool.a("r", (long)2946377673276045355L, (long)var2_2);
                                        
                                        v0 = var1_1;
                                        if (var6_4 == null) break block26;
                                    
                                        {
                                            if (v0.isEmpty() != false) return Float.valueOf(-2.0f);
                                        }
                                        v0 = var1_1;
                                    }
                                    
                                    if (var6_4 == null) break block27;
                                
                                    {
                                        if (v0.getItem() != Items.AIR) break block28;
                                        return Float.valueOf(-2.0f);
                                    }
                                }
                                v0 = var1_1;
                            }
                            
                            if (var6_4 == null) break block29;
                        
                            {
                                if (v0.is(ItemTags.MINING_ENCHANTABLE)) break block30;
                                ** if (var1_1.is((TagKey)ItemTags.WEAPON_ENCHANTABLE)) goto lbl47
                            }
lbl46:
                            // 1 sources

                            return Float.valueOf(-3.0f);
                        }
                        v0 = var1_1;
                    }
                    var7_5 = v0.getDestroySpeed(var0);
                    
                    v9 = var7_5;
                    if (var6_4 == null) return Float.valueOf(v9);
                    if (!(v9 > 1.0f)) break block31;
                
                    v11 = new Object[3];
                    v11[2] = var4_3;
                    v11[1] = Enchantments.EFFICIENCY;
                    v11[0] = var1_1;
                    var8_6 = ItemHelper7.a(v11);
                    
                    if (var8_6 <= 0) break block32;
                
                    v13 = (float)(Math.pow(var8_6, 2.0) + 1.0);
                    break block33;
                }
                v13 = 0.0f;
            }
            var7_5 += v13;
        }
        v9 = var7_5;
        return Float.valueOf(v9);
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
    }

    static {
        a = 125407141386746L;
        long l = a ^ 0x5823BC9D185DL;
        if (ZkmStringPool.a("r", (long)5001130073809671599L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"i1hHNc", (long)5021479707040191610L, (long)l);
        }
    }
}

