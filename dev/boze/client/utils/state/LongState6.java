/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.RenderBuffers
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import net.minecraft.client.renderer.RenderBuffers;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class LongState6 {
    private static RenderBuffers a;
    private static final long b;

    public static RenderBuffers a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        
        if (a == null) {
            a = new RenderBuffers(1);
        }
    
        return a;
    }

    public static void a(Object[] objectArray) {
        block3: {
            RenderBuffers renderBuffers;
            block2: {
                long l = (Long)objectArray[0];
                l = b ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3363533452870603165L, (long)l);
                
                renderBuffers = a;
                if (callSite != null) break block2;
                if (renderBuffers == null) break block3;
            
                renderBuffers = a;
            }
            renderBuffers.endFrame();
        }
    }

    static {
        b = 95543496888725L;
    }
}

