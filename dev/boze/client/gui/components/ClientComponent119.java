/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

public class ClientComponent119
implements MinecraftAccessor {
    private static final long a = 131992190569534L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            long l2 = (l = a ^ l) ^ 0x7C65D4F7B528L;
            CallSite callSite = ZkmStringPool.a("r", (long)9100335601568610218L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = ClientComponent80.a(objectArray2);
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = ClientComponent119.l.gui.screen() instanceof AbstractContainerScreen;
        return bl;
    }
}

