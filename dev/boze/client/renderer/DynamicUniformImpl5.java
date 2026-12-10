/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.Std140Builder
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage;

public final class DynamicUniformImpl5
extends Record
implements DynamicUniformStorage.DynamicUniform {
    private final float a;

    public DynamicUniformImpl5(float f) {
        this.a = f;
    }

    public void write(ByteBuffer byteBuffer) {
        Std140Builder.intoBuffer((ByteBuffer)byteBuffer).putFloat(this.a);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DynamicUniformImpl5.class, "a", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DynamicUniformImpl5.class, "a", "a"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DynamicUniformImpl5.class, "a", "a"}, this, object);
    }
}

