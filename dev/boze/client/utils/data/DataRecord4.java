/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils.data;

import dev.boze.client.utils.state.LongState22;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.phys.Vec3;

public final class DataRecord4
extends Record {
    private final LongState22 aG;
    private final LongState22 aH;
    private final int aI;
    private final int aJ;
    private final int a;
    private final Vec3 b;
    private final double aK;
    private final double aL;
    private final double aM;
    private final double aN;

    public DataRecord4(LongState22 longState22, LongState22 longState222, int n, int n2, int n3, Vec3 vec3, double d, double d2, double d3, double d4) {
        this.aG = longState22;
        this.aH = longState222;
        this.aI = n;
        this.aJ = n2;
        this.a = n3;
        this.b = vec3;
        this.aK = d;
        this.aL = d2;
        this.aM = d3;
        this.aN = d4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord4.class, "aG;aH;aI;aJ;a;b;aK;aL;aM;aN", "aG", "aH", "aI", "aJ", "a", "b", "aK", "aL", "aM", "aN"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord4.class, "aG;aH;aI;aJ;a;b;aK;aL;aM;aN", "aG", "aH", "aI", "aJ", "a", "b", "aK", "aL", "aM", "aN"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord4.class, "aG;aH;aI;aJ;a;b;aK;aL;aM;aN", "aG", "aH", "aI", "aJ", "a", "b", "aK", "aL", "aM", "aN"}, this, object);
    }

    public LongState22 aG() {
        return this.aG;
    }

    public LongState22 aH() {
        return this.aH;
    }

    public int aI() {
        return this.aI;
    }

    public int aJ() {
        return this.aJ;
    }

    public double aK() {
        return this.aK;
    }

    public double aL() {
        return this.aL;
    }

    public double aM() {
        return this.aM;
    }

    public double aN() {
        return this.aN;
    }
}

