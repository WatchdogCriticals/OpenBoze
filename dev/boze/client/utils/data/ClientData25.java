/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;

public class ClientData25
extends IntState5 {
    private final LYr4ZbCryptoHelper h;

    public ClientData25(LYr4ZbCryptoHelper lYr4ZbCryptoHelper) {
        super(-1, -1, -1);
        this.h = lYr4ZbCryptoHelper;
    }

    @Override
    public float a(Object[] objectArray) {
        return 1.0f - ClientComponent70.a(new Object[]{this.h.f});
    }

    @Override
    public float b(Object[] objectArray) {
        return this.h.i;
    }

    @Override
    public float c(Object[] objectArray) {
        return 1.0f;
    }
}

