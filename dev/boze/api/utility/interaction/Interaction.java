/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.utility.interaction;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

public class Interaction {
    private final Runnable action;
    private final boolean rotate;
    private final float yaw;
    private final float pitch;
    private static final long a = 84128923902535L;

    public Interaction(Runnable runnable) {
        this.action = runnable;
        this.rotate = false;
        this.yaw = 0.0f;
        this.pitch = 0.0f;
    }

    /*
     * WARNING - void declaration
     */
    public Interaction(Runnable runnable, float f, float f2) {
        long l = a ^ 0x4DA2CC2BB437L;
        this.action = runnable;
        this.rotate = true;
        this.yaw = f;
        CallSite callSite = ZkmStringPool.a("r", (long)5848295579636998556L, (long)l);
        
        this.pitch = f2;
        if (ZkmStringPool.a("r", (long)6002431746862653944L, (long)l) == false) {
            void var6_6;
            ZkmStringPool.a("r", (int)(++var6_6), (long)5848147126501100146L, (long)l);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Interaction(Runnable runnable, boolean bl, float f, float f2) {
        block5: {
            long l = a ^ 0x482FF4D8D28CL;
            CallSite callSite = ZkmStringPool.a("r", (long)4004355743493080871L, (long)l);
            this.action = runnable;
            this.rotate = bl;
            CallSite callSite2 = callSite;
            
            this.yaw = f;
            this.pitch = f2;
            if (callSite2 != false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)3803370863302537024L, (long)l) == false ? 1 : 0) != 0, (long)3753737228873774742L, (long)l);
            }
        }
    }

    public boolean shouldRotate() {
        return this.rotate;
    }

    public float getYaw() {
        return this.yaw;
    }

    public float getPitch() {
        return this.pitch;
    }

    public void run() {
        this.action.run();
    }
}

