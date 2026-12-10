/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils.data;

import dev.boze.client.utils.VectorHelper11;
import dev.boze.client.utils.state.LongState22;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import net.minecraft.world.phys.Vec3;

public final class DataRecord27
extends Record {
    private final LongState22 ap;
    private final LongState22 aq;
    private final int ar;
    private final int as;
    private final int at;
    private final int au;
    private final Vec3 av;
    private final Vec3 a;
    private final double aw;
    private final double ax;
    private final double ay;
    private final double az;
    private final List b;
    private final Vec3 aA;
    private final Vec3 c;
    private final VectorHelper11 aB;
    private final double aC;
    private final double aD;

    public DataRecord27(LongState22 longState22, LongState22 longState222, int n, int n2, int n3, int n4, Vec3 vec3, Vec3 vec32, double d, double d2, double d3, double d4, List list, Vec3 vec33, Vec3 vec34, VectorHelper11 vectorHelper11, double d5, double d6) {
        this.ap = longState22;
        this.aq = longState222;
        this.ar = n;
        this.as = n2;
        this.at = n3;
        this.au = n4;
        this.av = vec3;
        this.a = vec32;
        this.aw = d;
        this.ax = d2;
        this.ay = d3;
        this.az = d4;
        this.b = list;
        this.aA = vec33;
        this.c = vec34;
        this.aB = vectorHelper11;
        this.aC = d5;
        this.aD = d6;
    }

    public DataRecord27 a(double d, double d2) {
        return new DataRecord27(this.ap, this.aq, this.ar, this.as, this.at, this.au, this.av, this.a, this.aw, this.ax, this.ay, this.az, this.b, this.aA, this.c, this.aB, d, d2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord27.class, "ap;aq;ar;as;at;au;av;a;aw;ax;ay;az;b;aA;c;aB;aC;aD", "ap", "aq", "ar", "as", "at", "au", "av", "a", "aw", "ax", "ay", "az", "b", "aA", "c", "aB", "aC", "aD"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord27.class, "ap;aq;ar;as;at;au;av;a;aw;ax;ay;az;b;aA;c;aB;aC;aD", "ap", "aq", "ar", "as", "at", "au", "av", "a", "aw", "ax", "ay", "az", "b", "aA", "c", "aB", "aC", "aD"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord27.class, "ap;aq;ar;as;at;au;av;a;aw;ax;ay;az;b;aA;c;aB;aC;aD", "ap", "aq", "ar", "as", "at", "au", "av", "a", "aw", "ax", "ay", "az", "b", "aA", "c", "aB", "aC", "aD"}, this, object);
    }

    public LongState22 ap() {
        return this.ap;
    }

    public LongState22 aq() {
        return this.aq;
    }

    public int ar() {
        return this.ar;
    }

    public int as() {
        return this.as;
    }

    public int at() {
        return this.at;
    }

    public int au() {
        return this.au;
    }

    public Vec3 av() {
        return this.av;
    }

    public double aw() {
        return this.aw;
    }

    public double ax() {
        return this.ax;
    }

    public double ay() {
        return this.ay;
    }

    public double az() {
        return this.az;
    }

    public Vec3 aA() {
        return this.aA;
    }

    public VectorHelper11 aB() {
        return this.aB;
    }

    public double aC() {
        return this.aC;
    }

    public double aD() {
        return this.aD;
    }
}

