/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexConsumer
 */
package dev.boze.client.instances.impl;

import com.mojang.blaze3d.vertex.VertexConsumer;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class VertexConsumerImpl2
extends Record
implements VertexConsumer {
    private final VertexConsumer a;
    private final int b;

    public VertexConsumerImpl2(VertexConsumer vertexConsumer, int n) {
        this.a = vertexConsumer;
        this.b = n;
    }

    public VertexConsumer addVertex(float f, float f2, float f3) {
        this.a.addVertex(f, f2, f3);
        return this;
    }

    public VertexConsumer setColor(int n, int n2, int n3, int n4) {
        this.a.setColor(this.b);
        return this;
    }

    public VertexConsumer setColor(int n) {
        this.a.setColor(this.b);
        return this;
    }

    public VertexConsumer setUv(float f, float f2) {
        this.a.setUv(f, f2);
        return this;
    }

    public VertexConsumer setUv1(int n, int n2) {
        this.a.setUv1(n, n2);
        return this;
    }

    public VertexConsumer setUv2(int n, int n2) {
        this.a.setUv2(n, n2);
        return this;
    }

    public VertexConsumer setNormal(float f, float f2, float f3) {
        this.a.setNormal(f, f2, f3);
        return this;
    }

    public VertexConsumer setLineWidth(float f) {
        this.a.setLineWidth(f);
        return this;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{VertexConsumerImpl2.class, "a;b", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{VertexConsumerImpl2.class, "a;b", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{VertexConsumerImpl2.class, "a;b", "a", "b"}, this, object);
    }
}

