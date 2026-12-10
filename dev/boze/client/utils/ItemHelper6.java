/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.food.FoodProperties
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ItemHelper6 {
    private static final long a = 87892267759680L;

    public static boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        l = a ^ l;
        
        bl = itemStack.get(DataComponents.FOOD) != null;
    
        return bl;
    }

    public static float a(Object[] objectArray) {
        float f;
        block4: {
            block3: {
                FoodProperties foodProperties;
                block2: {
                    ItemStack itemStack = (ItemStack)objectArray[0];
                    long l = (Long)objectArray[1];
                    l = a ^ l;
                    FoodProperties foodProperties2 = (FoodProperties)itemStack.get(DataComponents.FOOD);
                    CallSite callSite = ZkmStringPool.a("r", (long)-57765454094396047L, (long)l);
                    
                    foodProperties = foodProperties2;
                    if (callSite == null) break block2;
                    if (foodProperties == null) break block3;
                
                    foodProperties = foodProperties2;
                }
                f = foodProperties.nutrition();
                break block4;
            }
            f = 0.0f;
        }
        return f;
    }
}

