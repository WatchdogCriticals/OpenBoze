/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class ItemHelper8 {
    private static final long a = 21879889156123L;

    public static String a(Object[] objectArray) {
        Component component;
        long l;
        block2: {
            Component component2;
            block3: {
                ItemStack itemStack = (ItemStack)objectArray[0];
                l = (Long)objectArray[1];
                l = a ^ l;
                component2 = itemStack.getCustomName();
                CallSite callSite = ZkmStringPool.a("r", (long)7314560670775218113L, (long)l);
                
                component = component2;
                if (callSite == null) break block2;
                if (component != null) break block3;
            
                component2 = itemStack.getItemName();
            }
            component = component2;
        }
        return ZkmStringPool.a("\u00fd", (Object)component, (long)7484300839296787178L, (long)l);
    }
}

