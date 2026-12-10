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

public final class DynamicUniformImpl3
extends Record
implements DynamicUniformStorage.DynamicUniform {
    private final int a;
    private final float b;
    private final int c;
    private final float d;
    private final float e;
    private final float f;
    private final float g;
    private final float h;

    public DynamicUniformImpl3(int n, float f, int n2, float f2, float f3, float f4, float f5, float f6) {
        this.a = n;
        this.b = f;
        this.c = n2;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public void write(ByteBuffer byteBuffer) {
        Std140Builder.intoBuffer((ByteBuffer)byteBuffer).putInt(this.a).putFloat(this.b).putInt(this.c).putFloat(this.d).putVec4(this.e, this.f, this.g, this.h);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DynamicUniformImpl3.class, "a;b;c;d;e;f;g;h", "a", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DynamicUniformImpl3.class, "a;b;c;d;e;f;g;h", "a", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DynamicUniformImpl3.class, "a;b;c;d;e;f;g;h", "a", "b", "c", "d", "e", "f", "g", "h"}, this, object);
    }
}

