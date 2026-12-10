/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.Std140Builder
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class DynamicUniformImpl
implements DynamicUniformStorage.DynamicUniform {
    public Matrix4f a;
    public Matrix4f b;

    public void write(ByteBuffer byteBuffer) {
        Std140Builder.intoBuffer((ByteBuffer)byteBuffer).putMat4f((Matrix4fc)this.a).putMat4f((Matrix4fc)this.b);
    }

    public boolean equals(Object object) {
        return false;
    }
}

