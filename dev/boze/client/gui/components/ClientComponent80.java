/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.Minecraft;

public class ClientComponent80
implements MinecraftAccessor {
    private static final long a = 6894018429577L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        Minecraft minecraft;
        long l;
        block10: {
            CallSite callSite;
            block9: {
                l = (Long)objectArray[0];
                l = a ^ l;
                callSite = ZkmStringPool.a("r", (long)-3780074872022871945L, (long)l);
                
                minecraft = ClientComponent80.l;
                if (callSite != null) break block9;
                if (minecraft == null) return false;
            
                minecraft = ClientComponent80.l;
            }
            
            if (callSite != null) break block10;
        
            {
                if (minecraft.player == null) return false;
            }
            minecraft = ClientComponent80.l;
        }
        
        if (minecraft.level == null) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        Minecraft minecraft;
        CallSite callSite;
        long l;
        block16: {
            block15: {
                block14: {
                    l = (Long)objectArray[0];
                    l = a ^ l;
                    callSite = ZkmStringPool.a("r", (long)-8506105261131623927L, (long)l);
                    
                    minecraft = ClientComponent80.l;
                    if (callSite != null) break block14;
                    if (minecraft == null) return false;
                
                    minecraft = ClientComponent80.l;
                }
                
                if (callSite != null) break block15;
            
                {
                    if (minecraft.player == null) return false;
                }
                minecraft = ClientComponent80.l;
            }
            
            if (callSite != null) break block16;
        
            {
                if (minecraft.level == null) return false;
            }
            minecraft = ClientComponent80.l;
        }
        
        boolean bl = minecraft.isSameThread();
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    
    }

    static {
        long l = a ^ 0x29DD851A8DD8L;
        if (ZkmStringPool.a("r", (long)-8481953208713473609L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new String[2], (long)-8505055969642681421L, (long)l);
        }
    }
}

