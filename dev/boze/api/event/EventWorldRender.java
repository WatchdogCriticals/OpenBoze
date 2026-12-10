/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Camera
 */
package dev.boze.api.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;

public class EventWorldRender {
    private static final EventWorldRender INSTANCE = new EventWorldRender();
    public PoseStack matrices;
    public Camera camera;
    public float tickDelta;

    public static EventWorldRender get(PoseStack poseStack, Camera camera, float f) {
        EventWorldRender.INSTANCE.matrices = poseStack;
        EventWorldRender.INSTANCE.camera = camera;
        EventWorldRender.INSTANCE.tickDelta = f;
        return INSTANCE;
    }
}

