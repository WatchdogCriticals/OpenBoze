/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderPass$RenderArea
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.systems.RenderPass;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent78
implements MinecraftAccessor {
    private static int[] a;
    private static final long b;

    public static void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        a = new int[]{(int)Math.round(d * (double)l.getWindow().getGuiScale()), (int)Math.round((double)l.getWindow().getHeight() - (d2 + d4) * (double)l.getWindow().getGuiScale()), (int)Math.round(d3 * (double)l.getWindow().getGuiScale()), (int)Math.round(d4 * (double)l.getWindow().getGuiScale())};
    }

    public static void b(Object[] objectArray) {
        a = null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int[] a(Object[] objectArray) {
        RenderPass.RenderArea renderArea;
        block5: {
            long l = (Long)objectArray[0];
            renderArea = (RenderPass.RenderArea)objectArray[1];
            l = b ^ l;
            
            if (a == null) return null;
        
            if (renderArea != null) break block5;
            return null;
        }
        int n = Math.max(a[0], renderArea.x());
        int n2 = Math.max(a[1], renderArea.y());
        int n3 = Math.min(a[0] + a[2], renderArea.x() + renderArea.width());
        int n4 = Math.min(a[1] + a[3], Math.min(renderArea.y() + renderArea.height(), renderArea.height()));
        return new int[]{n, n2, Math.max(n3 - n, 0), Math.max(n4 - n2, 0)};
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        int n;
        int[] nArray;
        CallSite callSite;
        long l;
        int[] nArray2;
        block10: {
            nArray2 = (int[])objectArray[0];
            l = (Long)objectArray[1];
            l = b ^ l;
            callSite = ZkmStringPool.a("r", (long)-6699606559186068425L, (long)l);
            
            nArray = nArray2;
            if (callSite != null) break block10;
            if (nArray == null) return 0 != 0;
        
            nArray = nArray2;
        }
        
        n = nArray[2];
        if (callSite != null) return n != 0;
    
        {
            if (n <= 0) return 1 != 0;
            if (nArray2[3] > 0) return 0 != 0;
        }
        return 1 != 0;
    }

    static {
        b = 10281484597882L;
        a = null;
    }
}

