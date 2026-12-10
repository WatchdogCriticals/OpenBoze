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

public final class DynamicUniformImpl6
extends Record
implements DynamicUniformStorage.DynamicUniform {
    private final int a;
    private final int b;
    private final int c;
    private final float d;
    private final float e;
    private final float f;

    public DynamicUniformImpl6(int n, int n2, int n3, float f, float f2, float f3) {
        this.a = n;
        this.b = n2;
        this.c = n3;
        this.d = f;
        this.e = f2;
        this.f = f3;
    }

    public void write(ByteBuffer byteBuffer) {
        Std140Builder.intoBuffer((ByteBuffer)byteBuffer).putInt(this.a).putInt(this.b).putInt(this.c).putFloat(this.d).putFloat(this.e).putFloat(this.f);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DynamicUniformImpl6.class, "a;b;c;d;e;f", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DynamicUniformImpl6.class, "a;b;c;d;e;f", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DynamicUniformImpl6.class, "a;b;c;d;e;f", "a", "b", "c", "d", "e", "f"}, this, object);
    }
}

