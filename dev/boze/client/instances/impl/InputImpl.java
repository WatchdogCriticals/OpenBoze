/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IInput;
import dev.boze.client.utils.state.LongState18;

public final class InputImpl
implements IInput {
    private static final long a = 103137504270184L;

    @Override
    public String getKeyName(int n) {
        long l = a ^ 0x69490ACEF16AL;
        long l2 = l ^ 0xDFD3A59BC6AL;
        Object[] objectArray = new Object[2];
        objectArray[1] = n;
        objectArray[0] = l2;
        return LongState18.a(objectArray);
    }

    @Override
    public String getButtonName(int n) {
        return LongState18.b(new Object[]{n});
    }
}

