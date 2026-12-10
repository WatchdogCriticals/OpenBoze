/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.api.event;

import dev.boze.api.event.CancellableEvent;
import dev.boze.api.utility.MathHelper;
import dev.boze.api.utility.interaction.InteractionMode;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class EventRotate
extends CancellableEvent {
    private static final EventRotate INSTANCE;
    public float yaw;
    public float pitch;
    public boolean clientRotating;
    private InteractionMode mode;
    private static final long a;

    public static EventRotate get(InteractionMode interactionMode, float f, float f2, boolean bl) {
        EventRotate.INSTANCE.mode = interactionMode;
        EventRotate.INSTANCE.yaw = f;
        EventRotate.INSTANCE.pitch = f2;
        EventRotate.INSTANCE.clientRotating = bl;
        INSTANCE.setCancelled(false);
        return INSTANCE;
    }

    public InteractionMode getMode() {
        return this.mode;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean isFree() {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = a ^ 0x3F4A7B38B494L;
            callSite = ZkmStringPool.a("r", (long)-280041232914712606L, (long)l);
            
            bl = this.isCancelled();
            if (callSite == null) break block7;
        
            {
                if (bl) return false;
            }
            bl = this.clientRotating;
        }
        
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    
    }

    public void rotate(Vec3 vec3, Vec3 vec32) {
        float[] fArray = MathHelper.calculateRotation(vec3, vec32);
        this.yaw = fArray[0];
        this.pitch = fArray[1];
    }

    public void rotate(Vec3 vec3) {
        Minecraft minecraft = Minecraft.getInstance();
        Vec3 vec32 = minecraft.player.getEyePosition();
        this.rotate(vec32, vec3);
    }

    static {
        a = 51272101940592L;
        INSTANCE = new EventRotate();
    }
}

