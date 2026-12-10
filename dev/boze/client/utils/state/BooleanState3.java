/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.PacketHelper;

public class BooleanState3 {
    public final boolean a;
    public final boolean b;
    public final float c;
    public final float d;
    public final Runnable e;

    public BooleanState3(float f, float f2) {
        this.a = true;
        this.b = false;
        this.c = f;
        this.d = f2;
        this.e = null;
    }

    public BooleanState3(float f, float f2, boolean bl) {
        this.a = true;
        this.b = bl;
        this.c = f;
        this.d = f2;
        this.e = null;
    }

    public BooleanState3(Runnable runnable, float f, float f2, boolean bl) {
        this.a = bl;
        this.b = false;
        this.c = f;
        this.d = f2;
        this.e = runnable;
    }

    public BooleanState3(PacketHelper packetHelper) {
        this(packetHelper.a(new Object[0]), packetHelper.a(new Object[0]), packetHelper.b(new Object[0]), packetHelper.a(new Object[0]));
    }
}

