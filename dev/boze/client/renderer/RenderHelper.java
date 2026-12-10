/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Camera
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import java.lang.invoke.CallSite;
import net.minecraft.client.Camera;

public class RenderHelper {
    private static final RenderHelper a;
    public PoseStack b;
    public Camera c;
    public Jo8AebRenderHelper d;
    public float e;
    public double f;
    public double g;
    public double h;
    private static final long j;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static RenderHelper a(Object[] objectArray) {
        RenderHelper renderHelper;
        block5: {
            PoseStack poseStack = (PoseStack)objectArray[0];
            long l = (Long)objectArray[1];
            Camera camera = (Camera)objectArray[2];
            Jo8AebRenderHelper jo8AebRenderHelper = (Jo8AebRenderHelper)objectArray[3];
            float f = ((Float)objectArray[4]).floatValue();
            double d = (Double)objectArray[5];
            double d2 = (Double)objectArray[6];
            double d3 = (Double)objectArray[7];
            l = j ^ l;
            RenderHelper.a.b = poseStack;
            RenderHelper.a.c = camera;
            CallSite callSite = ZkmStringPool.a("r", (long)-5969593514080202046L, (long)l);
            
            RenderHelper.a.d = jo8AebRenderHelper;
            RenderHelper.a.e = f;
            RenderHelper.a.f = d;
            RenderHelper.a.g = d2;
            RenderHelper.a.h = d3;
            renderHelper = a;
            if (callSite == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-5813820310265432871L, (long)l) == false ? 1 : 0) != 0, (long)-5796532383747101425L, (long)l);
            }
        }
        return renderHelper;
    }

    static {
        j = 37879783710156L;
        long l = j ^ 0x5CC460767EEAL;
        a = new RenderHelper();
        ZkmStringPool.a("r", null, (long)2739920976936913664L, (long)l);
    }
}

